package com.example.mystadium.database

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.first
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AppInitializer @Inject constructor(
    private val searchableStadiumsRepository: ISearchableStadiumsRepository,
    private val questionRepository: IQuestionRepository,
    @ApplicationContext private val context: Context
) {

    private var initialized = false

    suspend fun seedDatabaseIfEmpty() {
        if (initialized) return

        val currentStadiums = searchableStadiumsRepository.getAll().first()
        if (currentStadiums.isEmpty()) {
            searchableStadiumsRepository.insertAll(defaultSearchableStadiums)
        }

        val currentQuestions = questionRepository.getAllQuestions().first()
        if (currentQuestions.isEmpty()) {
            questionRepository.insertAll(defaultQuestions)
        }

        initialized = true
    }

    companion object {
        val defaultSearchableStadiums = listOf(
            SearchableStadium(stadiumName = "Camp Nou", location = "Barcelona", capacity = 99354, liked = false),
            SearchableStadium(stadiumName = "Allianz Arena", location = "Munich", capacity = 75000, liked = false),
            SearchableStadium(stadiumName = "San Siro", location = "Milan", capacity = 80018, liked = true),
            SearchableStadium(stadiumName = "Old Trafford", location = "Manchester", capacity = 74879, liked = false),
            SearchableStadium(stadiumName = "Wembley Stadium", location = "London", capacity = 90000, liked = false),
            SearchableStadium(stadiumName = "Parc des Princes", location = "Paris", capacity = 47929, liked = false),
            SearchableStadium(stadiumName = "Stade Vélodrome", location = "Marseille", capacity = 67394, liked = false),
            SearchableStadium(stadiumName = "Signal Iduna Park", location = "Dortmund", capacity = 81365, liked = true),
            SearchableStadium(stadiumName = "Stamford Bridge", location = "London", capacity = 40834, liked = false),
            SearchableStadium(stadiumName = "Estadio Santiago Bernabéu", location = "Madrid", capacity = 81044, liked = true),
            SearchableStadium(stadiumName = "Estádio da Luz", location = "Lisbon", capacity = 64642, liked = false),
            SearchableStadium(stadiumName = "Estádio do Dragão", location = "Porto", capacity = 50033, liked = false),
            SearchableStadium(stadiumName = "Emirates Stadium", location = "London", capacity = 60704, liked = true),
            SearchableStadium(stadiumName = "Etihad Stadium", location = "Manchester", capacity = 53400, liked = false),
            SearchableStadium(stadiumName = "Anfield", location = "Liverpool", capacity = 54074, liked = true),
            SearchableStadium(stadiumName = "Celtic Park", location = "Glasgow", capacity = 60411, liked = false),
            SearchableStadium(stadiumName = "Ibrox Stadium", location = "Glasgow", capacity = 50817, liked = false),
            SearchableStadium(stadiumName = "Amsterdam Arena", location = "Amsterdam", capacity = 54990, liked = true),
            SearchableStadium(stadiumName = "Luzhniki Stadium", location = "Moscow", capacity = 81000, liked = false),
            SearchableStadium(stadiumName = "FNB Stadium", location = "Johannesburg", capacity = 94736, liked = false),
            SearchableStadium(stadiumName = "Maracanã", location = "Rio de Janeiro", capacity = 78838, liked = false),
            SearchableStadium(stadiumName = "Estadio Azteca", location = "Mexico City", capacity = 87000, liked = false),
            SearchableStadium(stadiumName = "MetLife Stadium", location = "New Jersey", capacity = 82500, liked = false),
            SearchableStadium(stadiumName = "Soldier Field", location = "Chicago", capacity = 61500, liked = false),
            SearchableStadium(stadiumName = "Gillette Stadium", location = "Foxborough", capacity = 65878, liked = false),
            SearchableStadium(stadiumName = "Rose Bowl", location = "Pasadena", capacity = 88000, liked = false),
            SearchableStadium(stadiumName = "Stadium Australia", location = "Sydney", capacity = 83500, liked = false),
            SearchableStadium(stadiumName = "Tokyo National Stadium", location = "Tokyo", capacity = 68000, liked = true),
            SearchableStadium(stadiumName = "Saitama Stadium", location = "Saitama", capacity = 63700, liked = false),
            SearchableStadium(stadiumName = "Rajko Mitić Stadium", location = "Belgrade", capacity = 52000, liked = false)
        )

        val defaultQuestions = listOf(
            Question(
                questionText = "Který stadion je největší na světě?",
                questionTextEN = "Which stadium is the largest in the world?",
                answer1 = "Wembley",
                answer1EN = "Wembley",
                answer2 = "Maracanã",
                answer2EN = "Maracanã",
                answer3 = "Rungrado 1st May",
                answer3EN = "Rungrado 1st May",
                answer4 = "Camp Nou",
                answer4EN = "Camp Nou",
                rightAnswer = 3
            ),
            Question(
                questionText = "Kolik hráčů je na hřišti v jednom týmu?",
                questionTextEN = "How many players are on the field for one team?",
                answer1 = "10",
                answer1EN = "10",
                answer2 = "11",
                answer2EN = "11",
                answer3 = "9",
                answer3EN = "9",
                answer4 = "12",
                answer4EN = "12",
                rightAnswer = 2
            ),
            Question(
                questionText = "Jaký je standardní počet minut v zápase fotbalu?",
                questionTextEN = "What is the standard length in minutes of a soccer match?",
                answer1 = "90 minut",
                answer1EN = "90 minutes",
                answer2 = "60 minut",
                answer2EN = "60 minutes",
                answer3 = "120 minut",
                answer3EN = "120 minutes",
                answer4 = "45 minut",
                answer4EN = "45 minutes",
                rightAnswer = 1
            ),
            Question(
                questionText = "Kdo drží rekord za nejvíce vstřelených branek v historii fotbalu?",
                questionTextEN = "Who holds the record for the most goals scored in football history?",
                answer1 = "Pelé",
                answer1EN = "Pelé",
                answer2 = "Cristiano Ronaldo",
                answer2EN = "Cristiano Ronaldo",
                answer3 = "Lionel Messi",
                answer3EN = "Lionel Messi",
                answer4 = "Diego Maradona",
                answer4EN = "Diego Maradona",
                rightAnswer = 1
            ),
            Question(
                questionText = "Jaký je maximální počet náhradníků v soutěžních zápasech?",
                questionTextEN = "What is the maximum number of substitutes allowed in competitive matches?",
                answer1 = "3",
                answer1EN = "3",
                answer2 = "5",
                answer2EN = "5",
                answer3 = "7",
                answer3EN = "7",
                answer4 = "11",
                answer4EN = "11",
                rightAnswer = 2
            ),
            Question(
                questionText = "Který stadion hostil finále Mistrovství světa FIFA 2018?",
                questionTextEN = "Which stadium hosted the FIFA World Cup 2018 final?",
                answer1 = "Luzhniki Stadium",
                answer1EN = "Luzhniki Stadium",
                answer2 = "Wembley",
                answer2EN = "Wembley",
                answer3 = "Maracanã",
                answer3EN = "Maracanã",
                answer4 = "Allianz Arena",
                answer4EN = "Allianz Arena",
                rightAnswer = 1
            ),
            Question(
                questionText = "Jaké barvy má oficiální míč UEFA Champions League?",
                questionTextEN = "What colors does the official UEFA Champions League ball have?",
                answer1 = "Bílá a černá",
                answer1EN = "White and black",
                answer2 = "Bílá a modrá",
                answer2EN = "White and blue",
                answer3 = "Bílá a zelená",
                answer3EN = "White and green",
                answer4 = "Červená a žlutá",
                answer4EN = "Red and yellow",
                rightAnswer = 2
            ),
            Question(
                questionText = "Jak se jmenuje domácí stadion Realu Madrid?",
                questionTextEN = "What is the name of Real Madrid's home stadium?",
                answer1 = "Camp Nou",
                answer1EN = "Camp Nou",
                answer2 = "Old Trafford",
                answer2EN = "Old Trafford",
                answer3 = "Santiago Bernabéu",
                answer3EN = "Santiago Bernabéu",
                answer4 = "Wembley",
                answer4EN = "Wembley",
                rightAnswer = 3
            ),
            Question(
                questionText = "Co znamená pojem \"hat-trick\" ve fotbale?",
                questionTextEN = "What does the term 'hat-trick' mean in football?",
                answer1 = "Tři góly v jednom zápase",
                answer1EN = "Three goals in one match",
                answer2 = "Tři asistence v jednom zápase",
                answer2EN = "Three assists in one match",
                answer3 = "Tři žluté karty",
                answer3EN = "Three yellow cards",
                answer4 = "Tři penalty",
                answer4EN = "Three penalties",
                rightAnswer = 1
            ),
            Question(
                questionText = "Kdy se konaly první Mistrovství světa FIFA?",
                questionTextEN = "When was the first FIFA World Cup held?",
                answer1 = "1930",
                answer1EN = "1930",
                answer2 = "1920",
                answer2EN = "1920",
                answer3 = "1946",
                answer3EN = "1946",
                answer4 = "1950",
                answer4EN = "1950",
                rightAnswer = 1
            ),
            Question(
                questionText = "Jaký je oficiální rozměr fotbalového hřiště?",
                questionTextEN = "What is the official size of a football pitch?",
                answer1 = "100-110 m dlouhé, 64-75 m široké",
                answer1EN = "100-110 m long, 64-75 m wide",
                answer2 = "90-100 m dlouhé, 50-60 m široké",
                answer2EN = "90-100 m long, 50-60 m wide",
                answer3 = "110-120 m dlouhé, 80-90 m široké",
                answer3EN = "110-120 m long, 80-90 m wide",
                answer4 = "80-90 m dlouhé, 60-70 m široké",
                answer4EN = "80-90 m long, 60-70 m wide",
                rightAnswer = 1
            ),
            Question(
                questionText = "Jaký je počet hráčů na hřišti včetně brankáře?",
                questionTextEN = "How many players are on the field including the goalkeeper?",
                answer1 = "10",
                answer1EN = "10",
                answer2 = "11",
                answer2EN = "11",
                answer3 = "12",
                answer3EN = "12",
                answer4 = "9",
                answer4EN = "9",
                rightAnswer = 2
            ),
            Question(
                questionText = "Jaký je nejstarší fotbalový klub na světě?",
                questionTextEN = "What is the oldest football club in the world?",
                answer1 = "Sheffield FC",
                answer1EN = "Sheffield FC",
                answer2 = "Real Madrid",
                answer2EN = "Real Madrid",
                answer3 = "Manchester United",
                answer3EN = "Manchester United",
                answer4 = "Barcelona",
                answer4EN = "Barcelona",
                rightAnswer = 1
            ),
            Question(
                questionText = "Kdo je nejlepším střelcem všech dob pro Barcelonu?",
                questionTextEN = "Who is the all-time top scorer for Barcelona?",
                answer1 = "Lionel Messi",
                answer1EN = "Lionel Messi",
                answer2 = "Cristiano Ronaldo",
                answer2EN = "Cristiano Ronaldo",
                answer3 = "Neymar",
                answer3EN = "Neymar",
                answer4 = "Luis Suárez",
                answer4EN = "Luis Suárez",
                rightAnswer = 1
            ),
            Question(
                questionText = "Jaký je maximální počet hráčů na lavičce během zápasu?",
                questionTextEN = "What is the maximum number of players on the bench during a match?",
                answer1 = "7",
                answer1EN = "7",
                answer2 = "5",
                answer2EN = "5",
                answer3 = "11",
                answer3EN = "11",
                answer4 = "3",
                answer4EN = "3",
                rightAnswer = 1
            ),
            Question(
                questionText = "Co je to ofsajd?",
                questionTextEN = "What is an offside?",
                answer1 = "Když je hráč v nelegální pozici bližší k brance než poslední obránce",
                answer1EN = "When a player is illegally closer to the goal than the last defender",
                answer2 = "Faul",
                answer2EN = "Foul",
                answer3 = "Gól",
                answer3EN = "Goal",
                answer4 = "Aut",
                answer4EN = "Throw-in",
                rightAnswer = 1
            ),
            Question(
                questionText = "Kdy je penalty?",
                questionTextEN = "When is a penalty awarded?",
                answer1 = "Při faulu v pokutovém území",
                answer1EN = "When a foul occurs in the penalty area",
                answer2 = "Při ofsajdu",
                answer2EN = "For offside",
                answer3 = "Při autu",
                answer3EN = "For throw-in",
                answer4 = "Při roh",
                answer4EN = "For corner kick",
                rightAnswer = 1
            ),
            Question(
                questionText = "Co znamená červená karta?",
                questionTextEN = "What does a red card mean?",
                answer1 = "Vyloučení hráče ze zápasu",
                answer1EN = "Player sent off from the game",
                answer2 = "Varování",
                answer2EN = "Warning",
                answer3 = "Náhradník",
                answer3EN = "Substitute",
                answer4 = "Penalty",
                answer4EN = "Penalty",
                rightAnswer = 1
            ),
            Question(
                questionText = "Jaký je maximální počet gólů během penalty shootout?",
                questionTextEN = "What is the maximum number of goals during a penalty shootout?",
                answer1 = "5",
                answer1EN = "5",
                answer2 = "3",
                answer2EN = "3",
                answer3 = "10",
                answer3EN = "10",
                answer4 = "7",
                answer4EN = "7",
                rightAnswer = 1
            ),
            Question(
                questionText = "Kdy byl založen UEFA?",
                questionTextEN = "When was UEFA founded?",
                answer1 = "1954",
                answer1EN = "1954",
                answer2 = "1960",
                answer2EN = "1960",
                answer3 = "1945",
                answer3EN = "1945",
                answer4 = "1970",
                answer4EN = "1970",
                rightAnswer = 1
            ),
            Question(
                questionText = "Který hráč je známý jako \"The King of Football\"?",
                questionTextEN = "Which player is known as \"The King of Football\"?",
                answer1 = "Pelé",
                answer1EN = "Pelé",
                answer2 = "Diego Maradona",
                answer2EN = "Diego Maradona",
                answer3 = "Lionel Messi",
                answer3EN = "Lionel Messi",
                answer4 = "Cristiano Ronaldo",
                answer4EN = "Cristiano Ronaldo",
                rightAnswer = 1
            ),
            Question(
                questionText = "Který tým vyhrál nejvíce Mistrovství světa FIFA?",
                questionTextEN = "Which team has won the most FIFA World Cups?",
                answer1 = "Brazílie",
                answer1EN = "Brazil",
                answer2 = "Německo",
                answer2EN = "Germany",
                answer3 = "Itálie",
                answer3EN = "Italy",
                answer4 = "Argentina",
                answer4EN = "Argentina",
                rightAnswer = 1
            ),
            Question(
                questionText = "Co je to \"corner kick\"?",
                questionTextEN = "What is a \"corner kick\"?",
                answer1 = "Rohový kop",
                answer1EN = "A kick from the corner of the field",
                answer2 = "Vhazování",
                answer2EN = "Throw-in",
                answer3 = "Aut",
                answer3EN = "Goal kick",
                answer4 = "Faul",
                answer4EN = "Foul",
                rightAnswer = 1
            ),
            Question(
                questionText = "Jak se jmenuje nejvyšší fotbalová soutěž v Anglii?",
                questionTextEN = "What is the name of the top football league in England?",
                answer1 = "Premier League",
                answer1EN = "Premier League",
                answer2 = "La Liga",
                answer2EN = "La Liga",
                answer3 = "Serie A",
                answer3EN = "Serie A",
                answer4 = "Bundesliga",
                answer4EN = "Bundesliga",
                rightAnswer = 1
            )
        )

    }


}