package squred

import net.fabricmc.api.ModInitializer
import net.minecraft.resources.Identifier
import org.slf4j.LoggerFactory

object Squred : ModInitializer {
    const val MOD_ID = "squred"
    private val logger = LoggerFactory.getLogger(MOD_ID)
    override fun onInitialize() { logger.info("SQURED client initialized") }
    fun id(path: String): Identifier = Identifier.fromNamespaceAndPath(MOD_ID, path)
}
