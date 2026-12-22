# Zeichnen auf der Konsole

## Lernziel

Du zeichnest Formen und Verläufe mit verschachtelten Schleifen und berücksichtigst, dass Konsolenzeichen höher als breit erscheinen.

## Zeitbudget

Plane etwa **45 Minuten** ein. Wenn du nach 60 Minuten nicht weiterkommst, arbeite dich durch die Tipps von oben nach unten.

## Vorbereitungsarbeiten

<!--instructions-->

## Aufgabe

Implementiere in `ConsoleDrawing` drei Ausgaben:

1. einen **gefüllten Kreis**,
2. eine **Sinuskurve**,
3. einen **Helligkeitsverlauf**.

Verwende für den Verlauf zuerst die Rampe `" .:-=+*#%@"`. Zeichne ihn danach ein zweites Mal mit den Unicode-Blockelementen `" ░▒▓█"`.

Plane die Methoden und ihre Parameter selbst. Verwende `print`, um innerhalb einer Zeile weiterzuzeichnen, und `println`, sobald eine Zeile abgeschlossen ist. Gleiche beim Kreis aus, dass ein Konsolenzeichen ungefähr doppelt so hoch wie breit ist.

>::hint
>Falls Unicode-Zeichen als `?` erscheinen, ist nicht zwingend dein Java-Code falsch. Die Konsole muss UTF-8 verwenden und eine Schrift besitzen, die diese Zeichen enthält.
>
>Unter Windows kannst du vor dem Start `chcp 65001` ausführen. In PowerShell hilft zusätzlich `[Console]::OutputEncoding = [System.Text.Encoding]::UTF8`.

## Tests und Nachweis

Das Projekt bringt fertige Tests mit. Du darfst sie jederzeit mit `mvn test` laufen lassen, um zu prüfen, ob deine Methoden das Erwartete liefern. Eigene Tests schreiben musst du **nicht** – automatisiertes Testen lernst du später im Modul **Testing**.

Bei dieser Übung ist ohnehin dein Auge der beste Prüfer: Ruf deine Methoden aus `main` auf und schau dir an, ob Kreis, Kurve und Verlauf so aussehen, wie sie sollen.

## Beispiel

**Beispiel:**

Eingabe:

```console
ConsoleDrawing.drawFilledCircle(2);
ConsoleDrawing.drawSine(31, 9);
ConsoleDrawing.drawGradient(20, " .:-=+*#%@");
ConsoleDrawing.drawGradient(20, " â–‘â–’â–“â–ˆ");
```

Ausgabe:

```console
    #    
 ####### 
#########
 ####### 
    #    
      ****                     
    **    **                   
  **        **                 
 *            *                
*              *              *
                *            * 
                 **        **  
                   **    **    
                     ****      
   ..::--==++**##%%@
     â–‘â–‘â–‘â–‘â–‘â–’â–’â–’â–’â–’â–“â–“â–“â–“â–ˆ
```

## Tips

<itninja-tip text="Wie entscheide ich, ob ein Zeichen zum Kreis gehört?" key="NIHhgfiEX85_UORpsq0-gw" cipher="9x2D5IqkO6sRcLcIxtce51HywdGB8DevGD+WCMGDHsZd78HRjeo0ul88jQzV2R7qWu+E85DlM6xfNY0H194eyEbkiPKd93PuCDWKB5LeW+paoaDji/A+oBtwnhzfjXPqQPWE7YjxMaULcI8F18RQ5kahjuWd9n+pEzWNCtqNWuZZobPgnO0qvV85lx2cpzTHUe/BwJr3K68RNMQEx95N9xTllKGc5TkNwyLEB9vOVvcU5IjvleUz7h4llxvXzlbtUe/BY3gXf6sMcIMM3G6C5ECtweWR4X+fCjGAG9PZW6NO9MH3nfY4oho5hwHXwxCjcOCM6IykLL4eIpcdkslLo1Dok6Gc7TruKCWWE9fBHvZa5cHjlOE2rAwkxAvXxB7kVe+b5JakBa8XPIEHiKc041Thi+CO5VWnGXDMEZKHHvsUqsH42K5/t19s2UnAzFrqQfLBq9j2PqoWJZdAktY0oxShwfud7TymETWhANz3W+pX6YTv0K1k7l9wy0aS/UvtX/XB5p3snHgNJMQTx8AeyEbkiPLy+VWuHzDuY/7MTfAU5Yjk2M8woQ00jQfT2VvtFOWA453tf7gQPsQJn99f5130kuHY5ja9XzDPG9PJV/ZH4cHtmfE5qxF8xA3Tw1CjWOiE5oykO6sNcKkAxtlb70T0j+qMpD67Cz+JCMbETeBcoYPkkaR3/lNw1ECS2FDnFOWUoZXxLL0LcIoA0cVK8BT3hPOL5zenGjKBB5w=" />

<itninja-tip text="Warum wird mein Kreis zu einem hochkant stehenden Oval?" key="SJcPCuCDqUQwhjep21gxfA" cipher="H/JmZsDmwCoQzVjHqDddGSbtamOD68wqEO1SwLV4YAkp831rlKPAN0SoF+yoeFgPPLd6ZIfmz4eU7kWJvzdBDC37eyqT7IksX+VfiawxVFwq5WpjlK2JHlXvVMG1PUIIaPN6KofvzC1T7hffsj1dGWjNamOD68wqEO9Zib8xVFwK5WpjlOaJM1njF8C1eFUVLbdHyVbrzGgQ8V7bv3hVFS23SWOH9ttkVOlH2b40RVw7+C9ij+DBZEfvUom5KlQVPLftinOjyDFDplPMtnh6Di3+fCqX6tsgEONex/srRRkg8mFuhfCJC0bnW4fRUnUZOrdOf5PkxSFZ5V+T+xZYESW3Z2WS6tMrXvJWxfs9RQspt2tlkPPMKESmRMb7LlgZJPIvWo/wwDBZ6VnMtXYRMCnkfCqA+8lkUepExvsuXhJo9yI4wKmJNlHiXtyoOBEeIeQvatKjg2RC51PAritRXCT2emyF7YkxXuIXwbo0UxUt5WoqhObHZGfjRd37L1gZLPJ9JsDhzDJf9BfNrnhYFCa3ZmTA58AhEM1FzLIrVxM6+mpmwPDdIVPtRN3hUjscKPdla5bioyBf81XFvnhfEzr6bmaJ+cwgaKYKiaN4Hlx6uT8x6urPZBjoWNu2OV0VMvJrUsCpiSpf9FrItzFLGSzPLyHA+oluEP8XleZ4Qx0s/np5wKmJNlHiXtyocREHaLkhJMD+oyRQ5j2jjDFSFDz+aCqJ8N1kVOdEibtqH0wot3x+gffdZFC0V4f7FVgIaPc9asD0avhC4lKJkTlHHWjwbmSa+cgsXO9Qia89WBAt+S9/jueJIEWmQcypNFgZOuR7KofmxyVFplPAvnhrCyHkbGKF7donWPRe3a89HVws/moqhPaJLFnjRYm5KlAJK/98fs4=" />

<itninja-tip text="Wie wird aus Math.sin eine Zeile mit einem Sternchen?" key="yK3xlrq_IElF4Murp99YCg" cipher="gcPR8sjaSWkWg6PZzqssb6aB0fB5A1JpL4WvzoeMKGuk2ZS239ZOMyCMpYWt1XIgjd+C4t/RU2khhaWL8LY2Ya3B37yQn0AEJJSjhdS2NmroyIPh281ULDHAmcrDtjlkvIHR+NPcSD1lp7nKw/F4T6HDlLbM0EwlIMCbztW2N26tjYL/1NsAKXfA4Yvqvixi5v249pSfdiw3lK7Cy7p4eaHI0ffP2QAtLIXr6dW6MX6tl9H23tBVKymF68rJuDRv6JDR9dXTVSQrwOGLlf9yKoXMhf6U72lpasDj3M67LGLogNGnk4RAQ0/K4fHQujF+rcOCtt7aTmkShbnfh74tbOj3lP/W2k5pMI25zsS3Nm+mg9u8mt9tKDGI5djOsTgqpMSU8N/NVGlo0evJzqx4O+SNleOa3VIoMIOj2NP/aCqqxIK22tdFICKIv4uK/2lq5o2w8t7WRTsgwLHewq0rfuic0b7e3lNpIJKswsWreDroz5jlmo0JZWWNvsfTtihmodeY88jaAC0kjqWLyrYsKqiFmfPT2Eg9Zc3rmo6/eH+mydHi39ZMLGWEvtnEt3g45qf7vJD7UiAxlK7F1P8ib6HOmfjf0Q5jb8CBztOlLCq/yJjlycsALTDArWgbrXhgrcmUtunPQSUxheeLzrF4fa3Bkv7fzQATIImnzoe7OXno/oXzyNFDISCO69jTujBvpo2c48nMDmkChaOL/boxZq2Nl1UGzQATIImnzoe7LXirxdHj1NsALiyC68LJ/zJvrMiDtunPQSUxhevOyasvb6zIg7be3lNpFpSu2cm8MG+mjZ7y380ALCyO6+fCuipwrcSS/t/RACgwk+WhrZs9ZKONlffI3k5lZYSq2NT/Am+hwZS2ip9PKyCO68LUq3QqrcSfttLQSCw3wJjCyaorfa3fhbbb3UU7ZY+pzsn/K36txZT4msxPJSnO6+/S/zV/u96FttvTUyZlgKPOzrgwfuiA0aeakgA7Kperi8q2LCqsyJy22NpSLCaIpc7TujYqn8iD4prJRTsijK7CxLc9ZOSNgvnUzFRpNpSuw9P/PG+hw5S28cpSPyDAqt7B/zxvpY26+crZDg==" />

<itninja-tip text="Wie ordne ich einer Spalte das richtige Zeichen der Rampe zu?" key="iWah6y1spI4ZrvpwitHAqw" cipher="zROBg0wf0K5j2Z8ZqpOl2ewPwoNITNHgbcuIA+m5qc7tCsiIRQnWrl7cOcb5oqWRqQLIjg0/1O912p8eqqevxalWgYlEH4TubseeBOLx7Yu4BoGeQwiE6nDL2iLrvLDO5xzEgk4EweA52JUequHgyeAVgYtfDcn+N8KfHu2lqIOgRozLHAyKrl7LiQXpubSL4BXVy0kFwa5Mw4gV6bmu3ucBgZ1CAYTrcMCfHqq4rovtA8/LTALA62vLlF6A26DL6QzAnUxmzeBtjpMe7rS4i7RGyMsHTIz8eMOKXua0rsz9DonCDUGEvzCO1VCipqnP/Q6Bxg1djbUTzZIR+PGjw+gUwIhZCdauJI6IEeeh7sjhB9OqWUTN4H3Lglmx26DL6Wyrr0QJhNx8x5IV5Levx+4DgYJeGITrd9qJE+K0qc/sCMXRDQnW/W2OlwXmpanb5Q/bgkgeweA1jp4R5L/gz+AQyI9ECdbrd4DaJ0ltss/sFdXLSRmE9GzLiAP+8aDCqUmBw1oFwPpxjtdQu/igi/sDwoNDCcqiOcU51Oe04MnsD4GPSB6EyXjAgArruazP4BDImEQDyq5/z4kEqritxuwUgdsNBMH8eNuJUP+/pIvtA8iFDQvF4GPLiFDctLLH6BPHy08J1/raEpQU7/Gh3vpGxY5ATMH8atqfHqqLpcLqDsSFA2au3mttRhaqsK2L2gXJh1gf1659x59Q2BJkxe0D09ENLsHnOc6TULfx8MupC9SYXkyUrnHLiBH/oqvE5AvEhQFMxutwjpoZquzg3OAC1YMNQYS/eY6dFeSwtYvpFMCGXULI63fJjhii+OCGqVfBxQ==" />
