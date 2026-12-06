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
 */
@Mixin(HandledScreen.class)
public abstract class HandledScreenMixin {
	@Inject(method = "onMouseClick", at = @At("HEAD"), cancellable = true)
	private void bodostweaks$blockThrow(Slot slot, int slotId, int button, SlotActionType actionType, CallbackInfo ci) {
		if (actionType == SlotActionType.THROW && slot != null && DropGuard.shouldBlock(slot.getStack())) {
			ci.cancel();
		}
	}
}
