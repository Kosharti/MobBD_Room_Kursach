import io.mockk.Runs
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.example.project.CategoriesConverter
import org.example.project.DateViewModel
import org.example.project.DreamDao
import org.example.project.DreamRepository
import org.example.project.DreamViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import java.time.LocalDate

class CategoriesConverterTest {
    private val converter = CategoriesConverter()

    @Test
    fun fromListToString() {
        val list = listOf("Adventure", "Fantasy")
        val result = converter.fromCategories(list)
        assertEquals("Adventure,Fantasy", result)
    }

    @Test
    fun fromStringToList() {
        val string = "Adventure,Fantasy"
        val result = converter.toCategories(string)
        assertEquals(listOf("Adventure", "Fantasy"), result)
    }

    @Test
    fun emptyList() {
        val result = converter.toCategories("")
        assertTrue(result.isEmpty())
    }
}

class DateViewModelTest {
    private val viewModel = DateViewModel()

    @Test
    fun selectDate() {
        val testDate = LocalDate.of(2023, 12, 31)
        viewModel.selectDate(testDate)
        assertEquals(testDate, viewModel.selectedDate.value)
    }

    @Test
    fun editingDream() {
        val testDream = Dreams(
            id = 2, title = "Test", description = "Desc", categories = emptyList(), imageUri = null,
            day = 1, month = 1, year = 2023, //isFavorite = false
        )
        viewModel.setEditingDream(testDream)
        assertEquals(testDream, viewModel.editingDream.value)
    }

    @Test
    fun clearEditingDream() {
        viewModel.setEditingDream(Dreams(
            id = 2, title = "Test", description = "Desc", categories = emptyList(), imageUri = null,
            day = 1, month = 1, year = 2023, //isFavorite = true
        ))
        viewModel.clearEditingDream()
        assertNull(viewModel.editingDream.value)
    }
}


class DreamRepositoryTest {
    private val mockDreamDao = mockk<DreamDao>()
    private val repository = DreamRepository(mockDreamDao)

    @Test
    fun getAllDreams() = runTest {
        val testFlow = flowOf(emptyList<Dreams>())
        every { mockDreamDao.getAllDreams() } returns testFlow

        val result = repository.getAllDreams()

        assertEquals(testFlow, result)
        verify { mockDreamDao.getAllDreams() }
    }

    @Test
    fun insertDream() = runTest {
        val testDream = Dreams(
            id = 2, title = "Test", description = "Desc", categories = emptyList(), imageUri = null,
            day = 1, month = 1, year = 2023, //isFavorite = true
        )
        coEvery { mockDreamDao.insertDream(testDream) } just Runs

        repository.insertDream(testDream)

        coVerify { mockDreamDao.insertDream(testDream) }
    }
}


class DreamViewModelTest {
    private val mockRepository = mockk<DreamRepository>()
    private lateinit var viewModel: DreamViewModel

    @Before
    fun setUp() {
        every { mockRepository.getAllDreams() } returns flowOf(emptyList())
        viewModel = DreamViewModel(mockRepository)
    }

    @Test
    fun insertDream() = runTest {
        val testDream = Dreams(
            id = 2, title = "Test", description = "Desc", categories = emptyList(), imageUri = null,
            day = 1, month = 1, year = 2023, //isFavorite = true
        )
        coEvery { mockRepository.insertDream(testDream) } just Runs

        viewModel.insertDream(testDream)

        coVerify { mockRepository.insertDream(testDream) }
    }

    @Test
    fun deleteDream() = runTest {
        val testDream = Dreams(
            id = 2, title = "Test", description = "Desc", categories = emptyList(), imageUri = null,
            day = 1, month = 1, year = 2023, //isFavorite = true
        )
        coEvery { mockRepository.deleteDream(testDream) } returns 1

        viewModel.deleteDream(testDream)

        coVerify { mockRepository.deleteDream(testDream) }
    }
}