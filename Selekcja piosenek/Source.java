//Dmytro Dombrovskyi - nr 3
import java.util.Scanner;

//Idea rozwiazania: Zaimplementowalem rekurencyjny algorytm selekcji k-tej piosenki, to znaczy znajdujacy k-ty (numeracja
// zaczyna sie od 1) co do wielkosci element tablicy n-elementowej a[0],...,a[n-1] w porzadku niemalejacym, liczac od najmniejszego
// (o ile istnieje) i dzialajacy w oparciu o algorytm magicznych piatek opisany na wykladzie. W przypadku pesymistycznym program ma
// zlozonosc czasowa O(N), bo:
// T(N)<=c1, dla N<p
// T(N)<=T(N/5)+c2*N+T(3N/4), dla N>=p
//gdzie c1, c2 - stale, T(N/5) - czas na wyznaczanie rekurencyjne mediany median, bo wywolujemy selectMagic5 na tablicy o
// rozmiarze N/5,
// c2*N - czas na wyodrebnienie podzadan i sortowanie "piatek"
// T(3N/4) - czas na wykonanie rekurencyjne, bo:
// co najmniej N/4 elementow jest >= od mediany median M (prawa dolna cwiartka), wiec 3N/4 elementow jest <= M i podobnie, co
// najmniej N/4 elementow jest <= od M (lewa gorna cwiartka), zatem 3N/4 elementow jest >= M. Uzasadnienie wynika z rysunku z
// wykladu, w ktorym posortowane 5-elementowe podzbiory sa wypisane obok siebie tak, by:
//(a) wartosci w kazdym podzbiorze rosly z gory na dol oraz
//(b) mediany podzbiorow rosly od lewej do prawej

// Udowodnimy przez indukcje matematyczna, ze rozwiazanie powyzszego rownania T(n) jest rzedu liniowego:
// T(N)<=20*c*N

// N<p => T(N)<=c<20*c*N
// niech dla N'<N: T(N')<=20*c*N'
// T(N)<=T(N/5)+c*N+T(3N/4)<=0.2*20*c*N+c*N+0.75*20*c*N=((0.2+0.75)*20+1)*c*N=(0.95*20+1)*c*N=20*c*N
// T(N)<=20*c*N

public class Source {
	static int posMedian; //polozenie mediany median

	//funkcja wykonujaca algorytm sortowania insertionSort na przedziale [left,right]
	static void insertionSort(int[] a, int left, int right) {
		for (int i=left+1; i<=right; i++) { //i in (left,right]
			int tmp=a[i]; //pomocnicza zmienna tymczasowa, przechowujaca i-ty element
			int j=i-1; //indeks poprzedniego elementu
			while (j>=left && tmp<a[j]) { //petla wykona sie dopoki nie wyszlismy poza poczatek tablicy i tmp jest mniejszy niz a[j]
				a[j+1]=a[j]; //przesuniecie j-tego elementu w prawo
				j--; //zmniejszenie indeksu poprzedniego elementu
			}
			a[j+1]=tmp; // wstawienie wyroznionego elementu po a[j]
		}
	}

	//funkcja swap (zamiany 2 elementow miejscami)
	private static void swap(int[] arr,int p,int q) {
		int temp = arr[p]; //pomocnicza zmienna tymczasowa
		arr[p] = arr[q];
		arr[q] = temp;
	}

	//funkcja Partition (wersja Hoare) przyjmuje meidane median jako element dzielacy i umieszcza wszystkie elementy mniejsze niz
	// pivot po lewej stronie i wszystkie elementy wieksze niz pivot po prawej stronie. Funkcja zwraca wynikowe polozenie elementu
	// dzielacego
	public static int partition(int[] a, int l, int r) {
		int i=l-1; //inicjalizacja lewego indeksu
		int j=r; //inicjalizacja prawego indeksu
		int pivot=a[posMedian]; //mediana median jest elementem dzielacym
		swap(a,posMedian,r); //zamiana elementow o indeksach posMedian, r miejscami
		while (true) {
			do {
				i++;
			} while (a[i]<pivot); //szukamy lewy element nie mniejszy niz pivot
			do {
				j--;
			} while (j>l && a[j]>pivot); //szukamy prawy element nie wiekszy niz pivot
			if (i>=j) break; //warunek stopu: jesli spotkaly sie 2 wskazniki
			else swap(a,i,j); //inaczej zamianiamy elementy o indeksach i, j miejscami
		}
		swap(a,i,r); //zamiana elementow o indeksach i, right miejscami
		return i; //zwracamy polozenie elementu dzielacego
	}

	//rekurencyjna funkcja zwracajaca k-ty (numeracja zaczyna sie od 1) co do wielkosci element tablicy n-elementowej a[0],...,a[n-1] w porzadku
	// niemalejacym, liczac od najmniejszego (o ile istnieje)
	public static int selectMagic5(int[] arr, int k, int l, int r) {
		int p=10; //parametr, oznaczajacy dlugosc zbioru, przy ktorej wychodzimy z rekurencji (p moze byc co najmniej 5, aby count
		// byl dodatni, ale moze byc np. 10, 20, 50)
		int n=r-l+1; //liczba elementow w arr[l..r]
		if (p>n) { //liczba elementow jest mniejsza niz p
			insertionSort(arr,l,r); //sortujemy niemalejaco tablice
			return k-1+l; //zwracamy polozenie k-tego elementu
		}
		//dzielimy tablice na 5-elementowe podzbiory i ewentualnie jeden co najwyzej 4-elementowy
		int count=l; //w wyniku indeks nastepnego elementu za ostatnia mediana na poczatku
		int l1=l; //ograniczenie dolne aktualnej "piatki"
		for (int r1=l+4; r1<=r; r1+=5) { //petla wykona sie dopoki ograniczenie gorne aktualnej "piatki" nie jest wieksze niz
			// ograniczenie gorne tablicy
			insertionSort(arr,l1,r1); //sortujemy kazdy podzbior osobno
			swap(arr,count,l1 + 2); //zamiana poczatkowego elementu z mediana miejscami
			l1+=5; //aktualizacja ograniczenia dolnego
			++count; //aktualizacja licznika median
		}
		// Dla ostatniej grupy mniej niz 5-elementowej
		if (n>5*count) { //istnieje grupa mniej niz 5-elementowa
			insertionSort(arr,l1,r); //sortujemy niemalejaco ta grupe
			swap(arr,count,l1 + (n%5-1)/2);
			++count; //aktualizacja licznika median
		}
		posMedian=selectMagic5(arr,(count-l)/2 + 1, l,count-1); //obliczamy rekurencyjnie mediane median
		//Szukamy k-ty element co do wielkosci elementu algorytmem Hoare'a, mediana bedzie elementem dzielacym
		int q=partition(arr,l,r); //wyznacza podtablice A[L..q-1] <= A[q] <= A[q+1,R]
		int k1=q+1-l; //wynikowy numer elementu dzielacego (numeracja zaczyna sie od 1)
		if (k1>k) return selectMagic5(arr,k,l,q-1); //szukany element jest k-tym elementem w tablicy a[l..q-1]
		else if (k1==k) return q; //szukany element jest rowny elementowi dzielacemu
		return selectMagic5(arr,k-k1,q+1,r); //szukamy w tablicy a[q+1..r], numer odpowiednio mniejszy
	}

	public static void main(String[] args) {
		int z; //ilosc zestawow
		int[] a; //tablica a
		int n; //wymiar tablicy a
		int[] k; //tablica kj-tych elementow tablicy a, ktore nalezy znalezc
		int m; //liczba zapytan o okreslony element
		Scanner in = new Scanner(System.in); //obiekt 'in'
		z = in.nextInt(); //podanie liczby zestawow
		for (int j = 1; j <= z; j++) { //wykona sie 'z' razy
			n = in.nextInt(); //podanie dlugosci tablicy
			a = new int[n]; //tablica o wczytanym wymiarze n
			for (int i = 0; i < n; i++) //podajemy tablice
				a[i] = in.nextInt();
			m = in.nextInt(); //podanie liczby zapytan o okreslony element
			k = new int[m]; //tablica kj-tych elementow o wczytanym wymiarze m
			for (int i = 0; i < m; i++) //podajemy tablice
				k[i] = in.nextInt();
			for (int i=0; i<m; i++) { //i in [0,m)
				int sf=selectMagic5(a, k[i], 0, n - 1); //wywolanie funkcji wyznaczajacej k-ty co do wielkosci element tablicy
				// n-elementowej a[0],...,a[n-1] w porzadku niemalejacym, liczac od najmniejszego
				StringBuilder s=new StringBuilder();
				s.append(k[i]).append(" ");
				//drukowanie wyniku koncowego
				if (sf>=0 && sf<n) //ki-ty element istnieje
					s.append(a[sf]).append("\n");
				else s.append("brak\n");
				System.out.print(s);
			}
		}
	}
}

/*
dane wejsciowe

6

5
8 10 2 5 7
2
-1 5

1
144282
3
1 4 2

11
11 10 9 8 7 6 5 4 3 2 1
3
1 10 5

11
79 79 96 38 94 71 84 29 101 144282 7
11
1 2 3 4 5 6 7 8 9 10 11

3
101 1 79
4
1 3 4 101

11
79 75 96 38 94 71 84 29 52 41 7
6
10 2 12 1 11 4

wyniki
-1 brak
5 10

1 144282
4 brak
2 brak

1 1
10 10
5 5

1 7
2 29
3 38
4 71
5 79
6 79
7 84
8 94
9 96
10 101
11 144282

1 1
3 101
4 brak
101 brak

10 94
2 29
12 brak
1 7
11 96
4 41
 */