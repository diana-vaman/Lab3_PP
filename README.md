# Lab3_PP
Problema 1

Programul proceseaza fluxul de stiri de tip RSS feed, mai exact pe cel de la CNN.
RSSItem este un ADT secundar care reprezinta o singura stire si memoreaza titlul, link-ul si descrierea. 
RSSFeed este un ADT principal care reprezinta titlul, link-ul, descrierea, data publicarii si toate stirile existente(o lista de RSSItem). 
Am obtinut fisierul RSS de pe internet, apoi am extras din el informatiile utile. Am extras titlul, link-ul, descrierea si data publicarii.
Deoarece .first() poate returna o valoare nula, am folosit "?" care permite existenta unui null. 
In caz ca este null, am specificat asta dand un mesaj de "Fara ...", in functie de ce nu exista. 
Am selectat toate elementele de tip stire si le am stocat in itemElements. 
Apoi am creat o lista de tip mutable, aceasta fiind editabila, pentru a putea adauga in ea fiecare stire.
Pentru fiecare stire am selectat doar textul din titlu, link si descriere si le am adaugat in lista. 
Am creat un rssFeed care sa stocheze toate informatiile cerute si furnizate anterior, iar apoi am afisat titlul si link-ul pentru fiecare stire gasita. 


Problema 2

Am realizat un program care editeaza paginile unei carti pentru a fi mai organizata.
Am folosit colectiile in cadrul functiei principale in prototip si a fost utilizata pentru a putea prelua tot tot textul ebook-ului.
De asemenea, le am folosit si in main la listOf pentru a crea o colectie imutable de tip lista.
Am folosit genericele in cadrul functiei pentru flexibilitate(<T>). Aceasta poate primi orice colectie de date.
In functie se prelucreaza fragmentele date in main pentru a verifica daca toate functionalitatile sunt indeplinite. 
In prima instanta toate fragmentele sunt transformate intr un singur String pentru a fi mai usor de manipulat.

Must have
Pentru a implementa eliminarea spatiilor am folosit un Regex care cauta mai multe spatii " +". 
Pentru eliminarea salturilor la linie noua multiple am folosit in Regex care cauta mai multe salturi "\\n+".
Pentru eliminarea numarului de pagina am folosit un Regex care cauta mai multe spatii albe"\\s+", apoi cifre"\\d+", iar apoi spatii albe "\\s+". 
Toate acestea se inlocuiesc cu linie noua sau spatii dupa caz.

Nice to have
Pentru a implementarea eliminarii  am folosit un Regex. "\\b" este folosit pentru delimitarea a ceea ce se cauta. 
Am avut nevoie de secventa "capilolul", fie ea cu numere mari sau mici,(?i), urmata de caractere albe, 
iar mai apoi fie de litere, fie de cifre"\\w+". Pentru inlocuirea caracterelor vechi cu cele noi am folosit secvenetele unicode corespunzatoare pentru ș si ț,
mare si mic, dar si pentru versiunile vechi ale acestora.


Problema 3
Am facut analiza pentru site-ul "http://mike.tuiasi.ro" pentru a nu se bloca programul.
Am folosit o clasa pentru fiecare nod in care parintele memoreaza o lista de copii. Functia de extragere a linkurilor este responabila pentru a exista o recursivitate de gradul 2. 
Se extrag toate link-urile din nodul parinte si se extrage link-ul absolut(cel complet) si se fac umrtaorele verificari pentru a sti daca este valabil sau nu cerintei:
sa apartina aceluiasi domeniu(sa inceapa la fel), sa fie diferit fata de cel pe care se afla si sa nu contina "#" caci asta ar insemna ca dupa catre aceeasi pagina, dar o alta zona. 
Daca nu a mai fost pus in lista, se creeaza un nou Nod cu valoarea link ului absolut si se adauga in lista, iar apoi se apeleaza recursiv.
Functia de serializare va returna un string cu toate link-urile, de forma parinte:lista de copii. Este parcurs arborele recursiv si sunt adaugate valorile in String.
Aceasta este o metoda generica deoarece este valabila in orice circumstanta, fiind memorat link-ul complet de fiecare data.
Functia de deserializare imparte fisierul pe linii, evitandu-le pe cele goale. In cazul in care nu exista nicio linie inseamna ca arborele care va fi creat este null. 
Creez un map pentru ca asa e cea mai simpla metoda sa tin evidenta, url-ul fiind cheia si nodul fiind valoarea. Pentru fiecare linie delimitez parintele de copii.
Pentru parinte, cu ajutorul functiei getOrput pot sa creez un arbore in caz ca nu exista sau sa mi l returneze pe cel deja existent.
De asemenea, extrag fiecare copil pe rand si folosesc functia getorPut, iar mai apoi ii adaug in arbore. Radacina este primul parinte, asa ca este tratata separat. 
Se returneaza map-ul care contine acel arbore, cu ajuotul valorii din radacina.
