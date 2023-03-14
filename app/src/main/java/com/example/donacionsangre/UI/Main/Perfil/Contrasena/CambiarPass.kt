package com.example.donacionsangre.UI.Main.Perfil.Contrasena

import com.google.gson.annotations.SerializedName
import java.io.Serializable



data class PasswordResponse(@SerializedName("old_password")val password: Password): Serializable

data class Password(
    @SerializedName("old_password")val oldPass: String,
    @SerializedName("password")val newPassword: String

):Serializable

data class Status(
    @SerializedName("status") var status: Boolean,
    @SerializedName("message") var mensaje: String,

    ):Serializable