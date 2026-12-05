package com.pigicial.wikirenderer.screen.owo.component;

import com.pigicial.wikirenderer.WikiRenderer;
import com.pigicial.wikirenderer.mixin.screen.AbstractWidgetAccessor;
import com.pigicial.wikirenderer.screen.owo.core.CursorStyle;
import com.pigicial.wikirenderer.screen.owo.core.OwoUIGraphics;
import com.pigicial.wikirenderer.screen.owo.core.Sizing;
import com.pigicial.wikirenderer.screen.owo.util.NinePatchTexture;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.tooltip.DefaultTooltipPositioner;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.NonNull;

import java.util.function.Consumer;

public class ButtonComponent extends Button {

    public static final Identifier ACTIVE_TEXTURE = Identifier.fromNamespaceAndPath(WikiRenderer.MOD_ID, "button/active");
    public static final Identifier HOVERED_TEXTURE = Identifier.fromNamespaceAndPath(WikiRenderer.MOD_ID, "button/hovered");
    public static final Identifier DISABLED_TEXTURE = Identifier.fromNamespaceAndPath(WikiRenderer.MOD_ID, "button/disabled");

    protected boolean textShadow = true;

    public ButtonComponent(Component message, Consumer<ButtonComponent> onPress) {
        super(0, 0, 0, 0, message, button -> onPress.accept((ButtonComponent) button), Button.DEFAULT_NARRATION);
        this.sizing(Sizing.content());
    }

    @Override
    protected void extractContents(@NonNull GuiGraphicsExtractor graphics) {
        Identifier texture = this.active ? this.isHighlighted() ? HOVERED_TEXTURE : ACTIVE_TEXTURE : DISABLED_TEXTURE;
        NinePatchTexture.draw(texture, (OwoUIGraphics) graphics, this.getX(), this.getY(), this.width, this.height);

        var textRenderer = Minecraft.getInstance().font;
        int color = this.active ? 0xffffffff : 0xffa0a0a0;

        if (this.textShadow) {
            graphics.centeredText(textRenderer, this.getMessage(), this.getX() + this.width / 2, this.getY() + (this.height - 8) / 2, color);
        } else {
            graphics.text(textRenderer, this.getMessage(), (int) (this.getX() + this.width / 2f - textRenderer.width(this.getMessage()) / 2f), (int) (this.getY() + (this.height - 8) / 2f), color, false);
        }

        var tooltip = ((AbstractWidgetAccessor) this).owo$getTooltip();
        if (this.isHovered && tooltip.get() != null) {
            graphics.setTooltipForNextFrame(textRenderer, tooltip.get().toCharSequence(Minecraft.getInstance()), DefaultTooltipPositioner.INSTANCE, graphics.mouseX(), graphics.mouseY(), false);
        }
    }

    protected CursorStyle owo$preferredCursorStyle() {
        return CursorStyle.HAND;
    }
}
