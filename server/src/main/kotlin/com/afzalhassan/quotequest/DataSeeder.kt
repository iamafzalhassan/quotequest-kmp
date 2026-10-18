package com.afzalhassan.quotequest

import com.afzalhassan.quotequest.quote.Quote
import com.afzalhassan.quotequest.quote.QuoteRepository
import com.afzalhassan.quotequest.user.User
import com.afzalhassan.quotequest.user.UserRepository
import org.springframework.boot.ApplicationArguments
import org.springframework.boot.ApplicationRunner
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Component

@Component
class DataSeeder(private val passwordEncoder: PasswordEncoder, private val quoteRepository: QuoteRepository, private val userRepository: UserRepository) : ApplicationRunner {
    private val quotes = listOf(
        Quote(author = "Franklin D. Roosevelt", text = "The only thing we have to fear is fear itself."),
        Quote(author = "René Descartes", text = "I think, therefore I am."),
        Quote(author = "Socrates", text = "The unexamined life is not worth living."),
        Quote(author = "Albert Einstein", text = "Imagination is more important than knowledge."),
        Quote(author = "Albert Einstein", text = "Life is like riding a bicycle. To keep your balance, you must keep moving."),
        Quote(author = "John F. Kennedy", text = "Ask not what your country can do for you - ask what you can do for your country."),
        Quote(author = "Martin Luther King Jr.", text = "Darkness cannot drive out darkness; only light can do that."),
        Quote(author = "Neil Armstrong", text = "That's one small step for man, one giant leap for mankind."),
        Quote(author = "William Shakespeare", text = "To be, or not to be, that is the question."),
        Quote(author = "William Shakespeare", text = "All the world's a stage, and all the men and women merely players."),
        Quote(author = "Steve Jobs", text = "Your time is limited, so don't waste it living someone else's life."),
        Quote(author = "Nelson Mandela", text = "Education is the most powerful weapon which you can use to change the world."),
        Quote(author = "Julius Caesar", text = "I came, I saw, I conquered."),
        Quote(author = "Winston Churchill", text = "We shall fight on the beaches."),
        Quote(author = "Winston Churchill", text = "I have nothing to offer but blood, toil, tears and sweat."),
        Quote(author = "Oscar Wilde", text = "I can resist everything except temptation."),
        Quote(author = "Lao Tzu", text = "The journey of a thousand miles begins with one step."),
        Quote(author = "Muhammad Ali", text = "Float like a butterfly, sting like a bee."),
        Quote(author = "Isaac Newton", text = "If I have seen further, it is by standing on the shoulders of giants."),
        Quote(author = "Marie Curie", text = "Nothing in life is to be feared, it is only to be understood."),
    )

    override fun run(args: ApplicationArguments) {
        if (quoteRepository.count() == 0L) {
            quoteRepository.saveAll(quotes)
        }
        if (userRepository.count() == 0L) {
            userRepository.saveAll(
                listOf(
                    User(email = "afzal@mail.com", name = "Afzal", passwordHash = passwordEncoder.encode("135@Afzal")!!),
                    User(email = "dimitar@mail.com", name = "Dimitar", passwordHash = passwordEncoder.encode("579@Dimitar")!!),
                ),
            )
        }
    }
}