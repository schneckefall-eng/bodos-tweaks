package de.bodo.bodostweaks.screen;

import de.bodo.bodostweaks.config.ModConfig;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;

import java.util.function.Consumer;

/** Ein Feld im Item-Raster. Zeigt ein Item, rot markiert = gesperrt. Wird wiederverwendet. */
public class ItemToggleButton extends ButtonWidget {
	private ItemStack stack = ItemStack.EMPTY;
	private Identifier id;

	public ItemToggleButton(int x, int y, int size, Consumer<ItemToggleButton> onToggle) {
		super(x, y, size, size, Text.empty(), button -> onToggle.accept((ItemToggleButton) button), DEFAULT_NARRATION_SUPPLIER);
	}

	public void setEntry(ItemStack stack, Identifier id) {
		this.stack = stack;
		this.id = id;
		this.visible = true;
		refreshTooltip();
	}

	public void clearEntry() {
		this.stack = ItemStack.EMPTY;
		this.id = null;
		this.visible = false;
		this.setTooltip(null);
	}

	public Identifier getId() {
		return id;
	}

	public void refreshTooltip() {
		if (id == null) return;
		boolean blocked = ModConfig.INSTANCE.isBlocked(id);
		Text status = Text.translatable(blocked ? "bodostweaks.tooltip.blocked" : "bodostweaks.tooltip.free")
			.formatted(blocked ? Formatting.RED : Formatting.GREEN);
		Text tooltip = Text.empty()
			.append(stack.getName())
			.append(Text.literal("\n" + id).formatted(Formatting.GRAY))
			.append(Text.literal("\n"))
			.append(status);
		this.setTooltip(Tooltip.of(tooltip));
	}

	@Override
	public void renderWidget(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
		super.renderWidget(context, mouseX, mouseY, deltaTicks);
		if (id == null) return;

		int x = getX();
		int y = getY();
		int w = getWidth();
		int h = getHeight();
		boolean blocked = ModConfig.INSTANCE.isBlocked(id);

		if (blocked) {
			context.fill(x, y, x + w, y + h, 0x80FF2020);
		}
		context.drawItem(stack, x + (w - 16) / 2, y + (h - 16) / 2);
		if (blocked) {
			int c = 0xFFFF3030;
			context.fill(x, y, x + w, y + 1, c);
			context.fill(x, y + h - 1, x + w, y + h, c);
			context.fill(x, y, x + 1, y + h, c);
			context.fill(x + w - 1, y, x + w, y + h, c);
		}
	}
}
