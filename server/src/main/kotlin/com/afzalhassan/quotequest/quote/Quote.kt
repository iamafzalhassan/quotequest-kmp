package com.afzalhassan.quotequest.quote

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.Id
import org.springframework.data.jpa.repository.JpaRepository

@Entity
class Quote(
    @Id
    @GeneratedValue
    var id: Long? = null,
    @Column(nullable = false)
    val author: String,
    @Column(nullable = false, length = 500)
    val text: String,
)

interface QuoteRepository : JpaRepository<Quote, Long>