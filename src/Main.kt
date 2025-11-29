fun main() {
    // задание 1
    val quest1 = Quest("исследовать лес", "найти древний артефакт в лесу", QuestType.EXPLORE)
    val quest2 = Quest("убить дракона", "победить дракона в горах", QuestType.COMBAT)
    val quest3 = Quest("доставить посылку", "доставить посылку в соседний город", QuestType.DELIVERY)
    val quest4 = Quest("исследовать пещеру", "исследовать загадочную пещеру", QuestType.EXPLORE)

    val quests = listOf(quest1, quest2, quest3, quest4)

    for (quest in quests) {
        quest.describe()
        quest.printInfo()
        println()
    }

    fun printExploreQuests(quests: List<Quest>) {
        println("квесты типа EXPLORE:")
        for (quest in quests) {
            if (quest.type == QuestType.EXPLORE) {
                println("- ${quest.title}")
            }
        }
    }
    printExploreQuests(quests)

    // задание 2
    val trader = Trader()

    trader.addQuest(Quest("исследовать лес", "найти древний артефакт в лесу", QuestType.EXPLORE))
    trader.addQuest(Quest("убить дракона", "победить дракона в горах", QuestType.COMBAT))
    trader.start()
}