package org.example


fun <T> Ebook(fragmente: Collection<T>)
{
    var text=fragmente.joinToString("\n")

    //eliminarea numelui capitolului
    val capitol=Regex("(?i)\\bcapitolul\\s+\\w+\\b")
    text=text.replace(capitol, "\n")

    //eliminarea numarului de pagina
    val NrPagina=Regex("\\s+\\d+\\s+")
    text=text.replace(NrPagina, "\n")

    //inlocuirea caracterelor vechi cu cele noi
    text=text.replace("\u015F", "\u0219")
        .replace("\u015E", "\u0218")
        .replace("\u0163", "\u021B")
        .replace("\u0162", "\u021A")

    //eliminarea spatiilor multiple
    val Spatii=Regex(" +")
    text=text.replace(Spatii, " ")

    //eliminarea salturilor la linie noua multiple
    val Salturi=Regex("\\n+")
    text=text.replace(Salturi, "\n")

    println(text)

}
fun main(args: Array<String>) {
    val paginiEbook = listOf(
        "Capitolul 1",
        "\n Acesta este un text cu diacritice vechi: peştii înoată, iar băieţii aleargă.    ",
        "\n\n\n",
        "      45      ",
        "\n\n",
        "Aici continua povestea. Liniile si \n\n\n\n\n spatiile    se vor curata.",
        "Capitolul 2",
        "Sfarsit.")
    Ebook(paginiEbook)
}

