package Exile.service.event.impl;

import Exile.service.event.Event;
import net.minecraft.network.Packet;

public class PacketEvent extends Event {

    public Packet packet;

    public PacketEvent(Packet packet){
        this.packet = packet;
    }

    public Packet getPacket(){
        return packet;
    }
    public void setPacket(Packet p){
        this.packet = p;
    }
}
