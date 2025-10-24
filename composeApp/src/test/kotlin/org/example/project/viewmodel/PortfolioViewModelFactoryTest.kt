package org.example.project.viewmodel

import androidx.lifecycle.ViewModel
import org.example.project.PortfolioViewModelFactory
import org.example.project.repository.PortfolioRepository
import org.junit.Test
import org.junit.Assert.*
import org.junit.runner.RunWith
import org.mockito.Mock
import org.mockito.junit.MockitoJUnitRunner
import org.mockito.kotlin.mock

@RunWith(MockitoJUnitRunner::class)
class PortfolioViewModelFactoryTest {

    @Mock
    private val mockRepository: PortfolioRepository = mock()

    @Test
    fun `factory should create PortfolioViewModel`() {
        val factory = PortfolioViewModelFactory(mockRepository)

        val viewModel = factory.create(PortfolioViewModel::class.java)

        assertTrue(viewModel is PortfolioViewModel)
    }

    @Test(expected = IllegalArgumentException::class)
    fun `factory should throw exception for unknown ViewModel class`() {
        val factory = PortfolioViewModelFactory(mockRepository)

        factory.create(UnknownViewModel::class.java)

    }

    class UnknownViewModel : ViewModel()
}