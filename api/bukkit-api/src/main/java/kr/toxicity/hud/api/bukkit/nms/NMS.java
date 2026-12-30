package kr.toxicity.hud.api.bukkit.nms;

import kr.toxicity.command.BetterCommandSource;
import kr.toxicity.command.impl.CommandModule;
import kr.toxicity.hud.api.volatilecode.VolatileCodeHandler;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

/**
 * Represents volatile code handler.
 */
@ApiStatus.Internal
public interface NMS extends VolatileCodeHandler {
    /**
     * Gets an instance that allows async access to getHandle()
     * @param player target player
     * @return adapted player
     */
    @NotNull
    Player getFoliaAdaptedPlayer(@NotNull Player player);

    /**
     * Gets an instance that allows async access to getHandle()
     * @param entity target entity
     * @return adapted entity
     */
    @NotNull
    Entity getFoliaAdaptedEntity(@NotNull Entity entity);

    /**
     * Gets the attribute value of an entity. Must be safe to call from any thread.
     * @param entity target entity
     * @param attribute attribute
     * @return value or 0 if the entity doesn't have this attribute
     */
    default double getAttributeValue(@NotNull LivingEntity entity, @NotNull Attribute attribute) {
        var instance = entity.getAttribute(attribute);
        return instance != null ? instance.getValue() : 0;
    }

    /**
     * Gets that server's version.
     * @return version
     */
    @NotNull NMSVersion getVersion();

    /**
     * Registers brigadier command to server.
     * @param module module
     */
    void registerCommand(@NotNull CommandModule<BetterCommandSource> module);

    /**
     * Registers this command on reload too.
     * @param module modules
     */
    void handleReloadCommand(@NotNull CommandModule<BetterCommandSource> module);
}
