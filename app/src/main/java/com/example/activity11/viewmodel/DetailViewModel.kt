package com.example.activity11.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.activity11.modeldata.Siswa
import com.example.activity11.repositori.RepositorySiswa
import com.example.activity11.view.route.DestinasiDetail
import kotlinx.coroutines.launch

class DetailViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositorySiswa: RepositorySiswa
) : ViewModel() {
    private val siswaId: Long = checkNotNull(savedStateHandle[DestinasiDetail.itemIdArg])

    var uiState by mutableStateOf(Siswa())
        private set

    init {
        getSatuSiswa()
    }

    fun getSatuSiswa() {
        viewModelScope.launch {
            uiState = repositorySiswa.getSatuSiswa(siswaId) ?: Siswa()
        }
    }

    suspend fun deleteSiswa() {
        repositorySiswa.hapusSatuSiswa(siswaId)
    }
}