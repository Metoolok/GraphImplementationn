🚍 Adana Journey Planner
Bu proje, Adana şehir içi otobüs ağını modelleyen ve duraklar arasında en uygun rotayı hesaplayan bir yönlendirilmiş ağırlıklı çizge (directed weighted graph) uygulamasıdır.

🛠️ Teknik Özellikler

Veri Yapısı: Duraklar arası bağlantılar Adjacency List (Komşuluk Listesi) yapısında tutulmaktadır.


Algoritma: En kısa yol hesabı için Dijkstra Algoritması sıfırdan implement edilmiştir.


Kriterler: Kullanıcı "en az durak" veya "en kısa mesafe" seçeneklerine göre sorgu yapabilir.

📂 Dosya Yapısı
Proje, ağ yapısını kurmak için şu dosyaları okur:

Stop.txt: Durak bilgileri.

Line.txt: Otobüs hattı bilgileri.

Trip.txt: Hatların durak sıralaması.

Distance.txt: Duraklar arası mesafeler (kenar ağırlıkları).

🚀 Çalıştırma ve Örnek Çıktı
Program konsol üzerinden girdi alır ve şu formatta çıktı üretir:


Plaintext

Origin: MerkezPark (2000)
Destination: CukurovaUniversitesi (2004)
Path: 2000(MerkezPark) -> 2001(AtaturkCaddesi) -> 2004(CukurovaUniversitesi)
Total Distance: 1760 meters
Lines Used: 101
Transfers: 0


🚍 Adana Journey Planner
This project is a directed weighted graph application that models the Adana public transportation network and calculates the most efficient routes between stops.

🛠️ Technical Features

Graph Representation: Built using an Adjacency List to store connections between 30 bus stops.


Shortest Path Algorithm: Features a custom Dijkstra's Algorithm implemented from scratch using a priority queue.


Optimization Criteria: Users can find paths based on either the fewest number of stops or the shortest total distance.

📂 Data Input
The system constructs the network by parsing four core text files:


Stop.txt: Information and IDs for each bus stop.

Line.txt: Identifiers and names for bus lines.

Trip.txt: The sequence and direction of stops for each line.

Distance.txt: Distances in meters between consecutive stops (edge weights).

🚀 Usage & Example Output
The program takes user input via the console and produces a clear report:

Plaintext

Origin: MerkezPark (2000)
Destination: CukurovaUniversitesi (2004)
Path: 2000(MerkezPark) -> 2001(AtaturkCaddesi) -> 2004(CukurovaUniversitesi)
Total Distance: 1760 meters
Lines Used: 101
Transfers: 0


