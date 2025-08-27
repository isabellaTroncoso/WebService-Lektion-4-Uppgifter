package com.isabella.WebService_Uppgifter_Lektion_4;

public record CustomUser(
                         long id,
                         String username,
                         String password,
                         boolean isEnabled) {
}
