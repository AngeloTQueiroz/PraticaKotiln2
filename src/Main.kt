import kotlin.random.Random

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun DigitarValor(): Int {
    var numeroDigitado = readLine()
    var numeroD = numeroDigitado?.toInt()

    while (numeroD == null || numeroD !in 1..100 ){
        println("Valor invalido. Digite novamente!")
        println("Digite um numero de 1 a 100")
        numeroDigitado = readLine()
        numeroD = numeroDigitado?.toInt()

    }

    return numeroD
}

fun solicitarUsario(): String? {
    println("Digite seu nome de usuario")
    var user = readLine()?.trim() ?: ""

    while (user.isBlank()){
        println("Nome invalido, digite novamente")
        user = readLine()?.trim() ?: ""

    }
//    solicitarSenha()
    return user
}
fun solicitarSenha(): String{
    println("Digite sua senha")
    var senha = readLine()?.trim() ?: ""

    if (senha.isBlank()){
        println("Nome invalido, digite novamente")
        senha = readLine()?.trim() ?: ""
    }
    return senha

}

fun validarCad(nome: String?, senha: String): Boolean{
    var validado = true
    var tentativas: Int = 3
//    println("para validação, digite novamente seu usuario e senha")
//    println("Usuario:")
    var nomev = ""
//    readLine().toString()
//    println("Senha:")
    var senhav = ""
//    readLine().toString()

    var indice = 0
    while (indice != 1){

        println("DIGITE NOVAMENTE SEU USUARIO E SENHA PARA CONCLUIR O CADASTRO")
        println("--------------------------------------------------------------------------------------")


        println("Usuario:")
        nomev = readLine().toString()
        println("Senha:")
        senhav = readLine().toString()

    if ((nomev != nome ||senhav != senha) && tentativas > 0 ){
        tentativas --
    println("Usuario / senha errados, voce só tem mais $tentativas tentativa/s!")
    }
    else if (tentativas == 0){
        println("USUARIO BLOQUADO, PROGRAMA ENCERRADO")
        validado = false
        return validado
    }
    else
    {
        println("Cadastro realizado")
        indice = 1
    }
    }


    return validado

}


fun main() {

    // exercicio 1
    // numeros pares de 0 a 100
    var numero = 0

    while(numero <= 100){
        println(numero)
        numero += 2
    }

    println("--------------------------------------------------------------------------------------")
    println("--------------------------------------------------------------------------------------")
    println("--------------------------------------------------------------------------------------")

    // exercicio 2
    println("ESTE É UM JOGO DE ADIVINHAR O NUMERO ALEATORIO")
    println("Digite um numero de 1 a 100")


    val numeroR = Random.nextInt(0,101)

    var indice = 0
    var tentativas = 0

    while (indice != 1) {
        var valorDigitado = DigitarValor()
        println(numeroR)
        if (valorDigitado == numeroR) {
            tentativas ++
            println("Parabens vc acertou com $tentativas tentativa/s!")
            println("vamos pra proxima!")
            indice = 1
        } else {
            println("Tente novamente")
            tentativas ++
            println("tentativa numero $tentativas")
            indice = 0
        }
    }

    println("--------------------------------------------------------------------------------------")
    println("--------------------------------------------------------------------------------------")
    println("--------------------------------------------------------------------------------------")

    println("---CADASTRO DE USUARIO---")

    var user: String? = solicitarUsario()
    var senha = solicitarSenha()

    validarCad(user,senha)


//    var numeroDigitado = readLine()
//    var numeroD = numeroDigitado?.toInt()
//
//    while (numeroD == null || numeroD !in 1..100 ){
//        println("Valor invalido. Digite novamente!")
//        println("Digite um numero de 1 a 100")
//         numeroDigitado = readLine()
//         numeroD = numeroDigitado?.toInt()
//
//    }
//    val numeroR = Random.nextInt(0,101)
//
//    print(numeroD)

}