package com.example.testagenticaisteup.feature.home.presentation

import app.cash.turbine.test
import com.example.testagenticaisteup.core.common.result.DataError
import com.example.testagenticaisteup.core.testing.MainDispatcherRule
import com.example.testagenticaisteup.core.ui.asUiText
import com.example.testagenticaisteup.feature.home.FakeArticleRepository
import com.example.testagenticaisteup.feature.home.domain.usecase.GetArticlesUseCase
import com.example.testagenticaisteup.feature.home.domain.usecase.RefreshArticlesUseCase
import com.example.testagenticaisteup.feature.home.testArticle
import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.test.runTest
import org.junit.Rule
import org.junit.Test

class HomeViewModelTest {
    @get:Rule val mainDispatcherRule = MainDispatcherRule()

    private val repository = FakeArticleRepository()

    private fun createViewModel() = HomeViewModel(GetArticlesUseCase(repository), RefreshArticlesUseCase(repository))

    @Test
    fun `given refresh succeeds when created then shows articles and stops loading`() =
        runTest {
            repository.remoteArticles = listOf(testArticle("1"), testArticle("2"))

            val state = createViewModel().uiState.value

            assertThat(state.isLoading).isFalse()
            assertThat(state.errorMessage).isNull()
            assertThat(state.articles.map { it.id }).containsExactly("1", "2")
        }

    @Test
    fun `given no content when refresh fails then shows full screen error`() =
        runTest {
            repository.refreshError = DataError.Network.NO_INTERNET

            val state = createViewModel().uiState.value

            assertThat(state.isLoading).isFalse()
            assertThat(state.articles).isEmpty()
            assertThat(state.errorMessage).isEqualTo(DataError.Network.NO_INTERNET.asUiText())
        }

    @Test
    fun `given error when retry succeeds then clears error and shows articles`() =
        runTest {
            repository.refreshError = DataError.Network.SERVER
            val viewModel = createViewModel()

            repository.refreshError = null
            viewModel.onAction(HomeUiAction.Retry)

            assertThat(viewModel.uiState.value.errorMessage).isNull()
            assertThat(viewModel.uiState.value.articles).isNotEmpty()
            assertThat(repository.refreshCount).isEqualTo(2)
        }

    @Test
    fun `given content when refresh fails then keeps content and emits snackbar`() =
        runTest {
            val viewModel = createViewModel()
            repository.refreshError = DataError.Network.REQUEST_TIMEOUT

            viewModel.effects.test {
                viewModel.onAction(HomeUiAction.Refresh)
                val expected = HomeUiEffect.ShowSnackbar(DataError.Network.REQUEST_TIMEOUT.asUiText())
                assertThat(awaitItem()).isEqualTo(expected)
            }
            assertThat(viewModel.uiState.value.articles).isNotEmpty()
            assertThat(viewModel.uiState.value.errorMessage).isNull()
            assertThat(viewModel.uiState.value.isRefreshing).isFalse()
        }
}
