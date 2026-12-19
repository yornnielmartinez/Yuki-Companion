package com.yuki.companion;
import com.yuki.companion.entity.EntityYuki;
import com.yuki.companion.command.CommandYuki;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.minecraftforge.fml.common.registry.EntityRegistry;
@Mod(modid = YukiCompanion.MODID, name = YukiCompanion.NAME, version = YukiCompanion.VERSION, acceptedMinecraftVersions = "[1.12.2]")
public class YukiCompanion {
 public static final String MODID = "yukicompanion", NAME = "Yuki Companion", VERSION = "0.1.0";
 @Mod.EventHandler public void preInit(FMLPreInitializationEvent event) { EntityRegistry.registerModEntity(new ResourceLocation(MODID, "yuki"), EntityYuki.class, "yuki", 1, this, 64, 3, true, 0xF5C6D6, 0x7D5A91); }
 @Mod.EventHandler public void init(FMLInitializationEvent event) { }
 @Mod.EventHandler public void serverStarting(FMLServerStartingEvent event) { event.registerServerCommand(new CommandYuki()); }
}
