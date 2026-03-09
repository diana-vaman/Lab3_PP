package org.example

import org.jsoup.Jsoup


class Nod(val url: String){
    val copii=mutableListOf<Nod>()
}

fun extrageLinkuri(nod: Nod, domeniu: String,adancime: Int=0 ){
    if(adancime>=2)
        return
    val document = Jsoup.connect(nod.url).get()
    val linkuri=document.select("a[href]")
    for(element in linkuri){
        val linkAbs=element.absUrl("href")
        //link urile care apartin aceluiasi domeniu
        //sunt diferite de cele pe care se afla
        //nu contine # deci nu este catre aceeasi pagina
        if(linkAbs.startsWith(domeniu) && linkAbs!=nod.url
            && !linkAbs.contains("#"))
            //nu se stocheaza aceeasi pagina de mai multe ori
            if(nod.copii.none({it.url==linkAbs}))
            {
                val nodCopil=Nod(linkAbs);
                nod.copii.add(nodCopil)
                extrageLinkuri(nodCopil,domeniu,adancime+1)
            }
    }
}

fun serializare(nod : Nod): String{
    var rezultat=""
    if(nod.copii.isNotEmpty()){
        val copiiString = nod.copii.joinToString(",") { it.url }
        //parintele urmat de copii
        rezultat += "${nod.url}: $copiiString\n"
        for(copil in nod.copii){
            rezultat+=serializare(copil)
        }
    }
    return rezultat
}

fun deserializare(date: String): Nod?{
    //separarea pe linii cu ignorarea liniile goale
    val linii= date.lines().filter { it.isNotBlank() }
    if(linii.isEmpty())
        return null
    //url-cheia, valoarea-nodul
    val harta=mutableMapOf<String,Nod>()
    for (line in linii)
    {
        val parti=line.split("': '")
        if(parti.size == 2)
        {
            val urlParinte=parti[0].trim()
            val urlCopii=parti[1].trim()
            val parinte=harta.getOrPut(urlParinte) { Nod(urlParinte) }
            val linkuriC= urlCopii.split(",").filter{it.isNotBlank()}
            for(urlCopil in linkuriC)
            {
                    val copil = harta.getOrPut(urlCopil) { Nod(urlCopil) }
                    parinte.copii.add(copil)
            }

        }
    }
    //radacina este primul parinte
    val urlRadacina=linii.first().split("': '")[0].trim()
    return harta[urlRadacina]
}
fun main(args: Array<String>) {
    val test="http://mike.tuiasi.ro"
    val radacina=Nod(test)
    extrageLinkuri(radacina,test)

    val arbore =serializare(radacina)
    println("Arborele ca text:")
    println(arbore)

    val arboreNou=deserializare(arbore)
    if(arboreNou!=null)
    {
        println("Arborele a fost refăcut în memorie!")
        println("Rădăcina este: ${arboreNou.url}")
        println("Rădăcina are ${arboreNou.copii.size} sub-linkuri sub ea.")
    }
    else
    {
        println("Arborele este null")
    }
}

