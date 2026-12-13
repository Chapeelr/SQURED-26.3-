package squred.client

import com.mojang.blaze3d.platform.InputConstants
import net.fabricmc.api.ClientModInitializer
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements
import net.minecraft.client.KeyMapping
import net.minecraft.client.Minecraft
import net.minecraft.network.chat.Component
import squred.Squred
import squred.client.modules.SquredModules

object SquredClient : ClientModInitializer {
    private val menuCategory = KeyMapping.Category.register(Squred.id("main"))
    private val openMenuKey = KeyMappingHelper.registerKeyMapping(
        KeyMapping("key.squred.menu", InputConstants.Type.KEYBOARD, InputConstants.KEY_RSHIFT, menuCategory)
    )

    override fun onInitializeClient() {
        SquredModules.registerDefaults()
        ClientTickEvents.END_CLIENT_TICK.register { client ->
            while (openMenuKey.consumeClick()) {
                if (client.screen == null) client.setScreen(SquredMenuScreen())
            }
            if (client.player != null && client.level != null) SquredModules.tick(client)
        }
        HudElementRegistry.attachElementAfter(VanillaHudElements.HOTBAR, Squred.id("squred_hud"), SquredClient::renderHud)
    }

    private fun renderHud(graphics: net.minecraft.client.gui.GuiGraphicsExtractor, delta: net.minecraft.client.DeltaTracker) {
        val client = Minecraft.getInstance()
        val player = client.player ?: return
        if (client.gui.hud.isHidden()) return
        val font = client.font
        var y = 9
        val x = 9
        val lines = mutableListOf<Pair<String, Int>>()
        if (SquredModules.enabled("hud")) {
            lines += "SQURED" to 0xFF73E6D0.toInt()
            lines += "HP  ${player.health.toInt()}/${player.maxHealth.toInt()}" to 0xFFE7EDF7.toInt()
            lines += "DIMENSION  ${client.level?.dimension()?.location()?.path ?: "unknown"}" to 0xFFB6C3D8.toInt()
        }
        if (SquredModules.enabled("coords")) lines += "XYZ  ${player.blockX}  ${player.blockY}  ${player.blockZ}" to 0xFFE7EDF7.toInt()
        if (SquredModules.enabled("fps")) lines += "FPS  ${client.fps}" to 0xFFE7EDF7.toInt()
        if (SquredModules.enabled("clock")) {
            val dayTime = (client.level?.dayTime ?: 0L) % 24000L
            val hours = ((dayTime / 1000L + 6L) % 24L).toString().padStart(2, '0')
            val minutes = ((dayTime % 1000L) * 60L / 1000L).toString().padStart(2, '0')
            lines += "WORLD  $hours:$minutes" to 0xFFE7EDF7.toInt()
        }
        if (SquredModules.enabled("armor")) {
            val armor = player.inventory.armor
            val equipped = armor.count { !it.isEmpty }
            lines += "ARMOR  $equipped/4 equipped" to 0xFFE7EDF7.toInt()
        }
        if (SquredModules.enabled("sprint_info")) lines += "SPRINT  ${if (player.isSprinting) "ACTIVE" else "OFF"}" to 0xFFB6C3D8.toInt()
        if (lines.isEmpty()) return
        val width = (lines.maxOf { font.width(it.first) } + 22).coerceAtLeast(116)
        val height = lines.size * 12 + 12
        graphics.fill(x, y, x + width, y + height, 0xC9101725.toInt())
        graphics.fill(x, y, x + 2, y + height, 0xFF61DCC7.toInt())
        lines.forEachIndexed { index, line ->
            graphics.text(font, Component.literal(line.first), x + 10, y + 7 + index * 12, line.second, true)
        }
    }
}
