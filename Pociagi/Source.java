//Dmytro Dombrovskyi - nr 3
import java.util.Scanner;
//Idea rozwiazania: efektywnie przeprowadzilem symulacje operacji na pociagach, wszystkie poza Display oraz Trains
// (ktore maja zlozonosc n, gdzie n -
// ilosc wagonow pociagu i ilosc pociagow odpowiednio, bo petle w tych operacjach biegnia przez wagony pociagu i przez pociagi
// odpowiednia)
// uzywaja jak najmniej pamieci i dzialaja w czasie O(1)

//Klasy danych

//Node wagonu
class NodeCarriage {
	public NodeCarriage prev; //referencja do poprzedniego wagonu w liscie
	public NodeCarriage next; //referencja do nastepnego wagonu w liscie
	public String name; //nazwa wagonu

	public NodeCarriage(String name){ //konstruktor wagonu o nazwie name
		this.name=name;
	} //konstruktor wagonu o nazwie name
}

//Node pociagu
class NodeTrain {
	public NodeCarriage first; //referencja first wskazuje pierwszy element listy dla reprezentacji listy wagonow danego pociagu
	public NodeTrain next; //referencja do nastepnego pociagu
	public String name; //nazwa pociagu

	NodeTrain(String name,String car){ //konstruktor pociagu o nazwie name z jednym wagonem o nazwie car
		this.first=new NodeCarriage(car); //tworzenie wagonu
		this.name=name; //ustawienie nazwy pociagu
		this.first.prev=this.first;
		this.first.next=this.first;
	}
	//zamiana next z prev w tym wagonie
	public void swap(NodeCarriage cur_carriage) {
		NodeCarriage temp=cur_carriage.prev; //pomocniczy tymczasowy wagon
		cur_carriage.prev=cur_carriage.next;
		cur_carriage.next=temp;
	}
	//funkcja zwracajaca liste wagonow pociagu o nazwie list_train poczawszy od pierwszego wagonu
	public String display(ListTrain list_train) {
		StringBuilder s = new StringBuilder(); //w wyniku lista wagonow pociagu o nazwie list_train poczawszy od pierwszego wagonu
		s.append(name).append(":");
		NodeTrain cur_train=list_train.locate(name); //pociag o nazwie name
		NodeCarriage cur_carriage=cur_train.first; //aktualny wagon, teraz to pierwszy wagon pociagu cur_train
		while(true) { //petla przebiegajaca po wagonach
			s.append(" ").append(cur_carriage.name);
			NodeCarriage nextCar=cur_carriage.next; //nastepny wagon po aktualnym wagonie
			if (cur_carriage!=nextCar.prev) swap(nextCar); //jesli pociag jest odwrocony, zamieniamy next z prev w nastepnym wagonie
			cur_carriage=nextCar; //przejscie do nastepnego wagonu
			if (cur_train.first==cur_carriage) break; //warunek stopu: pierwszy wagon pociagu cur_train jest wagonem cur_carriage
		}
		return s.toString();
	}
	//odwraca kolejnosc wagonow w pociagu o nazwie list_train
	public void reverse(ListTrain list_train) {
		NodeTrain cur_train=list_train.locate(name); //pociag o nazwie name
		NodeCarriage Last=cur_train.first.prev; //ostatni wagon pociagu cur_train
		swap(Last); //zamieniamy next z prev w ostatnim wagonie
		swap(cur_train.first); //zamieniamy next z prev w pierwszym wagonie
		cur_train.first=Last; //ustawienie first pociagu na ostatni wagon
	}
}

//pojedyncza lista pociagow
class ListTrain {
	public NodeTrain trains; //refencja trains wskazuje pierwszy element listy dla reprezentacji listy pociagow

	public ListTrain(){ //konstruktor
		this.trains=null;
	} //konstruktor
	//funkcja wyszukujaca pociag w liscie
	public NodeTrain locate(String train) { //szukamy pociag o nazwie train
		NodeTrain cur_train=trains; //aktualny pociag, teraz to pierwszy pociag (na ktory wskazuje trains)
		while (cur_train!=null && !cur_train.name.equals(train)) //petla wykona sie dopoki nie wyjdziemy poza zakres oraz dopoki nie
			// znajdziemy pociag o nazwie train
			cur_train=cur_train.next; //przejscie do nastepnego pociagu
		return cur_train;
	}
	//funkcja usuwajaca pociag z listy
	public void remove(String train_remove) {
		NodeTrain cur_train=trains; //aktualny pociag, teraz to pierwszy pociag (na ktory wskazuje trains)
		if (cur_train.name.equals(train_remove)) { //pociag ktory trzeba usunac jest na poczatku listy
			trains=cur_train.next; //usuwamy jedyny pociag, ustawiajac referencje trains na nastepny pociag
			return;
		}
		while (!cur_train.next.name.equals(train_remove)) //petla wykona sie dopoki nazwa nastepujacego paciagu nie bedzie rowna train_remove
			cur_train=cur_train.next; //przejscie do nastepnego pociagu
		cur_train.next=cur_train.next.next;
	}
	//tworzy nowy pociag o nazwie train z jednym wagonem o nazwie car i wstawia go do listy pociagow
	public void New(String train, String car) {
		NodeTrain temp=trains; //pomocnicza tymczasowa zmienna, przechowujaca pierszy pociag (na ktory wskazuje trains)
		NodeTrain Train=new NodeTrain(train,car); //tworzymy nowy pociag o nazwie train z jednym wagonem o nazwie car
		trains=Train; //pierwszy pociag w liscie to nowy pociag
		Train.next=temp; //ustawienie next nowego pociagu na obiekt temp
	}
	//wstawia wagon o nazwie train na poczatek pociagu o nazwie car
	public void insertFirst(String train, String car) {
		NodeCarriage carriage=new NodeCarriage(car); //tworzymy nowy wagon o nazwie car
		NodeTrain cur_train=locate(train); //pociag o nazwie train
		cur_train.first.prev.next=carriage; //ustawienie next ostatniego wagonu pociagu na obiekt carriage
		carriage.prev=cur_train.first.prev; //ustawienie prev obiektu carriage na ostatni wagon
		cur_train.first.prev=carriage; //ustawienie prev pierwszego wagonu na obiekt carriage
		carriage.next=cur_train.first; //ustawienie next obiektu carriage na pierwszy wagon
		cur_train.first=carriage; //ustawienie pierwszego wagonu na obiekt carriage
	}
	//wstawia wagon o nazwie train na koniec pociagu o nazwie car
	public void insertLast(String train, String car) {
		NodeCarriage carriage=new NodeCarriage(car); //tworzymy nowy wagon o nazwie car
		NodeTrain cur_train=locate(train); //pociag o nazwie train
		carriage.prev=cur_train.first.prev; //przypisanie prev obiektu carriage na ostatni wagon pociagu
		cur_train.first.prev.next=carriage; //przypisanie next ostatniego wagonu na obiekt carriage
		cur_train.first.prev=carriage; //przypisanie prev pierwszego wagonu na obiekt carriage
		carriage.next=cur_train.first; //przypisanie next obiektu carriage na pierwszy wagon
	}
	//funkcja zwracajaca aktualna liste pociagow
	public String trains() {
		NodeTrain cur_train=trains; //aktualny pociag, teraz to pierwszy pociag (na ktory wskazuje trains)
		StringBuilder s=new StringBuilder(); //w wyniku aktualna lista pociagow
		while (cur_train!=null) { //petla przebiegajaca po pociagach
			s.append(cur_train.name).append(" ");
			cur_train=cur_train.next; //przejscie do nastepnego pociagu
		}
		return s.toString();
	}
	//dolacza pociag o nazwie train2 na koniec pociagu o nazwie train1
	public void union(NodeTrain train1, NodeTrain train2) {
		train2.first.prev.next=train1.first; //przypisanie next ostatniego wagonu pociagu o nazwie train2 na pierwszy wagon train1
		train1.first.prev.next=train2.first; //przypisanie next ostatniego wagonu pociagu o nazwie train1 na pierwszy wagon train2
		NodeCarriage temp=train1.first.prev; //pomocnicza tymczasowa zmienna, przechowujaca ostatni wagon pociagu train1
		train1.first.prev=train2.first.prev; //przypisanie prev pierwszego wagonu train1 na ostatni wagon train2
		train2.first.prev=temp; //przypisanie prev pierszego wagonu train2 na wczesniej zapisany ostatni wagon train1
	}
	//usuwa pierwszy wagon z pociagu o nazwie train1
	public void delFirst(NodeTrain train1) {
		NodeCarriage First=train1.first; //pierwszy wagon pociagu o nazwie train1
		if (First!=First.next.prev) First.next.prev=First.next.next; //jesli pierwszy wagon znajduje sie w odwroconym podpociagu,
			// przypisujemy prev nastepnego po piewszym wagonie wagonu na next nastepnego po piewszym wagonie
		train1.first.next.prev=First.prev; //przypisanie prev nastepnego po piewszym wagonie wagonu train1 na ostatni wagon
		train1.first.prev.next=First.next; //przypisanie next ostatniego wagonu train1 na nastepny po pierwszym wagonie
		train1.first=First.next; //przypisanie first train1 na nastepny po pierwszym wagonie
	}
	//usuwa ostatni wagon z pociagu o nazwie train1
	public void delLast(NodeTrain train1) {
		NodeCarriage Last=train1.first.prev; //ostatni wagon pociagu o nazwie train1
		if (Last!=Last.prev.next) Last.prev.prev=Last.prev.next; //jesli ostatni wagon znajduje sie w odwroconym podpociagu,
		// przypisujemy prev poprzedniego przed ostatnim wagonem wagonu na next poprzedniego przed ostatnim wagonem
		train1.first.prev=Last.prev; //przypisanie prev pierwszego wagonu train1 na prev ostatniego wagonu
		train1.first.prev.next=train1.first; //przypisanie next ostatniego wagonu train1 na pierwszy wagon
	}
}

public class Source {

	public static void main(String[] args) {
		int z; //ilosc zestawow danych
		int n; //liczba operacji
		String line; //operacja na pociagach
		Scanner in = new Scanner(System.in); //obiekt 'in'
		z = in.nextInt(); //podanie liczby zestawow
		for (int k = 1; k <= z; k++) { //wykona sie 'z' razy
			ListTrain list_train=new ListTrain();
			n = in.nextInt(); //podanie ilosci operacji
			for (int i = 0; i < n; i++) {
				line = in.next(); //podanie operacji na pociagach
				if (line.equals("New")) {
					String train=in.next(); //nazwa pociagu
					String car=in.next(); //nazwa wagonu
					NodeTrain new_train=list_train.locate(train); //pociag o nazwie train
					if (new_train!=null) { //pociag o nazwie train juz istnieje
						System.out.println("Train "+train+" already exists");
						continue;
					}
					list_train.New(train,car); //wywolanie funkcji operacji New
				}
				else if (line.equals("InsertFirst")) {
					String train=in.next(); //nazwa pociagu
					String car=in.next(); //nazwa wagonu
					NodeTrain new_train=list_train.locate(train); //pociag o nazwie train
					if (new_train==null) { //pociag o nazwie train nie istnieje
						System.out.println("Train "+train+" does not exist");
						continue;
					}
					list_train.insertFirst(train,car); //wywolanie funkcji operacji insertFirst
				}
				else if (line.equals("InsertLast")) {
					String train=in.next(); //nazwa pociagu
					String car=in.next(); //nazwa wagonu
					NodeTrain new_train=list_train.locate(train); //pociag o nazwie train
					if (new_train==null) { //pociag o nazwie train nie istnieje
						System.out.println("Train "+train+" does not exist");
						continue;
					}
					list_train.insertLast(train,car); //wywolanie funkcji operacji insertLast
				}
				else if (line.equals("Display")) {
					String train=in.next(); //nazwa pociagu
					NodeTrain new_train=list_train.locate(train); //pociag o nazwie train
					if (new_train==null) { //pociag o nazwie train nie istnieje
						System.out.println("Train "+train+" does not exist");
						continue;
					}
					System.out.println(new_train.display(list_train)); //wypisanie wagonow pociagu
				}
				else if (line.equals("Trains")) {
					System.out.println(line+": "+list_train.trains()); //wypisanie pociagow
				}
				else if (line.equals("Reverse")) {
					String train=in.next(); //nazwa pociagu
					NodeTrain new_train=list_train.locate(train); //pociag o nazwie train
					if (new_train==null) { //pociag o nazwie train nie istnieje
						System.out.println("Train "+train+" does not exist");
						continue;
					}
					new_train.reverse(list_train); //wywolanie funkcji operacji reverse
				}
				else if (line.equals("Union")) {
					String train1=in.next(); //nazwa pierwszego pociagu
					String train2=in.next(); //nazwa drugiego pociagu
					NodeTrain newTrain1=list_train.locate(train1); //pociag o nazwie train1
					NodeTrain newTrain2=list_train.locate(train2); //pociag o nazwie train2
					if (newTrain1==null) { //pociag o nazwie train1 nie istnieje
						System.out.println("Train " + train1 + " does not exist");
						continue;
					}
					if (newTrain2==null) { //pociag o nazwie train2 nie istnieje
						System.out.println("Train " + train2 + " does not exist");
						continue;
					}
					list_train.union(newTrain1,newTrain2); //wywolanie funkcji operacji union
					list_train.remove(train2); //usuwamy pociag o nazwie train2
				}
				else if (line.equals("DelFirst")) {
					String train1=in.next(); //nazwa pierwszego pociagu
					String train2=in.next(); //nazwa drugiego pociagu
					NodeTrain newTrain1=list_train.locate(train1); //pociag o nazwie train1
					NodeTrain newTrain2=list_train.locate(train2); //pociag o nazwie train2
					if (newTrain1==null) { //pociag o nazwie train1 nie istnieje
						System.out.println("Train "+train1+" does not exist");
						continue;
					}
					if (newTrain2!=null) { //pociag o nazwie train2 juz istnieje
						System.out.println("Train "+train2+" already exists");
						continue;
					}
					list_train.New(train2,newTrain1.first.name); //tworzymy z usunietego wagonu nowy pociag o nazwie train2
					if (newTrain1.first!=newTrain1.first.prev) list_train.delFirst(newTrain1); //jesli pociag ma wiecej niz 1 wagon, to
						// wykonujemy operacje delFirst
					else list_train.remove(train1); //usuwamy pociag o 1 wagonie
				}
				else if (line.equals("DelLast")) {
					String train1=in.next(); //nazwa pierwszego pociagu
					String train2=in.next(); //nazwa drugiego pociagu
					NodeTrain newTrain1=list_train.locate(train1); //pociag o nazwie train1
					NodeTrain newTrain2=list_train.locate(train2); //pociag o nazwie train2
					if (newTrain1==null) { //pociag o nazwie train1 nie istnieje
						System.out.println("Train " + train1 + " does not exist");
						continue;
					}
					if (newTrain2!=null) { //pociag o nazwie train2 juz istnieje
						System.out.println("Train " + train2 + " already exists");
						continue;
					}
					list_train.New(train2,newTrain1.first.prev.name); //tworzymy z usunietego wagonu nowy pociag o nazwie train2
					if (newTrain1.first!=newTrain1.first.prev) list_train.delLast(newTrain1); //jesli pociag ma wiecej niz 1 wagon, to
						// wykonujemy operacje delLast
					else list_train.remove(train1); //usuwamy pociag o 1 wagonie
				}
			}
		}
	}
}
/*
1
19
New T1 W1
InsertFirst T1 W0
InsertLast T1 W2
Display T1
New T2 W4
InsertFirst T2 W5
InsertLast T2 W3
Display T2
Reverse T2
Display T2
Union T1 T2
Display T1
Display T2
DelLast T1 T3
Display T1
Display T3
DelFirst T1 T4
Display T1
Display T4

T1: W0 W1 W2
T2: W5 W4 W3
T2: W3 W4 W5
T1: W0 W1 W2 W3 W4 W5
Train T2 does not exist
T1: W0 W1 W2 W3 W4
T3: W5
T1: W1 W2 W3 W4
T4: W0
 */