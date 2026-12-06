package de.bodo.bodostweaks.screen;

import de.bodo.bodostweaks.config.ModConfig;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

/** Hauptseite im Mod Menu: Schalter plus Button zu "Drop Tweaks". */
public class TweaksMainScreen extends Screen {
	private final Screen parent;

	public TweaksMainScreen(Screen parent) {
		super(Text.translatable("bodostweaks.title"));
		this.parent = parent;
	}

	private static Text onOff(boolean value) {
		return Text.translatable(value ? "bodostweaks.on" : "bodostweaks.off");
	}

	private static Text enabledLabel() {
		return Text.translatable("bodostweaks.option.enabled", onOff(ModConfig.INSTANCE.enabled));
	}

	private static Text hintLabel() {
		return Text.translatable("bodostweaks.option.show_hint", onOff(ModConfig.INSTANCE.showHint));
	}

	@Override
	protected void init() {
		int w = 220;
		int x = this.width / 2 - w / 2;
		int y = this.height / 4 + 8;

		this.addDrawableChild(ButtonWidget.builder(enabledLabel(), button -> {
			ModConfig.INSTANCE.enabled = !ModConfig.INSTANCE.enabled;
			button.setMessage(enabledLabel());
		}).dimensions(x, y, w, 20).build());

		this.addDrawableChild(ButtonWidget.builder(hintLabel(), button -> {
			ModConfig.INSTANCE.showHint = !ModConfig.INSTANCE.showHint;
			button.setMessage(hintLabel());
		}).dimensions(x, y + 24, w, 20).build());

		this.addDrawableChild(ButtonWidget.builder(Text.translatable("bodostweaks.drop_tweaks"), button -> {
			this.client.setScreen(new DropTweaksScreen(this));
		}).dimensions(x, y + 52, w, 20).build());

		this.addDrawableChild(ButtonWidget.builder(Text.translatable("gui.done"), button -> this.close())
			.dimensions(x, y + 88, w, 20).build());
	}

	@Override
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
		super.render(context, mouseX, mouseY, deltaTicks);
		context.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, this.height / 4 - 20, 0xFFFFFFFF);
	}

	@Override
	public void close() {
		this.client.setScreen(this.parent);
	}

	@Override
	public void removed() {
		ModConfig.save();
	}
}
