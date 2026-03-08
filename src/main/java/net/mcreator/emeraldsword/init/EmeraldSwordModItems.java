/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.emeraldsword.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;

import net.minecraft.world.item.Item;

import net.mcreator.emeraldsword.item.EmeraldSwordItem;
import net.mcreator.emeraldsword.EmeraldSwordMod;

import java.util.function.Function;

public class EmeraldSwordModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(EmeraldSwordMod.MODID);
	public static final DeferredItem<Item> EMERALD_SWORD;
	static {
		EMERALD_SWORD = register("emerald_sword", EmeraldSwordItem::new);
	}

	// Start of user code block custom items
	// End of user code block custom items
	private static <I extends Item> DeferredItem<I> register(String name, Function<Item.Properties, ? extends I> supplier) {
		return REGISTRY.registerItem(name, supplier, new Item.Properties());
	}
}