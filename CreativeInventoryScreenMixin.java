package de.bodo.bodostweaks.mixin;

import de.bodo.bodostweaks.DropGuard;
import net.minecraft.client.gui.screen.ingame.CreativeInventoryScreen;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Gleiche Logik fuer das Kreativ-Inventar, das onMouseClick selbst ueberschreibt (siehe HandledScreenMixin). */
@Mixin(CreativeInventoryScreen.class)
public abstract class CreativeInventoryScreenMixin {
	@Inject(
		method = "method_2383(Lnet/minecraft/class_1735;IILnet/minecraft/class_1713;)V",
		at = @At("HEAD"),
		cancellable = true,
		require = 0
	)
	private void bodostweaks$blockThrow(Slot slot, int slotId, int button, SlotActionType actionType, CallbackInfo ci) {
		if (actionType == SlotActionType.THROW && slot != null && DropGuard.shouldBlock(slot.getStack())) {
			ci.cancel();
		}
	}
}
