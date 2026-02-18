package com.mobtransport;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;

import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MobTransport implements ModInitializer {

    public static final String MOD_ID = "mobtransport";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {

        LOGGER.info("MobTransport Loaded");

        UseEntityCallback.EVENT.register((player, world, hand, entity, hitResult) -> {

            if (world.isClientSide()) {
                return InteractionResult.PASS;
            }

            if (!player.isShiftKeyDown()) {
                return InteractionResult.PASS;
            }

            // cek apakah entity adalah animal
            if (entity instanceof Animal animal) {

                // cek apakah itu sapi
                if (animal.getType() == EntityType.COW) {

                    animal.remove(Entity.RemovalReason.DISCARDED);

                    ItemStack egg = new ItemStack(Items.COW_SPAWN_EGG);
                    player.addItem(egg);

                    LOGGER.info("Sapi berhasil diambil!");

                    return InteractionResult.SUCCESS;
                }


            }

            return InteractionResult.PASS;
        });
    }
}
