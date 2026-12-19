package com.yuki.companion.command;
import com.yuki.companion.entity.EntityYuki;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.text.TextComponentString;
import java.util.Collections;
import java.util.List;
public class CommandYuki extends CommandBase {
 @Override public String getName() { return "yuki"; }
 @Override public String getUsage(ICommandSender sender) { return "/yuki summon"; }
 @Override public int getRequiredPermissionLevel() { return 0; }
 @Override public void execute(MinecraftServer server, ICommandSender sender, String[] args) {
  if (!(sender instanceof EntityPlayer)) { sender.sendMessage(new TextComponentString("Este comando requiere un jugador.")); return; }
  EntityPlayer player = (EntityPlayer)sender;
  if (args.length == 0 || "summon".equalsIgnoreCase(args[0])) { EntityYuki yuki = new EntityYuki(player.world); yuki.setOwnerId(player.getUniqueID()); yuki.setPosition(player.posX + 1, player.posY, player.posZ + 1); player.world.spawnEntity(yuki); sender.sendMessage(new TextComponentString("§dYuki: §f¡Ya estoy aquí! Usa clic derecho agachado para cambiar de modo.")); }
  else sender.sendMessage(new TextComponentString("Uso: /yuki summon"));
 }
 @Override public List<String> getAliases() { return Collections.singletonList("companion"); }
 @Override public boolean checkPermission(MinecraftServer server, ICommandSender sender) { return true; }
}
