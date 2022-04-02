//Dmytro Dombrovskyi - nr 3
import java.util.Scanner;

//Idea rozwiazania: Dla 2 mniejzych bokow potencjalnego trojkata binarnie szukamy, ile jest bokow krotszych od sumy
//Zaimplementowalem algorytm wyznaczania trojek indeksow w tablicy i ich liczby zawierajacych
//odcinki, z ktorych mozna zbudowac trojkat, dzialajacy z pesymistyczna zlozonoscia O(n^2 log2 n), bo
//skorzystalem z prostego sortowania tablicy (bubbleSort) zmodyfikowanego o zlozonosci O(n^2) oraz
//w liniach 70,71,72,76, w ktorych sa:
//- zewnetrzna petla biegnie przez wszystkie odcinki, oprocz 2 ostatnich
//- srodkowa petla biegnie przez wiersze zaczynajac od indeksu i+1 do przedostatniego odcinku
//- linia 72: algorytm wyszukiwania binarnego w tablicy posortowanej ma pesymistyczna zlozonosc O(log2 n)
//- wewnetrzna petla biegnie maksymalnie przez 10 odcinkow, niezaleznie od ilosci odcinkow, zatem zlozonosc O(1)

public class Source {
	//funkcja swap (zamiany 2 elementow miejscami)
	private static void swap(int[] arr,int p,int q) {
		int temp = arr[p]; //pomocnicza zmienna tymczasowa
		arr[p] = arr[q];
		arr[q] = temp;
	}

	//funkcja prostego sortowania tablicy (bubbleSort) zmodyfikowanego:
	//(1) - zapamietanie ostatnio wykonanej zamiany, zatem w kolejnej iteracji petli
	// zewnetrznej mozna ustawiac koniec petli wewnetrznej na zapamietane miejsce.
	private static void bubbleSortModified(int[] arr) {
		boolean f=false; //(1), pomocnicza zmienna logiczna, ktora przyjmie wartosc true jak w iteracji petli wewnetrznej zrobimy zamiane 2 sasiednich elementow
		int tmp=arr.length-1; //(1), w wyniku indeks pierwszego elementu z ostatnio wykonanej zamiany
		for (int k = arr.length - 1; k >= 1; k--) { //petla zewnetrzna (malejaca), k in [1,arr.length)
			if (f) k = tmp; //(1), jesli w poprzedniej iteracji petli wewnetrznej zrobilismy zamiane, to aktualizujemy koniec petli wewnetrznej
			f = false; //(1)
			//niezmiennik: elementy o indeksach wiekszych niz zmienna k sa posortowane
			for (int j = 0; j < k; j++) // petla wewnetrzna (rosnaca), j in [0,k)
				if (arr[j] > arr[j + 1]) { // niepoprawna kolejnosc
					swap(arr, j, j + 1); //wywolanie funkcji "swapowania"
					tmp = j; //(1), aktualizacja ostatnio wykonanej zamiany
					f = true; //(1), zrobilismy zamiane
				}
		}
	}

	//funkcja, zwracajaca ostatnie wystapienie najwiekszej liczby calkowitej mniejszej niz klucz,
	//szukane przez wyszukiwanie binarne w tablicy posortowanej
	private static int posLastLess(int[] arr, int low, int upp, int searchKey) {
		//low - ograniczenie dolne
		//upp - ograniczenie gorne
		int p = -1; //indeks znalezionego elementu, -1 to wartosc p, gdy szukany element nie wystepuje
		while (low <= upp) {
			int curr = (low + upp) / 2; //aktualnie sprawdzany indeks
			if (arr[curr] < searchKey) { //srodkowy element jest mniejszy niz klucz
				//wszystkie elementy in [low,curr) sa mniejsze od klucza
				low = curr + 1; //szukamy z prawej strony od curr
				p = curr; //aktualizacja indeksu znalezionego elementu
			}
			else upp = curr - 1; //jesli srodkowy element nie jest mniejszy niz klucz, wszystkie elementy in (curr,upp]
			// sa nie mniejsze od klucza, szukamy z lewej strony od curr
		}
		return p;
	}

	//funkcja wyznaczania trojek indeksow w tablicy i ich liczby zawierajacych
	//odcinki, z ktorych mozna zbudowac trojkat
	private static void triangles(int[] arr) {
		int len = arr.length; //wymiar tablicy arr
		int count = 0; //liczba mozliwych trojek indeksow w tablicy zawierajacych odcinki, z ktorych mozna zbudowac trojkat
		int curr_count; //aktualna liczba kilku sasiednich maksymalnych odcinkow trojek indeksow
		for (int i=0; i<len-2; i++) //i in [0,len-2)
			for (int j=i+1; j<len-1; j++) { //j in [i+1,len-1)
				int pos=posLastLess(arr, j + 1, len - 1, arr[i] + arr[j]); //ostatnie wystapienie
				// najwiekszego odcinku z posortowanej tablicy mniejszego niz suma 2 wyroznionych odcinkow (c < a+b)
				if (pos != -1) { //znaleziony trzeci odcinek do 2 wyroznionych odcinkow
					curr_count=pos-j; //aktualizacja liczby kilku sasiednich maksymalnych odcinkow trojek indeksow
					for (int k=0; k<Math.min(curr_count,10-count); k++) //k in [0,MIN(curr_count,10-count) )
						//drukowanie wyniku koncowego
						System.out.print("("+i+","+j+","+(j+k+1)+") ");
					count+=curr_count; //obliczenie liczby mozliwych trojek indeksow
				}
			}
		//drukowanie wyniku koncowego
		if (count>0) { //znaleziony przynajmnej 1 trojkat
			System.out.println();
			System.out.println("Number of triangles: " + count);
		}
		else System.out.println("Triangles cannot be built");
	}

    public static void main(String[] args) {
		int z; //ilosc zestawow
		int[] a; //tablica odcinkow a
		int n; //wymiar tablicy a
		Scanner in = new Scanner(System.in); //obiekt 'in'
		z = in.nextInt(); //podanie liczby zestawow
		for (int k = 1; k <= z; k++) { //wykona sie 'z' razy
			n = in.nextInt(); //podajemy wymiar tablicy
			a = new int[n]; //tablica odcinkow o wczytanym wymiarze n
			for (int i = 0; i < n; i++) //podajemy tablice
				a[i] = in.nextInt();
			//drukowanie wyniku koncowego
			System.out.println(k+": n= "+n);
			bubbleSortModified(a); //wywolanie funkcji sortowania
			int rows=(n-1)/25+1; //ilosc wierszy wypisywania uporzadkowanej niemalejaco tablicy odcinkow
			for (int j=0; j<rows; j++) { //wiersze, j in [0,rows)
				for (int i = 25*j; i < 25*j+Math.min(n-25*j, 25); i++) //kolumny o maksymalnej ilosci 25
					System.out.print(a[i] + " ");
				System.out.println();
			}
			triangles(a); //wywolanie funkcji wyznaczania "trojkatow"
		}
	}
}

/*
dane wejsciowe

9

3
1 2 1

3
2 1 2

5
3 1 3 2 4

5
3 3 3 3 3

5
8 1 2 8 8

10
10 4 9 7 8 7 5 2 9 5

10
8 7 2 7 5 5 10 9 9 6

51
4 3 1 1 5 7 9 4 8 9 6 1 1 5 1 7 4 5 1 4 6 4 8 10 7 6 10 2 9 7 4 2 8 2 6 7 6 6 10 7 9 4 1 6 7 7 8 1 1 5 3

100
3 1 3 6 5 3 4 5 1 2 3 1 1 8 6 2 7 10 5 10 2 5 6 7 6 4 9 3 8 7 1 6 6 6 1 8 3 6 4 2 5 9 3 1 2 5 5 7 3 9
9 1 1 1 1 1 3 2 2 1 8 9 4 3 3 5 7 2 1 1 1 1 2 9 6 3 1 1 3 5 9 10 6 6 8 9 3 1 8 1 1 1 2 3 5 6 5 1 6 4

wyniki
1: n= 3
1 1 2
Triangles cannot be built
2: n= 3
1 2 2
(0,1,2)
Number of triangles: 1
3: n= 5
1 2 3 3 4
(0,2,3) (1,2,3) (1,2,4) (1,3,4) (2,3,4)
Number of triangles: 5
4: n= 5
3 3 3 3 3
(0,1,2) (0,1,3) (0,1,4) (0,2,3) (0,2,4) (0,3,4) (1,2,3) (1,2,4) (1,3,4) (2,3,4)
Number of triangles: 10
5: n= 5
1 2 8 8 8
(0,2,3) (0,2,4) (0,3,4) (1,2,3) (1,2,4) (1,3,4) (2,3,4)
Number of triangles: 7
6: n= 10
2 4 5 5 7 7 8 9 9 10
(0,1,2) (0,1,3) (0,2,3) (0,4,5) (0,4,6) (0,5,6) (0,6,7) (0,6,8) (0,7,8) (0,7,9)
Number of triangles: 88
7: n= 10
2 5 5 6 7 7 8 9 9 10
(0,1,2) (0,1,3) (0,2,3) (0,3,4) (0,3,5) (0,4,5) (0,4,6) (0,5,6) (0,6,7) (0,6,8)
Number of triangles: 96
8: n= 51
1 1 1 1 1 1 1 1 1 2 2 2 3 3 4 4 4 4 4 4 4 5 5 5 5
6 6 6 6 6 6 6 7 7 7 7 7 7 7 7 8 8 8 8 9 9 9 9 10 10
10
(0,1,2) (0,1,3) (0,1,4) (0,1,5) (0,1,6) (0,1,7) (0,1,8) (0,2,3) (0,2,4) (0,2,5)
Number of triangles: 9801
9: n= 100
1 1 1 1 1 1 1 1 1 1 1 1 1 1 1 1 1 1 1 1 1 1 1 1 2
2 2 2 2 2 2 2 2 2 3 3 3 3 3 3 3 3 3 3 3 3 3 3 3 4
4 4 4 4 5 5 5 5 5 5 5 5 5 5 5 6 6 6 6 6 6 6 6 6 6
6 6 6 7 7 7 7 7 8 8 8 8 8 8 9 9 9 9 9 9 9 9 10 10 10
(0,1,2) (0,1,3) (0,1,4) (0,1,5) (0,1,6) (0,1,7) (0,1,8) (0,1,9) (0,1,10) (0,1,11)
Number of triangles: 52760
 */