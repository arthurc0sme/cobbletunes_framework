package com.kaizzinho.cobbletunes.client.sound

internal object BwgBiomeAliases {
    private val vanillaBiomeById: Map<String, String> = buildMap {
        listOf(
            "allium_shrubland", "amaranth_grassland", "coconino_meadow",
            "crimson_tundra", "firecracker_chaparral", "prairie",
            "pumpkin_valley", "rose_fields", "temperate_grove"
        ).forEach { put("biomeswevegone:$it", "minecraft:plains") }

        listOf(
            "araucaria_savanna", "baobab_savanna", "ironwood_gour"
        ).forEach { put("biomeswevegone:$it", "minecraft:savanna") }

        listOf(
            "aspen_boreal", "black_forest", "canadian_shield",
            "cika_woods", "coniferous_forest", "dacite_ridges",
            "ebony_woods", "forgotten_forest", "overgrowth_woodlands",
            "redwood_thicket", "skyris_vale", "weeping_witch_forest",
            "zelkova_forest"
        ).forEach { put("biomeswevegone:$it", "minecraft:forest") }

        listOf(
            "enchanted_tangle", "orchard"
        ).forEach { put("biomeswevegone:$it", "minecraft:flower_forest") }

        listOf(
            "sakura_grove"
        ).forEach { put("biomeswevegone:$it", "minecraft:cherry_grove") }

        listOf(
            "eroded_borealis", "frosted_coniferous_forest", "frosted_taiga"
        ).forEach { put("biomeswevegone:$it", "minecraft:snowy_taiga") }

        listOf(
            "howling_peaks", "shattered_glacier"
        ).forEach { put("biomeswevegone:$it", "minecraft:frozen_peaks") }

        listOf(
            "maple_taiga"
        ).forEach { put("biomeswevegone:$it", "minecraft:taiga") }

        listOf(
            "bayou", "cypress_swamplands", "cypress_wetlands",
            "pale_bog", "white_mangrove_marshes"
        ).forEach { put("biomeswevegone:$it", "minecraft:swamp") }

        listOf(
            "basalt_barrera", "dacite_shore", "rainbow_beach"
        ).forEach { put("biomeswevegone:$it", "minecraft:beach") }

        listOf(
            "dead_sea", "lush_stacks"
        ).forEach { put("biomeswevegone:$it", "minecraft:ocean") }

        listOf(
            "crag_gardens", "fragment_jungle", "jacaranda_jungle",
            "tropical_rainforest"
        ).forEach { put("biomeswevegone:$it", "minecraft:jungle") }

        listOf(
            "atacama_outback", "mojave_desert", "windswept_desert"
        ).forEach { put("biomeswevegone:$it", "minecraft:desert") }

        listOf(
            "red_rock_valley", "red_rock_peaks", "rugged_badlands",
            "sierra_badlands"
        ).forEach { put("biomeswevegone:$it", "minecraft:badlands") }

    }

    fun resolve(biomeId: String): String = vanillaBiomeById[biomeId] ?: biomeId
}
