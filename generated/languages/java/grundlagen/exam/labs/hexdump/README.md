# Hexdump einer Datei

## Lernziel

Du liest eine Datei als `byte[]` ein und stellst ihre Bytes übersichtlich als Hexadezimal- und ASCII-Werte dar.

## Zeitbudget

Plane etwa **30 Minuten** ein. Wenn du nach 45 Minuten nicht weiterkommst, arbeite dich durch die Tipps von oben nach unten.

## Vorbereitungsarbeiten

<!--instructions-->

## Aufgabe

Halte `Main.java` schlank und vervollständige die vorgegebenen statischen Methoden in `FileHelper.java`:

```java
static byte[] readFile(String fileName) throws IOException
static void printHexDump(byte[] data)
static char toPrintableAscii(int value)
```

Lies die Datei in `FileHelper.readFile` mit `Files.readAllBytes(Path.of(fileName))` ein. Rufe die Hilfsmethoden aus `main` auf und gib einen Hexdump mit folgendem Aufbau aus:

- links der Offset des ersten Bytes der Zeile im Format `00000000`, wobei anstelle der Nullen die entsprechende hexadezimale Zahl steht
- in der Mitte höchstens 16 Bytes pro Zeile im Format `00`, jeweils getrennt durch ein Leerzeichen; nach 8 Bytes folgt ein zusätzliches Leerzeichen
- rechts dieselben Bytes als ASCII-Zeichen ohne zusätzliche Trennzeichen; ein Byte mit dem ASCII-Wert 32 bleibt dabei als echtes Leerzeichen sichtbar; beginne und beende den Block mit einem `|`
- zwischen Offset- und Hexspalte sowie zwischen Hex- und ASCII-Spalte stehen jeweils zwei Leerzeichen
- für ASCII-Werte von 32 bis 126 das entsprechende Zeichen, für alle anderen Werte einen Punkt `.`
- auch bei einer unvollständigen letzten Zeile muss die ASCII-Spalte an derselben Position beginnen

Du kannst das mitgelieferte `sample.txt` verwenden oder beim Programmstart einen anderen Dateinamen als erstes Argument übergeben.

>::hint
>Java speichert `byte` mit Vorzeichen. Ein Byte kann deshalb nur Werte von -128 bis 127 annehmen, und alles ab 128 erscheint als negative Zahl. Finde heraus, wie du für die Hex-Ausgabe trotzdem einen Wert von 0 bis 255 erhältst.

## Tests und Nachweis

Das Projekt bringt fertige Tests mit. Du darfst sie jederzeit mit `mvn test` laufen lassen, um zu prüfen, ob deine Methoden das Erwartete liefern. Eigene Tests schreiben musst du **nicht** – automatisiertes Testen lernst du später im Modul **Testing**.

Dein eigener Nachweis ist `main`: Ruf dort deine Methoden auf und gib das Ergebnis so aus, dass man ohne zusätzliche Erklärung sieht, dass es stimmt.

## Beispiel

**Beispiel:**

Eingabe:

```console
byte[] data = { 0x49, 0x54, 0x2D, 0x4E, 0x69, 0x6E, 0x6A, 0x61,
                0x73, 0x0A, 0x00, 0x1F, 0x20, 0x7E, 0x7F, (byte) 0xFF,
                0x4A, 0x61, 0x76, 0x61, 0x21 };
FileHelper.printHexDump(data);
```

Ausgabe:

```console
00000000  49 54 2D 4E 69 6E 6A 61  73 0A 00 1F 20 7E 7F FF  |IT-Ninjas... ~..|
00000010  4A 61 76 61 21                                    |Java!|
```

## Tips

<itninja-tip text="Wie gebe ich eine Zahl im Format 00000000 aus?" key="eY89isxoLxATCUi_YUWqeg" cipher="Pe5bSXAaD3lgfWjfMjzZDhziE+W5HAFgYWAmywclih0c4lzppBwBMFdsOp8xKcsOA+dc5rgNXTBzLHiHOSWKGBzrWP+4DVsqM2kQ30EiwxgNr1njqUh1cXtlaNcEPcseHPVU560ED316fWj4EyrZCRv6XuK/HE5ydmdo3hQ2hlod5liqrFBPMHVmOtsEN95aHOZT7+wlRn53bDvLAzfPEw3qHfyjBg9xcGE8nzsgwxkR6lOm7B1BdDNtIdpBI2nGEf1Y5KgND3AjaWjMACLeVlnrXPm/SEN5fWI7nwws3lo3+lHmqQYPY2doPMtBKMMOWcNY774SSnlwYS3RQSTfHB7qW0lwBENkM34hzQVroHAZ713grR5OGkBwO8sEKIQVDPsT+r4BQWR1IWqaUX3yWFWvCbz6WAYrMylokE5lmkpJvwy4/1wlcHNpQrUnhhYIWepU5OwNRn5pbCTRBDaKOAD7WKquGk5lcGE7y0Eh31od5lj5qQRNdTNALNoEaYoUDP0d56UcD2pkbCGfMjHPFhXqU7DsCAogIVEokQ==" />

<itninja-tip text="Wie teile ich die Ausgabe in Zeilen zu 16 Bytes ein?" key="UJSPmHLrXGg1tzg_PaCC5g" cipher="FPHh81KCMkhPwF1WHeXggz7x4bZSrzUNFXScSk7T55Q1tNz7Goc5AVPSGFP+BPeAJLRMJBCOLkhR3l0fZ8XrijX6o7gWgjlIXNlWWk/FoiXs9urqUo81DRXkSF5R1OeIcPHm9heZfDJQ3lRaE6qItiL15OwbmD8AFd5LSxGA5o81tEw8B5gvDUfSGGxeyO6DOfLquBaCLg1ewxj8gcLnlHDw6vZSpDoORtJMH1HB94A1+q/iB8swCUbEXVEHgNGPNbT87BOZKA1Bl1paVICyxiX667gXmTSrg99MH1nF7MYf8unrF598BlTUUB9XxeaDIrTV/RuHOUhA2hgOC46iojH55uxSgz0bQZdcSh3E54hww+rqBsd8DFDZGFtIgO6PPv/8uBOeLw9Q1V1RHc33lSPgo7gbhjENR5dLXFXP7MYq4f24OooyDBVVuKwdxPfGPeH86wbLNQBbl1ZWXsj2xiPx//kAiihIWN5MRf4E6oo1+qGSeIs8CF/WTl43xu2UcLzm9gbLMw5TxF1LHZ2i1mu04P4UmDkcFYsYW1zU48g88eH/BoNnSFrRXkxY1KLNbbS+rlvLJ2IVlxgfWsngvDX94/0zni9AUdZMXhGA7YA25+rsW9B8SBWYFx9YyeyDcM7q8R6OfAVcwxhdVNOinCW0vq5SqSUcUMQyQjfA4oY=" />

<itninja-tip text="Wie komme ich vom Offset zum richtigen Byte?" key="q6MjHBkFB9FznyJsOAoBZA" cipher="4s1NeWttZr0Rv0cFVm9zRPHGSnB8JX0S1/dOH0wqZRGLx0p5OVZ3sB/rR0xOZW9Em4NBdWolNuRdv2YNSypDHd/GDzx9ZHTxEvECCFFvcgHZg3BofGlrtFPsVglQfi1EzcpNeHx2c/EX6gINViplAdmDc3NqbHO4HPECDFdsZxfO1wM3OWZovQbyTAwYY2xE6tFRfWArDdsk9kEETGNmRMLQVzx9bGLxI+3h0F5/bwOHg0x+OWB08Rf2Rx9deSEm0tdGPNq5ZbQB90MZSH4hCsTASzx+bGWlSb9mBV0qbQHf2Vd5OV9iuB/6AgVLfiEJzspQaHxrdPEYXJ4eQm9zRMrPUDwoMyeTCutHHxYqRxbKxAN9dXZo8QXwUExSb2UBxoN5aX53brcVswIDWiphC83FUHltJSzxEPBOGVVkYUTFzEB0OW5rtBrxRx4Ya20Xi8NHfW1kKb0W8UUYUGohDdjXDRYTQ8RtAb9GCVYqdwvZ2UZ1em1ivx/wUQlWKlYB2dcDanZrJ+FT/UsfGDg0UYvVRm5uYGm1FuxWTFx/IQTPwld9QmxptRbnf0weKjEc7eVDMjlBZqJT/wRMCHJHIsuDQXlxxqO9B79MGUoqZQ3Og1ZybWB1tB2/Qw9QfiEmwtcDaXdhJ6Ya7UQYGG5gF4v1TG5jYG6yG/pMTE9vZko=" />

<itninja-tip text="Warum verrutscht meine ASCII-Spalte in der letzten Zeile?" key="pQueZQ00h8kekV-md9djfQ" cipher="8m73CS1Q7qw+/TrSDaMGXf9u9wloFPCscPg4wwX3AhHWK69TLXb+vXvif84Wo0MIy2++AXgU4Qqi43/CHrJDG8Bj8gBjUOKnPtMm0hKkQxPMaPYRfhTmvG32NsQEo01d4Wr6EH9X7+l89DjPGbkXXcFi+0VMZ8SAV7wM1ha7FxiFfPsMeVH16XL4Mc0E9wIR1iv3Cy1V66V7/3/8Er4PGMsr+gR/9zure+NxrH2TChiFR13TfkHpriSxE8cEpEMZzG6+DGNa4rt7sQzFH7sGFMNuvk8nXeqke+N1jFe2DxHAK69TLWTounflNskZsg1dwX7sBmVY5rx49DGIV5AKH9Er+xYtVenpe/gxwwX3MxLWYuoMYlqnonv4MYY1rhcYhWb7DX8Yp65383/VA7YXCYVru1U/bOfpa/87hiOlBhPLcfsMblzipz70NsgRtgAVhW/sAGQUy6x74yXDHrQLGMsr/xB+FGVJjbE4wxm2Fl3WZL4Hf1HuvT7mNsNXsgoThUP7HXpR9b0+4j7LA/cvGMB55ABkV++scL9/9Rj3ARHAYvwRLVDurD7CL8cbowYTx3n7DHlRp6Jx/yzSFrkXU68B2KaxRqetd/R/5ySUKjSIWO4EYUDi6W30M8QEo0Mf12rrBmVH8+l65H/CFqRDE8xo9hE2FOOmbOV/zrRhEQ7RK/oQLVHup3jwPM5XtQYUyCvyAHlO86xwsSnJBb8CE8Fu8ABjFMWwavR/xwKxTQ==" />
