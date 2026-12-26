package ru.temirbola.divinerebirth;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.world.phys.Vec3;

public final class DivineRebirthClient implements ClientModInitializer {
    private Vec3 lastSafePosition;
    private boolean cinematicStarted;
    private int cinematicTicks;
    private boolean waitingForRespawn;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(this::onClientTick);
    }

    private void onClientTick(Minecraft client) {
        if (client.player == null || client.level == null) return;

        if (!client.player.isDeadOrDying() && !cinematicStarted && !waitingForRespawn) {
            lastSafePosition = client.player.position();
        }

        if (client.player.isDeadOrDying() && !cinematicStarted) {
            cinematicStarted = true;
            waitingForRespawn = true;
            cinematicTicks = 0;
            if (lastSafePosition == null) lastSafePosition = client.player.position();
            client.player.displayClientMessage(Component.literal("§5✦ §dDIVINE REBIRTH §5✦"), true);
        }

        if (cinematicStarted) {
            cinematicTicks++;
            spawnCosmicBurst(client);
            if (cinematicTicks >= 100) cinematicStarted = false;
        }

        if (waitingForRespawn && !client.player.isDeadOrDying() && client.player.getHealth() > 0) {
            waitingForRespawn = false;
            client.player.displayClientMessage(Component.literal("§5✦ §dDIVINE REBIRTH §5✦"), false);
            spawnReassembly(client);
        }
    }

    private void spawnCosmicBurst(Minecraft client) {
        if (lastSafePosition == null || client.level == null) return;
        double radius = 1.2 + (cinematicTicks % 18) * 0.12;
        for (int i = 0; i < 10; i++) {
            double angle = cinematicTicks * 0.22 + Math.PI * 2.0 * i / 10.0;
            double x = lastSafePosition.x + Math.cos(angle) * radius;
            double z = lastSafePosition.z + Math.sin(angle) * radius;
            double y = lastSafePosition.y + 0.6 + Math.sin(angle * 2.0 + cinematicTicks * 0.08) * 0.8;
            client.level.addParticle(ParticleTypes.PORTAL, x, y, z, 0.0, 0.025, 0.0);
            if ((cinematicTicks + i) % 3 == 0) {
                client.level.addParticle(ParticleTypes.END_ROD, x, y, z, 0.0, 0.04, 0.0);
            }
            if ((cinematicTicks + i) % 7 == 0) {
                client.level.addParticle(ParticleTypes.ELECTRIC_SPARK, x, y, z, 0.0, 0.02, 0.0);
            }
        }
    }

    private void spawnReassembly(Minecraft client) {
        if (client.player == null || client.level == null) return;
        Vec3 center = client.player.position().add(0.0, 1.0, 0.0);
        for (int i = 0; i < 48; i++) {
            double angle = i * (Math.PI * 2.0 / 48.0);
            double radius = 1.8;
            client.level.addParticle(ParticleTypes.END_ROD,
                center.x + Math.cos(angle) * radius,
                center.y + (i % 8) * 0.18,
                center.z + Math.sin(angle) * radius,
                -Math.cos(angle) * 0.08, 0.025, -Math.sin(angle) * 0.08);
        }
    }
}
