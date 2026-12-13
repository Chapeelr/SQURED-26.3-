package squred.client.modules

import net.minecraft.client.Minecraft

enum class ModuleCategory(val title: String, val subtitle: String) {
    VISUAL("VISUAL", "Interface and information"),
    PLAYER("PLAYER", "Quality of life")
}

data class SquredModule(
    val id: String,
    val name: String,
    val category: ModuleCategory,
    val description: String,
    var enabled: Boolean = true
)

object SquredModules {
    val all = mutableListOf<SquredModule>()

    fun registerDefaults() {
        if (all.isNotEmpty()) return
        all += SquredModule("hud", "Compact HUD", ModuleCategory.VISUAL, "Show the SQURED information panel.")
        all += SquredModule("coords", "Coordinates", ModuleCategory.VISUAL, "Display your current XYZ position.")
        all += SquredModule("fps", "FPS Counter", ModuleCategory.VISUAL, "Display the current frame rate.")
        all += SquredModule("armor", "Armor Status", ModuleCategory.VISUAL, "Display equipped armor durability.")
        all += SquredModule("clock", "World Clock", ModuleCategory.VISUAL, "Display the in-game time.")
        all += SquredModule("sprint_info", "Sprint Indicator", ModuleCategory.PLAYER, "Show whether sprint is active.")
    }

    fun enabled(id: String): Boolean = all.firstOrNull { it.id == id }?.enabled == true
    fun byCategory(category: ModuleCategory) = all.filter { it.category == category }
    fun toggle(module: SquredModule) { module.enabled = !module.enabled }

    // Kept as a central hook for future client-side features.
    fun tick(client: Minecraft) { }
}
