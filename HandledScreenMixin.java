package de.bodo.bodostweaks.mixin;

import de.bodo.bodostweaks.DropGuard;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Blockiert Q ueber einem Slot im Inventar. Linksklick-Ziehen aus dem Fenster
 * (slot == null) bleibt erlaubt.
 * Die volle Methodensignatur ist noetig, weil es in 1.21.11 mehrere Methoden
 * namens onMouseClick gibt.
 */
@Mixin(HandledScreen.class)
public abstract class HandledScreenMixin {
	@Inject(
		method = "onMouseClick(Lnet/minecraft/screen/slot/Slot;IILnet/minecraft/screen/slot/SlotActionType;)V",
		at = @At("HEAD"),
		cancellable = true
	)
	private void bodostweaks$blockThrow(Slot slot, int slotId, int button, SlotActionType actionType, CallbackInfo ci) {
		if (actionType == SlotActionType.THROW && slot != null && DropGuard.shouldBlock(slot.getStack())) {
			ci.cancel();
		}
	}
}
