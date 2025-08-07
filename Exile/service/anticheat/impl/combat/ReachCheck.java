package Exile.service.anticheat.impl.combat;

import Exile.service.event.impl.Anticheat;
import Exile.service.event.impl.PacketEvent;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.Packet;

public class ReachCheck extends Anticheat {
    @Override
    public void check(EntityPlayerSP player, PacketEvent event, Packet<?> p) {
        super.check(player, event, p);
    }
}
