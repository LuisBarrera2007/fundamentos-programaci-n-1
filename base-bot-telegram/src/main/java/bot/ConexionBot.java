package bot;

// ============================================================
//  ConexionBot.java  ->  ARCHIVO DE CONEXIÓN (NO SE MODIFICA)
//  Solo hace dos cosas: recibir los mensajes de Telegram y
//  enviar la respuesta que devuelve LogicaBot.responder().
//  La ÚNICA línea que se ajusta es el nombre del bot, marcada.
// ============================================================

import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ConexionBot extends TelegramLongPollingBot {

    private final LogicaBot logica = new LogicaBot();

    @Override
    public String getBotUsername() {
        // -> LA UNICA LINEA QUE SE CAMBIA: el nombre de tu bot, sin la @
        return "AQUI_VA_EL_NOMBRE_DE_TU_BOT";
    }

    @Override
    public String getBotToken() {
        // El token se lee del archivo token.txt (ese archivo NO se sube a GitHub).
        Path ruta = buscarArchivo("token.txt");
        if (ruta == null) {
            throw new RuntimeException("No se encontró el archivo token.txt en la carpeta del proyecto.");
        }
        try {
            return Files.readString(ruta).trim();
        } catch (IOException e) {
            throw new RuntimeException("No se pudo leer el archivo token.txt.");
        }
    }

    // Busca el archivo en la carpeta de trabajo y, si no esta, en la
    // carpeta padre y en bot-telegram/ (por si el proyecto se corre
    // desde otra carpeta).
    private Path buscarArchivo(String nombre) {
        Path[] candidatos = {
            Path.of(nombre),
            Path.of("..", nombre),
            Path.of("bot-telegram", nombre)
        };
        for (Path p : candidatos) {
            if (Files.exists(p)) {
                return p;
            }
        }
        return null;
    }

    @Override
    public void onUpdateReceived(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {
            String chatId = update.getMessage().getChatId().toString();
            String texto = update.getMessage().getText();

            String respuesta = logica.responder(texto);

            SendMessage mensaje = new SendMessage(chatId, respuesta);
            try {
                execute(mensaje);
            } catch (TelegramApiException e) {
                e.printStackTrace();
            }
        }
    }
}
