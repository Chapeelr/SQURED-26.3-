package squred.client

import net.minecraft.client.gui.GuiGraphicsExtractor
import net.minecraft.client.gui.components.Button
import net.minecraft.client.gui.screens.Screen
import net.minecraft.network.chat.Component
import squred.client.modules.ModuleCategory
import squred.client.modules.SquredModules

class SquredMenuScreen : Screen(Component.literal("SQURED")) {
    private var selectedCategory = ModuleCategory.VISUAL
    private val panelWidth = 430
    private val panelHeight = 300
    private val accent = 0xFF65DEC9.toInt()

    override fun init() { rebuildWidgets() }

    override fun rebuildWidgets() {
        clearWidgets()
        val left = width / 2 - panelWidth / 2
        val top = height / 2 - panelHeight / 2
        val sideX = left + 14
        ModuleCategory.entries.forEachIndexed { index, category ->
            addRenderableWidget(Button.builder(Component.literal(category.title)) {
                selectedCategory = category
                rebuildWidgets()
            }.bounds(sideX, top + 72 + index * 34, 112, 27).build())
        }
        SquredModules.byCategory(selectedCategory).forEachIndexed { index, module ->
            val rowY = top + 72 + index * 42
            addRenderableWidget(Button.builder(Component.literal(if (module.enabled) "ON" else "OFF")) {
                SquredModules.toggle(module)
                rebuildWidgets()
            }.bounds(left + panelWidth - 74, rowY + 3, 54, 24).build())
        }
        addRenderableWidget(Button.builder(Component.literal("CLOSE")) { onClose() }
            .bounds(left + panelWidth - 100, top + panelHeight - 39, 82, 25).build())
    }

    override fun extractRenderState(graphics: GuiGraphicsExtractor, mouseX: Int, mouseY: Int, delta: Float) {
        val left = width / 2 - panelWidth / 2
        val top = height / 2 - panelHeight / 2
        graphics.fill(0, 0, width, height, 0xB900050D.toInt())
        graphics.fill(left + 4, top + 5, left + panelWidth + 4, top + panelHeight + 5, 0x55000000)
        graphics.fill(left, top, left + panelWidth, top + panelHeight, 0xF00D1421.toInt())
        graphics.fill(left, top, left + panelWidth, top + 3, accent)
        graphics.fill(left, top + 3, left + 132, top + panelHeight, 0xFF111D2D.toInt())
        graphics.fill(left + 132, top + 3, left + 133, top + panelHeight, 0xFF26364A.toInt())
        graphics.text(font, Component.literal("SQURED"), left + 17, top + 19, accent, true)
        graphics.text(font, Component.literal("CLIENT  /  26.3"), left + 17, top + 37, 0xFF8496AE.toInt(), false)
        graphics.text(font, Component.literal("MODULES"), left + 17, top + 59, 0xFF8294AA.toInt(), false)
        graphics.text(font, Component.literal(selectedCategory.title), left + 151, top + 23, 0xFFF0F5FC.toInt(), true)
        graphics.text(font, Component.literal(selectedCategory.subtitle), left + 151, top + 40, 0xFF91A2B8.toInt(), false)

        SquredModules.byCategory(selectedCategory).forEachIndexed { index, module ->
            val rowY = top + 72 + index * 42
            graphics.fill(left + 146, rowY, left + panelWidth - 14, rowY + 34, 0xFF172335.toInt())
            graphics.fill(left + 146, rowY, left + 148, rowY + 34, if (module.enabled) accent else 0xFF39485C.toInt())
            graphics.text(font, Component.literal(module.name), left + 158, rowY + 5, 0xFFEAF0F8.toInt(), true)
            graphics.text(font, Component.literal(module.description), left + 158, rowY + 19, 0xFF91A2B8.toInt(), false)
        }
        val active = SquredModules.all.count { it.enabled }
        graphics.text(font, Component.literal("$active ACTIVE  •  ${SquredModules.all.size} MODULES"), left + 17, top + panelHeight - 23, 0xFF8FA2B9.toInt(), false)
        super.extractRenderState(graphics, mouseX, mouseY, delta)
    }

    override fun isPauseScreen(): Boolean = false
}
