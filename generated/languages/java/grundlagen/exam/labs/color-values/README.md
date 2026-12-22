# Farbwerte zerlegen

## Lernziel

Du extrahierst einzelne Kanäle aus kompakten Ganzzahlen und berechnest daraus eine gewichtete Helligkeit.

## Zeitbudget

Plane etwa **30 Minuten** ein. Wenn du nach 45 Minuten nicht weiterkommst, arbeite dich durch die Tipps von oben nach unten.

## Vorbereitungsarbeiten

<!--instructions-->

## Aufgabe

Eine Farbe besteht aus drei Anteilen: Rot, Grün und Blau, jeder von 0 bis 255. Statt drei einzelner Variablen werden sie häufig in einer einzigen Zahl gespeichert, geschrieben als `0xRRGGBB`. Die Farbe `0x80C040` hat also den Rotanteil `0x80`, den Grünanteil `0xC0` und den Blauanteil `0x40`.

Implementiere in `ColorHelper`:

```java
static int red(int color)
static int green(int color)
static int blue(int color)
static int brightness(int color)
static void printColors(int[] colors)
```

Jede Kanalmethode liefert einen Wert von 0 bis 255. Die Helligkeit berechnest du ganzzahlig mit `(red * 299 + green * 587 + blue * 114) / 1000`.

Gib in `printColors` die ursprüngliche Farbe sechsstellig hexadezimal sowie alle berechneten Werte tabellarisch aus.

>::hint
>Eine Verschiebung mit `>>` bringt den gewünschten Kanal an die unterste Stelle. Die Maske `& 0xFF` entfernt danach alles, was darüber noch übrig ist.

## Tests und Nachweis

Das Projekt bringt fertige Tests mit. Du darfst sie jederzeit mit `mvn test` laufen lassen, um zu prüfen, ob deine Methoden das Erwartete liefern. Eigene Tests schreiben musst du **nicht** – automatisiertes Testen lernst du später im Modul **Testing**.

Dein eigener Nachweis ist `main`: Ruf dort deine Methoden auf und gib das Ergebnis so aus, dass man ohne zusätzliche Erklärung sieht, dass es stimmt.

## Beispiel

**Beispiel:**

Eingabe:

```console
ColorHelper.printColors(new int[] { 0xFF0000, 0x00FF00, 0x0000FF });
```

Ausgabe:

```console
#FF0000  R=255 G=  0 B=  0  Helligkeit= 76
#00FF00  R=  0 G=255 B=  0  Helligkeit=149
#0000FF  R=  0 G=  0 B=255  Helligkeit= 29
```

## Tips

<itninja-tip text="Wie stecken drei Zahlen in einer einzigen?" key="I4Y0kbealzCKKD5PnrD09A" cipher="Zu9asdfz+UTqCFYu6pDHxgPEXeWZut1V7k1Mb9jRhpZI51rw27r1QutdXSfqkMzUYe9AvZft8lnmCAZv3NmA1ETjWvDCuvNZ7whpKuzEkdQTplb4xLqlBb8IXy361ZefRugasfPo8lmqY18hXRSYkQPkUf3S/fJeqklSPPGQxsADxF3ll+/5VKpYXzzt1ZrUQeNF5NL3t1jjRlsm8J7+/nDvUbHb8/JX70YeJ/fegJFR413/1vTzVfgEHjnx3tSBTfJR/5f09lPiCFEt+97Uk0b89zXf9uMKgCJCb9zZgIcD+hTa1vT2XKpUHibwkJTEW9Rm1vDY1VCqVDQzvp3Z2QP6FLyat7dMqgUTYr7M/ogDthTz3um3B6pUHg3y0YHUX6ZQ+NK6/1nkXFs97cSRmgP8Q/Teut9V8lJXKfjVhpoD+j7tl6K3UuNbHn6rkIjUZPT3Ldm66xDuQVtv89mAgE/jRvTZuu1H70EeM5TM1MUVplb4xLqlA6pUHh3xxNSIA+Jd9Jfs+ELuTUw86tWa1FnxUfiX5p06zklNPL7akYNG71jil/3yXutdHjXp1Z3Ua+NM69788VX4Rh4q996RmQPNVf/W9rdV5FxNP+zVl5xG6Bix3unjEOFNVyG+6oGSQupYq5ff/l7vCHYq5sqdkkXjRrHE7vJY/ghYjCLC1MADxF3lm7rtR+9BHiv/xpuaA+dY4ti68fM2Wh53sJCwkVDuVf3VuuRT4lpbJvzE1JlC6BTX1uj1VeQITSC+15GGTaZc9M/781XwQVMu8pAWdLCmWfDZuvtZ71tKb/rZkdRo51pSE/byEO5BTCr1xNSVQag=" />

<itninja-tip text="Wie hole ich einen einzelnen Kanal heraus?" key="fb01pQHLQch9yWlpPfUEOA" cipher="NNMV33auKOguqgEbVIFwXROHFcBzuDXoE6gKAR2HYVsVyUaFcqgpoRirDAcR1WBZE9MVxGO4IqATrAANWJsqMnf5UNchmSSrFb0aGl6dbV0f2Bjqca4zqQmmG0ldyzpYXd9Q0mSsNegcpQUMHbdtTA6dW8Rio2G9E70MBxPVRl0UnVXGbqcuul33V0kMw2QYEdxbwWS/Yawcukk7UoEkXxzTT4V0pTWtE+mL6a7VZVoYzxXicwj9pl28Bw0dt2hZCJ1GzG+vYawcqwwAHZ1tVhzIRsJkrSCkEawHRR2CZUtd1VzAc+smrROoHElPnGdQCdRShWi4NeZdiwwAHZVnVxHSR4U/9WHwHekFCFORYUxd+kdmvaVhvRO9DAcR1XFWGZ1nynXrMqEJsx1JU5pnUF3ZVNfCdyOtD+dJLVyGJFUIzkaFdq4m5nfDLQhbNrhKXdRG0SGvKK1dhAgaVpAkXByTFcUn63GwO48JSV+QbPvZ0UGFb74z6BmgDElIm3BdD85BwG/rIKsVvUkrVIEkTRPZFdZkvzu8XagFBViGJFwcz/YZY64z6By8D0kNzw4yHd1Vz2C9IMIOvQgdVJYkURPJFcJzriSmVaAHHR2Wa1QSzxyFesFh6F3pGwxJgHZWXZVWym2kM+hD90lRFNUiGE3Fc+M6wTzCHakJYze3aFkInUbRZKM16A6qAQZT1WNZE8cV0G+/JKZdvAcNHZhxSw6dUcByoyCkH+kOCE/ValEe1UGFZq4yqxWmCwxT1XNdD9lQyyEpwVtdrAAHHZUiGE3Fc+Nh6yatEwrVDknb" />

<itninja-tip text="Warum sind die Gewichte 299, 587 und 114 so unterschiedlich?" key="rtrv1uvXlol0JWDwiGWNvQ" cipher="+b+Gusuz9/pUZBWX7UXp1Mv6i6SOvrbPFVcCleZF49TNspv2jLvz4BdNQJjtCeGd2buHpIW+++QAC0C3+qYx046thqSAo7bkHVFAseoW+dzAvs+3hvf+7BhJE4TtC6Gd/LWb9o+y4/0YTAOYqBbu1dkZS7WDsuSlVGcMkf1F7NCOqYy+nBQy6hxWFJXmRfvSwPqOuoey+KdUYAmeqBfo1MC/nPaspVU1GgUFgvsG5djHtJv2nrnlqRxADJztF63cwqnPs4K5tvsRTA6V+0XP0c+vw/aEteHmHElAku0M6diOvoq4y5z35xVJF5X6Ea2Pm+/Pvoq18+daL2q04QCt2dy/hvaxtv7lEUtAkuEJ6djA+ou3mPf46BdNQIXmAa3Y3L2KtI65tvMBVgGd5QDjnZ/q3+bLNRYaVEEBg6gM/smOvoqky5Dk/BpBQJZL2f+dyrOK9q++4OAHTA+eqAH4z82yz+fb56apFUhAo+sN4cjdqcH2r6K2+xFGCJ7tFvmdz7acucu6//1UdRKf5Qzh0cv6nKKKo+KpGUwU0MMK4NDPoI6+h7L4p34vMILnB+TY3PqKpcu24/pOBQDA8FW9++jq37bL/+TsHUsFg6gi/34StMb2mLj65QBAQJXhC+idyr+aooe+9eFUTaNG4AD/2I6SirqHvvHiEUwU0O0X6tjMv4H2irvlqRQVGMC4Vb376LrP/pmy/+cRVkCy5AT4lIA=" />

<itninja-tip text="Warum darf ich nicht jeden Anteil einzeln dividieren?" key="4qVfPZUpnYjBuFpZxHuy-A" cipher="tcA2UbVN9O3h/zs3vgHTkI7BNkv8WvTnr5gzN+Qx046DhT5R+UzuqKnRNC2hCZKch8h/dvpE8Onhzz8+sxLAnpaFvb0GCejmpZggLqUJkouNwzBP4QW95qjbMi3kHsCLloU+ULVs8+ykllBTlh7RkIzAf1nwR73dr8w/K7cY2pGHwX9c+wn44a/dN3mvF9eRjMAxHddM9Pux0T815B/HioHNcR3T6iH64fo2OLFb35GWhTtY+AnK7bPMemv0S4jy6Ih/ePxH5+2t1mB5pEmCyMKPfwykHb2n4YlqafQbkpGR0X9dpxuluPGYdXn1S4LIgol/XPla8qjzinR5gB7A2LDALEm1Ea244dEpLeQN14qOyi1Y+weXpeH/PzShEtyLg8hlHdFM76iA1i48rReSytCdbw21S/HtqNouebIU3pSR0ZyZ+0307+HdKDGlF8adjIUqU/EJ+u2pzHo8tgjG2IvLf1n8TL3botA2LLcIwY2PyDod8EDzpsuyGDytW9aKh8x/dvRHXiyt3TR5txrflYfJMR3mQP7g4dwzPLcekq6H1zNI5l34puH5Pj2tHsCdwsE6Tv1I8erhwi88tgjG2IPJM1i1Te/tqJgKK6sfx5OWwH9I+0297KjOMz2tHsCdwsE2WLV66OWs3Xo+oRXTjcLANlP4SPGyy7I6OaQR046Dry1Y4Vzv5uGQKDygU9GXjsotFLUDvbr4gXpy5BzAnYfLd176RfL66JhwefFDhdjJhT1R4Ey1667UNSvtW5jY05RrFLUGvbnxiGpizhvSmA==" />

<itninja-tip text="Wie bekomme ich die Farbe wieder sechsstellig hexadezimal ausgegeben?" key="pxv-ptEieWLywoi3URzKgQ" cipher="6nKKhrFSCwuctu7XcWmk5Yd/m8vxchUDhrjg1j1or/OHe9uW53oZWNKi0Ndxe6Pj0zuWw6lDHQeIq+XWPTyn6NM7udS+UQoAh6HgxCV9qOTJO5/Tog5ZBpunqNdnfOrnyGmaw6NWWRGXoeDEcU++5Mt3m8j9Ah0Ll+LudO10uOTJf5uGsRIZQpQBNNs9aOrtznWV1fFPEBbSjP3bPXmkocZumIjbKBkCkqjpwTAWmfjUb5vL/00MFtyy+t4/aKyphTjblud6XAzQ7qjUPnCl844g9MaxQnNovarm0nF4o+SHVYvKvQIOoVaw7dlxebmh636b1KtHEAGap+abcWmk5Yd0lsi0Ah0Ll+Lb0jJ0uaHQ2ELUtUdZAsK6uIdhLIzHxzufyqICGSS0oqjSI2+p6cJykMO/ApviYeLq0jh4r/KHaJfDuVZZC5zi7d4/ebih83qcw71OHEKHrPvUOd9874d6i9X/Aj+hTrCo0zh56srGdZ/KpkcLFpfi4N49er6hxz7NwrEOWQaTr+HDcXij5IdIjse9VhwM0qP91Dk8qOTOO5vPvw9ZF5ymqM0meaPy036SyrhFHAzSmOnfPXmkodJ1isOjRxAMk6zs0iM8qO3CcpzDvww=" />
