package com.example.saludfinanciera.model

import android.net.Uri
import java.net.URI

data class Profile(
    val displayName: String = "",
    val photoUri: Uri? = null
)