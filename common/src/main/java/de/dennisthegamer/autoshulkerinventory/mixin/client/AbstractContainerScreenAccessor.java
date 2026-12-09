package de.dennisthegamer.autoshulkerinventory.mixin.client;

import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(AbstractContainerScreen.class)
public interface AbstractContainerScreenAccessor {

    // 26.4 removed the hoveredSlot field; every slot is now a SlotWidget and
    // the (now protected) getHoveredSlot() returns the hovered one, or null.
    @Invoker("getHoveredSlot")
    SlotWidget autoshulker$getHoveredSlot();

    @Accessor("leftPos")
    int autoshulker$getLeftPos();

    @Accessor("topPos")
    int autoshulker$getTopPos();
}
