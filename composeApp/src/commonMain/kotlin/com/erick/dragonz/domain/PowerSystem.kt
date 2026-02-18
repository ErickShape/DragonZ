package com.erick.dragonz.domain

import com.erick.dragonz.data.model.Character
import com.erick.dragonz.data.model.Transformation

object PowerSystem {
    private val basePowerMap = mapOf(
        1 to 150_000_000L,          // Goku
        2 to 150_000_000L,          // Vegeta
        3 to 1_200_000_000L,        // Piccolo
        4 to 5L,                  // Bulma
        5 to 50_000_000_000L / 226L,          // Freezer
        6 to 23_000L,               // Zarbon
        7 to 22_000L,               // Dodoria
        8 to 120_000L,              // Ginyu
        9 to 4_500_000_000L,          // Cell
        10 to 145_000_000L,         // Gohan
        11 to 5_000_000L,           // Krillin
        12 to 3_500_000L,           // Tenshinhan
        13 to 200_000L,             // Yamcha
        14 to 130L,                 // Chi-Chi
        15 to 350_000_000L,         // Gotenks
        16 to 60_000_000L,          // Trunks
        17 to 10_000L,              // Master Roshi
        18 to 10_000L,              // Bardock
        19 to 5L,                 // Launch
        20 to 60L,                   // Mr. Satan
        21 to 100L,                 // Dende
        22 to 140_000_000_000L,     // Android 17
        23 to 400_000_000L,         // Android 16
        24 to 50_000_000L,          // Android 19
        25 to 60_000_000L,          // Dr. Gero
        26 to 400_000_000L,         // Android 13
        27 to 200_000_000L,         // Android 14
        28 to 200_000_000L,         // Android 15
        29 to 42_000L,              // Nail
        30 to 1_500L,               // Raditz
        31 to 1_000L,               // Babidi
        32 to 23_000_000_000L,      // Majin Buu (Gordo)
        33 to 85_000_000_000_000_000L, // Beerus
        34 to 4_000_000_000_000_000_000L, // Whis
        35 to Long.MAX_VALUE,       // Zeno
        37 to 520_000_000L,         // Kibito-Shin
        38 to 90_000_000_000_000_000L, // Jiren
        39 to 100_000_000_000_000L,  // Toppo (Base)
        40 to 50_000_000_000_000L,  // Dyspo
        42 to 3_500_000_000_000_000_000L, // Marcarita
        43 to 80_000_000_000_000_000L,  // Vermoudh/Belmod
        44 to 8_000_000_000_000_000_000L, // Grand Priest
        63 to 3_500L,               // Kaio Norte
        64 to 300_000_000L,         // Android 18
        65 to 3_000_000_000L,       // Gogeta Base
        66 to 3_000_000_000L,       // Vegetto Base
        67 to 30_000_000_000L,      // Janemba
        68 to 500_000_000L          // Broly Base
    )
    private val multipliers = mapOf(
        "Goku SSJ" to 50.0,
        "Goku SSJ2" to 100.0,
        "Goku SSJ3" to 400.0,
        "Goku SSJ4" to 4000.0,
        "Goku SSJB" to 2_000_000.0,
        "Goku Ultra Instinc" to 500_000_000.0,
        "Vegeta SSJ" to 50.0,
        "Vegeta SSJ2" to 100.0,
        "Vegeta SSJ4" to 4000.0,
        "Vegeta SSJB" to 2_000_000.0,
        "Vegeta Mega Instinc Evil" to 500_000_000.0,
        "Super Janemba" to 2.5,
        "Piccolo Super Namekian" to 10.0,
        "Piccolo Orange" to 250_000.0,
        "Freezer 2nd Form" to 2.0,
        "Freezer 3rd Form" to 3.0,
        "Freezer Perfect Form" to 226.0,
        "Freezer Perfect Form (Golden)" to 2_000_000.0,
        "Imperfect Form" to 0.07777,
        "Semi Perfect Form" to 0.12222,
        "Super Perfect Form" to 1.77778,
        "Gohan SSJ" to 50.0,
        "Gohan SSJ2" to 100.0,
        "Gohan Ultimate" to 500.0,
        "Gohan Beast" to 500_000_000.0,
        "Majin Buu (Gotenks)" to 4.78261,
        "Majin Buu (Gohan)" to 5.65217,
        "Majin Buu (Pure)" to 1.26087,
        "Super Buu" to 2.34783,
        "Gogeta SSJ" to 50.0,
        "Gogeta SSJ4" to 4000.0,
        "Gogeta SSJB" to 2_000_000.0,
        "Gogeta SSJB Evolution" to 40_000_000.0,
        "Broly SSJ Legendary" to 200_000_000.0
    )

    private val whatIfMultipliers = mapOf(
        "ultimate" to 1000.0,
        "patriarky" to 10.0,
        "Androide" to 25000.0,
        "kaioken x5" to 5.0,
        "kaioken x10" to 10.0,
        "kaioken x20" to 20.0
    )

    fun calculateWhatIfPower(
        characterId: Int,
        baseTransName: String?,
        activeWhatIfs: Set<String>
    ): String {
        val base = basePowerMap[characterId] ?: 5_000L

        if (base == Long.MAX_VALUE) return formatKMP(base)

        var totalMultiplier = if (baseTransName != null) {
            multipliers[baseTransName] ?: 1.0
        } else {
            1.0
        }

        activeWhatIfs.forEach { key ->
            totalMultiplier *= (whatIfMultipliers[key] ?: 1.0)
        }

        val result = (base * totalMultiplier)

        return if (result >= Long.MAX_VALUE.toDouble()) {
            formatKMP(Long.MAX_VALUE)
        } else {
            formatKMP(result.toLong())
        }
    }

    fun calculatePower(characterId: Int, transformationName: String? = null): String {
        val base = basePowerMap[characterId] ?: 5L
        if (transformationName == null) return formatKMP(base)

        val multiplierKey = multipliers.keys.firstOrNull { key ->
            transformationName.contains(key, ignoreCase = true)
        }

        val multiplier = multipliers[multiplierKey] ?: 1.0
        val finalPower = (base * multiplier).toLong()

        return formatKMP(finalPower)
    }

    private fun formatKMP(number: Long): String {
        val str = number.toString()
        val result = StringBuilder()
        var count = 0

        for (i in str.length - 1 downTo 0) {
            result.append(str[i])
            count++
            if (count % 3 == 0 && i > 0) {
                result.append(",")
            }
        }
        return result.reverse().toString()
    }
}
fun Character.myPowerLevel(): String {
    return PowerSystem.calculatePower(this.id)
}

fun Transformation.myCalculatedPower(characterId: Int): String {
    return PowerSystem.calculatePower(characterId, this.name)
}