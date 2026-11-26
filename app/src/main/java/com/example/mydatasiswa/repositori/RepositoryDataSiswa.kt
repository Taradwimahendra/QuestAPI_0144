package com.example.mydatasiswa.repositori

import com.example.mydatasiswa.apiservice.ServiceApiSiswa
import com.example.mydatasiswa.modeldata.DataSiswa
import retrofit2.Response

interface RepositoryDataSiswa {
    suspend fun getSiswa(): List<DataSiswa>
    suspend fun postDataSiswa(dataSiswa: DataSiswa): Response<Void>
    suspend fun updateSiswa(id: Int, dataSiswa: DataSiswa): Response<Void>
    suspend fun deleteSiswa(id: Int): Response<Void>
    suspend fun getSiswaById(id: Int): DataSiswa
}
