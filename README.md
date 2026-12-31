# Speech for your Minecraft mod

A client library for Fabric: your mod calls `KantiMod.speak("The ferry leaves at six.")` and the player hears it. The voice is made on the player's computer, offline, with no API key.

![A character with the line: The ferry leaves at six. Next to him the Java code that makes him say it](preview.png)

**[Hear it now](https://kantiai.com/?utm_source=fabric&utm_medium=listing)**: type a sentence and listen in your browser.

## Start

Put [kanti-tts.jar](https://github.com/kantiai/kanti-tts-fabric/raw/main/kanti-tts.jar) into `mods` of the client, and into `libs` of your project:

```gradle
dependencies { modImplementation files("libs/kanti-tts.jar") }
```

```java
import io.kantiai.KantiMod;

KantiMod.speak("The ferry leaves at six.");
float jaw = KantiMod.mouth;   // 0 to 1 while the line plays
```

To hear it without writing code, add `-Dkanti.greeting=Welcome` to the JVM arguments of your launcher. It is spoken when the game starts.

## The rest of it

| Call | What it does |
|---|---|
| `KantiMod.speak(text)` | Plays a line on the default output. Returns a future that is done when the line has ended |
| `KantiMod.speak(text, seed, level -> ...)` | The same with another reading and your own mouth callback |
| `Voice.say(text)` | A future with 16-bit mono samples at 24000 Hz, and no sound |
| `Voice.stream(text, block -> ...)` | Blocks of samples while the line is being made |

Fabric Loader 0.16.14 or later and Java 17 or later, on Windows and Linux (64-bit Intel or AMD) and macOS. Callbacks run on the voice's own thread. Blank text throws `IllegalArgumentException`. One voice, English only.

## Test

We ran it in the real Minecraft client, versions 1.20.1 and 26.4.1, with Fabric Loader 0.20.1: 50 sentences with every sample compared, the greeting, and a line to its end with the mouth value.

## More

[Java without Minecraft](https://github.com/kantiai/kanti-tts-java) · [Other engines](https://github.com/kantiai/kanti-sdk/tree/main/games) · [A voice of your own](https://kantiai.com/for-products/?utm_source=fabric&utm_medium=listing)

Apache-2.0 for the code and the voice. Keep LICENSE, NOTICE and CMUDICT-LICENSE with your mod.
