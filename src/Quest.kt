enum class QuestType {
    EXPLORE,
    COMBAT,
    DELIVERY
}

class Quest(
    val title: String,
    val description: String,
    val type: QuestType
) {
    fun describe() {
        println("квест: $title")
        println("описание: $description")
        println("тип: $type")
    }

    fun printInfo() {
        println("квест \"$title\" типа $type")
    }
}