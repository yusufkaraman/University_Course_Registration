# Üniversite Ders Kayıt Sistemi - Rapor

Yusuf Karaman - s240444408

## Task 1: Öğrenci Listesi (Linked List)

**Big O'lar ne?**

`addStudent` O(1). Çünkü listeyi gezmiyoruz, direkt sona yani taile gidiyoruz. Listede 5 öğrenci de olsa 5000 öğrenci de olsa aynı sayıda adım var. Tail tutmasaydık her eklemede baştan sona yürümemiz gerekirdi, o zaman O(n) olurdu.

`removeStudent` O(n). Öğrenciyi idsinden arıyoruz ve headden başlayıp sırayla bakıyoruz. En kötü durumda öğrenci en sondadır ya da listede hiç yoktur, o zaman bütün listeyi gezeriz. Bulduktan sonra silmek kolay: önceki node'u sonraki node'a bağlıyoruz. Liste tek yönlü olduğu için geri dönemiyoruz, bu yüzden önceki node'u `previous` ile aklımızda tutuyoruz.

`findStudent` da O(n). Bu da listenin başından itibaren sırayla gezer. Aradığımız öğrenci en baştaysa tek adımda bulur, bu da en iyi durum, yani O(1).

**Linked list neden işe yarıyor?**

Üniversitede öğrenci sürekli gelir ve gider. Array kullansaydık boyutu sabit olurdu, dolunca daha büyük bir array açıp hepsini kopyalamamız gerekirdi. Ortadan birini silince de arkasındakileri birer birer kaydırırdık. Linked listte kimse kaymaz, sadece bağlantı değişir. Liste de öğrenci geldikçe büyür, boşuna yer ayırmayız.

Kötü yanı da var: direkt 50. öğrenciye gidemeyiz, baştan yürümemiz gerekir. Her node ayrıca sonrakinin adresini tuttuğu için biraz fazla yer kaplar. Sistemde çok arama yapılsaydı hash table daha iyi olurdu.

Testte 5 öğrenci ekledim, birini idsinden sildim, birini aradım ve son listeyi yazdırdım.

## Task 2: Ders Kayıt Sırası (Queue)

**Queue neden uygun?**

Ders kaydı adil olmalı, önce gelen önce işlem görmeli. Queue zaten böyle çalışır, FIFO yani First In First Out. Market kasasındaki sıra gibi düşünebiliriz. Yeni gelen istek sona yani reare eklenir, işlem baştan yani frontdan yapılır. Kimse kimsenin önüne geçemez.

Testte 8 istek ekledim ve 3 tanesini işledim. İlk gelen 3 istek ilk çıktı. Kalan 5 istek de sırasını korudu.

Hem frontu hem reari tuttuğum için `enqueue` ve `dequeue` O(1). Sırayı gezmeye gerek yok. `size` da O(1), çünkü her eklemede sayıyı 1 arttırıyorum, her çıkarmada 1 azaltıyorum, yani tek tek saymıyorum. `printQueue` ise hepsini gezdiği için O(n). Dikkat ettiğim bir şey de şu: son istek de çıkınca reari null yapıyorum, yoksa rear çıkmış bir node'u göstermeye devam ederdi.

**Stack kullansaydık ne olurdu?**

Stack LIFO çalışır, yani en son gelen ilk çıkar. O zaman en son başvuran öğrenci en önce kayıt olurdu. İlk dakikada başvuran öğrenci ise en altta kalırdı. Yeni istek geldikçe hep beklerdi, belki sıra ona hiç gelmezdi. Buna starvation deniyor.

Kontenjanı az olan derslerde bu büyük sorun olurdu. Son gelenler yerleri kapardı, erken başvuran ise dersi dolu bulurdu. Benim testimde stack olsaydı en son gelen 3 istek önce işlenirdi, bu da adil olmazdı. Ayrıca öğrenci ne kadar bekleyeceğini de tahmin edemezdi.

## Task 3: Ders Bırakma Kayıtları (Stack)

**Stack neden uygun?**

Bir öğrenci dersi yanlışlıkla droplarsa geri almak istediği şey genelde en son yaptığı işlemdir. Stack LIFO çalışır, yani Last In First Out. En son eklenen kayıt hep en üsttedir ve ona direkt ulaşırız. Bilgisayardaki Ctrl + Z de aynı mantık. Üst üste dizilmiş tabaklar gibi de düşünebiliriz, en son koyduğumuz tabağı ilk alırız.

Testte 5 drop kaydı ekledim ve 2 kere pop yaptım. En son eklenen kayıt ilk çıktı, sonra ondan bir önceki çıktı. Yani ekleme sırasının tersi oldu. Sonra `peek` ile en üsttekine baktım, kayıt yerinde kaldı. `pop` ile `peek` arasındaki fark bu: pop çıkarır, peek sadece gösterir.

Ekleme de çıkarma da sadece topdan yapılıyor. Bu yüzden `push`, `pop` ve `peek` O(1), listeyi gezmiyoruz. `printStack` topdan bottoma kadar gezdiği için O(n). Stack boşken pop ya da peek yaparsak hata vermez, null döner.

**Queue kullansaydık ne olurdu?**

Queue en eski kaydı önce verirdi. Mesela öğrenci bir dakika önce dersi bıraktı ve geri istiyor. Sistem ona dönemin ilk bırakılan dersini verirdi, o da büyük ihtimalle başka bir öğrencinin dersi olurdu. En son kayda ulaşmak için önündeki bütün kayıtları çıkarmak gerekirdi. Bu O(n) olurdu ve kayıtların sırası da bozulurdu.

Drop kayıtlarını geliş sırasıyla işlemek isteseydik queue doğru olurdu. Ama biz geri almak istiyoruz, o yüzden stack kullandım.

## Task 4: Hepsi Bir Arada (UniversitySystem)

**Parçalar birlikte nasıl çalışıyor?**

`UniversitySystem` classında bir öğrenci listesi, bir istek sırası, bir de drop stacki var. Bir isteği işlerken önce queue'dan sıradaki isteği alıyorum, sonra bu öğrenci listede var mı diye idsinden bakıyorum. Varsa APPROVED, yoksa REJECTED yazıyor. Testte 5 istek ekledim ve 4 tanesini işledim. Birinin idsi 999, böyle bir öğrenci yok, o yüzden reddedildi. Diğer 3 istek onaylandı, 1 istek de sırada kaldı.

Öğrenci eklerken aynı id var mı diye de bakıyorum, çünkü id unique olmalı. Bu kontrol listeyi gezdiği için sistemde öğrenci eklemek O(n) oluyor.

Ekstra özellik olarak `undoLastDrop` yazdım. Yanlışlıkla bırakılan son dersi stackten poplar ve yeni istek olarak queue'nun sonuna koyar. Öğrenci tekrar sıraya girdiği için kimsenin hakkı yenmez.

**Neden insertion sort seçtim?**

Linked list ile iyi uyuşuyor. Elimizdeki iskambil kağıtlarını dizmek gibi, her öğrenciyi alıp doğru yere sokuyoruz. Arrayde araya eklemek için diğerlerini kaydırmak gerekir, linked listte sadece iki bağlantı değişir. Kodu kısa ve 10 öğrenci için fazlasıyla yeterli.

Bir de stable, yani GPA'sı eşit olan öğrencilerin sırası değişmez. Testte GPA'sı 3.4 olan iki öğrenci var, listeye önce eklenen yine önde kaldı. Ayrıca yeni liste kurduğum için eski liste ve sırası kaybolmuyor.

**Time complexity'si ne?**

En kötü durum O(n²). Her öğrenci için yeni listede baştan yürüyoruz. Toplam karşılaştırma en fazla 1 + 2 + ... + (n-1), yani n(n-1)/2. 10 öğrenci için bu 45 eder. Benim kodumda en kötü durum, listenin zaten büyükten küçüğe dizili gelmesi, çünkü herkes sona kadar yürür. Ortalama durum da O(n²).

En iyi durum O(n). Liste küçükten büyüğe gelirse her öğrenci direkt başa girer, yürümeye gerek kalmaz. Yeni liste kurduğum için ekstra yer de O(n).

Bubble sort da seçebilirdim, onun da en kötü durumu O(n²). Ama bubble sort yan yana duranları tekrar tekrar karşılaştırıp yer değiştirir. Insertion sortta ise her öğrenci bir kere alınır ve direkt doğru yerine konur, linked list için bana daha mantıklı geldi. Öğrenci sayısı 2 katına çıkarsa iş yaklaşık 4 katına çıkar, küçük listede bu fark edilmez.

Binlerce öğrenci olsaydı merge sort seçerdim, çünkü o her durumda O(n log n).
