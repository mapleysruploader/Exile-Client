package Exile.service.event.impl;

import Exile.service.DiscordWebhook;
import Exile.service.event.Event;
import Exile.storage.util.PlayerUtil;
import net.minecraft.block.BlockAir;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S0BPacketAnimation;
import net.minecraft.network.play.server.S14PacketEntity;
import net.minecraft.util.MovingObjectPosition;

import javax.swing.*;
import java.io.IOException;

public class Anticheat extends Event {
    public final Minecraft mc = Minecraft.getMinecraft();
    public float violations, ticks, swings;
    public DiscordWebhook acmsg = new DiscordWebhook("https://canary.discord.com/api/webhooks/1006897306659999804/7dzdmlYxmq095NvBpjveIoim_S3QZeRx6KBN_v3flQwsZheRCYZtqsRvDTjjEheCcoDF");
    public Object acEmbed = new DiscordWebhook.EmbedObject();
    public int reachVal;

    public void playerHitEvent(final EntityPlayerSP player, final double reach) {
        if (!player.capabilities.isCreativeMode) {
            if (reach > 3.0025D) {
                if (mc.objectMouseOver.typeOfHit.equals(MovingObjectPosition.MovingObjectType.ENTITY)) {
                    final Entity target = mc.objectMouseOver.entityHit;
                    if (player.getDistanceToEntity(target) > 3.0025D) {
                        reachVal++;

                        if (reachVal > 3.0F) {
                            violations += 0.25 * reachVal;
                            System.out.println("Flagged Reach - " + player.getDistanceToEntity(target) + " blocks away");
                        }
                    } else {
                        if (reachVal > 0.0F) {
                            reachVal -= 0.05F;
                        }
                    }
                }
            }
        }
    }

    public void check(final EntityPlayerSP player, final PacketEvent event, final Packet<?> p) {

        if (player == null)
            return;

        if(violations >= 1.0) {
            violations -= 0.025F;
        }

        if (p instanceof S0BPacketAnimation) {
            final S0BPacketAnimation S0B = (S0BPacketAnimation) event.getPacket();
            if (S0B.getEntityID() == player.getEntityId()) {
                swings += 1;
            }
        }

        final double speed = player.motionX * player.motionX + player.motionZ * player.motionZ;
        final double posX = player.posX;
        final double posY = player.posY;
        final double posZ = player.posZ;
        final double lastPosX = player.lastTickPosX;
        final double lastPosY = player.lastTickPosY;
        final double lastPosZ = player.lastTickPosZ;
        final double moveFactor = player.jumpMovementFactor;

        // Motion check
        if (speed > 2.0F && player.ticksExisted > 20 && !player.isPotionActive(1)) {
            violations += 1;
        }

        // FastFall check
        if (player.posY > player.lastTickPosY - 0.1 * player.fallDistance) {}

        if (p instanceof S14PacketEntity.S15PacketEntityRelMove || p instanceof S14PacketEntity.S17PacketEntityLookMove || p instanceof S14PacketEntity.S16PacketEntityLook) {
            S14PacketEntity S14 = (S14PacketEntity) event.getPacket();

            if (!player.capabilities.isCreativeMode) {

                boolean spoofing = false;
                if (player.ticksExisted > 50) {
                    if (PlayerUtil.getRelativeBlock(0, -0.1, 0) instanceof BlockAir) {
                        if (player.onGround) {
                            spoofing = false; //true; //IS FALSE FLAGGING, DISABLED

                            if (spoofing) {
                                ++violations;
                                System.out.println("Flagged GroundSpoof");
                            }
                        }
                    }
                }

                    // FastLadder check
                    if (player.isOnLadder()) {
                        if (player.motionY > 0.2D || player.motionY < -0.151D) {
                            violations += 1;
                            System.out.println("Flagged FastLadder");
                        }
                    }

                    // GuiMove check
                    if (mc.currentScreen != null) {
                        if (mc.thePlayer.moveForward > 0.0F || mc.thePlayer.moveStrafing > 0.0F) {
                            violations += 0.25F;
                            System.out.println("Flagged GuiMove");
                        }
                    }

                    // Invalid rotation check
                    if (S14.pitch > 90.0D) {
                        violations += 1;
                        System.out.println("Flagged Invalid Rotation");
                    }

                    // Motion check
                    /*if (player.motionY == 0.0F && player.ticksExisted >= 20) {
                        violations += 4;
                        System.out.println("Flagged Motion");
                    }/**/

                    /*// Spider check
                    if (player.isCollided && player.motionY > 0.0F && player.isAirBorne && !player.onGround && player.ticksExisted > 20) {
                        violations += 1;
                        System.out.println("Flagged Spider");
                    }/**/

                    // NoSlow check
                    if (player.isUsingItem() && !player.isRiding()) {
                        if (player.moveStrafing >= 0.2F || player.moveForward >= 0.2F) {
                            violations += 1;
                            System.out.println("Flagged NoSlow");
                        }
                    }

                    // Timer check
                    if (mc.timer.timerSpeed > 1.025D && player.ticksExisted > 20) {
                        violations += 1 * mc.timer.timerSpeed;
                        System.out.println("Flagged Timer");
                    }

                    // Sneak check
                    if (player.isSneaking() && player.isSprinting()) {
                        violations += 0.50F;
                        System.out.println("Flagged Sneak");
                    }

                    /*// Invalid Sprint check
                    if (player.isCollided && player.isSprinting()) {
                        violations += 1;
                        System.out.println("Flagged Inv Sprint");
                    }/**/

                    /*// OmniSprint check
                    if (player.moveStrafing > 0.0F && player.isSprinting()) {
                        violations += 1;
                        System.out.println("Flagged OmniSprint");
                    }/**/

                    /*// GroundSpoof check
                    if (PlayerUtil.getRelativeBlock(0, 0, 0) instanceof BlockAir) {
                        if (player.onGround)
                            violations += 1;
                    }

                    if (!player.onGround) {
                        final double health = player.getHealth();
                        if (player.fallDistance > 2.0F) {

                        }
                    }/**/
                }
            }
    }

    public void checkViolations() {
        //System.out.println(violations);
        if(violations >= 32) {
            acmsg.setContent(mc.thePlayer.getName() + " reached max violations! They are likely cheating! [Violation " + violations + "]");
            try {
                acmsg.execute();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

            JOptionPane.showMessageDialog(null, "Your game has been closed. Reason: Unfair Advantage.");
            mc.shutdown();
        }
    }
}