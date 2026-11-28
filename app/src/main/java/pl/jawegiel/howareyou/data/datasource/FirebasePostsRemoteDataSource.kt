package pl.jawegiel.howareyou.data.datasource

import kotlinx.coroutines.flow.Flow
import pl.jawegiel.howareyou.data.model.Post

interface FirebasePostsRemoteDataSource {
    suspend fun addPost(post: Post)
    fun observePosts(): Flow<List<Post>>
    fun observeMyPosts(userId: String): Flow<List<Post>>
}