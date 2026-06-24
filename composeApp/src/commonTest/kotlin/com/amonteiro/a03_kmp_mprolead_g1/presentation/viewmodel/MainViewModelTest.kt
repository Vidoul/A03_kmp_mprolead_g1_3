package com.amonteiro.a03_kmp_mprolead_g1.presentation.viewmodel

import com.amonteiro.a03_kmp_mprolead_g1.BuildConfig
import com.amonteiro.a03_kmp_mprolead_g1.data.remote.PhotographerAPI
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.http.ContentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.json.Json
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class MainViewModelTest {
    
    @Test
    fun loadFakeData_remplitLaListeAvecLesDonneesDeDemo() {
        val api = PhotographerAPI(HttpClient())
        val viewModel = MainViewModel(api)

        // init { loadFakeData() } a déjà rempli la liste avec 2 photographes
        assertEquals(2, viewModel.dataList.value.size)
        assertEquals(false, viewModel.runInProgress.value)
        assertEquals("", viewModel.errorMessage.value)

        api.close()
    }

    @Test
    fun loadPhotographers_faitUneVraieRequeteReseau() = runTest {
        val api = PhotographerAPI(HttpClient {
            install(ContentNegotiation) {
                json(Json { ignoreUnknownKeys = true }, contentType = ContentType.Any)
            }
        })

        val result = api.loadPhotographers()
        assertTrue(result.isNotEmpty(), "L'API doit renvoyer au moins un photographe")

        api.close()
    }

    @Test
    fun cleApiRecupereeDepuisLeSecret() = runTest {
        // Vérifie que la clé a bien été récupérée (secret GitHub PHOTOGRAPHER_API_KEY)
        assertTrue(
            BuildConfig.PHOTOGRAPHER_API_KEY.isNotBlank(),
            "Clé d'API vide : le secret PHOTOGRAPHER_API_KEY n'a pas été récupéré"
        )

        // Et l'appel à PhotographerAPI aboutit bien avec cette clé
        val api = PhotographerAPI(HttpClient {
            install(ContentNegotiation) {
                json(Json { ignoreUnknownKeys = true }, contentType = ContentType.Any)
            }
        })
        val result = api.loadPhotographers()
        assertTrue(result.isNotEmpty(), "L'API doit renvoyer au moins un photographe")

        api.close()
    }
}
