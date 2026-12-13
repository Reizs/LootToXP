package br.loottoxp;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.living.LivingDropsEvent;

@Mod("loottoxp")
public final class LootToXp {
    private static final int XP_PER_ITEM_PER_LEVEL = 25;
    private static final ResourceKey<Enchantment> LOOT_TO_XP = ResourceKey.create(
            Registries.ENCHANTMENT, Identifier.fromNamespaceAndPath("loottoxp", "loot_to_xp"));

    public LootToXp() {
        NeoForge.EVENT_BUS.addListener(EventPriority.LOWEST, LootToXp::convertDrops);
    }

    private static void convertDrops(LivingDropsEvent event) {
        if (!(event.getEntity() instanceof Mob mob)
                || !(mob.level() instanceof ServerLevel level)
                || !(event.getSource().getDirectEntity() instanceof ServerPlayer player)
                || !event.getSource().is(DamageTypes.PLAYER_ATTACK)
                || event.getDrops().isEmpty()) return;

        var enchantment = level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).get(LOOT_TO_XP);
        if (enchantment.isEmpty()) return;
        int rank = EnchantmentHelper.getItemEnchantmentLevel(enchantment.get(), player.getMainHandItem());
        if (rank <= 0) return;

        int count = event.getDrops().stream().mapToInt(drop -> drop.getItem().getCount()).sum();
        if (count <= 0) return;
        ExperienceOrb.award(level, mob.position(), count * rank * XP_PER_ITEM_PER_LEVEL);
        event.getDrops().clear();
    }
}

