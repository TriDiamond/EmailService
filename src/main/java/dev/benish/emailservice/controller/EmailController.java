package dev.benish.emailservice.controller;

import dev.benish.emailservice.dto.UserDto;
import dev.benish.emailservice.service.INotifyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class EmailController {

    @Autowired
    private INotifyService notifyService;

    @PostMapping("/notify")
    public void sendEmail(@RequestBody UserDto userDto){
        System.out.println("Send Email Triggered");
        notifyService.sendEmail(userDto.getFrom(),
                                userDto.getTo(),
                                userDto.getSubject(),
                                userDto.getMessage());

    }
}
