# Ein binäres Punktformat auslesen

## Lernziel

Du liest Header und Datensätze eines erfundenen Binärformats anhand fester Offsets und berücksichtigst, dass Datensätze auf eine feste Grösse aufgefüllt werden.

## Zeitbudget

Plane etwa **35 Minuten** ein. Wenn du nach 50 Minuten nicht weiterkommst, arbeite dich durch die Tipps von oben nach unten.

## Vorbereitungsarbeiten

<!--instructions-->

## Aufgabe

Das erfundene `.pts`-Format speichert eine Liste von Punkten. Es beginnt mit einem sechs Byte grossen Header:

| Offset | Grösse | Inhalt |
|------:|------:|---|
| `0x00` | 2 Bytes | Kennung `PT` |
| `0x02` | 4 Bytes | Anzahl Datensätze als 32-Bit-Zahl in Little Endian |
| `0x06` | … | Erster Datensatz, danach lückenlos die weiteren |

Ein Datensatz enthält zwei Koordinaten als vorzeichenbehaftete 16-Bit-Zahlen in Little Endian, zusammen also vier Nutzbytes:

| Relativer Offset | Grösse | Inhalt |
|------:|------:|---|
| `0x00` | 2 Bytes | Koordinate `x` |
| `0x02` | 2 Bytes | Koordinate `y` |

**Die Regel des Formats:** Jeder Datensatz wird mit Nullbytes auf ein Vielfaches von acht Bytes aufgefüllt. Aus den vier Nutzbytes werden dadurch acht gespeicherte Bytes, von denen die letzten vier zu keiner Koordinate gehören.

Implementiere in `PointFileHelper`:

```java
static int readInt16LittleEndian(byte[] data, int offset)
static int readInt32LittleEndian(byte[] data, int offset)
static int paddedSize(int size)
static void printPoints(byte[] data)
```

Prüfe zuerst die Kennung, lies die Anzahl Datensätze ab Offset 2 und gib danach die Koordinaten jedes Datensatzes aus.

>::hint
>Die Füllbytes gehören nicht zu `x` oder `y`, bestimmen aber mit, wo der nächste Datensatz beginnt. Genau dafür gibt es `paddedSize`: Rechne die Datensatzgrösse aus, statt die Acht fest in den Code zu schreiben.

## Tests und Nachweis

Das Projekt bringt fertige Tests mit. Du darfst sie jederzeit mit `mvn test` laufen lassen, um zu prüfen, ob deine Methoden das Erwartete liefern. Eigene Tests schreiben musst du **nicht** – automatisiertes Testen lernst du später im Modul **Testing**.

Dein eigener Nachweis ist `main`: Ruf dort deine Methoden auf und gib das Ergebnis so aus, dass man ohne zusätzliche Erklärung sieht, dass es stimmt.

## Beispiel

**Beispiel:**

Eingabe:

```console
byte[] data = {
    // Header: PT und Anzahl DatensÃ¤tze
    0x50, 0x54, 0x02, 0x00, 0x00, 0x00,
    // Datensatz 1: x = 10, y = 20 und vier FÃ¼llbytes
    0x0A, 0x00, 0x14, 0x00, 0x00, 0x00, 0x00, 0x00,
    // Datensatz 2: x = -5, y = 30 und vier FÃ¼llbytes
    (byte) 0xFB, (byte) 0xFF, 0x1E, 0x00, 0x00, 0x00, 0x00, 0x00
};
PointFileHelper.printPoints(data);
```

Ausgabe:

```console
Punkte: 2
1: (10, 20)
2: (-5, 30)
```

## Tips

<itninja-tip text="Wozu brauche ich paddedSize, wenn ein Datensatz doch immer acht Bytes gross ist?" key="ruPoMsMA0HJBrn8xgvRjSg" cipher="543IVqploxczjryt4IENLY6Km0bjZaJSJc8MEfaVFzltR4tar2mzGmHHElznhk1q+pGHRrlktR9h3RBd7ocXasqWyFurbvATNN0NVOGcDS/Az8hBt2GkBmHKFlSitQAi2sOBQKRlvhY2wV9Z65oZP92AgECmabIXL46dsRHUAj/dw4xXrnO1HiPLERHFhhYkys/IU7Zz8BYkw19V99QQOm1HnFexILkfYesHUO+RDWrKio0SgWm8FiPcGlj2kUMr25DIVqZt8DokzxtU8NQPI8uQnB7jc6QTNdpfArTEQyPAw4xXrSCTHSXLX0v31Bcj3pONXO0K2jYoy19j55MGJo6HjUHjRr8ALM8LQqKYAj/ahpwSrWmzGjWOXVTrmkMOz5eNXLBhpAhhxwxFopUAItrDqku3ZaNSJtwQQvHWT2rdjIZWpnK+UmPLFl+isAI+y42bU7d68AUo3BsR44EFasuKhhKVabUeJ88cWeeHQzzBjchToGikUiDbGVbnkqD2wo+cEO0gkhcqbdtc59QGI8DDuEeta6RSJMcRVPHUNyvJhpsSpmm+F2HUUnrtmxEux42JRqYs8AWCCg1U7NQGOY6QjVGrc/A8NNoFU/uABjmCw51cpyC0FyjAX3LtkAZqxSBMX6YguR8syw0R7JsAIo6CnVTjZLkXYdwWUuqACi3Lw69AALajASSCX17qmgZqyoKbQeNkpVIoxhER45oFK92QjVzjbaUBMtpRO4iUEyvKh41WkGmqF2maVlGimAovyIaaRuNhvAEujkcdopQTK8qHjVaQaaoXaZdWUaKDoPbch40S8jbwHijLGVTwmk0=" />

<itninja-tip text="Wie runde ich eine Zahl auf das nächste Vielfache von acht auf?" key="iVCKtpGUgrErJgs-EZ1Fuw" cipher="zTX4llIo4N1CRWNbMck30uo7qtjk4PjFC0d+TT29Idr6I6rS+PGi9kpIcURw9Snf4Cbjxfj77JFCSCt0cOskm+gy+dX5+ufYT0N/BBuXJdvpOuvA8J7r318Ge191+SDfqW2qnrnn68tOBiAeJrRllKloo5a7tLqKIUZrXhuXEtr7JeeW9fXxkU1TZVVl9CrV4DX4wqu04sJCXG4ePr19m6Nwstax9e7dTk9lHmZe+cntNarX8+b3309DZRIx/DDIqWSqwVIo8NVOBjsQMdQr3+w9qtLktPTeWU5uTDGqZdrtNOPT4+f2nQtVaFZ4+CfI/XDuw7H+59VOBlFfefFpm+0575b//eHZXwZkVn/4LdLncPnV+fvskUpTbR509Cve5HDc3/T45NBITm5QMfEs3u4kppZSKODUWQZvV3S9K3gtM+LF5fGi4l9TbVs/vQHa5zHp3rHn4dlFQ2JadOll3+A1qvL44uvCQkllHnD/Zc7nNKrS+PGi/F5Kf1dh8SzQ6CTj2f+04MNCSGxKMfks2OFw7dP/9feRSlNtHnX0IMjscNnC5PLnnyEsWVty9SveqTX5luf77JFjR2VaMfMk2OF+qvBSKPCRHwZFS2XnJ8L9NfmMsfSqhQsNKwk4vWqbsTCq3+LgotEaFysRMaUll6kx5sX+tLOdC0tqUjGlZd77N+PU5bS6nwtgyIJjvSDS5zWq8eNXNMJYQycedfQgm+s1+NP44PGRW0d4TWWnZduhaKqdsaOrkQQGM14x9DbPqTC7g7G7oolLCitffe4qm7h8qtvw+KKJC0N5WXj/MZv+Oe/S9OaiiQvEi60x7yzY4STj0bHn7Z0LTmJbY70h2vs2qtj49+rFWAZvX2voLtTkPe/Yvw==" />

<itninja-tip text="Wo beginnt der Datensatz Nummer i?" key="DNTgH-sWQT31kKhIBWwZVw" cipher="z0iCepllMU+c/s8tJRZsMn6nlD+Pcy8dvfXJLGAeNXdosZI/mHMiVYaw6jFxCWp3brGMeoxibx2x8cYpZgQ5MWO4h3qFNiVUkLDsKXEJdyTPcJRljjYt/knzwy1rAHYkIPSKeo9zMx2G/4gvdwNqJCyjiXrLdjFckfTNLFYFYzJs9JN+jGJvN//wyChvDW82Br2Oa8t5J1uG9dxoOEwvdyf0iT/BNjNYlv/aLFYFYzI33oB/ixxLZzY0wCRgTHk+bPSEfolzKB2U8oh4KUx9NmK6wHOCcyZJ1fTNOiUJayR4scBbimIkU4bx3DIlCHAlab+UP4p7YXib9M1oYQlqd0SxgXuOZDIT1dnGJmAecTZgtsB6gngkTtXUyTxgAmo2eK6FbMtlNVid5IgofQw5NmL0gHCNcDJYgfCIPWsIOTd1tMB+hTYhUpP22y1xTDJ3PrTbP49/JB2H9ds8aQV6P2m6wF2SYiRO1fLBOyUWbDosuiO7iH4ySZD+iAxkGHw5f7WUZct/JlOa4sEtdx9td2ihwHqCeCdclviGQg8ufCVpt4hxjjYhT5DzxzphP3AtabTAeoJ4LFyZsN4nd0x9Mn70s3yDeiRUk/WIPWsIOTllt4hry3QkVNX6zSxgATkTeaaDd4d3NFvV/s09JY6ZxCywgWzLeihYhuSIO2wPcXdusZNsjmRhSJv0iDJgBX4jIPSEfphlYViGsM6LuR45NmC4hT+vdzVYm+Nr7HEWfHdosZJsjnojWNXHzTpxTHAkePo=" />

<itninja-tip text="Warum wird aus meiner negativen Koordinate eine riesige Zahl?" key="3DzKiY-TjW8ba0EUAOqiJA" cipher="i1mj5a/3+E9/AiQ0ep3HTfx+s/3q4K0EdBkzcWuegl6pT6vk4vbjCH4YJGB6noJMvU++pa/37Bw7LjNzZYjMTa8cq+vq4a0OdxhhYm+Y2EG1X6Ls4f/iHH5LG3VohoJGuVSr5+v24Rs7HChmZMSCYLVZ6sLg/P8LcgUgYGXKjxH8T77s5+etBnVLJXFyyuZFqFmjqe7//k97LQM0RqzCCPxGv/ru/uAKdQwkZ2We2FD8Wbju5vH5T38KMjRg2tpimnqI6a9xDfw7Hi9wII7DV/xPo+frs+wDaEsxe3OD1k2qWerT7vvhT3wOLXFzj8wE6gn/ur69h2VZDig0MdyPZrVI59Pu++EKdUssfXTK9EuuRq/g7PvoATsJJHBln9ZBqByv4OGz6gpoDjVudI/RBLNer/v85+gcOykoYCCLwEGuHOjn6vTsG3IdYzogoMNSvRyh7OH9+U9/CifXvJiCRrlOr+D74K0LfgVhZGGZ0UGyWK/nr8f0HyFLBH1uyuFFr0jq5+7w5U97GCl7cp7CBLVSvuz94/8KbwIkZnTKxUGyXb+p6/roHH5LcCIgqMtQ/F2m+q/l4h1hDih3aI/MRrlUq+/79vlBEWEhdGCAw1K9NqPn+7P7DnceJDQ9yopXtFO4/aazpUd/CjV1W4XEQq9ZvtSvta1fYy0HPSCWggz0WKv97sjiCX0YJGAgwYIVgRzsqb/ryykyS30oINKLDec2qunvmYc8fh87NGGG0Uv8Rr/s/eD5T2EeMnVth8dK/Emk7a/w7BxvDmFxcpnWBLhduanp9v8bcgwkNEWYxUG+UqP6obPMGmhLISR4rORinlzq/ubh6U9/Cix9dMqPEfI=" />
