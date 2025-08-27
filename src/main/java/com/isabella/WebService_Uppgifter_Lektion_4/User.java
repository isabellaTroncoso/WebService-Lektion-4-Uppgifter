package com.isabella.WebService_Uppgifter_Lektion_4;

public record User(
        int id,
        String username,
        String password,
        boolean isEnabled
) {
}
