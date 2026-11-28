package pl.jawegiel.howareyou.data.model

data class Post(
    val id: String? = null,
    val title: String? = "",
    val text: String = "",
    val userId: String = "",
    val publishDate: Long = 0L,
    val interaction: Interaction? = null,
)