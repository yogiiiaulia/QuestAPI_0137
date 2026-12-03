package com.example.p13.uicontroller.route

import com.example.p13.R

object DestinasiEdit : DestinasiNavigasi {
    override val route = "detail_siswa"
    override val titleRes = R.string.edit_siswa
    const val itemIdArg = "idsiswa"
    val routeWithArgs = "$route/{$itemIdArg}"
}