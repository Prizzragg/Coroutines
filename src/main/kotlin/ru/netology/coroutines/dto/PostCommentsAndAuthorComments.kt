package ru.netology.coroutines.dto

data class PostCommentsAndAuthorComments (
    val post: Post,
    val author: Author,
    val comments: List<Comment>,
    val authorsComment: List<Author>?
)