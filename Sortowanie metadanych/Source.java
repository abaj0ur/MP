// Dmytro Dombrovskyi - nr 3
import java.util.Scanner;
//Idea rozwiazania: Zaimplementowalem algorytm sortowania danych zebranych w formacie CSV (comma-seperated values) po wybranej
// kolumnie. Przy wypisaniu jako pierwsza od lewej ma zostac wyswietlona kolumna po ktorej sortujemy, pozostale kolumny bez
// zmienionej kolejnosci. Program wykorzystuje algorytm QuickSort w wersji iteracyjnej, o stalej zlozonosci pamieciowej oraz bez
// uzycia stosu. Dla podzadan o rozmiarze mniejszym lub rownym niz 5 wykorzystuje algorytm SelectionSort. W efekcie srednia
// zlozonosc czasowa programu dla zestawu o rozmiarze N wynosi O(N log (N)), bo:
// iteracyjny quickSort bez stosu rozni sie od zwyklego quickSort, ktory ma zlozonosc srednia O(N log (N)), tylko tym, ze
// potrzebujemy wyszukiwac indeks (nowo znaleziony right >= left) wartosci z kolumny l-1 ktora jest ujemna lub napisu ktory ma
// spacje na poczatku. Kazda z takich operacji jest O(N), tak samo jak partition, wiec iteracyjny quickSort bez stosu ma zlozonosc
// czasowa O(N log (N)) + O(N log (N)) = O(N log (N))

public class Source {
	static int n; //liczba wierszy w zestawie (nie liczac naglowka)
	static int l; //numer kolumny wzgledem ktorej nalezy posortowac dane (numeracja zaczyna sie od 1)
	static int m; //kod porzadku sortowania (1 oznacza sortowanie rosnace, a -1 malejace)
	static boolean isNumber; //zmienna logiczna, ktora sprawdza czy kolumna wzgledem ktorej nalezy posortowac dane zawiera wylacznie liczby naturalne

	//funkcja sprawdzajaca czy napis jest liczba
	private static boolean is_digit(String s) {
		if (s==null) return false; //jesli napis jest pusty, napis nie jest liczba
		int i=0; //aktualny indeks znaku napisu
		while (i<s.length()) { //petla przebiegajaca po napisu
			if (s.charAt(i)<'0' || s.charAt(i)>'9') return false; //jesli jakis znak nie jest liczba, napis nie jest liczba
			i++; //aktualizacja indeksu i
		}
		return true; //nie znaleziono innych znakow niz cyfry, wiec napis jest liczba
	}

	//funkcja wykonujaca algorytm sortowania selectionSort rosnaco lub malejaco (w zaleznosci od kodu porzadku sortowania m) wzgledem kolumny l-1 na przedziale [left,right]
	static void selectionSort(String[][] arr,int left,int right) {
		for (int i=left; i<right; i++) { //i in [left,right)
			int min=i; //aktualny indeks najmniejszej wartosci / leksykograficznie najmniejszego napisu
			for (int j=i+1; j<=right; j++) //j in (i,right]
				if (isNumber) { //kolumna wzgledem ktorej nalezy posortowac dane zawiera wylacznie liczby naturalne
					if (m*Integer.parseInt(arr[j][l-1])<m*Integer.parseInt(arr[min][l-1])) min=j; //aktualizacja indeksu wartosci minimalnej
				}
				else {
					if (m*(arr[j][l-1].compareTo(arr[min][l-1]))<0) min=j; //aktualizacja indeksu leksykograficznie minimalnego napisu
				}
			swap(arr,i,min); //zamiana elementow o indeksach i, min miejscami
		}
	}

	//funkcja quickSort w wersji iteracyjnej o stalej zlozonosci pamieciowej oraz bez uzycia stosu
	public static void quickSort(String[][] a, int left, int right) {
		int q; //w wyniku polozenie elementu dzielacego
		int i=0; //licznik wywolan rekurencyjnych
		while (i>0 || left<right) { //petla wykona sie dopoki jest 2 lub wiecej elementow i licznik wywolan rekurencyjnych jest dodatni
			if (left>=right) { //rozmiar podtablicy jest <=1, elementy sa teraz posortowane
				left++; //aktualizacja ograniczenia dolnego
				--i; //zmniejszenie licznika wywolan rekurencyjnych
				//Szukamy indeks (nowo znaleziony right >= left) wartosci z kolumny l-1 ktora jest ujemna lub napisu ktory ma spacje na poczatku.
				//Jesli nie bedzie znaleziono wartosci o kolumnie l-1 ktora jest ujemna lub napisu ktory ma spacje na poczatku, right bedzie indeksem ostatniej linii
				for (right=left; right<=n; right++) //right in [left,n]
					if (isNumber) { //kolumna wzgledem ktorej nalezy posortowac dane zawiera wylacznie liczby naturalne
						if (Integer.parseInt(a[right][l - 1]) < 0) { //jesli wartosc elementu o indeksie i jest ujemna
							a[right][l - 1] = a[right][l - 1].substring(1); //usuwamy minus na poczatku
							break;
						}
					}
					else { //kolumna wzgledem ktorej nalezy posortowac dane zawiera wylacznie napisy bez polskich znakow
						if (a[right][l - 1].charAt(0) == ' ') { //jesli pierwszy znak napisu o indeksie i to spacja
							a[right][l - 1] = a[right][l - 1].substring(1); //usuwamy spacje na poczatku
							break;
						}
					}
			}
			else { //2 lub wiecej elementow
				if (right-left>5-1) { //wiecej niz 5 elementow
					++i; //aktualizacja licznika wywolan rekurencyjnych
					if (isNumber) { //kolumna wzgledem ktorej nalezy posortowac dane zawiera wylacznie liczby naturalne
						q = partitionNumber(a, left, right); //wyznacza podtablice A[L..q-1] <= A[q] <= A[q+1,R] (gdy sortujemy rosnaco) i na odwrot, gdy malejaco
						a[right][l - 1] = "-" + a[right][l - 1]; //dodajemy minus na poczatek elementu o indeksach right, l-1
					}
					else {
						q = partition(a, left, right); //wyznacza podtablice A[L..q-1] <= A[q] <= A[q+1,R] (gdy sortujemy rosnaco) i na odwrot, gdy malejaco
						a[right][l - 1] = " " + a[right][l - 1]; //dodajemy spacje na poczatek napisu o indeksach right, l-1
					}
					right=q-1; //aktualizacja ograniczenia gornego
				}
				else { //rozmiar podtablicy jest <=5
					selectionSort(a,left,right); //wywolanie selectionSort na przedziale [left,right]
					left=right; // aktualizacja ograniczenia dolnego
				}
			}
		}
	}

	//funkcja Partition (wersja Hoare) przyjmuje pierwsza liczbe (w postaci napisu) jako element dzielacy i umieszcza wszystkie elementy mniejsze/wieksze (w zaleznosci od kodu
	// porzadku sortowania m) niz pivot po lewej stronie i wszystkie elementy wieksze/mniejsze niz pivot po prawej stronie. Funkcja zwraca wynikowe polozenie elementu dzielacego
	public static int partitionNumber(String[][] a, int left, int right) {
		int i=left-1; //inicjalizacja lewego indeksu
		int j=right; //inicjalizacja prawego indeksu
		String[] pivot=a[left]; //pierwszy element jest dzielacy
		swap(a,left,right); //zamiana elementow o indeksach left, right miejscami
		while (true) {
			do {
				i++;
			} while (m*Integer.parseInt(a[i][l-1])<m*Integer.parseInt(pivot[l-1])); //szukamy pierwszy element z kolumny l-1 nie mniejszy/nie wiekszy niz pivot z kolumny l-1
			// (w zaleznosci od kodu porzadku sortowania m)
			do {
				j--;
			} while (j>=left && m*Integer.parseInt(a[j][l-1])>m*Integer.parseInt(pivot[l-1])); //szukamy ostatni element z kolumny l-1 nie wiekszy/nie mniejszy niz pivot z kolumny
			// l-1 (w zaleznosci od kodu porzadku sortowania m)
			if (i>=j) break; //warunek stopu: jesli spotkaly sie 2 wskazniki
			else swap(a,i,j); //inaczej zamianiamy elementy o indeksach i, j miejscami
		}
		swap(a,i,right); //zamiana elementow o indeksach i, right miejscami
		return i; //zwracamy polozenie elementu dzielacego
	}

	//funkcja swap (zamiany 2 elementow miejscami)
	private static void swap(String[][] arr,int p,int q) {
		String[] temp = arr[p]; //pomocnicza zmienna tymczasowa
		arr[p] = arr[q];
		arr[q] = temp;
	}

	//funkcja Partition (wersja Hoare) przyjmuje pierwszy napis jako element dzielacy i umieszcza wszystkie elementy mniejsze/wieksze niz pivot po lewej stronie i wszystkie elementy
	// wieksze/mniejsze niz pivot po prawej stronie. Funkcja zwraca wynikowe polozenie elementu dzielacego
	public static int partition(String[][] a, int left, int right) {
		int i=left-1; //inicjalizacja lewego indeksu
		int j=right; //inicjalizacja prawego indeksu
		String[] pivot=a[left]; //pierwszy element jest dzielacy
		swap(a,left,right); //zamiana elementow o indeksach left, right miejscami
		while (true) {
			do {
				i++;
			} while (m*(a[i][l-1].compareTo(pivot[l-1]))<0); //szukamy pierwszy napis z kolumny l-1 leksykograficznie nie mniejszy/nie wiekszy niz pivot z kolumny l-1
			// (w zaleznosci od kodu porzadku sortowania m)
			do {
				j--;
			} while (j>=left && m*(a[j][l-1].compareTo(pivot[l-1]))>0); //szukamy ostatni napis z kolumny l-1 leksykograficznie nie wiekszy/nie mniejszy niz pivot z kolumny l-1
			// (w zaleznosci od kodu porzadku sortowania m)
			if (i>=j) break; //warunek stopu: jesli spotkaly sie 2 wskazniki
			else swap(a,i,j); //inaczej zamianiamy elementy o indeksach i, j miejscami
		}
		swap(a,i,right); //zamiana elementow o indeksach i, right miejscami
		return i; //zwracamy polozenie elementu dzielacego
	}

	public static void main(String[] args) {
		int z; //ilosc zestawow
		String[][] a; //dwuwymiarowa tablica metadanych a
		Scanner in = new Scanner(System.in); //obiekt 'in'
		z = in.nextInt(); //podanie liczby zestawow
		in.nextLine(); //przechodzimy do nastepnej linii
		for (int k = 1; k <= z; k++) { //wykona sie 'z' razy
			String[] curLine = in.nextLine().split(","); //tablica przechowujaca 3 liczby:
			n=Integer.parseInt(curLine[0]); //podanie liczby wierszy w zestawie
			l=Integer.parseInt(curLine[1]); //podanie numeru kolumny przy indeksowaniu od 1 wzgledem ktorej nalezy posortowac dane
			m=Integer.parseInt(curLine[2]); //podanie kodu porzadku sortowania
			a = new String[n + 1][]; //dwuwymiarowa tablica o n+1 wierszach
			for (int i = 0; i <= n; i++) { //podajemy tablice
				a[i]=in.nextLine().split(",");
			}
			isNumber=(a[1][l-1].length()<=5 && is_digit(a[1][l-1])); //maksymalna dlugosc liczb calkowitych w tablicy to 5 znakow
			quickSort(a,1,n); //wywolanie iteracyjnej funkcji quickSort (wersja Hoare) bez rekurencji i stosu
			while (l-1>0) { //petla wykona sie dopoki indeks kolumny wzgledem ktorej nalezy posortowac dane jest dodatni
				for (int i=0; i<=n; i++) { //i in [0,n]
					String temp=a[i][l-1]; //pomocnicza zmienna tymczasowa
					a[i][l-1]=a[i][l-2];
					a[i][l-2]=temp;
				}
				l--; //zmniejszenie l
			}
			StringBuilder s=new StringBuilder();
			//drukowanie posortowanej tablicy metadanych
			for (int i = 0; i <= n; i++) { //wiersze, i in [0,n]
				for (int j = 0; j < a[i].length; j++) //petla przebiegajaca po elementach linii
					//po wszytkich elementach oprocz ostatniego umieszczamy przecinek
					if (j<a[i].length-1) s.append(a[i][j]).append(",");
					else s.append(a[i][j]);
				s.append("\n");
			}
			s.append("\n");
			System.out.print(s);
		}
	}
}

/*
dane wejsciowe

3

10,2,1
Album,Songs
a,9
b,6
c,8
d,1
e,2
f,7
g,3
h,4
i,5
j,0

4,2,-1
Length,Songs
1,gerris
2,sicily
3,tappan
4,actian

10,1,-1
Length,Album
adduct,a
aghori,b
ambeer,c
amulet,d
anilla,e
baldie,f
balolo,g
belive,h
browis,i
bumper,j

wyniki
0,j
1,d
2,e
3,g
4,h
5,i
6,b
7,f
8,c
9,a

Songs,Length
tappan,3
sicily,2
gerris,1
actian,4

Length,Album
bumper,j
browis,i
belive,h
balolo,g
baldie,f
anilla,e
amulet,d
ambeer,c
aghori,b
adduct,a
 */