package Exile.websockets.user;

import java.util.UUID;

public class User {

    public UUID mcName;
    public boolean isUser;

    public User(UUID mcUUID, boolean isUser) {;
        this.mcName = mcUUID;
        this.isUser = isUser;
    }

    public String getProperties() {
        return mcName + ":" + (isUser ? "true" : "false");
    }

    public UUID getMcUUID() {
        return mcName;
    }

    public boolean isUser() {
        return isUser;
    }

    public void setMcName(UUID mcUUID) {
        this.mcName = mcUUID;
    }


    public void setUser(boolean user) {
        isUser = user;
    }
}
