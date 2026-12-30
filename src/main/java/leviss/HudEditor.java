package leviss;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public class HudEditor extends Screen {
    private String held;
    private int offX, offY;

    public HudEditor() { super(Component.literal("HUD editor")); }

    @Override
    public void renderBackground(GuiGraphics g, int mx, int my, float delta) {}

    @Override
    public void render(GuiGraphics g, int mx, int my, float delta) {
        Ui.rect(g, 0, 0, width, height, 0x60000000);
        Hud.BOUNDS.forEach((id, b) -> {
            int c = Ui.a(Config.accent(0), id.equals(held) ? 1f : 0.55f);
            Ui.rect(g, b[0] - 2, b[1] - 2, b[2] + 4, 1, c);
            Ui.rect(g, b[0] - 2, b[1] + b[3] + 1, b[2] + 4, 1, c);
            Ui.rect(g, b[0] - 2, b[1] - 1, 1, b[3] + 2, c);
            Ui.rect(g, b[0] + b[2] + 1, b[1] - 1, 1, b[3] + 2, c);
        });
        g.drawCenteredString(font, "Перетягуй блоки мишкою. ПКМ: скинути все. Esc: готово.", width / 2, height / 2 - 30, 0xFFFFFFFF);
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent e, boolean dbl) {
        if (e.button() == 1) { Config.POS.clear(); return true; }
        Hud.BOUNDS.forEach((id, b) -> {
            if (e.x() >= b[0] && e.x() < b[0] + b[2] && e.y() >= b[1] && e.y() < b[1] + b[3]) {
                held = id; offX = (int) e.x() - b[0]; offY = (int) e.y() - b[1];
            }
        });
        return true;
    }

    @Override
    public boolean mouseDragged(MouseButtonEvent e, double dx, double dy) {
        if (held != null) Config.POS.put(held, new int[]{(int) e.x() - offX, (int) e.y() - offY});
        return true;
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent e) { held = null; return true; }

    @Override
    public void removed() { Config.save(); }

    @Override
    public boolean isPauseScreen() { return false; }
}
