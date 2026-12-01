BJ Mod - Fabric, Minecraft 1.21.11 (Yarn mapiranja)

KAKO DA NAPRAVIS .JAR
1. Na fabricmc.net/develop/template napravi projekat:
   Minecraft 1.21.11, Yarn mapiranja, Java 21, ukljuci Fabric API.
   Mod ID: bjmod, Package: com.bracix.bjmod. Ne ukljucuj split sources.
2. Raspakuj template, obrisi njegov src/main/java/... (primer kod) i src/client ako postoji.
3. Iz ovog zipa iskopiraj folder src preko template-ovog src
   (src/main/java/com/bracix/bjmod/*.java i src/main/resources/fabric.mod.json).
4. Pokreni: gradlew build  (ili push na GitHub pa Actions)
5. Jar je u build/libs/ (uzmi onaj bez -sources). Stavi ga u mods folder uz Fabric API.

KORISCENJE
- K: nova runda. Prvi put igrac pobedjuje, drugi put ti, naizmenicno.
- Pogledaj prvu mapu u item frameu: pokaze tvoj broj. Drugu: broj igraca (u action baru).
- /bj: ekran sa dugmetom Deal.
- Taster menjas u Options > Controls.
