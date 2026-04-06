class Dinossauro(val nome: String) {
    private var energia = 100
    private var fome = 0

    fun comer() {
        if (fome > 0) {
            fome -= 20
            if (fome < 0) fome = 0
            energia += 10
            if (energia > 100) energia = 100
            println("$nome devorou uma presa e recuperou energia!")
        } else {
            println("$nome não está com fome agora.")
        }
    }

    fun rugir() {
        energia -= 5
        println("$nome soltou um rugido assustador!")
    }

    fun explorar(x: Int, y: Int) {
        energia -= 10
        fome += 10
        println("$nome explorou a região ($x, $y).")
    }

    fun descansar() {
        energia += 20
        if (energia > 100) energia = 100
        println("$nome descansou e recuperou energia.")
    }

    fun verificarStatus() {
        println("Status de $nome")
        println("Energia: $energia")
        println("Fome: $fome")
    }

    fun passarTempo() {
        fome += 5
        energia -= 2

        if (energia <= 0) {
            println("$nome ficou sem energia e caiu no sono...")
            energia = 20
        }

        if (fome >= 100) {
            println("$nome está MORRENDO de fome! Vá caçar algo!")
            fome = 100
        }
    }
}

fun main() {
    println("Bem vindo ao jurássico simulador")
    println("Digite o nome do seu dinossauro:")

    val nomeDino = readLine() ?: "Rex Devastador"
    val dino = Dinossauro(nomeDino)

    println("\n$nomeDino acorda no meio da floresta jurássica. Boa sorte!")

    while (true) {
        println("\nO que $nomeDino vai fazer?")
        println("1. Comer uma presa")
        println("2. Soltar um rugido")
        println("3. Explorar para o norte")
        println("4. Explorar para o leste")
        println("5. Descansar")
        println("6. Verificar status")
        println("7. Sair")

        val escolha = readLine()?.toIntOrNull()

        if (escolha == null) {
            println("Digite apenas números de 1 a 7.")
            continue
        }

        when (escolha) {
            1 -> dino.comer()
            2 -> dino.rugir()
            3 -> dino.explorar(0, 1)
            4 -> dino.explorar(1, 0)
            5 -> dino.descansar()
            6 -> dino.verificarStatus()
            7 -> {
                println("\n$nomeDino retorna para sua caverna. Até a próxima era!")
                break
            }
            else -> println("Ação inválida.")
        }

        dino.passarTempo()
    }
}