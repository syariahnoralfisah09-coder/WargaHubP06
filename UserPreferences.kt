package id.antasari.p06.wargahub.data

import android.content.Context

class UserPreferences(context: Context) {

    private val preferences = context.getSharedPreferences(
        "wargahub_preferences",
        Context.MODE_PRIVATE
    )

    fun saveLogin(name: String, email: String, role: String) {
        preferences.edit()
            .putString("name", name)
            .putString("email", email)
            .putString("role", role)
            .putBoolean("isLoggedIn", true)
            .apply()
    }

    fun isLoggedIn(): Boolean {
        return preferences.getBoolean("isLoggedIn", false)
    }

    fun logout() {
        preferences.edit().clear().apply()
    }
}