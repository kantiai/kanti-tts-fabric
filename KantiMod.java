package io.kantiai;

import net.fabricmc.api.ClientModInitializer;
import javax.sound.sampled.*;
import java.util.concurrent.*;
import java.util.function.Consumer;

public final class KantiMod implements ClientModInitializer {
    public static volatile float mouth;
    @Override public void onInitializeClient(){
        String line=System.getProperty("kanti.greeting","");
        if(!line.isEmpty())speak(line).exceptionally(e->{e.printStackTrace();return null;});
    }
    public static CompletableFuture<Void> speak(String text){return speak(text,Voice.SEED,v->mouth=v);}
    public static CompletableFuture<Void> speak(String text,int seed,Consumer<Float> loudness){
        final class Player implements Consumer<short[]> {
            SourceDataLine output;
            public void accept(short[] data) {
                if(output==null){
                    try{
                        AudioFormat f=new AudioFormat(Voice.sampleRate,16,1,true,false);
                        output=AudioSystem.getSourceDataLine(f);
                        output.open(f,3840);
                        output.start();
                    }catch(LineUnavailableException ex){throw new CompletionException(ex);}
                }
                byte[] b=new byte[data.length*2];
                for(int i=0;i<data.length;i++){b[2*i]=(byte)data[i];b[2*i+1]=(byte)(data[i]>>8);}
                output.write(b,0,b.length);
                loudness.accept(Voice.loudness(data));
            }
            void finish(){
                if(output!=null){try{output.drain();}finally{output.close();}}
                loudness.accept(0f);
            }
        }
        Player p=new Player();
        return Voice.stream(text,p,seed).whenCompleteAsync((v,e)->p.finish());
    }
}
