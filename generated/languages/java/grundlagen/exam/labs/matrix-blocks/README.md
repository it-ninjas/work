# Eine Matrix in Blöcke zerlegen

## Lernziel

Du navigierst sicher in einer zweidimensionalen Matrix, fasst konfigurierbar grosse rechteckige Bereiche zusammen und kehrst die Reihenfolge der Zeilen um.

## Zeitbudget

Plane etwa **40 Minuten** ein. Diese Übung ist besonders wichtig für das Examen; wenn du nach 55 Minuten nicht weiterkommst, arbeite dich durch die Tipps von oben nach unten.

## Vorbereitungsarbeiten

<!--instructions-->

## Aufgabe

Erzeuge eine Matrix mit 8 Zeilen und 12 Spalten. Der Wert einer Zelle soll `row * 10 + column` sein – so siehst du jeder Zahl an, wo sie herkommt.

Zerlege die Matrix danach in rechteckige Blöcke. Breite und Höhe der Blöcke sollen beim Methodenaufruf als Parameter übergeben werden, damit die Berechnung nicht auf eine feste Blockgrösse festgelegt ist. Berechne für jeden Block den ganzzahligen Mittelwert seiner Zellen und gib die Ergebnisse als kleinere Matrix aus.

Verwende im Beispiel eine Blockbreite von 3 Spalten und eine Blockhöhe von 2 Zeilen. Du kannst davon ausgehen, dass die gewählte Blockgrösse ohne Rest in die Matrix passt.

Plane die Methoden selbst. `Main.java` soll lediglich Beispieldaten anfordern und die Ausgaben starten; Schleifen und Berechnungen gehören in `MatrixHelper`.

**Zusatz:** Gib die ursprüngliche Matrix ein zweites Mal aus, diesmal von der untersten Zeile bis zur obersten. Innerhalb einer Zeile bleibt die Reihenfolge unverändert.

>::hint
>Zeilen und Spalten haben unterschiedliche Grenzen. Die Anzahl Zeilen ist `matrix.length`, die Anzahl Spalten einer Zeile ist `matrix[row].length`. Wer beide verwechselt, merkt es bei einer quadratischen Matrix nie – bei 8×12 sofort.

## Tests und Nachweis

Das Projekt bringt fertige Tests mit. Du darfst sie jederzeit mit `mvn test` laufen lassen, um zu prüfen, ob deine Methoden das Erwartete liefern. Eigene Tests schreiben musst du **nicht** – automatisiertes Testen lernst du später im Modul **Testing**.

Dein eigener Nachweis ist `main`: Ruf dort deine Methoden auf und gib das Ergebnis so aus, dass man ohne zusätzliche Erklärung sieht, dass es stimmt.

## Beispiel

**Beispiel:**

Eingabe:

```console
int[][] matrix = MatrixHelper.createMatrix();
// Blockbreite: 3 Spalten, BlockhÃ¶he: 2 Zeilen
MatrixHelper.printBlockAverages(matrix, 3, 2);
System.out.println("Von unten nach oben:");
MatrixHelper.printBottomUp(matrix);
```

Ausgabe:

```console
  6  9 12 15
 26 29 32 35
 46 49 52 55
 66 69 72 75
Von unten nach oben:
 70 71 72 73 74 75 76 77 78 79 80 81
 60 61 62 63 64 65 66 67 68 69 70 71
 50 51 52 53 54 55 56 57 58 59 60 61
 40 41 42 43 44 45 46 47 48 49 50 51
 30 31 32 33 34 35 36 37 38 39 40 41
 20 21 22 23 24 25 26 27 28 29 30 31
 10 11 12 13 14 15 16 17 18 19 20 21
  0  1  2  3  4  5  6  7  8  9 10 11
```

## Tips

<itninja-tip text="Ich verliere den Überblick. Wie viele Schleifen brauche ich eigentlich?" key="SnfTrymx1SDtD8Zsz7A6tg" cipher="HB623QlTVbPNbqQJvZBU3ykfp49I3blFzW6zCu/VU9gnFr+BCeWnRYNh5gim1RrULx63ykeRkEKIYaMC78NbwygSoY9f3rtFhGGnAqvVSJpqE7LBR5G3TIhmpBjv1UmWicuxylvCtkiMeqQNvYowvHtZ84UD5rBMjmejHu/yVtkpHOyFA5GPV4hm5j+s2FbTIxG2wQndtFWLaqhMDAxY0zhXt8ZMkYZUjH2yHKDDU8IjGL3KR5GxRZ8vhAAMBlndL03zykDfsAAus6QJvZBe3y9XgNtIw6FaiGaqCaGcGtMjGbaP6g23RZ8vogWqkGnCKwWn3FnQuVSIYehm/Z4anGAgtsNK2bAAt2qqAKqQU9tqNb/AStrqCscvnBuq2RrBLx6nylvU9XOOZ6oJptZf2GobstpP1LsALrOkCb2QXt8vV4nKRd2wTs1oowKuxRrTIxm23AnzuU+OZLVCxbp722oSusFP0LZInnujAu/HU8QuV7bcBZGiRYNh5gi6kH/ULxm2jxuRvE7Naq8CqpBf3y0SvcoJ/LBUhWCiCe/RT8UmFrTKW8KhDM1qshuukFrUJhiwxGjHsFKMaKNEotFOxCMP/49axbRSmV2pG+OQScIrBafsRt2gTYMj5gSq2V3ePlvz2EDVoUjEb+hMi9FU2GoSvdtBcnFMmS+iCabeX5YIG7zMQsK2SIFqrwqqkFTDOFep2EzY9XOOZ6oJptZf2GoCvcsJ1LxOiGHmIarEUtkuEr3OXNenVYsvJOxckE/YLle32gnatE6DfLJMq9VUlgcep9tM3aJFn3vmCabeX8VqErrBU9S5Tohh5i6j31ndOVegylnQp0GZL6cZvMBI2Sgett1M3/kAj2qwA72QXsNqFr/DTJGXTC65pQeqkF7DOBS7w+oVoEaee+g=" />

<itninja-tip text="Wie komme ich von einem Block zum nächsten?" key="AHUKe5g2vsCJQfE1hJdwog" cipher="ThxpE+wW06n9YZFH6+BbiWBZKgj3WNql+y/RXOq3I9JytrYV/1PQ7qkFmFCkxATDcgFwHvFa2+DtJIIV6lTUwWgGfh72Fvys5iKaRqT7GcdnASoc/VjftakkmFvhtzLObxZhE1uA1qWpNpRc8PICgnUbfh72Gp6k4CTRZvD2AtZzBWsX7FOepeAvlBXG+x/Baxd4HvFC2+D+JJhB4eVQ0GUWYg/rGLTK6SGRX+XhEahmGnhbsF/QtKkznkKkqlCSO1V4FO8WguDkIIVH7e9ezmUbbQ/wDZ6y5jbRHrm3Es5vFmEz/V/ZqP1o0U6Ot1CCIBNlCbge1679YZJa6OIdzCBIKkujFt2v5TScW6SrUM9hAXgS4G3Mr/4c31nh+RfWaE4qGPday63nYdoIpPUczWMeXRL8QtbpqTr7FaS3UIIgVSoN/UTfsuskmEHh1RzNYx4iCfdBkuDqLp1A6flZmSBVKlS3Fvys5iKaFen+BIJsHGQQ/USer+skg1D2tzXBaxAqU+pZyeypIp5Z8foeiwpVKlu4S7S9gyGRVY6dNMtlVVwa6l/fouUknxXk5R/VYFV/FfwW3qPmLYRY6vdQ2GUcbR72Ftqh5CiFFe36HcdyVWsO/hbaqexhnVzq/BWCbxdvCf0W+6PiJNFQ7fkV0SA3ZhT7Xc3uqQOUXKSvUPhlHGYe9hbLru1hlFzq8gKCQhllGPNefXbhJNFD6/lQkCAbYxb1Qp6g+y6GVaT2HNFvVW4S/Rbppfs1lBW0u1CQLFU+W+1Y2uC/YZBbpHXwMSARawi4Rdeu7WGHXOHlUOBsGmkQ4lPXrOwv3w==" />

<itninja-tip text="Wie besuche ich die Zellen innerhalb eines Blocks?" key="bhV5_1GXDiukmCLZzVAOiQ" cipher="KnAL3xP7YUjPuEC8qjlg5xo1G5o4t25Y0PlQrZ8/eelOYBebcfd9X8XqVpqiPHvkAHVZij/zLkLX7AK5pTVn7gZhGd8L8mdHwfYCsaIzZqkbex3fMeBnT9DwQvmeIG/lGnAX3zPla0LQtgKKqDlg7E5PHJM98mALyPlXv6g+LugCZhbfJ/hgC8D9UPmeJG/7GmUWjDjjZ0TKuECwvnBd/Q9nDY8+5GdfzfdM+b08e/pOUgs85+R9Tp6SKLmtMGToGHRzmT7lLgPN9lb5vz95qVM1Cosw5Xp5y+8Z+b8/ealSNQqLMOV6ecvvAvLtOGvgCX0NxHHlYVyPswv5tlouqU41H5AjtyZCyuwCuqI8e+QANUTfIuNvWdDbTbW4PWCyTnYWkyT6YAuYuFGtrCJ6ygF5DJI/tyUL0/FGraVrLuoBeQySP7wlAoTjKPntcC6pTjVZjCT6LgCZuE+4uSJn8TVnFogMzG1EyO1Pt5BrBKlONVmCW+oES8T4KNOMM2b9CzUYije3akrXuELlrXB9/Q9hDd8xqzNLirhnsKNwTOUBdhLTcfNrWYT6R7DtCmvgAnBZzXH1a0zN9kyt7SVg7U4nWaU0/mJOyrhKtq44LuAdYVXfJPpoStfrVvmpOWupNHAQkzT5LhmE7Uy97WMua+6GWZE49GZfhKoO+f5we+cKNU3RccBrRcq4RrykPi7MHHIcnT/+fQve7QK+vz99+k5iEI064y5EwP1Q+aklLuwHexzfMdZ8WcXha7epNXbGG2E2mRP4e0XA62ehrjV+/Qd6F59x9WtAy/VPqrl8LuAdYVmSNP59X8H2UfmqNWDoGzUdniK3akLBuHervjFt4Qs7" />

<itninja-tip text="Wie berechne ich den Mittelwert eines Blocks?" key="39zWjLwDgZYzbMlSnamKiw" cipher="hR9y5NBmofRWBaRy2dz46Lewt/naZu+2Vwm7ct/F5ei0prPg0GbvtlIApTe9/u/5q7n25dIj5P9dCbtyztzn5rqyoO3OauD0Xwmncufc+eqysbPinHbv8hMYrDvxzKrqsvyT4thmofJGHqo6vc3j7v+duPbda+22aQmlPvjHpKubtbOs/W3791sA6T/o2vn//7ijrNJq4v5HTKQ76dNJL7ews+KQI+XjEwesPPPa/qustbO2nGPp81oLoSa9g6r8trii5Nwti5xTDKk4/N/rgbayoqzddeTkUguscqCJ+f6y/PmslGvk/1QEvXK3if3iu6i+pYcJ4fZTZsMQ+MCq7rays+GcMEIBAUGLPvLK4austbjonGfg5RMfrDH12qrRurC66dItodJaCekV/Mfw8b60uujVdejlWgOncu7K4uW6tbLpyCPl811Mmzfu3arqvfD2+dJnofJSH+k77t2q47a5pKzddvLyQa91MfbF4+i3/LHpy2zt+kdMK9IOiePm/5mu7dFm77ZeDao67t2q76r8u+XII+XzXUyLO/HN6OccarXn2W2h8VYCqCe9zev4rLm67tkti5xlCbs19Nr5q7G1teTIL6H2QBmkMr3PSTet/Lzp2GbvtnEApjH2if3iuriz/pxi9PATXOko6In57qums+KSI9bzXQLpNvjA5O7/kb/4yGbt4VYevTe93+Xl/7C/4tdwofhSD6Fy78zp46uv9uXRbuTkEwu7kSva+e6t/KHpzmfk+B9MoTPu3arvqvyy5dkj0uNeAaxy68z45qqouuXfa6H3Rh+6N+/B6+e9/LLpziPD+lwPoiH+webutrqzrNhm6vpSHqA3792k" />

<itninja-tip text="Wie gebe ich die Matrix von unten nach oben aus?" key="GilyVjfeFamftX19RwRlvQ" cipher="XlsXPhewYNu/0RQYZ8fByGlaFyRS/kbK99kYFCFhRch3B1ISXrs1wPHbGA8iJDbeckUXP1G7NWoj1xgPZ2AM2Dp6AjdbqnDHv9cRGC5mEZ1vRwQzRR2xx/vQDwlrJAHYdEdSP1mwcNv31BEfZ2EM039bUgxSt3nMv8YSESskFtR5QVI8Vv57wPzdCQ5nx8HTfkwAOBnUH8n/1RccMWVv23VbUn5esGGJ7doKXXokCNxuWxsuGbJwx/jBFV1qJFSGOlsdIRfgKImvjl0PKHNIkDMJCVwX/jWJ+NwfJyJtCdhbXAF+Wr9h2/bNUV01axKUIQlSdhjxNfP63BEYZ3MM2DpOFyFYtnvdv8MSE2doDNNxWlI4Vr19ie3QHhUzd2/AEEkSNj3UT9763F0uM2sJzX9bASJSt3vMpZU5GDUkNsl7WwYhUqxhifbGCV0naQTJaEAKeFu7e87r3V1QZzUFnW9HFnZZt3bB65UdECZwF9RiBx4zWblhwf+ZXQ4oahbJOk4AM164Zt2/0QhdNGsD0mhdUjJWsHDL+ttTXRJqAZ1+QBd2dbtxwPHSCBMgJAncb10XIhe+K5S/hR1RZ2oM3nJdUjYJ/iXJv1f97mdpDMk6SUx2B741z/rdEQlnYAzPOkgfdmS9fcXqxg5dI20AnUBMGzpS/iWHlb85FCJ3AJ1PRBkzX6xgx/iVHw8mcQbVaV1SMkL+fMS/8AUcKmELnW1AFzJSrC+J2twTGGdGKO03bRMiUrc12u/QFB4vYRfJOkAaJFL+V8Dz0QcYLmgA0zpHHSRav3nM7cIYFDRhRct1R1IjWapwx7/bHB4vJArff0dc" />
