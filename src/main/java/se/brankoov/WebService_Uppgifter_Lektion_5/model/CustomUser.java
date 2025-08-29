package se.brankoov.WebService_Uppgifter_Lektion_5.model;

public record CustomUser(
        String id,
        String username,
        String password,
        boolean isEnabled
) {
}
