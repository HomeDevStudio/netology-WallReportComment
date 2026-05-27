package ru.netology

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test

class WallServiceTest {
    @Test
    fun createComment() {
        val service = WallService
        service.addPost(Post(1, 1, 1, 1, 1, "text"))
        val comment = service.createComment(1, Comment(1, 1, 1, "text"))
        assertNotNull(comment)
    }

    @Test(expected = PostNotFoundException::class)
    fun shouldThrow() {
        val service = WallService
        service.clear()
        service.createComment(1, Comment(1, 1, 1, "text"))
    }

    @Test(expected = CommentNotFoundException::class)
    fun addReportCommentWithWrongId() {
        val service = WallService
        service.clear()
        val reportComment = ReportComment(0, 0, 0)
        service.addReportComment(reportComment)
    }

    @Test(expected = ReasonNotFoundException::class)
    fun addReportCommentWithWrongCommentId() {
        val service = WallService
        service.clear()
        service.addPost(Post(1, 1, 1, 1, 1, "text"))
        service.createComment(1, Comment(1, 1, 1, "text"))
        val reportComment = ReportComment(0, 1, 10)
        service.addReportComment(reportComment)
    }

    @Test
    fun addReportCommentWithResultCode1() {
        val service = WallService
        service.clear()
        service.addPost(Post(1, 1, 1, 1, 1, "text"))
        service.createComment(1, Comment(1, 1, 1, "text"))
        val reportComment = ReportComment(0, 1, 0)
        val resultCode = service.addReportComment(reportComment)
        assertEquals(1, resultCode)
    }
}