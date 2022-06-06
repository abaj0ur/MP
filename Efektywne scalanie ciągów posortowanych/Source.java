//Dmytro Dombrovskyi - nr 3
import java.util.Scanner;

//Idea rozwiazania: Zaimplementowalem algorytm scalania n posortowanych ciagow liczb calkowitych, ktorych dlugosci nie sa wieksze od m. Caly program wykorzystuje tablicowa
// reprezentacje kopca i ma zlozonosc czasowa rowna O(m*n log (n)), bo
// m*n - tworzenie tablicy zawierajacej elementy wszystkich ciagow o maksymalnie mozliwym rozmiarze m*n i skopiowanie wszystkich elementow z n tablic do tablicy wynikow
// log (n) - czas na wstawianie i usuwanie w min-kopcu

//Node kopca
class NodeHeap {
	public int i; //indeks tablicy z ktorej jest element
	public int info; //wartosc elementu

	public NodeHeap(int info, int i) { //konstruktor elementu o kluczu info oraz indeksie tablicy i
		this.i = i;
		this.info = info;
	}
}

public class Source {
	static public int heapSize; //aktualna liczba elementow min-kopca
	static public NodeHeap[] heapArr; //tablica elementow min-kopca

	//funkcja przesiewania w gore (upHeap):
	//Jesli wartosc elementu a[k], gdzie 0<=k<n, zostanie zmniejszona, warunek min-kopca moze byc niespelniony, wiec trzeba
	//przywroc warunek kopca
	static void upHeap(int k) {
		//przechodzimy sciezka od wezla k do korzenia
		int i=(k-1)/2; //indeks rodzica elementu a[k]
		NodeHeap tmp=heapArr[k]; //pomocznicza zmienna tymczasowa, przechowujaca k-ty element min-kopca
		while (k>0 && heapArr[i].info>tmp.info) { //petla wykona sie dopoki nie dojdziemy do korzenia lub i-ty element min-kopca
			// ma wieksza wartosc niz tmp
			heapArr[k]=heapArr[i]; //aktualizacja k-tego elementu
			k=i; //przeniesienie wezla w dol
			i=(i-1)/2; //przechodzenie do rodzica
		}
		heapArr[k]=tmp; //aktualizacja k-tego elementu
	}

	//funkcja przesiewania w dol (upHeap):
	//Jesli wartosc a[k] sie zwiekszy, trzeba bedzie przywrocic warunek kopca w poddrzewie o korzeniu a[k]
	static void downHeap(NodeHeap[] a, int k, int n) {
		//przechodzimy sciezka od wezla k do liscia
		NodeHeap tmp=a[k]; //pomocznicza zmienna tymczasowa, przechowujaca k-ty element min-kopca
		while (k<n/2) { //petla wykona sie dopoki k-ty element ma lewy nastepnik
			int j=2*k+1; // indeks lewego nastepnika a[k]
			if (j<n-1 && a[j].info>a[j + 1].info) j++;
		//sprawdzamy, ktore dziecko jest mniejsze: lewe lub prawe
			if (tmp.info<=a[j].info) break; //warunek stopu: spelniony warunek min-kopca
		//inaczej przesuwamy aktualny element do gory
			a[k]=a[j]; //aktualizacja k-tego elementu
			k=j;
		}
		a[k]=tmp; //aktualizacja k-tego elementu
	}

	//funkcja wstawiania elementu x do kopca
	public static void insert(NodeHeap x) {
		if (heapSize>0) { //kopiec nie jest pusty
			heapArr[heapSize]=x; //wstawianie elementu do kopca
			upHeap(heapSize); //wywolanie funkcji przesiewania w gore dla ostatniego elementu
			heapSize++; //aktualizacja ilosci elementow min-kopca
		}
		else {
			//wstawiamy pierwszy element min-kopca x
			heapSize=1;
			heapArr[0]=x;
		}
	}

	//funkcja usuwajaca i zwracajaca element najmniejszy
	public static NodeHeap deleteMin(int n) {
		NodeHeap root=heapArr[0]; //zapisujemy korzen min-kopca
		heapSize--; //zmniejszenie wszkaznika pozycji
		//wstawiamy ostatni lisc w miejsce korzenia i przesiewamy w dol
		heapArr[0]=heapArr[heapSize];
		downHeap(heapArr,0,n);
		return root;
	}

	//funkcja ktora scala posortowane tablice razem i zwraca posortowane wyniki koncowe
	public static String mergeArrays(int[][] a, int[] d, int s, int k) {
		StringBuilder resArr=new StringBuilder(); //w wyniku tablica zawierajaca elementy wszystkich ciagow
		int[] colArr=new int[k]; //w wyniku tablica wskaznikow indeksu dla kazdego ciagu
		for (int i=0; i<k; i++) //wiersze, i in [0,k)
			insert(new NodeHeap(a[i][0], i)); //wstawianie elementa do min-kopca
		for (int j=0; j<s; j++) { //j in [0,s)
			NodeHeap heap=deleteMin(a.length); //zapisanie najmniejszego elementu min-kopca
			resArr.append(heap.info).append(" "); //przechowywanie danych wezla w wynikowej tablicy
			++colArr[heap.i]; //zwiekszenie konkretnego wskaznika ciagu
			if (d[heap.i]<=colArr[heap.i]) insert(new NodeHeap(Integer.MAX_VALUE, heap.i)); //jesli heap byl ostatnim elementem jego
				// ciagu, wstawiamy najwieksza wartosc
			else  //jesli wszkaznik ciagu nie wyjdzie poza zakres
				insert(new NodeHeap(a[heap.i][colArr[heap.i]], heap.i)); //wstawianie nastepnego elementa ciagu
		}
		return resArr.append("\n").toString();
	}

	public static void main(String[] args) {
		int z; //ilosc zestawow danych
		int[] d; //tablica dlugosci scalanych ciagow
		int[][] a; //dwuwymiarowa tablica a
		int n; //liczba ciagow
		Scanner in = new Scanner(System.in); //obiekt 'in'
		z = in.nextInt(); //podanie liczby zestawow
		for (int k = 1; k <= z; k++) { //wykona sie 'z' razy
			n = in.nextInt(); //podanie ilosci ciagow
			d = new int[n]; //tablica o wczytanym wymiarze n
			int s=0; //w wyniku dlugosc tablicy zawierajacej elementy wszystkich ciagow
			for (int i = 0; i < n; i++) { //podajemy tablice dlugosci scalanych ciagow
				d[i] = in.nextInt();
				s += d[i]; //obliczamy dlugosc tablicy zawierajacej elementy wszystkich ciagow
			}
			a = new int[n][]; //dwuwymiarowa tablica o N liniach
			for (int i = 0; i < n; i++) { //podajemy tablice
				int[] line = new int[d[i]]; //i-ty ciag o wymiarze d[i]
				for (int j = 0; j < d[i]; j++) //podajemy i-ty ciag
					line[j]=in.nextInt();
				a[i]=line;
			}
			//inicjalizacja zmiennych
			heapSize=0;
			heapArr=new NodeHeap[a.length];
			String mergedArray=mergeArrays(a, d, s, a.length); //wynikowa tablica zawierajaca elementy wszystkich ciagow
			//drukowanie wyniku koncowego
			System.out.print(mergedArray);
		}
	}
}

/*
dane wejsciowe

3

1
5
2 5 7 8 10

2
2 10
9 11
1 2 3 4 5 6 7 8 10 144282

3
11 3 11
7 29 38 71 79 79 84 94 96 101 144282
1 79 101
7 29 38 41 52 71 75 79 84 94 96

wyniki
2 5 7 8 10
1 2 3 4 5 6 7 8 9 10 11 144282
1 7 7 29 29 38 38 41 52 71 71 75 79 79 79 79 84 84 94 94 96 96 101 101 144282
 */