package com.amonteiro.a03_kmp_mprolead_g1.presentation.viewmodel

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

    // -------------------------------------------------------------------------
    // Test HORS-LIGNE : ne fait AUCUNE requête réseau.
    // loadFakeData() est appelé dès l'init du ViewModel, donc ce test passe
    // toujours, même en CI sans clé API.
    // -------------------------------------------------------------------------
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

    // -------------------------------------------------------------------------
    // Test VRAIE REQUÊTE : appelle réellement l'API distante.
    // Il a besoin de la clé PHOTOGRAPHER_API_KEY (injectée via local.properties
    // en local, ou via le secret GitHub en CI).
    //
    // >>> MIS EN COMMENTAIRE pour que la CI passe au vert tant que le secret
    //     n'est pas configuré. À DÉCOMMENTER une fois le secret en place
    //     (étape 4 de l'énoncé) pour vérifier qu'il échoue sans clé, puis
    //     passe au vert une fois le secret ajouté.
    // -------------------------------------------------------------------------
//    @Test
//    fun loadPhotographers_faitUneVraieRequeteReseau() = runTest {
//        val api = PhotographerAPI(HttpClient {
//            install(ContentNegotiation) {
//                json(Json { ignoreUnknownKeys = true }, contentType = ContentType.Any)
//            }
//        })
//
//        val result = api.loadPhotographers()
//        assertTrue(result.isNotEmpty(), "L'API doit renvoyer au moins un photographe")
//
//        api.close()
//    }
}
