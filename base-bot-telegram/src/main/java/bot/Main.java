package bot;

// ============================================================
//  Main.java  ->  ARCHIVO DE ARRANQUE (NO SE MODIFICA)
//  Enciende el bot y lo deja esperando mensajes de Telegram.
//  El programa debe quedar corriendo para que el bot responda.
// ============================================================

import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;

public class Main {
    public static void main(String[] args) {
        try {
            TelegramBotsApi api = new TelegramBotsApi(DefaultBotSession.class);
            api.registerBot(new ConexionBot());
            System.out.println("Bot encendido. Escríbele desde Telegram.");
        } catch (TelegramApiException e) {
            e.printStackTrace();
        }
    }
}
