package Exile;

import Exile.service.basic.SessionChanger;
import fr.litarvan.openauth.microsoft.MicrosoftAuthResult;
import fr.litarvan.openauth.microsoft.MicrosoftAuthenticator;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Session;

public class Extra {
    public boolean isPlayerOnClient(boolean player) {
        return true; //TODO: ADD LATER
    }

    public static void login(String username, String password) {
        SessionChanger.getInstance().setUserMicrosoft(username, password);
    }
}
