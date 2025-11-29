import java.util.Scanner

class Trader {
    private val quests: MutableList<Quest> = mutableListOf()
    private val scanner = Scanner(System.`in`)

    fun addQuest(quest: Quest) {
        quests.add(quest)
        println("квест '${quest.title}' добавлен.")
    }

    fun showAvailableQuests() {
        if (quests.isEmpty()) {
            println("нет доступных квестов.")
        } else {
            println("доступные квесты:")
            for ((index, quest) in quests.withIndex()) {
                println("$index: ${quest.title} (${quest.type})")
            }
        }
    }

    fun giveQuest(index: Int): Quest? {
        return if (index in quests.indices) {
            quests[index]
        } else {
            null
        }
    }

    fun removeQuest(index: Int) {
        if (index in quests.indices) {
            val removed = quests.removeAt(index)
            println("ввест '${removed.title}' удалён.")
        } else {
            println("некорректный индекс.")
        }
    }

    fun start() {
        while (true) {
            println("\nМеню:")
            println("1. Добавить квест")
            println("2. Показать все квесты")
            println("3. Взять квест по индексу")
            println("4. Удалить квест по индексу")
            println("5. Выйти")
            print("выберите действие: ")

            when (scanner.nextLine()) {
                "1" -> {
                    println("введите название квеста:")
                    val title = scanner.nextLine()
                    println("введите описание:")
                    val description = scanner.nextLine()
                    println("введите тип квеста (EXPLORE, COMBAT, DELIVERY):")
                    val typeStr = scanner.nextLine().uppercase()
                    val type = try {
                        QuestType.valueOf(typeStr)
                    } catch (e: IllegalArgumentException) {
                        println("некорректный тип")
                        QuestType.EXPLORE
                    }
                    val newQuest = Quest(title, description, type)
                    addQuest(newQuest)
                }
                "2" -> showAvailableQuests()
                "3" -> {
                    println("введите индекс квеста для взятия:")
                    val index = scanner.nextLine().toIntOrNull()
                    if (index != null) {
                        val quest = giveQuest(index)
                        if (quest != null) {
                            println("вы взяли квест: ${quest.title}")
                        } else {
                            println("некорректный индекс.")
                        }
                    } else {
                        println("некорректный ввод.")
                    }
                }
                "4" -> {
                    println("введите индекс квеста для удаления:")
                    val index = scanner.nextLine().toIntOrNull()
                    if (index != null) {
                        removeQuest(index)
                    } else {
                        println("некорректный ввод.")
                    }
                }
                "5" -> {
                    println("выход из меню.")
                    break
                }
                else -> println("некорректный выбор.")
            }
        }
    }
}