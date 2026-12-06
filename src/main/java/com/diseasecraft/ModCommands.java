package com.diseasecraft;

import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public final class ModCommands {
    private ModCommands() {}
    @SubscribeEvent
    public static void register(RegisterCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("diseasecraft")
            .then(Commands.literal("status").executes(ctx -> {
                if (!(ctx.getSource().getEntity() instanceof ServerPlayer player)) return 0;
                var list = DiseaseManager.getActive(player);
                player.sendSystemMessage(Component.literal("§6=== DiseaseCraft: заболевания (" + list.size() + "/150) ==="));
                if (list.isEmpty()) player.sendSystemMessage(Component.literal("§aЗаболеваний пока нет."));
                else for (String name : list) player.sendSystemMessage(Component.literal("§c• §f" + name));
                return list.size();
            }))
            .then(Commands.literal("cure").executes(ctx -> {
                if (!(ctx.getSource().getEntity() instanceof ServerPlayer player)) return 0;
                DiseaseManager.cureAll(player);
                player.sendSuccess(() -> Component.literal("§aDiseaseCraft: все заболевания вылечены."), false);
                return 1;
            }))
        );
    }
}
