
package org.secuso.privacyfriendlybattleship

import android.content.Context
import org.secuso.pfacore.model.preferences.Preferable
import org.secuso.pfacore.ui.preferences.appPreferences
import org.secuso.pfacore.ui.preferences.settings.appearance
import org.secuso.pfacore.ui.preferences.settings.radio
import org.secuso.privacyfriendlybattleship.game.GameMode
import org.secuso.privacyfriendlybattleship.game.GridSize

class BattleshipPreferences(context: Context) {

    private lateinit var firstTutorialStart: Preferable<Boolean>
    private lateinit var firstPlacementStart: Preferable<Boolean>
    private lateinit var firstGameStart: Preferable<Boolean>
    private lateinit var firstShipSetStart: Preferable<Boolean>

    private lateinit var lastGameModePreference: Preferable<Int>
    private lateinit var lastGridSizePreference: Preferable<Int>
    private lateinit var appThemePreference: Preferable<String>

    var isFirstTutorialStart: Boolean
        get() = firstTutorialStart.value
        set(value) {
            firstTutorialStart.value = value
        }

    var isFirstPlacementStart: Boolean
        get() = firstPlacementStart.value
        set(value) {
            firstPlacementStart.value = value
        }

    var isFirstGameStart: Boolean
        get() = firstGameStart.value
        set(value) {
            firstGameStart.value = value
        }

    var isFirstShipSetStart: Boolean
        get() = firstShipSetStart.value
        set(value) {
            firstShipSetStart.value = value
        }

    var lastGameMode: GameMode
        get() = GameMode.fromOrdinal(
            lastGameModePreference.value,
            GameMode.VS_PLAYER
        )
        set(value) {
            lastGameModePreference.value = value.ordinal
        }

    var lastGridSize: GridSize
        get() = GridSize.fromOrdinal(
            lastGridSizePreference.value,
            GridSize.SIZE_5X5
        )
        set(value) {
            lastGridSizePreference.value = value.ordinal
        }

    var prefAppTheme: String?
        get() = appThemePreference.value
        set(value) {
            appThemePreference.value = value ?: APP_THEME_SYSTEM
        }

    private val pfaPreferences = appPreferences(context.applicationContext) {

        preferences {
            this@BattleshipPreferences.firstTutorialStart =
                preference<Boolean> {
                    key = "FIRST_TUTORIAL_START"
                    default = true
                    backup = false
                }

            this@BattleshipPreferences.firstPlacementStart =
                preference<Boolean> {
                    key = "FIRST_PLACEMENT_START"
                    default = true
                    backup = false
                }

            this@BattleshipPreferences.firstGameStart =
                preference<Boolean> {
                    key = "FIRST_GAME_START"
                    default = true
                    backup = false
                }

            this@BattleshipPreferences.firstShipSetStart =
                preference<Boolean> {
                    key = "FIRST_SHIP_SET_START"
                    default = true
                    backup = false
                }

            this@BattleshipPreferences.lastGameModePreference =
                preference<Int> {
                    key = "LAST_GAME_MODE"
                    default = GameMode.VS_PLAYER.ordinal
                    backup = false
                }

            this@BattleshipPreferences.lastGridSizePreference =
                preference<Int> {
                    key = "LAST_GRID_SIZE"
                    default = GridSize.SIZE_5X5.ordinal
                    backup = false
                }
        }

        settings {
            appearance {
                this@BattleshipPreferences.appThemePreference =
                    radio<String> {
                        key = PREF_APP_THEME
                        default = APP_THEME_SYSTEM
                        backup = false

                        title {
                            resource(R.string.pref_app_theme_title)
                        }

                        summary {
                            transform { state, value ->
                                state.entries.find { it.value == value }!!.entry
                            }
                        }

                        entries {
                            entries(R.array.pref_app_theme_entries)
                            values(
                                listOf(
                                    APP_THEME_LIGHT,
                                    APP_THEME_DARK,
                                    APP_THEME_SYSTEM
                                )
                            )
                        }
                    }
            }
        }
    }

    val settings
        get() = pfaPreferences.settings

    companion object {
        const val PREF_APP_THEME = "PREF_APP_THEME"

        const val APP_THEME_LIGHT = "LIGHT"
        const val APP_THEME_DARK = "DARK"
        const val APP_THEME_SYSTEM = "SYSTEM"
    }
}
