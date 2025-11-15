package com.tourbot.config;

import com.tourbot.service.TouristBotService;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;

public class TouristBot extends TelegramLongPollingBot {

    private final String username;
    private final String token;
    private final TouristBotService service;

    public TouristBot(String username, String token, TouristBotService service) {
        this.username = username;
        this.token = token;
        this.service = service;
    }

    @Override
    public void onUpdateReceived(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {
            String msg = update.getMessage().getText();
            String chatId = update.getMessage().getChatId().toString();

            String response = service.getTouristInfo(msg);

            try {
                execute(new SendMessage(chatId, response));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public String getBotUsername() {
        return username;
    }

    @Override
    public String getBotToken() {
        return token;
    }
}
