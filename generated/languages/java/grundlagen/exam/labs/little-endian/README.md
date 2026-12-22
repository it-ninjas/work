# Byte-Reihenfolgen lesen

## Lernziel

Du setzt mehrere Bytes mit Verschiebungen und bitweisem Oder zu 16- und 32-Bit-Zahlen zusammen und erkennst den Unterschied zwischen Little und Big Endian.

## Zeitbudget

Plane etwa **30 Minuten** ein. Wenn du nach 45 Minuten nicht weiterkommst, arbeite dich durch die Tipps von oben nach unten.

## Vorbereitungsarbeiten

<!--instructions-->

## Aufgabe

Halte `Main.java` schlank und implementiere in `ByteOrderHelper.java`:

```java
static int readUInt16LittleEndian(byte[] data, int offset)
static int readUInt16BigEndian(byte[] data, int offset)
static int readInt32LittleEndian(byte[] data, int offset)
```

Eine Zahl, die grösser als 255 ist, passt nicht in ein einzelnes Byte. Sie wird deshalb auf mehrere Bytes verteilt – und es gibt zwei verbreitete Arten, das zu tun:

- **Little Endian**: Das Byte mit der *kleinsten* Wertigkeit steht zuerst.
- **Big Endian**: Das Byte mit der *grössten* Wertigkeit steht zuerst.

Lies immer ab dem übergebenen `offset`; die Methoden sollen deshalb auch für Zahlen mitten in einem grösseren Array funktionieren.

>::hint
>Ein Java-`byte` ist vorzeichenbehaftet und reicht nur von -128 bis 127. Ein Byte mit dem Wert `0xFF` kommt bei dir als `-1` an. Wandle jedes Byte zuerst mit `& 0xFF` in einen Wert von 0 bis 255 um.

## Tests und Nachweis

Das Projekt bringt fertige Tests mit. Du darfst sie jederzeit mit `mvn test` laufen lassen, um zu prüfen, ob deine Methoden das Erwartete liefern. Eigene Tests schreiben musst du **nicht** – automatisiertes Testen lernst du später im Modul **Testing**.

Dein eigener Nachweis ist `main`: Ruf dort deine Methoden auf und gib das Ergebnis so aus, dass man ohne zusätzliche Erklärung sieht, dass es stimmt.

## Beispiel

**Beispiel:**

Eingabe:

```console
byte[] data = { 0x34, 0x12, 0x78, 0x56, 0x34, 0x12 };
ByteOrderHelper.readUInt16LittleEndian(data, 0);
ByteOrderHelper.readUInt16BigEndian(data, 0);
ByteOrderHelper.readInt32LittleEndian(data, 2);
```

Ausgabe:

```console
16 Bit Little Endian: 4660
16 Bit Big Endian:    13330
32 Bit Little Endian: 305419896
```

## Tips

<itninja-tip text="Was bedeutet Wertigkeit bei einem Byte überhaupt?" key="qBvfPPUhoM7Gt7fq9zxFqA" cipher="4Xb/eJBbyaOn28SThEggxYhwulKbUtTuosKXjpZPZcRrv7FbhlWa7o/Zl46STmXyyXOzHMASkvnm3sSe11gszYgu/1KcQsi65tLehJFdJsCIfrZSkAGV4ubE2ISTWTfGiC7//2IBkf72h5nKvlQ3zYhIq1mZTcXupNLEnp5RKNyIcrdOkE+AmaPFw8T9NgfNwTudRYFE0+6vxMPKkk9lzMlorFmZQ8Xi5tnCmNdVK4j7eLdOnFXUq6iXwYWZHHednjX/eZxPgIy/w9LKllJlzM1p/1mHUtSrqJfknpJQKc2IYRyYnU3U7qPe2YyWXy2EiH62UpBSgK+ol9OPhRw/381yq1mbAfO6o9vbj9dGhgzAd6scNraA/POBm8qTXTaIzGm2SIFEgA1Rl4Hfwg9zhIh/vk/VV8mrtMPSyjSrZZmeLOgLxxCW4My9+oubHCDbiH+2TtVA1aj8l+2Pnl8txs07qVWQU4CFBRPEnpRUIMaIbrFY1VLDprTS3ojX//nKzWn/VpBFxb3mxNKDmVkriO56tEiaU4Dm95uX2MIKaYieLuoPww2A//CAgN3FDXOBhjuVWYFb1O6rwsSZgxwh3Yh1qk7VT8+trpfShINPJsDNcrtZmw2AuaPb1IKST2Xq0W+6HJRU0+6i0trKtk43ydE7tlLVVsWipd/Smdd3hgzbb7xUkE+AqaPfdFyFSGVKKIj/SZtFgKmj2daf11gk24hyrEjVRcW85uLZnpJONsvAcrpY1VvXp7XU34+ZHAnB3G+zWdVUzqrm9d6N13krzMF6sRI=" />

<itninja-tip text="Wie bringe ich ein Byte an seine Stelle?" key="mZAgvDM3Kbp1ak6yfhm7ew" cipher="1OVMyFpHRdMPAyvAG3ebFvDkAI4GAQncAAQlxhd21RL84lSQE1ZL3wdKKtcMOXjH+/xJ31tSCe0QDW7bDW2bH/ziAPBaWULJBgkm2xt73lbW4EXOUkNGyFUKco4eN5s+67BT31teTNgBSi/eEnybOfDkU5xGWgnfHAQrkj93wRrx/ADvR1JF1hAEbtwfetNb9flO10AMCdAQDiuSLW3eF/X1AMpWRU3VBRor3go53x73sHfZQUMHsH9HbtIIeNcO/LAcgBMPSZoQBDrBDmvSGPHkANxFVkXPEEpkkkwsjRuTvQDcRVZFzxBKco5eKI0bufVOyEBHW9MWAjqSHm/aF+z1AJYTARyPRlwuuFM52w34/FXZEwsVmkdeLpIbd88I6eJJ31tDCdoDCyLHGzmRW6imF4sEBRiMFWBE9h9qmzng5EWcUlkJ3hAYbtcMas8e97BzyFZbRd9VHSfAGjncGuuwTtVQX12aAw88wR1x1Bn8/gycV1ZamhwZOpIeb9oX7PUAgA8XGdpVBSrXDDneEvf2Qd9bF0nMFAY71x43" />

<itninja-tip text="Wie setze ich die verschobenen Bytes zusammen?" key="8XHhgIw_qwxlmsKaSCkKAw" cipher="vBiVoOhaxiwH87btLUB5Zp9RruTpTYtsGfrsugxIeSOXBI/r+FbEYgz/sO5oQWNmg1GF5f9XymAHurH1aFprdpMUk6ysSM5lCbqx8ytBKmeYFMH26U3Ybw31oP8mTGQjswiV5f8fxWUG8ra6i5VoZoMdgPD8WsU2RdCn/i1aKmGUHYTn+B/FbQby4v4tRCpQkhmI5e5axSwC/6z7PQl5ZpgfhKDpVsxpC/+suilKYnfRM4j0oB/KYAn/4vsmTW9xlB/B0/hax2AA9OLpIUduI8Ff64rIVs4sN/+r8i1HbGydFoSg5UzfLAz3r/86CW5qlAKE7O5ai+7lCeL3KVphapQDhO6gH9hvDfOn+C1HJiOHFJPi5VHPaQugyJAoSWppkAeAiuVR3ywX/7HvJF0qPtFZheH4XvBjA/yx/zx0KiXRQZnGyhaLcEWy6v4pXWtYnheH8+lLiydFq5+6bgk6e7c3yKCwA4s0TKHI+ihJAAmnFJPn5UzYLAHzp7oDRWtunBST7qxKxiwF/qPuKXJlZZcChPSsFIs9OLrkunhRTEWRUY/p71ffIkX65PpoS2NtlRSVoOVRi0YE7KO6O0pidDLVgujpTYttCeni+nQVai/RHonu6R/gYAT3r/86Ryp0Ms2T5OkfymAW9eLgPUx4cIVRhuX/XMNjB/+suj1HbiOVEI/urFLKfw7zp+g8CeiDYlGU7ugfz20WuqfoL0Bod9EUlfftTIttC/6n6C1aJA==" />

<itninja-tip text="Worin unterscheiden sich meine drei Methoden konkret?" key="2Ku9x6QEu18EVK_zGqa3uQ" cipher="lt7P581qmyVzMcbTStPZ0qzO0/2Ec9I6JCLGlnbDl/uh39i0hHfSOiQ4yoB/yJfMts+dsMFo2DdhJ4+xY9LSmbnFnbDBaNg3YXT8h3/K29z4wNKqyXCVVQ55j5Now9bdjeLTs5Uy9zZwIMOWX8jT0LnF3f2Efsw6bXTtim7DxJX4y9mm0GXgMGIy3JZu+9eZsdjJ58Bt3n9vOMqadMOX6qzO0avBKJs/YDXbkkHJ0d+rzsnnjySKAmR02JpowpfMtYuF58NhyDxsO82WdIi9lPjLz6LFYO4WaiCexVjP0Py2z9SmymSBf2A9yoB/ytXctovHsMFtmx19IMqANobW273ZnbHBds8+cSfMm26GVTlLi92jxXDaBGsyyYB/0urZ+NzUtcAkzjIkbI+Uf9XU0bfJ2KmIJNs7ZSDOqHXA0cq9353shDXmPyQ2w5ZzxMOZq9/Yr8FqlVUpdM+Bf8fT8LbfjvXobc8raDHqnX7P1te4kZ2xzWHJf0Yt25ZphtrQrIvZosok7Tp2J8ybc8PVzLbM2KmENJd/PHiPwiyGwte8i4/ziCTMNmEwyoE6wtbK+M7PtNBhmx19IMrTYNPSy6vfk82uU94xanTLlnPIl4juhv+u0Cn+LWMxzZ1z1ZfDrYvatct3yH9tJ9vfOs7WyqyL2bKEct4taSHbn3PF35m8ys7n6WXING0x3ZZ0hsHcqszYtNdh1XEkA8qddIb70Kzf0aKEcdU7JBbGlDrj2d2xytPnwGXILGE4zZY6yt7cvs7PqYgk0z53II+Xb4bV3LHGnZHBds8+cSfMm3/Il9yxxdjn93DeM2gxjzCmxNLLq87Vosoq" />
