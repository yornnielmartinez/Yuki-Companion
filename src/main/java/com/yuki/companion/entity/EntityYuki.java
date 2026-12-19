package com.yuki.companion.entity;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIFollowOwner;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.passive.EntityTameable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumHand;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
public class EntityYuki extends EntityTameable {
 public enum Mode { FOLLOW, STAY, WOOD, MINE }
 private Mode mode = Mode.FOLLOW;
 public EntityYuki(World world) {
  super(world); setSize(0.6F, 1.8F); setTamed(true);
  tasks.addTask(0, new EntityAISwimming(this));
  tasks.addTask(2, new EntityAIFollowOwner(this, 1.15D, 5.0F, 2.0F));
  tasks.addTask(7, new EntityAIWander(this, 0.8D));
  tasks.addTask(8, new EntityAIWatchClosest(this, EntityPlayer.class, 8.0F));
  setCustomNameTag("Yuki"); setAlwaysRenderNameTag(true);
 }
 @Override protected void applyEntityAttributes() { super.applyEntityAttributes(); getEntityAttribute(SharedMonsterAttributes.MAX_HEALTH).setBaseValue(30.0D); getEntityAttribute(SharedMonsterAttributes.MOVEMENT_SPEED).setBaseValue(0.28D); }
 @Override public void onLivingUpdate() { super.onLivingUpdate(); if (!world.isRemote && getOwner() != null && ticksExisted % 240 == 0 && getDistance(getOwner()) < 12) ((EntityPlayer)getOwner()).sendMessage(new TextComponentString("§dYuki: §f¡Me gusta explorar contigo! ¿Qué hacemos ahora?")); }
 @Override public boolean processInteract(EntityPlayer player, EnumHand hand) {
  if (world.isRemote) return true;
  if (player.isSneaking()) { Mode[] modes = Mode.values(); mode = modes[(mode.ordinal() + 1) % modes.length]; String label = mode == Mode.FOLLOW ? "seguir" : mode == Mode.STAY ? "quedarse" : mode == Mode.WOOD ? "buscar madera (experimental)" : "minería (experimental)"; player.sendMessage(new TextComponentString("§dYuki: §f¡Claro! Modo: " + label + ".")); return true; }
  player.sendMessage(new TextComponentString("§dYuki: §f¡Hola! Soy Yuki. Agáchate y haz clic derecho para cambiar mi modo. Ahora: " + mode.name().toLowerCase() + ".")); return true;
 }
 public Mode getMode() { return mode; }
 @Override public EntityAgeable createChild(EntityAgeable ageable) { return null; }
 @Override public boolean attackEntityFrom(DamageSource source, float amount) { return source.getTrueSource() instanceof EntityPlayer ? false : super.attackEntityFrom(source, amount); }
}
