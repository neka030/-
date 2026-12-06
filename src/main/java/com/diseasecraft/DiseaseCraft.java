package com.diseasecraft;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.common.MinecraftForge;

@Mod(DiseaseCraft.MODID)
public class DiseaseCraft {
    public static final String MODID = "diseasecraft";
    public DiseaseCraft() {
        MinecraftForge.EVENT_BUS.register(DiseaseManager.class);
        MinecraftForge.EVENT_BUS.register(ModCommands.class);
    }
}
