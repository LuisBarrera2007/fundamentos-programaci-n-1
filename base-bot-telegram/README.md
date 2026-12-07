# Proyecto base: tu primer bot de Telegram en Java

Este es el proyecto base de la integradora. Ya viene conectado a Telegram y
funcionando con lo más simple posible: le escribes algo al bot y te responde
con ese mismo mensaje. Tu trabajo va en UN solo archivo: `LogicaBot.java`,
y en clase lo vamos a crecer desde ahí.

## Los archivos

| Archivo | ¿Se toca? | Qué hace |
|---|---|---|
| `LogicaBot.java` | Sí, este es tuyo | Toda la lógica: el método `responder(String mensaje)` recibe lo que el usuario escribió y devuelve la respuesta. |
| `ConexionBot.java` | Solo 1 línea | Recibe los mensajes de Telegram y envía lo que devuelve `responder()`. Solo se cambia la línea del nombre de tu bot. |
| `Main.java` | No | Enciende el bot. El programa debe quedar corriendo para que el bot responda. |
| `ModoConsola.java` | Para probar | Platicas con tu bot en la terminal, sin Telegram, para revisar tu lógica. |
| `pom.xml` | No | Declara la única dependencia: la librería de Telegram. |
| `token.txt` | Lo creas tú, **nunca se sube** | Contiene el token de tu bot (ya está en `.gitignore`). |

## Paso 1: crea tu bot (5 minutos)

1. En Telegram busca **@BotFather**. Ojo: que tenga la **palomita azul de
   verificado**. Hay bots falsos con nombres parecidos (por ejemplo
   "Botfaher"); el bueno te contesta al instante.
2. Mándale `/newbot` y sigue sus preguntas: primero el nombre de tu bot y
   luego su usuario, que debe terminar en `bot` (ejemplo:
   `TienditaDeJuanBot`).
3. BotFather te entrega un **token** (un texto largo). Ese token es la
   contraseña de tu bot: **no lo compartas, no lo subas a GitHub y no lo
   pegues en tu código**.

## Paso 2: conecta el proyecto

1. Descarga este repositorio (botón verde **Code -> Download ZIP**) y
   descomprímelo, o clónalo si sabes usar git.
2. Abre la carpeta como proyecto **Maven** en tu IDE y espera a que
   descargue la dependencia (puede tardar unos minutos la primera vez).
3. Crea el archivo **`token.txt`** en la carpeta del proyecto (junto al
   `pom.xml`) y pega SOLO el token.
4. En **`ConexionBot.java`**, en la línea marcada, escribe el usuario de tu
   bot sin la `@`.

## Paso 3: enciéndelo

1. Corre la clase **`Main`**. Debe imprimir: "Bot encendido. Escríbele desde
   Telegram."
2. Abre el chat de tu bot en tu celular y escríbele lo que sea, por ejemplo
   `hola`. El bot te contesta: **"Me escribiste: hola"**.

Para probar solo tu lógica sin Telegram, corre **`ModoConsola`**.

## Lo que hace el ejemplo

Todo pasa en un solo método de `LogicaBot.java`:

```java
public String responder(String mensaje) {
    return "Me escribiste: " + mensaje;
}
```

- `mensaje` es lo que el usuario escribió en Telegram.
- Lo que el método regresa (`return`) es lo que el bot contesta.

Nada más. El menú, las opciones y los arreglos de la integradora salen de
este mismo método, respondiendo diferente según lo que diga `mensaje`.
Eso lo vemos en clase.
