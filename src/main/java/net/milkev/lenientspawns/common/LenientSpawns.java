package net.milkev.lenientspawns.common;

import net.fabricmc.api.ModInitializer;
import net.minecraft.block.Block;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

public class LenientSpawns implements ModInitializer {


	public static final String MOD_ID = "lenientspawns";
	
	public static final TagKey<Block> LENIENT_SPAWNS_BLOCKED = TagKey.of(RegistryKeys.BLOCK, Identifier.of(MOD_ID, "lenient_spawns_blocked"));
	
	@Override
	public void onInitialize() {
		
		System.out.println(MOD_ID + " Initialized");
	}


}
