package org.example.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AnotherService {
    private final MessageService messageService;  // ← получит бин с @Primary

    @Autowired
    public AnotherService(MessageService messageService) {
        this.messageService = messageService;
    }
}
