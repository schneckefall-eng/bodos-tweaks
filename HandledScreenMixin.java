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
 *
 * In HandledScreen gibt es zwei Methoden namens onMouseClick (eine nimmt nur einen
 * Klick, die andere Slot/SlotActionType). Deshalb wird hier der feste Intermediary-Name
 * method_2383 mit voller Signatur verwendet. Das funktioniert im normalen Spiel,
 * nicht aber in der Entwicklungsumgebung (runClient).
 * require = 0: falls die Methode nicht gefunden wird, stuerzt das Spiel nicht ab.
 */
@Mixin(HandledScreen.class)
public abstract class HandledScreenMixin {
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
