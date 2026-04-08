package com.example.oblig2.data

import com.example.oblig2.R
import com.example.oblig2.model.Exercise
import com.example.oblig2.model.ExerciseLogItem
import com.example.oblig2.model.ExerciseProgram
import com.example.oblig2.model.ExerciseSet
import com.example.oblig2.model.ExerciseType
import java.util.Date


class DataSource() {

    val trainingLog: MutableList<ExerciseLogItem> = mutableListOf(
        ExerciseLogItem(
            programName = "Styrketrening fullkropp",
            date = Date(),
            exerciseType = ExerciseType.STRENGTH,
            duration = 1000 * (3600 + (60 * 11) + 6)
        ),
        ExerciseLogItem(
            programName = "Utholdenhetstrening",
            date = Date(),
            exerciseType = ExerciseType.STAMINA,
            duration = 1000 * ((60 * 41) + 9)
        ),
        ExerciseLogItem(
            programName = "Smidighet og tøying",
            date = Date(),
            exerciseType = ExerciseType.FLEXIBILITY,
            duration = 1000 * ((60 * 31) + 45)
        ),
    )

    val exercisePrograms = listOf(
        // STRENGTH Program
        ExerciseProgram(
            name = "Styrketrening fullkropp",
            type = ExerciseType.STRENGTH,
            exercises = mutableListOf(
                Exercise(
                    name = "Knebøy",
                    description = "Klassisk knebøy med vekt",
                    imageResId = R.drawable.ic_launcher_foreground,
                    type = ExerciseType.STRENGTH,
                    sets = mutableListOf(
                        ExerciseSet(value = 12, weight = 40f),
                        ExerciseSet(value = 10, weight = 45f),
                        ExerciseSet(value = 8, weight = 50f),
                        ExerciseSet(value = 8, weight = 50f)
                    )
                ),
                Exercise(
                    name = "Benkpress",
                    description = "Benkpress med stang",
                    imageResId = R.drawable.ic_launcher_foreground,
                    type = ExerciseType.STRENGTH,
                    sets = mutableListOf(
                        ExerciseSet(value = 12, weight = 30f),
                        ExerciseSet(value = 10, weight = 35f),
                        ExerciseSet(value = 8, weight = 40f),
                        ExerciseSet(value = 6, weight = 42.5f)
                    )
                ),
                Exercise(
                    name = "Markløft",
                    description = "Markløft med stang",
                    imageResId = R.drawable.ic_launcher_foreground,
                    type = ExerciseType.STRENGTH,
                    sets = mutableListOf(
                        ExerciseSet(value = 10, weight = 50f),
                        ExerciseSet(value = 8, weight = 60f),
                        ExerciseSet(value = 6, weight = 65f),
                        ExerciseSet(value = 6, weight = 65f)
                    )
                ),
                Exercise(
                    name = "Roing med stang",
                    description = "Brettroing med stang",
                    imageResId = R.drawable.ic_launcher_foreground,
                    type = ExerciseType.STRENGTH,
                    sets = mutableListOf(
                        ExerciseSet(value = 12, weight = 30f),
                        ExerciseSet(value = 10, weight = 35f),
                        ExerciseSet(value = 10, weight = 35f),
                        ExerciseSet(value = 8, weight = 37.5f)
                    )
                ),
                Exercise(
                    name = "Skulderpress",
                    description = "Skulderpress med manualer",
                    imageResId = R.drawable.ic_launcher_foreground,
                    type = ExerciseType.STRENGTH,
                    sets = mutableListOf(
                        ExerciseSet(value = 12, weight = 20f),
                        ExerciseSet(value = 10, weight = 22.5f),
                        ExerciseSet(value = 8, weight = 25f),
                        ExerciseSet(value = 8, weight = 25f)
                    )
                ),
                Exercise(
                    name = "Lat pulldown",
                    description = "Lat pulldown maskin",
                    imageResId = R.drawable.ic_launcher_foreground,
                    type = ExerciseType.STRENGTH,
                    sets = mutableListOf(
                        ExerciseSet(value = 12, weight = 35f),
                        ExerciseSet(value = 10, weight = 40f),
                        ExerciseSet(value = 10, weight = 40f),
                        ExerciseSet(value = 8, weight = 42.5f)
                    )
                ),
                Exercise(
                    name = "Biceps curl",
                    description = "Armhevning med manualer",
                    imageResId = R.drawable.ic_launcher_foreground,
                    type = ExerciseType.STRENGTH,
                    sets = mutableListOf(
                        ExerciseSet(value = 12, weight = 10f),
                        ExerciseSet(value = 10, weight = 12.5f),
                        ExerciseSet(value = 10, weight = 12.5f),
                        ExerciseSet(value = 8, weight = 15f)
                    )
                )
            )
        ),

        // STAMINA Program
        ExerciseProgram(
            name = "Utholdenhetstrening",
            type = ExerciseType.STAMINA,
            exercises = mutableListOf(
                Exercise(
                    name = "Lett jogging",
                    description = "Rolig jogging for oppvarming",
                    imageResId = R.drawable.ic_launcher_foreground,
                    type = ExerciseType.STAMINA,
                    sets = mutableListOf(
                        ExerciseSet(value = 10, valueType = "minutter", weight = 0f) // 10 minutter
                    )
                ),
                Exercise(
                    name = "Intervalløp",
                    description = "Høyintensitets intervaller",
                    imageResId = R.drawable.ic_launcher_foreground,
                    type = ExerciseType.STAMINA,
                    sets = mutableListOf(
                        ExerciseSet(
                            value = 5,
                            valueType = "intervaller",
                            weight = 0f
                        ), // 5 intervaller
                        ExerciseSet(value = 5, valueType = "intervaller", weight = 0f),
                        ExerciseSet(value = 5, valueType = "intervaller", weight = 0f)
                    )
                ),
                Exercise(
                    name = "Sykling",
                    description = "Moderat sykling",
                    imageResId = R.drawable.ic_launcher_foreground,
                    type = ExerciseType.STAMINA,
                    sets = mutableListOf(
                        ExerciseSet(value = 20, valueType = "minutter", weight = 0f), // 20 minutter
                        ExerciseSet(value = 20, valueType = "minutter", weight = 0f)
                    )
                ),
                Exercise(
                    name = "Svømming",
                    description = "Langsomme svømmetak",
                    imageResId = R.drawable.ic_launcher_foreground,
                    type = ExerciseType.STAMINA,
                    sets = mutableListOf(
                        ExerciseSet(value = 10, valueType = "lengder", weight = 0f), // 10 lengder
                        ExerciseSet(value = 10, valueType = "lengder", weight = 0f)
                    )
                ),
                Exercise(
                    name = "Roing",
                    description = "Romaskin trening",
                    imageResId = R.drawable.ic_launcher_foreground,
                    type = ExerciseType.STAMINA,
                    sets = mutableListOf(
                        ExerciseSet(value = 15, valueType = "minutter", weight = 0f) // 15 minutter
                    )
                ),
                Exercise(
                    name = "Ellipsemaskin",
                    description = "Ellipsetrening moderat intensitet",
                    imageResId = R.drawable.ic_launcher_foreground,
                    type = ExerciseType.STAMINA,
                    sets = mutableListOf(
                        ExerciseSet(value = 15, valueType = "minutter", weight = 0f) // 15 minutter
                    )
                )
            )
        ),

        // FLEXIBILITY Program
        ExerciseProgram(
            name = "Smidighet og tøying",
            type = ExerciseType.FLEXIBILITY,
            exercises = mutableListOf(
                Exercise(
                    name = "Hamstring tøying",
                    description = "Tøying av lårets bakside",
                    imageResId = R.drawable.ic_launcher_foreground,
                    type = ExerciseType.FLEXIBILITY,
                    sets = mutableListOf(
                        ExerciseSet(
                            value = 30,
                            valueType = "sekunder",
                            weight = 0f
                        ), // 30 sekunder hold
                        ExerciseSet(value = 30, valueType = "sekunder", weight = 0f),
                        ExerciseSet(value = 30, valueType = "sekunder", weight = 0f)
                    )
                ),
                Exercise(
                    name = "Quadriceps tøying",
                    description = "Tøying av lårets forside",
                    imageResId = R.drawable.ic_launcher_foreground,
                    type = ExerciseType.FLEXIBILITY,
                    sets = mutableListOf(
                        ExerciseSet(value = 30, valueType = "sekunder", weight = 0f),
                        ExerciseSet(value = 30, valueType = "sekunder", weight = 0f)
                    )
                ),
                Exercise(
                    name = "Skulder mobilisering",
                    description = "Sirkulær bevegelse med armene",
                    imageResId = R.drawable.ic_launcher_foreground,
                    type = ExerciseType.FLEXIBILITY,
                    sets = mutableListOf(
                        ExerciseSet(value = 15, valueType = "reps", weight = 0f), // 15 repetisjoner
                        ExerciseSet(value = 15, valueType = "reps", weight = 0f)
                    )
                ),
                Exercise(
                    name = "Nakke tøying",
                    description = "Forsiktig nakke strekk",
                    imageResId = R.drawable.ic_launcher_foreground,
                    type = ExerciseType.FLEXIBILITY,
                    sets = mutableListOf(
                        ExerciseSet(value = 20, valueType = "sekunder", weight = 0f),
                        ExerciseSet(value = 20, valueType = "sekunder", weight = 0f),
                        ExerciseSet(value = 20, valueType = "sekunder", weight = 0f)
                    )
                ),
                Exercise(
                    name = "Hoftetøying",
                    description = "Dyp hofteåpner",
                    imageResId = R.drawable.ic_launcher_foreground,
                    type = ExerciseType.FLEXIBILITY,
                    sets = mutableListOf(
                        ExerciseSet(
                            value = 45,
                            valueType = "sekunder",
                            weight = 0f
                        ), // 45 sekunder hold
                        ExerciseSet(value = 45, valueType = "sekunder", weight = 0f)
                    )
                ),
                Exercise(
                    name = "Rygg tøying",
                    description = "Katt-ku stilling",
                    imageResId = R.drawable.ic_launcher_foreground,
                    type = ExerciseType.FLEXIBILITY,
                    sets = mutableListOf(
                        ExerciseSet(value = 12, valueType = "sekunder", weight = 0f),
                        ExerciseSet(value = 12, valueType = "sekunder", weight = 0f)
                    )
                ),
                Exercise(
                    name = "Legg tøying",
                    description = "Tøying av legger mot vegg",
                    imageResId = R.drawable.ic_launcher_foreground,
                    type = ExerciseType.FLEXIBILITY,
                    sets = mutableListOf(
                        ExerciseSet(value = 30, valueType = "sekunder", weight = 0f),
                        ExerciseSet(value = 30, valueType = "sekunder", weight = 0f),
                        ExerciseSet(value = 30, valueType = "sekunder", weight = 0f)
                    )
                )
            )
        ),

        // BALANCE Program
        ExerciseProgram(
            name = "Balansetrening",
            type = ExerciseType.BALANCE,
            exercises = mutableListOf(
                Exercise(
                    name = "Enbeins stående",
                    description = "Stå på ett ben",
                    imageResId = R.drawable.ic_launcher_foreground,
                    type = ExerciseType.BALANCE,
                    sets = mutableListOf(
                        ExerciseSet(
                            value = 30,
                            valueType = "sekunder per side",
                            weight = 0f
                        ), // 30 sekunder per side
                        ExerciseSet(value = 30, valueType = "sekunder per side", weight = 0f),
                        ExerciseSet(value = 30, valueType = "sekunder per side", weight = 0f)
                    )
                ),
                Exercise(
                    name = "Balansebrett",
                    description = "Balanser på balansebrett",
                    imageResId = R.drawable.ic_launcher_foreground,
                    type = ExerciseType.BALANCE,
                    sets = mutableListOf(
                        ExerciseSet(value = 45, valueType = "sekunder", weight = 0f),
                        ExerciseSet(value = 45, valueType = "sekunder", weight = 0f)
                    )
                ),
                Exercise(
                    name = "Tåhev med lukket øyne",
                    description = "Stå på tærne med lukket øyne",
                    imageResId = R.drawable.ic_launcher_foreground,
                    type = ExerciseType.BALANCE,
                    sets = mutableListOf(
                        ExerciseSet(value = 20, valueType = "sekunder", weight = 0f),
                        ExerciseSet(value = 20, valueType = "sekunder", weight = 0f),
                        ExerciseSet(value = 20, valueType = "sekunder", weight = 0f)
                    )
                ),
                Exercise(
                    name = "Tandem stående",
                    description = "Stå med føttene etter hverandre",
                    imageResId = R.drawable.ic_launcher_foreground,
                    type = ExerciseType.BALANCE,
                    sets = mutableListOf(
                        ExerciseSet(value = 30, valueType = "sekunder", weight = 0f),
                        ExerciseSet(value = 30, valueType = "sekunder", weight = 0f)
                    )
                ),
                Exercise(
                    name = "Enbeins knebøy",
                    description = "Lett knebøy på ett ben",
                    imageResId = R.drawable.ic_launcher_foreground,
                    type = ExerciseType.BALANCE,
                    sets = mutableListOf(
                        ExerciseSet(
                            value = 8,
                            valueType = "reps",
                            weight = 0f
                        ), // 8 repetisjoner per side
                        ExerciseSet(value = 8, valueType = "reps", weight = 0f),
                        ExerciseSet(value = 8, valueType = "reps", weight = 0f)
                    )
                ),
                Exercise(
                    name = "Yoga tre-posisjon",
                    description = "Balanse i tre-posisjon",
                    imageResId = R.drawable.ic_launcher_foreground,
                    type = ExerciseType.BALANCE,
                    sets = mutableListOf(
                        ExerciseSet(value = 40, valueType = "sekunder", weight = 0f),
                        ExerciseSet(value = 40, valueType = "sekunder", weight = 0f)
                    )
                )
            )
        ),

        // COORDINATION Program
        ExerciseProgram(
            name = "Koordinasjonstrening",
            type = ExerciseType.COORDINATION,
            exercises = mutableListOf(
                Exercise(
                    name = "Stige drill",
                    description = "Koordinasjon med fotarbeid i stige",
                    imageResId = R.drawable.ic_launcher_foreground,
                    type = ExerciseType.COORDINATION,
                    sets = mutableListOf(
                        ExerciseSet(
                            value = 10,
                            valueType = "gjennomkjøringer",
                            weight = 0f
                        ), // 10 gjennomkjøringer
                        ExerciseSet(value = 10, valueType = "gjennomkjøringer", weight = 0f),
                        ExerciseSet(value = 10, valueType = "gjennomkjøringer", weight = 0f)
                    )
                ),
                Exercise(
                    name = "Ball jonglering",
                    description = "Kaste og fange ball med begge hender",
                    imageResId = R.drawable.ic_launcher_foreground,
                    type = ExerciseType.COORDINATION,
                    sets = mutableListOf(
                        ExerciseSet(value = 20, valueType = "reps", weight = 0f), // 20 repetisjoner
                        ExerciseSet(value = 20, valueType = "reps", weight = 0f)
                    )
                ),
                Exercise(
                    name = "Hopp over kjegler",
                    description = "Hoppe sideveis over kjegler",
                    imageResId = R.drawable.ic_launcher_foreground,
                    type = ExerciseType.COORDINATION,
                    sets = mutableListOf(
                        ExerciseSet(value = 15, valueType = "reps", weight = 0f),
                        ExerciseSet(value = 15, valueType = "reps", weight = 0f),
                        ExerciseSet(value = 15, valueType = "reps", weight = 0f)
                    )
                ),
                Exercise(
                    name = "Tau hopping",
                    description = "Hoppe tau med variasjon",
                    imageResId = R.drawable.ic_launcher_foreground,
                    type = ExerciseType.COORDINATION,
                    sets = mutableListOf(
                        ExerciseSet(value = 50, valueType = "hopp", weight = 0f), // 50 hopp
                        ExerciseSet(value = 50, valueType = "hopp", weight = 0f),
                        ExerciseSet(value = 50, valueType = "hopp", weight = 0f)
                    )
                ),
                Exercise(
                    name = "Kryssende berøring",
                    description = "Berør motsatt kne med albue",
                    imageResId = R.drawable.ic_launcher_foreground,
                    type = ExerciseType.COORDINATION,
                    sets = mutableListOf(
                        ExerciseSet(value = 20, valueType = "reps", weight = 0f),
                        ExerciseSet(value = 20, valueType = "reps", weight = 0f)
                    )
                ),
                Exercise(
                    name = "Balanse og kast",
                    description = "Stå på ett ben og kast ball",
                    imageResId = R.drawable.ic_launcher_foreground,
                    type = ExerciseType.COORDINATION,
                    sets = mutableListOf(
                        ExerciseSet(value = 15, valueType = "reps", weight = 0f),
                        ExerciseSet(value = 15, valueType = "reps", weight = 0f),
                        ExerciseSet(value = 15, valueType = "reps", weight = 0f)
                    )
                )
            )
        ),

        // SPEED Program
        ExerciseProgram(
            name = "Fartstrening",
            type = ExerciseType.SPEED,
            exercises = mutableListOf(
                Exercise(
                    name = "Sprint intervaller 100m",
                    description = "Full sprint 100 meter",
                    imageResId = R.drawable.ic_launcher_foreground,
                    type = ExerciseType.SPEED,
                    sets = mutableListOf(
                        ExerciseSet(value = 5, valueType = "sprinter", weight = 0f), // 5 sprinter
                        ExerciseSet(value = 5, valueType = "sprinter", weight = 0f),
                        ExerciseSet(value = 5, valueType = "sprinter", weight = 0f)
                    )
                ),
                Exercise(
                    name = "Akselerasjonsløp",
                    description = "Gradvis økning til full fart",
                    imageResId = R.drawable.ic_launcher_foreground,
                    type = ExerciseType.SPEED,
                    sets = mutableListOf(
                        ExerciseSet(value = 8, valueType = "reps", weight = 0f),
                        ExerciseSet(value = 8, valueType = "reps", weight = 0f)
                    )
                ),
                Exercise(
                    name = "Høye knær",
                    description = "Løp med høye knær",
                    imageResId = R.drawable.ic_launcher_foreground,
                    type = ExerciseType.SPEED,
                    sets = mutableListOf(
                        ExerciseSet(value = 30, valueType = "sekunder", weight = 0f), // 30 sekunder
                        ExerciseSet(value = 30, valueType = "sekunder", weight = 0f),
                        ExerciseSet(value = 30, valueType = "sekunder", weight = 0f)
                    )
                ),
                Exercise(
                    name = "Baklengs løp",
                    description = "Sprint baklengs",
                    imageResId = R.drawable.ic_launcher_foreground,
                    type = ExerciseType.SPEED,
                    sets = mutableListOf(
                        ExerciseSet(value = 20, valueType = "sekunder", weight = 0f),
                        ExerciseSet(value = 20, valueType = "sekunder", weight = 0f)
                    )
                ),
                Exercise(
                    name = "Shuffle drill",
                    description = "Sidelengs shuffle bevegelser",
                    imageResId = R.drawable.ic_launcher_foreground,
                    type = ExerciseType.SPEED,
                    sets = mutableListOf(
                        ExerciseSet(
                            value = 10,
                            valueType = "meter hver vei",
                            weight = 0f
                        ), // 10 meter hver vei
                        ExerciseSet(value = 10, valueType = "meter hver vei", weight = 0f),
                        ExerciseSet(value = 10, valueType = "meter hver vei", weight = 0f)
                    )
                ),
                Exercise(
                    name = "Plyometrisk hopp",
                    description = "Eksplosive hopp på boks",
                    imageResId = R.drawable.ic_launcher_foreground,
                    type = ExerciseType.SPEED,
                    sets = mutableListOf(
                        ExerciseSet(value = 10, valueType = "reps", weight = 0f),
                        ExerciseSet(value = 10, valueType = "reps", weight = 0f),
                        ExerciseSet(value = 10, valueType = "reps", weight = 0f)
                    )
                ),
                Exercise(
                    name = "Sprintstart trening",
                    description = "Øv på eksplosjonsstart",
                    imageResId = R.drawable.ic_launcher_foreground,
                    type = ExerciseType.SPEED,
                    sets = mutableListOf(
                        ExerciseSet(value = 6, valueType = "reps", weight = 0f),
                        ExerciseSet(value = 6, valueType = "reps", weight = 0f)
                    )
                )
            )
        )
    )
}