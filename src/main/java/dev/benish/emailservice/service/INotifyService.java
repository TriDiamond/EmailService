package dev.benish.emailservice.service;

public interface INotifyService {
    public void sendEmail(String from, String to, String subject, String message);
}
