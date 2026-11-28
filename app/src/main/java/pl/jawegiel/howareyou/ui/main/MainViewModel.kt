package pl.jawegiel.howareyou.ui.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import pl.jawegiel.howareyou.data.model.Post
import pl.jawegiel.howareyou.domain.repository.PostRepository
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(private val repository: PostRepository) : ViewModel() {

    private val _bottomSheetPostTitle = MutableStateFlow("")
    val bottomSheetPostTitle: StateFlow<String> = _bottomSheetPostTitle.asStateFlow()

    private val _bottomSheetPostContent = MutableStateFlow("")
    val bottomSheetPostContent: StateFlow<String> = _bottomSheetPostContent.asStateFlow()

    val postsState: StateFlow<List<Post>> = repository.getPosts()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun onPostTitleChange(newText: String) {
        _bottomSheetPostTitle.value = newText
    }

    fun onPostContentChange(newText: String) {
        _bottomSheetPostContent.value = newText
    }


    fun submitData() {
        val postTitleToSave = _bottomSheetPostTitle.value
        val postContentToSave = _bottomSheetPostContent.value
        if (postTitleToSave.isNotBlank() && postContentToSave.isNotBlank()) {
            addPost(postTitleToSave, postContentToSave)
            clearText()
        }
    }

    fun clearText() {
        _bottomSheetPostContent.value = ""
        _bottomSheetPostTitle.value = ""
    }

    fun addPost(title: String, postText: String) {
        viewModelScope.launch {
            repository.addPost(title, postText)
        }
    }
}