package Exile.service.event.impl;

import Exile.service.event.Event;
import net.minecraft.client.Minecraft;

public class ClientTickEvent extends Event {
    Minecraft mc = Minecraft.getMinecraft();
}
