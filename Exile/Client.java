package Exile;

import Exile.layout.gui.hud.HUDManager;
import Exile.service.DiscordWebhook;
import Exile.service.anticheat.AntiCheat;
import Exile.service.anticheat.AntiCheatManager;
import Exile.service.event.EventManager;
import Exile.service.event.EventTarget;
import Exile.service.event.impl.AttackPlayerEvent;
import Exile.service.event.impl.ClientTickEvent;
import Exile.service.event.impl.PacketEvent;
import Exile.service.mods.ModInstances;
import Exile.service.module.ModuleManager;
import Exile.util.Configuration.FileManager;
import Exile.websockets.SocketClient;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.server.S29PacketSoundEffect;
import org.lwjgl.Sys;

import javax.swing.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.UUID;

public class Client {

    public static String VERSION = "BETA 2.0";

    public static final Client INSTANCE = new Client();

    public static final Client getInstance() { return INSTANCE; }

    public AntiCheat antiCheat = new AntiCheat();
    public AntiCheatManager antiCheatManager;

    private DiscordRP discordRP;
    private ModuleManager moduleManager;

    private HUDManager hudManager;

    public boolean isOnMinemen;

    public int sessionHits = 0;

    public boolean devMode = false;

    private long time = System.currentTimeMillis();

    public long lastTick;

    public ArrayList<String> onClient = new ArrayList<>();
    public ArrayList<String> onClientRoles = new ArrayList<>();
    public ArrayList<String> checkedID = new ArrayList<>();

    public boolean hasSentServerReq;
    private int i = 0;
    /*
     * The client's startup method. (Hooked in Minecraft.java @ line 566)
     */
    public void startup() {
        FileManager.init();
        //System.out.println(SocketClient.getLunarUser("test"));

        if(!SocketClient.isOnline()) {
            JOptionPane.showMessageDialog(null, "Your game has been closed.\nThe client can not start because the Socket went down, or Exile is outdated.");
            Minecraft.getMinecraft().shutdown();
        }
        onClient.add("dummy");

        discordRP = new DiscordRP(); // Create an instance of the discord rich presence.
        discordRP.start(); // Start DiscordRPC.

        System.out.println(discordRP.getUserID());

        moduleManager = new ModuleManager(); // Create an instance of the module manager.

        antiCheatManager = new AntiCheatManager();

        EventManager.register(this);

        hudManager = HUDManager.getInstance();
        ModInstances.register(hudManager);

        System.out.println(antiCheatManager.checks.size());
    }

    /* The client's shutdown method. (Hooked in Minecraft.java @ line 1037) */
    public void shutdown() {
        discordRP.shutdown();
    }

    /* Get the discord rpc. */
    public DiscordRP getDiscordRP() {
        return discordRP;
    }

    /* Get the module manager. */
    public ModuleManager getModuleManager() {
        return moduleManager;
    }

    public void sendServerRequest(String method, String payload) {
        hasSentServerReq = false;
        System.out.println(SocketClient.client.request(method, payload));
    }
    // Done to prevent too many socket calls, causing a crash.
    public String[] checkID(UUID id) {
        int i = 0;
        String[] result = {"false", "default"};
        if(checkedID.contains(id.toString())) return result;
        /*for(String userID : onClient) {
            System.out.println(i);
            //System.out.println(userID);
            //System.out.println(id.toString());
            if(userID == id.toString()) {
                System.out.println(id.toString());
                result[0] = "true";
                result[1] = onClientRoles.get(i);
                return result;
            } else {
                i++;
            }
        }/**/
        //if(onClient.contains(id.toString())) return true;
        if(!onClient.contains(id.toString())) {
            result = SocketClient.getUser(id);
        if (Boolean.parseBoolean(result[0])) {
            onClient.add(id.toString());
            onClientRoles.add(result[1]);
            //System.out.println(onClient.toString());
            System.out.println("Added " + id.toString());
            return result;
        }} else {
            //result = SocketClient.getUser(id);
            result[0] = "true";
            if (id.toString().equalsIgnoreCase("642e94e9-35fa-4543-b805-11aad1092545")) {
                result[1] = "owner";
            } else if (id.toString().equalsIgnoreCase("8623cf2b-bd42-4eb2-9891-9ac9b62204c2")) {
                result[1] = "boahnenj";
            }
            else result[1] = "default";
            return result;
        }
        checkedID.add(id.toString());
        return result;
    }

    @EventTarget
    public void onTick(ClientTickEvent e) {
        //Minecraft.getMinecraft().theWorld.playSound(0, 100, 0, "mob.ghast.scream", 1.0f, 0.5f, false);
        //EntityPlayerMP entityPlayerMP = Minecraft.getMinecraft().playerController.isInCreativeMode()
        //entityPlayerMP.playerNetServerHandler.sendPacket(new S29PacketSoundEffect("mob.ghast.scream", 0, 100, 0, 1.0f, 1.0f));
        //Minecraft.getMinecraft().playerController.isInCreativeMode()
        float offset = (float)(System.currentTimeMillis() - lastTick - 50) / 100;
        //System.out.println(offset);

        if(Minecraft.getMinecraft().theWorld != null ) {
            if(System.currentTimeMillis() - lastTick >= 57) {
                Minecraft.getMinecraft().timer.timerSpeed = 1.00F + offset;
            } else {
                Minecraft.getMinecraft().timer.timerSpeed = 1.00F;
            }
        }
        //System.out.println(Minecraft.getMinecraft().timer.timerSpeed);

        if(Minecraft.getMinecraft().thePlayer != null && Minecraft.getMinecraft().theWorld != null) {
            if(!hasSentServerReq) {
                System.out.println(SocketClient.client.request("start_client", Minecraft.getMinecraft().thePlayer.getGameProfile().getId() + ":true"));
                hasSentServerReq = true;
            }
        }

        if(Minecraft.getMinecraft().gameSettings.CLIENT_GUI_MOD_POS.isPressed()) {
            hudManager.openConfigScreen();
        }
        antiCheat.check();
        antiCheat.checkViolations();
        lastTick = System.currentTimeMillis();
    }


    @EventTarget
    public void onPacket(PacketEvent e) {
        //anticheat.check(Minecraft.getMinecraft().thePlayer, e, e.getPacket());
    }

    @EventTarget
    public void onHit(AttackPlayerEvent e) {
        //if(time + 500 >= System.currentTimeMillis() ) {
            //time = System.currentTimeMillis();
            sessionHits++;
            discordRP.update("Playing Minemen Club", "Session hits: " + sessionHits);
        //}
    }

}
