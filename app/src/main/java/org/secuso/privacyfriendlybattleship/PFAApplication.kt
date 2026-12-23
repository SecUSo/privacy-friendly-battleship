
package org.secuso.privacyfriendlybattleship

import android.app.Application
import android.util.Log
import androidx.appcompat.app.AppCompatDelegate
import org.secuso.privacyfriendlybattleship.game.GameResources
import org.secuso.privacyfriendlybattleship.util.LogTag
import org.secuso.privacyfriendlybattleship.util.PreferenceObserver

class PFAApplication : Application() {

    lateinit var battleshipPreferences: BattleshipPreferences
        private set

    override fun onCreate() {
        super.onCreate()

        // Initialize PFA-Core preferences once for the whole application
        battleshipPreferences = BattleshipPreferences(this)

        // Listen for preference changes
        PreferenceObserver.initialize(this)
        PreferenceObserver.registerPreferenceChangeListener { _, key ->
            if (key == BattleshipPreferences.PREF_APP_THEME) {
                applyAppTheme()
            }
        }

        applyAppTheme()
        GameResources.loadGameResources(this)
    }

    private fun applyAppTheme() {
        when (val appTheme = battleshipPreferences.prefAppTheme) {
            BattleshipPreferences.APP_THEME_LIGHT ->
                AppCompatDelegate.setDefaultNightMode(
                    AppCompatDelegate.MODE_NIGHT_NO
                )

            BattleshipPreferences.APP_THEME_DARK ->
                AppCompatDelegate.setDefaultNightMode(
                    AppCompatDelegate.MODE_NIGHT_YES
                )

            BattleshipPreferences.APP_THEME_SYSTEM ->
                AppCompatDelegate.setDefaultNightMode(
                    AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM
                )

            else -> {
                Log.w(
                    TAG,
                    "Unknown value for preference ${BattleshipPreferences.PREF_APP_THEME}: $appTheme"
                )

                battleshipPreferences.prefAppTheme =
                    BattleshipPreferences.APP_THEME_SYSTEM

                AppCompatDelegate.setDefaultNightMode(
                    AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM
                )
            }
        }
    }

    companion object {
        private val TAG = LogTag.create(this::class.java.declaringClass)
    }
}
