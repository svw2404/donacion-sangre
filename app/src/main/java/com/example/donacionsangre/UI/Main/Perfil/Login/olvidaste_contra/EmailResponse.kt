package com.example.donacionsangre.UI.Main.Perfil.Login.olvidaste_contra

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class EmailResponse(
    @SerializedName("email") var email: String
): Serializable