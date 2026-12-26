package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.themeDataStore: DataStore<Preferences> by preferencesDataStore(name = "pet_theme_prefs")

enum class PetAppTheme(
    val displayName: String,
    val subtitle: String,
    val speciesHint: String
) {
    PAW_PEACH("พีชอุ้งเท้า", "ชมพูพีชละมุนกับมินต์นุ่มฟู", "หมาแมว"),
    GOLDEN_DOG("โกลเด้นชินนามอน", "น้ำผึ้งอบอุ่นสไตล์น้องหมาขี้อ้อน", "สุนัข"),
    CALICO_CAT("แมวส้มคัลลิโค", "ส้มแอปริคอตสดใสคู่ครีมนม", "แมว"),
    SIAMESE_MINT("แมวสยามมิ้นท์", "ฟ้าหม่นละมุนสไตล์วิเชียรมาศ", "แมวไทย")
}

enum class AppThemeMode(val label: String) {
    SYSTEM("ตามระบบ"),
    LIGHT("โหมดสว่าง"),
    DARK("โหมดมืด")
}

class ThemePreferences(private val context: Context) {
    private val keyTheme = stringPreferencesKey("selected_pet_theme")
    private val keyMode = stringPreferencesKey("selected_theme_mode")

    val selectedTheme: Flow<PetAppTheme> = context.themeDataStore.data.map { prefs ->
        val raw = prefs[keyTheme] ?: PetAppTheme.PAW_PEACH.name
        runCatching { PetAppTheme.valueOf(raw) }.getOrDefault(PetAppTheme.PAW_PEACH)
    }

    val selectedMode: Flow<AppThemeMode> = context.themeDataStore.data.map { prefs ->
        val raw = prefs[keyMode] ?: AppThemeMode.SYSTEM.name
        runCatching { AppThemeMode.valueOf(raw) }.getOrDefault(AppThemeMode.SYSTEM)
    }

    suspend fun setTheme(theme: PetAppTheme) {
        context.themeDataStore.edit { prefs ->
            prefs[keyTheme] = theme.name
        }
    }

    suspend fun setMode(mode: AppThemeMode) {
        context.themeDataStore.edit { prefs ->
            prefs[keyMode] = mode.name
        }
    }
}
