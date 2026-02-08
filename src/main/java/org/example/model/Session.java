package org.example.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;
@Getter
@Setter
public class Session {
    private UUID id;
    private int userId;
    private LocalDateTime expiresAt;
}
