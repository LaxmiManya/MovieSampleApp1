package com.example.moviesampleapp

import androidx.lifecycle.SavedStateHandle
import com.example.moviesampleapp.data.model.Movie
import com.example.moviesampleapp.data.model.Rating
import com.example.moviesampleapp.util.UiState
import com.example.moviesampleapp.data.repository.MovieRepository
import com.example.moviesampleapp.viewmodels.MovieDetailViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.*
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.Assert.assertTrue


@OptIn(ExperimentalCoroutinesApi::class)
class MovieDetailViewModelTest {

    private lateinit var repo: MovieRepository
    private lateinit var savedStateHandle: SavedStateHandle
    private lateinit var viewModel: MovieDetailViewModel

    private val testDispatcher = StandardTestDispatcher()

    private val fakeMovie = Movie(
        id = "123",
        title = "Test Movie",
        description = "Some description",
        poster = "",
        releaseDate = "",
        isBookMarked = true,
        rating = Rating("")
    )

    @BeforeEach
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        repo = mockk()
        savedStateHandle = SavedStateHandle(mapOf("movieId" to fakeMovie.id))
    }

    @AfterEach
    fun tearDown() {
        Dispatchers.resetMain()
    }


    @Test
    fun `fetch success updates ui with Success`() = runTest {
        // given
        coEvery { repo.fetchMovie(fakeMovie.id) } returns fakeMovie
        coEvery { repo.isBookmarked(fakeMovie.id) } returns false

        // when
        viewModel = MovieDetailViewModel(repo, savedStateHandle)
        testDispatcher.scheduler.advanceUntilIdle()

        // then
        val state = viewModel.ui.first()
        assertTrue(state is UiState.Success)
        assertEquals(fakeMovie, (state as UiState.Success).data)
    }
}