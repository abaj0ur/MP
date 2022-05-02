// Dmytro Dombrovskyi - nr 3
import java.util.Scanner;

//Idea rozwiazania: Zaimplementowalem rozwiazanie problemu pakowania plecaka opisany na wykladzie, to znaczy
//znajdujacy sekwencje elementow, ktorych sumaryczna waga jest rowna pojemnosci plecaka
//(wybrane elementy dokladnie wypelniaja plecak, o ile takie elementy istnieja) na 2 sposoby: rekurencyjnie (bez uzycia petli) i iteracyjnie (wykorzystujac stos i
//symulujac funkcje rekurencyjna)

//klasa parametrow zapisywanych na stosie
class Params {
	//segment danych do funkcji pakowania plecaka
	public int curWeight; //aktualna suma wag elementow mogacych wypelniac plecak
	public int i; //indeks
	public int addr; //adres powrotu
	public Params(int weight, int ind, int ra) { //konstruktor
		curWeight = weight; //ustawienie aktualnej sumy wag elementow mogacych wypelniac plecak
		i = ind; //ustawienie indeksu
		addr = ra; //ustawienie adresu powrotu
	}
}

//stos w reprezentacji tablicowej
class Stack {
	private final int maxSize; //rozmiar tablicy zawierajacej stos
	private final Params[] Tab; //tablica o elementach Params zawierajaca stos
	private int top; //indeks wierzcholku stosu

	public Stack(int n) { //konstruktor
		maxSize = n; //ustawienie rozmiaru tablicy
		Tab = new Params[maxSize]; //tworzenie tablicy dla elementow
		top = -1; //teraz brak elementow
	}

	public void push(Params p) { // umieszczenie elementu na wierzcholku
		Tab[++top] = p;
	} //wstawianie elementa p na stos

	public Params pop() { // pobranie elementu z wierzcholka stosu
		return Tab[top--];
	} //usuniecie elementa ze stosu (i czasami zwracanie go)

	public boolean is_empty() { //sprawdzenie czy stos jest pusty
		return (top==-1);
	} //sprawdzenie czy stos jest pusty
}

public class Source {
	static int[] a; //tablica wag kolejnych elementow
	static int n; //pojemnosc plecaka
	static int k; //liczba elementow mogacych wypelniac plecak
	static int count; //w wyniku licznik elementow dokladnie wypelniajacych plecak i rozmiar resArr
	static int[] resArr; //tablica elementow dokladnie wypelniajacych plecak
	static boolean f; //pomocnicza zmienna logiczna, ktora sprawdza czy znalezlismy elementy dokladnie wypelniajace plecak
	static int max; //aktualna maksymalna suma wag elementow mogacych wypelniac plecak

	public static void main(String[] args) {
		int z; //ilosc zestawow danych
		Scanner in = new Scanner(System.in); //obiekt 'in'
		StringBuilder packedBackpacks=new StringBuilder(); //w wyniku lista plecakow spakowanych rekurencyjnie oraz iteracyjnie
		z = in.nextInt(); //podanie liczby zestawow
		for (int j = 1; j <= z; j++) { //wykona sie 'z' razy
			StringBuilder s=new StringBuilder(); //w wyniku lista elementow dokladnie wypelniajacych plecak rekurencyjnie oraz
			// iteracyjnie
			n = in.nextInt(); //podanie pojemnsci plecaka
			k = in.nextInt(); //podanie ilosci elementow mogacych wypelniac plecak
			a = new int[k]; //tablica odcinkow o wczytanym wymiarze k
			for (int i = 0; i < k; i++) //podajemy tablice
				a[i] = in.nextInt();
			//iniczjalizacja zmiennych
			count=0;
			resArr=new int[k]; //tablica elementow dokladnie wypelniajacych plecak o wczytanym wymiarze k
			f=false;
			max=0;
			s.append("REC: ").append(n).append(" =");
			rec_pakuj(0, 0); //wywolanie rekurencyjnej wersji funkcji pakowania plecaka z poczatkowa aktualna suma wag
			// elementow mogacych wypelniac plecak = 0 oraz z poczatkowym indeksem 0
			for (int i = 0; i<count; i++) //i in [0,count)
				s.append(" ").append(resArr[i]);
			if (max!=n) { //nie da sie dokladnie wypelnic plecak
				packedBackpacks.append("BRAK\n");
				continue;
			}
			//iniczjalizacja zmiennych
			count=0;
			resArr=new int[k]; //tablica elementow dokladnie wypelniajacych plecak o wczytanym wymiarze k
			f=false;
			max=0;
			s.append("\nITER: ").append(n).append(" =");
			iter_pakuj(0); //wywolanie iteracyjnej wersji funkcji pakowania plecaka z poczatkowa aktualna suma wag
			// elementow mogacych wypelniac plecak = 0
			for (int i = 0; i<count; i++) //i in [0,count)
				s.append(" ").append(resArr[i]);
			packedBackpacks.append(s.append("\n"));
		}
		System.out.print(packedBackpacks); //drukowanie listy plecakow spakowanych rekurencyjnie oraz iteracyjnie
	}

	//rekurencyjna wersja funkcji pakowania plecaka
	static void rec_pakuj(int curWeight, int i) {
		if (!f && i!=k) { //gdy jeszcze nie znalezlismy elementow dokladnie wypelniajacych plecak i nie wyszlismy poza zakres
			int sum=curWeight+a[i]; //suma aktualnej sumy wag elementow mogacych wypelniac plecak z waga elementu o biezacym
			// indeksie
			if (n!=sum) { //pojemnosc plecaka nie jest rowna sum
				if (n>sum) { //pojemnosc plecaka jest wieksza niz sum
					curWeight=sum; //aktualizacja aktualnej sumy wag elementow mogacych wypelniac plecak
					resArr[count++]=a[i]; //zapisanie potencjalnego elementa plecaka do tablicy resArr i aktualizacja jej rozmiaru
					rec_pakuj(curWeight, i+1); //rekurencyjne wywolanie rec_pakuj dla nastepnego elementu
					curWeight-=a[i]; //zmniejszenie aktualnej sumy wag elementow mogacych wypelniac plecak
					if (n>max) count-=1; //jesli pojemnosc plecaka jest wieksza niz max, zmniejszamy o 1 licznik elementow
					// mogacych wypelniac plecak
				}
				rec_pakuj(curWeight,i+1); //rekurencyjne wywolanie rec_pakuj dla nastepnego elementa
			}
			else {
				resArr[count++]=a[i]; //zapisanie elementa plecaka do tablicy resArr i aktualizacja jej rozmiaru
				f=true; //pojemnosc plecaka jest rowna sum, wiec zmienna f przyjmuje wartosc true
				max=n; //maksymalna suma wag elementow plecaku jest rowna n
			}
		}
		else if (max<curWeight) max=curWeight; //aktualizacja maksymalnej sumy wag elementow mogacych wypelniac plecak
	}

	//iteracyjna wersja funkcji pakowania plecaka, wykorzystujaca stos, bedaca symulacja funkcji rekurencyjnej
	static void iter_pakuj(int curWeight) {
		Stack stack = new Stack(k); //stos elementow Params dla wersji iteracyjnej pakowania plecaka
		Params par = new Params(curWeight,0,0); //element Params z poczatkowa aktualna suma wag
		// elementow mogacych wypelniac plecak = 0, poczatkowym indeksem 0 i poczatkowym adresem powrotu 0
		stack.push(par); //wstawiamy na stos element par
		while (!stack.is_empty()) { //petla wykona sie dopoki stos nie bedzie pusty
			par=stack.pop(); //odkladamy element ze stosu elementow Params
			int label=par.addr; //adres powrotu dla elementu par
			int i=par.i; //indeks dla elementu par
			curWeight=par.curWeight; //aktualna suma wag elementow mogacych wypelniac plecak dla elementu par
			if (label==0) { //wywolanie poczatkowe
				if (!f && i!=k) { //gdy jeszcze nie znalezlismy elementow dokladnie wypelniajacych plecak i nie wyszlismy poza zakres
					int sum=curWeight+a[i]; //suma aktualnej sumy wag elementow mogacych wypelniac plecak z waga elementu o biezacym
					// indeksie
					if (n<sum) { //pojemnosc plecaka jest mniejsza niz sum
						stack.push(new Params(curWeight,i+1,0)); //wstawiamy na stos element Params z aktualna suma wag
						// elementow mogacych wypelniac plecak = curWeight, indeksem nastepnego elementu i adresem powrotu 0
						continue;
					}
					if (n>sum) { //pojemnosc plecaka jest wieksza niz sum
						curWeight=sum; //aktualizacja aktualnej sumy wag elementow mogacych wypelniac plecak
						resArr[count++]=a[i]; //zapisanie potencjalnego elementa plecaka do tablicy resArr i aktualizacja jej rozmiaru
						stack.push(new Params(curWeight,i,1)); //wstawiamy na stos element Params z aktualna suma wag
						// elementow mogacych wypelniac plecak = curWeight, indeksem biezacego elementu i adresem powrotu 1
						stack.push(new Params(curWeight,i+1,0)); //wstawiamy na stos element Params z aktualna suma wag
						// elementow mogacych wypelniac plecak = curWeight, indeksem nastepnego elementu i adresem powrotu 0
						continue;
					}
					resArr[count++]=a[i]; //zapisanie elementa plecaka do tablicy resArr i aktualizacja jej rozmiaru
					f=true; //pojemnosc plecaka jest rowna sum, wiec zmienna f przyjmuje wartosc true
					max=n; //maksymalna suma wag elementow plecaku jest rowna n
				}
				else if (max<curWeight) max=curWeight; //aktualizacja maksymalnej sumy wag elementow mogacych wypelniac plecak
			}
			else if (label==1) { //adres powrotu po pierwzym wywolaniu rekurencyjnym
				curWeight-=a[i]; //zmniejszenie aktualnej sumy wag elementow mogacych wypelniac plecak
				if (n>max) count-=1; //jesli pojemnosc plecaka jest wieksza niz max, zmniejszamy o 1 licznik elementow
				// mogacych wypelniac plecak
				stack.push(new Params(curWeight,i+1,0)); //wstawiamy na stos element Params z aktualna suma wag
				// elementow mogacych wypelniac plecak = curWeight, indeksem nastepnego elementu i adresem powrotu 0
			}
		}
	}
}

/*
dane wejsciowe

11

144282
1
144282

3
2
1 2

5
4
3 1 2 4

5
3
8 1 2

10
7
4 9 7 10 8 5 2

10
5
8 10 2 5 7

10
5
8 2 10 5 7

10
2
8 7

51
10
4 3 1 5 7 9 8 6 10 2

51
9
4 3 1 5 7 9 8 6 10

100
10
4 3 1 5 7 9 8 6 10 2

wyniki
REC: 144282 = 144282
ITER: 144282 = 144282

REC: 3 = 1 2
ITER: 3 = 1 2

REC: 5 = 3 2
ITER: 5 = 3 2

BRAK

REC: 10 = 10
ITER: 10 = 10

REC: 10 = 8 2
ITER: 10 = 8 2

REC: 10 = 8 2
ITER: 10 = 8 2

BRAK

REC: 51 = 4 5 7 9 8 6 10 2
ITER: 51 = 4 5 7 9 8 6 10 2

BRAK
BRAK
 */