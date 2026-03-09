package org.example

import org.jsoup.Jsoup
import org.jsoup.nodes.Document
import org.jsoup.select.Elements


//o singura stire
class RssItem(val title:String, val link:String,val description:String)

//stributele generale si o lista de stiri
class RssFeed(val title:String, val link:String,
              val description: String, val pubDate: String,
              val items: List<RssItem>)

fun main(args: Array<String>) {
    val url="http://rss.cnn.com/rss/edition.rss"
    val document: Document=Jsoup.connect(url).get()

    val feedTitle=document.select("channel>title").first()?.text()?:"Fara titlu"
    val feedLink=document.select("channel>link").first()?.text()?:"Fara link"
    val feedDescription=document.select("channel>description").first()?.text()?:"Fara descriere"
    val feedPubDate=document.select("channel>pubDate").first()?.text()?:"Fara pubDate"
    //cautarea stirilor
    val itemElements: Elements=document.select("item")
    //salvarea stirilor
    val listaStiri=mutableListOf<RssItem>()
    for (elements in itemElements){
        val itemtitle=elements.select("title").text()
        val itemlink=elements.select("link").text()
        val itemdescription=elements.select("description").text()
        listaStiri.add(RssItem(itemtitle,itemlink,itemdescription))
    }
    //construirea ADt ului principal
    val rssFeed= RssFeed(feedTitle,feedLink,feedDescription,feedPubDate,listaStiri)
    //afisarea titlului si a link-ului
    //println(rssFeed.title)
    for(item in rssFeed.items)
    {
        println(item.title)
        println(item.link)
        println()
    }
}

