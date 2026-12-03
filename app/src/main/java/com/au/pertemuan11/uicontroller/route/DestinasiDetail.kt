package com.au.pertemuan11.uicontroller.route

import com.au.pertemuan11.R

object DestinasiDetail: DestinasiNavigasi {
    override val route = "detail_siswa"
    override val titleRes = R.string.detail_siswa
    const val itemIdArg = "idSiswa"
    val routerWithArgs = "$route/{$itemIdArg}"
}
