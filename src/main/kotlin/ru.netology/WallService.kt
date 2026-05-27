package ru.netology

object WallService {
    private var posts = emptyArray<Post>()
    private var id = 1
    private var comments = emptyArray<Comment>()
    private var reportComments = emptyArray<ReportComment>()
    private val reasonArray = listOf(0, 1, 2, 3, 4, 5, 6, 7, 8)

    fun addPost(post: Post): Post {
        posts += post.copy(id = id)
        id++
        return posts.last()
    }

    fun update(post: Post): Boolean {
        for ((index, postInArr) in posts.withIndex()) {
            if (postInArr.id == post.id) {
                posts[index] = post
                return true
            }
        }
        return false
    }

    fun clear() {
        posts = emptyArray()
        id = 1
        comments = emptyArray()
        reportComments = emptyArray()
    }

    fun size(): Int {
        return posts.size
    }

    fun findPostById(postId: Int): Post? {
        var res: Post? = null

        for (post in posts) {
            if (post.id == postId) {
                res = post
            }
        }
        return res ?: throw PostNotFoundException("post not found with id $postId")
    }

    fun createComment(postId: Int, comment: Comment): Comment {
        if (findPostById(postId) != null) {
            comments += comment
        }
        return comments.last()
    }

    fun findCommentById(commentId: Int): Comment? {
        var res: Comment? = null

        for (comment in comments) {
            if (comment.id == commentId) {
                res = comment
            }
        }
        return res ?: throw CommentNotFoundException("comment not found with id $commentId")
    }

    fun addReportComment(reportComment: ReportComment): Int {
        if (findCommentById(reportComment.commentId) != null) {
            reportComments += reportComment
            if (!reasonArray.contains(reportComment.reason)) throw ReasonNotFoundException("reason not found with code $reportComment.reason")
        }
        return 1
    }
}