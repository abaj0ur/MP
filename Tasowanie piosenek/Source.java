// Dmytro Dombrovskyi - nr 3
import java.util.Scanner;

//Idea rozwiazania: Zaimplementowalem algorytm jednoczesnego tasowania tablicy napisow (piosenek) w sposob przeplatania je ze soba
// po jednym przeboju (czyli kolejno pierwsza piosenka z pierwszej plyty, pierwsza piosenka z drugiej plyty, druga z pierwszej,
// druga z drugiej itd.) i wyszukiwania najdluzszego prefiksu sposrod wszystkich slow (nazw wszystkich piosenek z obu wybranych plyt),
// o ile istnieje. Caly program dziala w oparciu o rekurencyjna metode "dziel i zwyciezaj" i ma zlozonosc czasowa rowna O(N log (N)), bo
// T(N)=T(N/2)+T(N/2)+N+100*N, gdzie T(N/2) - czas na tasowanie lewej i prawej polowy (rozmiar N/2),
// N - czas na przesuniecie i swapowanie elementow w tablicy,
// 100*N - czas na wyszukiwanie najdluzszego prefiksu, bo N - rozmiar tablicy oraz
// w linii 40 petla biegnie przez 2 piosenki o maksymalnej dlugosci nazwy 100 znakow
// T(N)=2*T(N/2)+101*N - (1)
// T(N/2)=2*T(N/4)+101*N/2 - (2)
// T(N)=2(2*T(N/4)+101*N/2)+101*N = 2^2*T(N/(2^2))+101*2*N - (3)
// T(N/4)=2*T(N/8)+101*N/4 - (4)
// T(N)=2^2*(2*T(N/8)+101*N/4)+101*2*N
// T(N)=2^3*T(N/(2^3))+101*3*N
// T(N)=2^i*T(N/(2^i))+101*i*N
// T(1)=1 - czas na tasowanie 1 elementa
// niech N/(2^i)=1 => N=2^i
// log(N)=log(2^i)=i
// log(N)=i
// T(N)=N*T(1)+101*log(N)*N=N+101*N*log(N)=O(N*log(N))

public class Source {
	static int n; //liczba wszystkich piosenek
	static String prefix; //w wyniku najdluzszy wspolny prefiks sposrod nazw wszystkich piosenek z obu wybranych plyt

	//funkcja swap (zamiany 2 elementow miejscami)
	private static void swap(String[] arr,int p,int q) {
		String temp = arr[p]; //pomocnicza zmienna tymczasowa
		arr[p] = arr[q];
		arr[q] = temp;
	}

	//funkcja zwracajaca najdluzszy wspolny prefiks sposrod 2 slow
	private static String longest_prefix(String a, String b) {
		StringBuilder s=new StringBuilder();
		int N=a.length(),M=b.length(); //dlugosci slow
		String Prefix=""; //w wyniku najdluzszy wspolny prefiks sposrod nazw wszystkich piosenek z obu wybranych plyt
		for (int i=0; i<N && i<M; i++) { //petla przechodzaca 2 slowami jednoczesnie
			if (a.charAt(i)==b.charAt(i)) s.append(a.charAt(i)); //jesli i-te znaki slow sa rowne, dopisujemy je do prefiksu
			else return s.toString();
		}
		return s.toString(); //dopasowane slowa
	}

	//rekurencyjna funkcja tasowania piosenek w sposob przeplatania je ze soba po jednym przeboju (czyli kolejno
	//pierwsza piosenka z pierwszej plyty, pierwsza piosenka z drugiej plyty, druga z pierwszej,
	//druga z drugiej itd.) i wyszukiwania najdluzszego prefiksu sposrod nazw wszystkich piosenek z obu wybranych
	// plyt (o ile istnieje)
	private static void rec_shuffle_prefix(String[] arr, int low, int upp) {
		if (upp-low<2) { //jesli 1 lub 2 elementy, nie trzeba przetasowywac
			prefix=longest_prefix(arr[low],prefix);
			prefix=longest_prefix(arr[upp],prefix);
			//aktualny najdluzszy wspolny prefiks to najdluzszy wspolny prefiks sposrod prefix, lewej i prawej piosenek
			prefix=longest_prefix(arr[n-1-low],prefix);
			prefix=longest_prefix(arr[n-1-upp],prefix);
			//aktualizacja najdluzszego wspolnego prefiksu
			return; //zwracamy
		}
		int mid=(low+upp)/2; //srodkowy indeks calej tablicy
		if (mid%2==0) { //jesli srodkowy indeks calej tablicy jest parzysty
			String temp=arr[mid]; //pomocnicza zmienna, przechowujaca nazwe ostatniej piosenki z pierwszej plyty
			if ((upp-low)%2==0) { //gdy poczatkowa liczba piosenek nie jest parzysta
				//przesuniecie srodkowej piosenki na miejsce ostatniej
				for (int j=mid; j<upp; j++) //j in [mid,upp)
					arr[j]=arr[j+1];
				arr[upp]=temp;
			}
			else {
				//przesuniecie srodkowej piosenki na miejsce predostatniej
				for (int j=mid; j<upp-1; j++) //j in [mid,upp-1)
					arr[j]=arr[j+1];
				arr[upp-1]=temp;
			}
			mid--; //zmniejszenie srodkowego indeksu calej tablicy
			upp=upp-2; // zmniejszenie indeksu prawej piosenki o 2
		}
		int tmp=mid+1; //indeks, od ktorego zaczyna sie pierwsza polowa drugiej tablicy
		int mid_mid=(low+mid-1)/2; //srodkowy indeks pierwszej tablicy
		for (int i=mid_mid+1; i<=mid; i++) { //i in [mid_mid+1,mid]
			swap(arr,i,tmp); //zamiana elementow o indeksach i, tmp miejscami
			tmp++; //aktualizacja indeksu tmp
		}
		rec_shuffle_prefix(arr,low,mid); //wywolanie rekurencji dla podzielonej lewej polowy
		rec_shuffle_prefix(arr,mid + 1,upp); //wywolanie rekurencji dla podzielonej prawej polowy
	}

    public static void main(String[] args) {
		int z; //ilosc zestawow
		String[] a; //tablica nazw piosenek a
		Scanner in = new Scanner(System.in); //obiekt 'in'
		z = in.nextInt(); //podanie liczby zestawow
		for (int k = 1; k <= z; k++) { //wykona sie 'z' razy
			//podajemy wymiary tablicy
			n = in.nextInt(); //podajemy wymiar tablicy
			a = new String[n]; //tablica nazw piosenek o wczytanym wymiarze n
			for (int i = 0; i < n; i++) //podajemy tablice
				a[i] = in.next();
			prefix=a[0]; //inicjalizacja prefiksu jako pierwsza piosenka
			rec_shuffle_prefix(a,0,n - 1); //wywolanie rekurencyjnej funkcji tasowania tablicy i wyszukiwania najdluzszego
			// prefiksu
			//drukowanie potasowanej tablicy piosenek
			StringBuilder s=new StringBuilder();
			for (int i = 0; i < n; i++) //i in [0,n)
				s.append(a[i]).append(" ");
			System.out.print(s);
			System.out.println("\n"+prefix); //drukowanie najdluzszego wspolnego prefiksu
		}
	}
}

/*
dane wejsciowe

7

1
a

2
a a1

3
a a1 b

6
a a1 a2 b b1 b2

13
a a1 a2 a3 a4 a5 a6 b b1 b2 b3 b4 b5

16
a a1 a2 a3 a4 a5 a6 a7 b b1 b2 b3 b4 b5 b6 b7

5
foo foo foo foobar foo

wyniki
a
a

a a1
a

a b a1


a b a1 b1 a2 b2


a b a1 b1 a2 b2 a3 b3 a4 b4 a5 b5 a6


a b a1 b1 a2 b2 a3 b3 a4 b4 a5 b5 a6 b6 a7 b7


foo foobar foo foo foo
foo
 */