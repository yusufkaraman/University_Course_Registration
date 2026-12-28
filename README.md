Üniversite Ders Kayıt Sistemi

Yusuf Karaman - s240444408

Bu proje CENG201 dersinin Topic 1 ödevi. Üniversitedeki ders kayıt işini küçük bir sistem olarak yazıldı. Linked list, queue, stack ve sıralama algoritması sıfırdan yazıldı, Java'nın hazır LinkedList, Stack ve Queue classları kullanılmadı.

Task 1'de öğrencileri linked listte tutuyoruz. Student classı bir öğrencinin bilgilerini tutar, StudentList classı da öğrenci ekler, siler, bulur ve listeyi yazdırır. Bunu Task1OgrenciListesi ile deniyoruz.

Task 2'de derse kayıt olmak isteyenleri queue ile sıraya koyuyoruz. RegistrationRequest tek bir istek, RegistrationQueue ise bu isteklerin sırası. FIFO çalışır, yani önce gelen önce işlem görür. Bunu Task2KayitSirasi ile deniyoruz.

Task 3'te bırakılan dersleri stackte tutuyoruz. DropRecord tek bir ders bırakma kaydı, DropStack ise bu kayıtların üst üste durduğu yer. LIFO çalışır, yani en son bırakılan ders en üsttedir. Bunu Task3DersBirakma ile deniyoruz.

Task 4'te hepsi UniversitySystem classında birleştirildi. İstek gelince öğrenci listede var mı diye bakar, varsa onaylar, yoksa reddeder. Ayrıca öğrencileri insertion sort ile GPA'ya göre yüksekten düşüğe sıralar. Bunu Task4UniversiteSistemi ile deniyoruz.

Ekstra özellik olarak undoLastDrop metodu yazıldı. Öğrenci dersi yanlışlıkla droplarsa son bırakılan dersi stackten alır ve yeni istek olarak tekrar sıraya koyar.

Çalıştırmak için IntelliJ'de Task1OgrenciListesi, Task2KayitSirasi, Task3DersBirakma ya da Task4UniversiteSistemi dosyasını açıp yeşil run tuşuna basmak yeterli. Diğer classlarda main yok, onlar tek başına çalışmaz.

Demoların çıktıları output klasöründe, analiz sorularının cevapları REPORT.md dosyasında.
