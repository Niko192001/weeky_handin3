package com.example.wh3
import java.time.LocalDateTime

/* Opgave 1
//Write a class: Article
//An article has an author and a title
//Create 5 articles, add them into an ArrayList and print them by overriding the .toString() method
 */
/*
class Article(val author: String, val title: String) {

    //Overskriver toString() metoden for at styre hvordan objektet printes
    override fun toString(): String {
        return "Title: '$author'| Forfatter: $title"
    }
}

fun main() {
    //Opretter arraylisten med 5 artikler
    val articleList = arrayListOf(
        Article("H.C Andersen", "Den lille havfrue"),
        Article("Karen Blixen", "Den Afrikanske farm"),
        Article("Dan Turéll", "Mord i Mørket"),
        Article("Tove Ditlevsen", "Gift"),
        Article("Bjarne Reuter", "Busters Verden")
    )

    println("-----Liste over artikler-----")
    articleList.forEach { article ->
        println(article)
    }
}
 */

/* Opgave 2
//Write a class: RedditPost
//A Redditpost has :

A date of which is has been posted
An author
A balance of upvotes / downvotes A Title
When a new instance of RedditPost is instantiated:
The current date will be generated.
The balance of upvotes and downvotes starts at 1.
The title and author has to be provided by the constructor.
Ensure all attributes are private, but accesible by getters & setters.
Implement functionality such that redditposts can be sorted by upvotes/downvotes
 */
/*
class RedditPost(
    title: String,
    author: String
) : Comparable<RedditPost> {

    //Private felter med getter og setter (kotlin stil)
    //LocalDateTime.now sætter automatisk datoen ved instanciering
    var title: String = title
    var author: String = author
    var postDate = LocalDateTime.now()
        private set // forhindre at datoen ændres udefra efter oprettelse

    // Balancen starter ved 1
    var voteBalance: Int = 1

    /**
     * Implementering af comparable interface
     * Dette gør det muligt at sortere en liste af redditposts direkte
     * Ved at bruge .sorted() og .sort().
     */

    override fun compareTo(other: RedditPost): Int {
        // Sortere efter votebalance (højeste first)
        return other.voteBalance.compareTo(this.voteBalance)
    }

    override fun toString(): String {
        return "[$postDate] $author: $title (Votes: $voteBalance)"
    }
}

fun main() {
    val posts = mutableListOf(
        RedditPost("Lær Kotlin på 5 minutter", "u/KotlinFan"),
        RedditPost("Billeder af min kat", "u/CatLover"),
        RedditPost("Nyheder fra hele Verden", "u/NewsBot")
    )

    //Vi ændrer lidt på stemmerne for at teste sorteringen
    posts[0].voteBalance = 150
    posts[1].voteBalance = 500
    posts[2].voteBalance = 25

    println("----Før sortering-----")
    posts.forEach { println(it) }

    //Da vi har implementeret Comparable kan vi bruge .sort()
    posts.sort()

    println("\n--- Efter sortering(Flest stemmer først)----")
    posts.forEach {println(it) }
}
 */


/* Opgave 3
Write a class: RedditFrontPage
The RedditFrontPage has:
A List of all RedditPosts
A method in RedditFrontPage deletes a RedditPost from the list, by its index number

 */
/*
data class RedditPost(
    val title: String,
    val author: String,
    val upvotes: Int
)

class RedditFrontPage {
    // En liste over alle redditPost
    // Jeg bruger MutableList, så vi kan fjerne elementer fra den.
    val posts: MutableList<RedditPost> = mutableListOf()

    //Metode til at slette et post baseret på dets indeks
    fun deletePostAtIndex(index: Int) {
        // Vi tjekker om indekset er gyldigt for at undgå fejl (IndexOutOfBoundsException)
        if (index in posts.indices) {
            val removedPost = posts.removeAt(index)
            println("Slettede: '${removedPost.title}' ved indeks $index")
        } else {
            println("Fejl: Indeks: $index findes ikke på listen")
        }
    }

    // Hjælpemetode til at tilføje et post (Så vi har har noget at teste med)
    fun addPost(post: RedditPost) {
        posts.add(post)
    }
}

 */


/* Opgave 4
Write a program that takes a list of words as input and prints the frequency of each word.
Hint: Use a MutableMap and research how it works
Copy
val words = listOf("apple", "banana", "apple", "orange", "banana", "apple", "orange", "banana", "apple","banana", "apple", "orange", "banana","banana", "apple", "orange", "apple", "orange", "banana")
 */
/*
fun main() {
    val words = listOf(
        "apple",
        "banana",
        "apple",
        "orange",
        "banana",
        "apple",
        "orange",
        "banana",
        "apple",
        "banana",
        "apple",
        "orange",
        "banana",
        "banana",
        "apple",
        "orange",
        "apple",
        "orange",
        "banana"
    )

    //Vi opretter en mutableMap til at holde styr på frekvensen
    val frekvensMap = mutableMapOf<String, Int>()

    for (ord in words) {
        //Vi tjekker om ordet allerede findes i vores map
        // Hvis det gør, lægger vi 1 til værdien. Hvis ikke, starter vi på 1.
        val nuværendeAntal = frekvensMap[ord] ?: 0
        frekvensMap[ord] = nuværendeAntal + 1
    }
    // Udskriv resultatet
    println("Ordfrekvens")
    frekvensMap.forEach { (words, antal) ->
        println("$words: $antal")
    }
}
 */

/* Opgave 5
Create a product inventory system where each product has a name and a quantity. Implement functions to add products, remove products, and display the current inventory.
 */
/*
class Inventory {
    // Gemmer produktnavn som nøgle og antal som værdi
    private val products = mutableMapOf<String, Int>()

    //Tilføjer et produkt eller øger antallet hvis det allerede findes
    fun addProduct(name: String, quantity: Int) {
        if (quantity < 0) return println("Fejl: Antal kan ikke være negativt")
        products[name] = products.getOrDefault(name, 0) + quantity
        println("Tilføjet: $quantity stk. $name.")
    }

    //Fjerner et antal fra et produkt
    fun removeProduct(name: String, quantity: Int) {
        val currentStock = products.getOrDefault(name, 0)
        when {
            !products.containsKey(name) -> println("Fejl: $name findes ikke på lageret")
            quantity > currentStock -> println("Fejl: Ikke nok $name på lager(Lager: $currentStock).")
            else -> {
                products[name] = currentStock - quantity
                if (products[name] == 0) products.remove(name)
                println("Fjernet: $quantity stk. $name.")
            }
        }
    }

    //Viser den aktuelle lagerstatus
    fun displayInventory() {
        println("\n---- Aktuel Lagerstatus ----")
        if (products.isEmpty()) {
            println("Lageret er tomt.")
        } else {
            products.forEach { (name, qty) -> println("-$name: $qty stk.") }
        }
        println("--------------------\n")
    }
}

fun main(){
    val myInventory = Inventory()

    myInventory.addProduct("Kaffe", 10)
    myInventory.addProduct("Mælk", 5)
    myInventory.displayInventory()

    myInventory.removeProduct("Kaffe", 3)
    myInventory.displayInventory()
   
}
 */


/* Opgave 6
The following code has been generated by AI. But there are some things that can be improved. Improve the following code
open class Vehicle(
    var brand: String,
    var speed: Int
) {
    fun accelerate() {
        speed += 10
        println("$brand speeds up to $speed km/h")
    }

    open fun honk() {
        println("Beep!")
    }
}

class Car(
    brand: String,
    speed: Int,
    var fuelLevel: Int
) : Vehicle(brand, speed) {

    override fun honk() {
        println("$brand goes: HONK HONK!")
    }
}

class Bike(
    brand: String,
    speed: Int,
    var bellSound: String
) : Vehicle(brand, speed) {
}


// ------------ Manager ---------------

class TrafficManager {

    val vehicles: MutableList<Vehicle> = mutableListOf()

    fun register(vehicle: Vehicle) {
        vehicles.add(vehicle)
    }

    fun updateTraffic() {
        for (v in vehicles) {
            v.accelerate()

            if (v is Car) {
                v.fuelLevel -= 5
                println("${v.brand} fuel left: ${v.fuelLevel}")
            }

            if (v is Bike) {
                println("${v.brand} rings the bell: ${v.bellSound}")
            }

            if (v.speed > 120) {
                println("${v.brand} is going too fast!")
            }
        }
    }
}


// --------------- App -----------------

fun main() {
    val manager = TrafficManager()
    manager.register(Car("Toyota", 50, fuelLevel = 80))
    manager.register(Bike("Giant", 20, bellSound = "Ring ring!"))

    manager.updateTraffic()
}
 */
/*
// --------- Base class ---------
abstract class Vehicle(
    val brand: String,
    var speed: Int
) {
    fun accelerate() {
        speed += accelerationStep()
        println("$brand speeds up to $speed km/h")
    }

    open fun honk() {
        println("Beep!")
    }

    open fun onTrafficUpdate() {
        // Default: Gør ikke noget
    }

    protected open fun accelerationStep(): Int = 10
}

// ------------Vehicle types -------------
class Car(
    brand: String,
    speed: Int,
    var fuelLevel: Int
) : Vehicle(brand, speed) {

    override fun honk() {
        println("$brand goes: Honk Honk!!")
    }

    override fun onTrafficUpdate() {
        fuelLevel -= 5
        println("$brand fuel left: $fuelLevel")
    }
}

class Bike(
    brand: String,
    speed: Int,
    private val bellSound: String
) : Vehicle(brand, speed) {

    override fun honk() {
        println("$brand rings the bell: $bellSound")
    }

    override fun accelerationStep(): Int = 5

}

//----------- Manager ---------------
class TrafficManager {
    private val vehicles = mutableListOf<Vehicle>()

    fun register(vehicle: Vehicle) {
        vehicles += vehicle
    }

    fun updateTraffic() {
        for (v in vehicles) {
            v.accelerate()
            v.onTrafficUpdate()

            if (v.speed > 120) {
                println("${v.brand} is going too fast!")
            }
        }
    }
}
// ---------- APP -----------
fun main(){
    val manager = TrafficManager()
    manager.register(Car("Toyota", 50, fuelLevel = 80))
    manager.register(Bike("Giant",20, bellSound = "Ring ring!"))

    manager.updateTraffic()

}
 */



