package characters

fun main() {
    // Тестируем NPC
    val blacksmith = NPC(name = "Кузнец Ульфрик", hasQuest = true)
    println(blacksmith.giveQuest())
    blacksmith.trade()

    // Тестируем Boss
    val dragon = Boss(
        name = "Алдуин",
        hp = 500,
        element = "Огонь",
        phaseCount = 4,
        isFinalBoss = true
    )
    dragon.startPhase(phaseNumber = 2)
    println(dragon.dropLoot())
    dragon.takeDamage(amount = 150)

    // Демонстрация upcast/downcast
    println("\n=== Демонстрация приведения типов ===")
    val enemy: GameCharacter = Enemy(name = "Джин", hp = 100)
    val hero: GameCharacter = Hero(name = "Наруто")
    val npc: GameCharacter = NPC(name = "Торговец")

    // Downcasting для вызова специфичных методов
    (enemy as Enemy).takeDamage(amount = 20)
    // Smart cast - дополнительное приведение не требуется
    enemy.takeDamage(amount = 30)

    println("Имя врага: ${enemy.name}")
    println("Уровень угрозы: ${enemy.getThreatLevel()}")
}