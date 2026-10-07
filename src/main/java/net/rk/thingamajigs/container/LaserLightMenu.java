package net.rk.thingamajigs.container;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.rk.thingamajigs.block.TBlocks;
import net.rk.thingamajigs.blockentity.LaserLightBE;

public class LaserLightMenu extends AbstractContainerMenu {
    public LaserLightBE laserLight = null;
    public int customColorSetting = 0;
    public boolean translucentSetting = false;

    public LaserLightMenu(int id,Inventory playerInventory){
        super(TMenu.LASER_LIGHT_MENU.get(),id);
    }

    public LaserLightMenu(int id,Inventory playerInventory, BlockEntity laserLightPerhaps){
        super(TMenu.LASER_LIGHT_MENU.get(),id);
        this.laserLight = (LaserLightBE) laserLightPerhaps;
        if(laserLightPerhaps instanceof LaserLightBE laserLightBE){
            customColorSetting = laserLightBE.customColor;
            translucentSetting = laserLightBE.translucent;
        }
    }

    public LaserLightMenu(int containerId, Inventory playerInventory, FriendlyByteBuf extraData) {
        this(containerId, playerInventory, playerInventory.player.level().getBlockEntity(extraData.readBlockPos()));
    }

    @Override
    public ItemStack quickMoveStack(Player player, int i) {
        return null;
    }

    @Override
    public boolean stillValid(Player player) {
        return stillValid(ContainerLevelAccess.NULL,player,TBlocks.LASER_LIGHT.get());
    }
}
