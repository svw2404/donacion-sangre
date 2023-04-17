package com.example.donacionsangre.config

import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson

class PrefRepository(val context: Context) {
    val PREFS_NAME = "donacion-sangre.sharedpreferences"

    private val pref: SharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    private val editor = pref.edit()

    private val gson = Gson()

    private fun String.put(long: Long) {
        editor.putLong(this, long)
        editor.commit()
    }

    private fun String.put(int: Int) {
        editor.putInt(this, int)
        editor.commit()
    }

    private fun String.put(string: String) {
        editor.putString(this, string)
        editor.commit()
    }

    private fun String.put(boolean: Boolean) {
        editor.putBoolean(this, boolean)
        editor.commit()
    }

    private fun String.getLong() = pref.getLong(this, 0)

    private fun String.getInt() = pref.getInt(this, 0)

    private fun String.getString() = pref.getString(this, "")!!

    private fun String.getBoolean() = pref.getBoolean(this, false)

    fun setToken(msg: String?) {
        msg?.let { TOKEN.put(it) }
    }

    fun getToken() {
        if (TOKEN != null){
            TOKEN.getString()
        }
        else{
        }
    }
    fun setID(msg: String?) {
        msg?.let { ID.put(it)}
    }

    fun getID() = ID.getString()



    fun clearData() {
        editor.clear()
        editor.commit()
    }

}