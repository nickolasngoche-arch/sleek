package com.sleekapp.sleek.viewmodel

import android.app.WallpaperManager
import android.content.Context
import android.graphics.Bitmap
import androidx.core.graphics.drawable.toBitmap
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import coil.ImageLoader
import coil.request.ImageRequest
import coil.request.SuccessResult
import com.sleekapp.sleek.data.NatureRepository
import com.sleekapp.sleek.model.NaturePhoto
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class NatureUiState(
    val photos: List<NaturePhoto> = NatureRepository.photos,
    val filteredPhotos: List<NaturePhoto> = NatureRepository.photos,
    val currentIndex: Int = 0,
    val currentPhoto: NaturePhoto = NatureRepository.photos.first(),
    val selectedCategory: String = "All",
    val isAutoRotating: Boolean = true,
    val rotationIntervalSeconds: Int = 120, // 2 minutes
    val timeRemainingSeconds: Int = 120,
    val favoriteIds: Set<String> = emptySet(),
    val isInfoVisible: Boolean = false,
    val isGalleryVisible: Boolean = false,
    val wallpaperStatusMessage: String? = null,
    val isSettingWallpaper: Boolean = false
)

class NatureViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(NatureUiState())
    val uiState: StateFlow<NatureUiState> = _uiState.asStateFlow()

    private var timerJob: Job? = null

    init {
        startAutoRotationTimer()
    }

    private fun startAutoRotationTimer() {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (true) {
                delay(1000L) // 1 second tick
                val state = _uiState.value
                if (state.isAutoRotating && state.filteredPhotos.isNotEmpty()) {
                    if (state.timeRemainingSeconds <= 1) {
                        // Time to rotate!
                        nextPhoto()
                    } else {
                        _uiState.update { it.copy(timeRemainingSeconds = it.timeRemainingSeconds - 1) }
                    }
                }
            }
        }
    }

    fun setCategory(category: String) {
        val filtered = if (category == "All") {
            _uiState.value.photos
        } else {
            _uiState.value.photos.filter { it.category == category }
        }
        val newPhoto = filtered.firstOrNull() ?: _uiState.value.photos.first()
        _uiState.update {
            it.copy(
                selectedCategory = category,
                filteredPhotos = filtered,
                currentIndex = 0,
                currentPhoto = newPhoto,
                timeRemainingSeconds = it.rotationIntervalSeconds
            )
        }
    }

    fun nextPhoto() {
        val state = _uiState.value
        if (state.filteredPhotos.isEmpty()) return
        val nextIdx = (state.currentIndex + 1) % state.filteredPhotos.size
        val nextPhoto = state.filteredPhotos[nextIdx]
        _uiState.update {
            it.copy(
                currentIndex = nextIdx,
                currentPhoto = nextPhoto,
                timeRemainingSeconds = it.rotationIntervalSeconds
            )
        }
    }

    fun previousPhoto() {
        val state = _uiState.value
        if (state.filteredPhotos.isEmpty()) return
        val prevIdx = if (state.currentIndex - 1 < 0) state.filteredPhotos.size - 1 else state.filteredPhotos.size - 1
        // Wait, correct index math:
        val correctPrev = if (state.currentIndex - 1 < 0) state.filteredPhotos.size - 1 else state.filteredPhotos.minOf { state.currentIndex - 1 }
        // Let's simplify:
        val pIdx = (state.currentIndex - 1 + state.filteredPhotos.size) % state.filteredPhotos.size
        val prevPhoto = state.filteredPhotos[pIdx]
        _uiState.update {
            it.copy(
                currentIndex = pIdx,
                currentPhoto = prevPhoto,
                timeRemainingSeconds = it.rotationIntervalSeconds
            )
        }
    }

    fun selectPhoto(photo: NaturePhoto) {
        val idx = _uiState.value.filteredPhotos.indexOf(photo)
        if (idx != -1) {
            _uiState.update {
                it.copy(
                    currentIndex = idx,
                    currentPhoto = photo,
                    timeRemainingSeconds = it.rotationIntervalSeconds
                )
            }
        }
    }

    fun toggleAutoRotation() {
        _uiState.update { it.copy(isAutoRotating = !it.isAutoRotating) }
    }

    fun toggleFavorite(photoId: String) {
        _uiState.update { state ->
            val favs = state.favoriteIds.toMutableSet()
            if (favs.contains(photoId)) favs.remove(photoId) else favs.add(photoId)
            state.copy(favoriteIds = favs)
        }
    }

    fun toggleInfoVisibility() {
        _uiState.update { it.copy(isInfoVisible = !it.isInfoVisible) }
    }

    fun toggleGalleryVisibility() {
        _uiState.update { it.copy(isGalleryVisible = !it.isGalleryVisible) }
    }

    fun setAsWallpaper(context: Context, flag: Int = WallpaperManager.FLAG_SYSTEM or WallpaperManager.FLAG_LOCK) {
        viewModelScope.launch {
            _uiState.update { it.copy(isSettingWallpaper = true, wallpaperStatusMessage = "Downloading high-res wallpaper...") }
            try {
                val loader = ImageLoader(context)
                val request = ImageRequest.Builder(context)
                    .data(_uiState.value.currentPhoto.imageUrl)
                    .allowHardware(false) // Required for getting bitmap
                    .build()

                val result = loader.execute(request)
                if (result is SuccessResult) {
                    val bitmap = result.drawable.toBitmap()
                    val wallpaperManager = WallpaperManager.getInstance(context)
                    wallpaperManager.setBitmap(bitmap, null, true, flag)
                    _uiState.update {
                        it.copy(
                            isSettingWallpaper = false,
                            wallpaperStatusMessage = "Wallpaper applied successfully! ✨"
                        )
                    }
                } else {
                    _uiState.update {
                        it.copy(
                            isSettingWallpaper = false,
                            wallpaperStatusMessage = "Failed to download image for wallpaper."
                        )
                    }
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isSettingWallpaper = false,
                        wallpaperStatusMessage = "Error setting wallpaper: ${e.localizedMessage}"
                    )
                }
            }
        }
    }

    fun clearWallpaperMessage() {
        _uiState.update { it.copy(wallpaperStatusMessage = null) }
    }
}
