package com.contoh.tanganraksasa;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "tanganraksasa")
public class PunchHandler {

    @SubscribeEvent
    public static void onPunchMob(LivingAttackEvent event) {
        if (event.getSource().getEntity() instanceof Player player) {
            LivingEntity target = event.getEntity();
            
            // Lempar sesuai arah pandangan, versi HP biar nggak nge-lag
            Vec3 arah = player.getLookAngle();
            target.setDeltaMovement(arah.x * 2, 1.5, arah.z * 2);
            target.hurtMarked = true;

            event.setCanceled(true);
            target.hurt(player.damageSources().playerAttack(player), 100f);
        }
    }
}
