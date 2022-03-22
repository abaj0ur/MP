//Dmytro Dombrovskyi - nr 3
import java.util.Scanner;

//Zaimplementowalem algorytm Kadane(Maksymalna podtablica 2D o najmniejszej liczbie elementow) o zlozonosci max(n, m))^3, bo
//w liniach 16,17,20 oraz 34,35,38 w ktorych sa po 3 petle:
//- zewnetrzna petla biegnie przez wszystkie wiersze
//- srodkowa petla biegnie przez wiersze zaczynajac od indeksu rowStart, czyli srednio biegnie przez n/2 wiersze
//- wewnetrzna petla biegnie przez wszystkie kolumny

public class Source{
    //funkcja znajdowania maksymalnej prostokatnej podmacierzy

    private static void max_subarray(int[][] arr,int n,int m,int k){
        int[][] arr_sum = new int[n + 1][m]; //pomocnicza dwuwymiarowa tablica o n+1 wierszach
        for (int i = 0; i < n; i++) { //wiersze, i in [0,n)
            for (int j = 0; j < m; j++) { //kolumny, j in [0,m)
                arr_sum[i + 1][j] = arr[i][j] + arr_sum[i][j]; //element i-tego wiersza pomocniczej tablicy rowna sie sumie elementow pierwszych 'i' wierszy w tej kolumnie
            }
        }
        long max_sum = -1; //aktualna suma maksymalnej podtablicy, -1 to wartosc max_sum, gdy nieujemne liczby nie wystepuja, suma intow ma typ long
        int min_number=Integer.MAX_VALUE; //w wyniku najmniejsza ilosc elementow podtablicy o maksymalnej sumie
        //na poczatku wyznaczmy sume maksymalnej podtablicy

		for (int r_begin = 0; r_begin < n; r_begin++) { //wiersze, r_begin in [0,n)
            for (int r = r_begin; r < n; r++) { //wiersze, r in [r_begin,n)
				//algorytm Kadane dla jednowymiarowej tablicy
                long sum = 0; //suma potencjalnie maksymalnej podtablicy, suma intow ma typ long
                for (int c = 0; c < m; c++) { //kolumny, c in [0,m)
                    sum = sum + arr_sum[r + 1][c] - arr_sum[r_begin][c]; //sumowanie wartosci elementow podtablic
                    if (sum < 0) sum = 0;
                    else if (max_sum < sum) max_sum = sum; //aktualizacja sumy maksymalnej podtablicy
                }
            }
        }
        //drukowanie wartosci koncowych
        if (max_sum == -1) { //wszystkie elementy sa ujemne
            System.out.println(k+": n = "+n+" m = "+m+", s = "+0+", mst is empty"); //suma pustej tablicy wynosi 0
        }
        else {
            int col_begin = 0, col_end = 0, row_begin = 0, row_end = 0; //indeksy wynikowej podtablicy
            boolean f=false;  //pomocnicza zmienna logiczna, ktora przyjmie wartosc true od razu jak znajdziemy piersze wystapienie 0 w tablicy, ktorej suma maksymalnej podtablicy wynosi 0
			//mamy sume maksymalnej podtablicy, wiec wyznaczmy polozenie maksymalna podtablicy o najmniejszej liczbie elementow

			for (int r_begin = 0; r_begin < n && !f; r_begin++) { //wiersze, zewnetrzna petla wykona sie dopoki r_begin in [0,n) i f==false
                for (int r = r_begin; r < n && !f; r++) { //wiersze, srodkowa petla wykona sie dopoki r in [r_begin,n) i f==false
                    long sum = 0; //suma potencjalnie maksymalnej podtablicy, suma intow ma typ long
                    int curr_c_begin = 0; //aktualny poczatkowy indeks kolumny potencjalnie maksymalnej podtablicy
                    for (int c = 0; c < m && !f; c++) { //kolumny, zewnetrzna petla wykona sie dopoki c in [0,m) i f==false
                        sum += arr_sum[r + 1][c] - arr_sum[r_begin][c]; //sumowanie wartosci elementow podtablic
                        if (sum <= 0) { //gdy suma niedodatnia, to
							curr_c_begin = c + 1; //maksymalna podtablica o niezerowej maksymalnej sumie nie moze sie zaczynac od kolumny o indeksie in [0,c]
                            if (max_sum==0 && sum==0 && r==r_begin) { //wynikowe polozenie maksymalnej podtablicy o zerowej maksymalnej sumie
								col_begin = col_end = c;
								row_begin = row_end = r;
                                f=true; //znalezlismy polozenie wynikowej podtablicy, wiec wychodzimy ze wszystkich petli
                            }
                            sum = 0;
                        } else if (max_sum == sum) {
                            int number = (r - r_begin + 1) * (c - curr_c_begin + 1); //ilosc elementow podtablicy o maksymalnej sumie
                            if (number<min_number) { //co najmniej jeden raz warunek zajdzie, bo domyslna wartosc min_number=Integer.MAX_VALUE
								min_number = number; //aktualizacja najmniejszej liczbie elementow podtablicy o maksymalnej sumie
								//aktualizacja polozenia maksymalnej podtablicy o dodatniej maksymalnej sumie
								col_begin = curr_c_begin;
								col_end = c;
                                row_begin = r_begin;
                                row_end = r;
                            }
                        }
                    }
                }
            }
            System.out.println(k+": n = "+n+" m = "+m+", s = "+max_sum+", mst = a["+row_begin+".."+row_end+"]["+col_begin+".."+col_end+"]"); //dane maksymalnej podtablicy
        }
    }

	public static void main(String[] args){
        int nz, z; //numer zestawu oraz ilosc zestawow
		int[][] a; //dwuwymiarowa tablica a
        int n,m; //wymiary tablicy a
        Scanner in = new Scanner(System.in); //obiekt 'in'
        z = in.nextInt(); //podanie liczby zestawow
        for (int k = 1; k <= z; k++) { //wykona sie 'z' razy
            nz = in.nextInt(); //podanie numeru zestawu
            in.next(); //pomijamy dwukropek
            //podajemy wymiary tablicy
            n = in.nextInt();
            m = in.nextInt();
            a=new int[n][m]; //dwuwymiarowa tablica o wczytanych wymiarach n, m
            for (int i = 0; i < n; i++) //podajemy tablice
                for (int j = 0; j < m; j++)
                    a[i][j] = in.nextInt();
            //wywolanie funkcji
            max_subarray(a,n,m,k);
        }
    }
}

/*
dane wejsciowe

		8

		1 : 1 1
		144282404

		2 : 1 1
		-1

		3 : 1 2
		1574252908 1005938834

		4 : 4 1
		0
		0
		0
		2

		5 : 2 2
		1 -1
		1 1

		6 : 1 5
		2 3 -3 -2 5

		7 : 2 3
		-3 0 -1
		-2 -3 0

		8 : 50 50
		-4 3 -1 1 5 7 9 4 8 -9 -6 -1 1 5 0 -7 4 -5 0 -4 -6 -4 8 10 7 6 10 2 9 7 -4 2 8 -2 -6 7 -6 -6 -10 7 9 4 -1 6 -7 -7 -8 -1 -1 -5
		-3 1 -3 6 5 3 -4 -5 0 2 3 0 1 -8 6 2 -7 -10 5 -10 2 -5 -6 7 6 -4 -9 -3 8 -7 -1 -6 -6 6 -1 -8 -3 6 -4 2 5 -9 3 -1 -2 5 -5 -7 3 -9
		-9 1 1 0 1 1 -3 -2 -2 1 8 -9 -4 3 -3 -5 -7 2 1 -1 -1 -1 -2 9 -6 3 1 -1 -3 -5 -9 -10 6 6 8 -9 3 1 -8 1 -1 0 -2 3 -5 -6 5 -1 -6 -4
		0 -6 8 -9 -9 -4 3 -3 4 -4 0 -5 -1 6 -5 1 -2 2 8 -2 4 -7 -6 -1 -9 2 -5 -9 5 9 -3 2 9 -2 6 -4 2 1 8 5 0 5 6 -1 7 -4 -2 -7 9 -3
		2 -6 -1 -6 0 -6 -7 -3 6 -10 -4 -8 -5 9 0 -7 4 -6 -5 -10 -9 2 -9 -7 7 -6 7 9 -4 -6 -8 -1 -5 -3 -8 -9 -3 -4 -7 8 -8 -4 -2 -5 3 -6 8 0 0 -1
		3 -7 4 9 -2 -1 8 7 0 -8 -1 7 -2 1 6 -8 -4 2 2 6 5 -4 -9 6 7 0 4 -4 8 0 -9 0 5 -3 2 -1 3 0 6 8 7 5 3 10 -3 -9 -3 1 3 -4
		-3 -2 0 -3 1 -9 5 9 -7 -9 1 -2 -6 -2 3 -8 -6 3 3 -3 9 -4 5 6 0 5 -5 3 0 -9 4 1 -6 7 -5 5 -9 -8 -6 1 -1 -9 -6 5 0 0 3 -6 -6 4
		8 -6 -3 -4 -7 -10 -6 -7 0 1 1 6 6 5 1 2 8 7 -4 6 6 0 2 9 -2 -2 -7 -1 -6 0 -10 4 -9 -2 3 0 4 7 5 -3 -3 -4 9 -3 9 0 -4 -7 -6 9
		10 8 7 -2 -8 -3 -8 9 7 -8 3 8 -1 1 5 5 -1 7 2 -5 2 -2 7 -8 1 4 3 0 8 -6 -4 5 -5 -8 -3 2 -5 -3 -3 -7 -1 0 5 -6 8 8 -5 3 9 -3
		-1 6 -6 2 8 7 -10 0 -8 -8 1 9 -8 -9 6 8 4 3 6 8 4 -7 7 -4 5 -2 -5 9 -7 0 -10 -3 -6 -7 1 4 -3 -3 -5 -2 -2 -7 -3 6 2 -9 1 0 -9 -5
		2 2 3 -2 0 0 -6 -3 1 0 0 8 10 -8 -9 5 -9 -1 6 3 -3 3 3 9 -4 6 -9 7 -5 9 10 9 -3 -3 -8 5 -3 2 9 -9 -2 -1 -9 -9 9 2 9 -3 -9 7
		-4 -4 -10 -3 9 9 -2 -7 8 -3 -9 -4 4 -10 -8 7 -3 -4 7 0 0 4 -2 -9 -9 3 -5 -6 -7 -3 1 10 8 0 -5 5 -8 5 9 5 -1 -10 8 -4 -3 6 -2 4 7 6
		0 6 -5 5 4 -3 -4 7 6 -2 -6 6 10 8 -6 -1 8 -6 4 1 -7 -1 2 -1 1 7 0 -10 10 -8 -4 -9 -3 4 -3 3 -6 6 9 6 -4 2 -5 0 -8 -9 -5 7 -2 -3
		-7 5 -1 3 9 5 5 -5 1 -8 10 1 7 5 7 -4 1 -5 1 7 -2 -8 7 1 9 4 -9 -10 -2 -7 5 5 -2 -5 -4 -4 4 -1 9 7 1 4 -6 7 -9 0 -1 -8 0 2
		2 5 9 8 -4 -4 8 0 3 8 -6 6 -6 -2 -5 2 -5 3 -4 6 -2 -9 1 0 -10 -6 -9 -7 -3 -10 -8 -2 -2 4 -2 9 6 -9 3 1 1 6 -10 -9 -7 -3 2 6 -10 -10
		8 6 -3 -4 -4 9 0 -4 -6 -1 -10 -2 -10 9 -4 -7 3 2 4 -1 10 8 -5 -3 4 -10 6 -6 5 0 6 9 -1 9 -2 -9 9 4 2 -7 -4 5 7 -9 -9 -2 -4 1 6 -9
		-8 6 -8 -2 -10 8 4 3 4 5 -7 -4 -4 -8 -3 -7 -9 5 -9 -5 4 2 -9 -9 -9 6 3 -9 -2 10 -4 -1 -9 -5 6 -2 -6 5 -3 -7 -8 10 5 -2 3 -4 -8 2 -7 -1
		2 8 8 -5 10 10 -1 -5 -6 2 3 7 9 10 5 5 -1 8 0 4 7 1 -7 -8 8 -7 -5 7 -4 -5 -9 10 -5 -2 4 -8 -5 0 -7 4 -2 -9 -9 7 5 8 5 1 9 -9
		2 9 9 8 -5 9 2 1 -1 -10 -1 -1 7 -6 7 -2 8 4 -9 -4 10 6 1 10 6 -5 -5 -9 6 -2 10 -9 4 -8 2 2 8 -10 -5 9 -6 -7 8 2 -2 -2 0 -4 0 5
		4 0 -3 -6 -7 2 4 -2 2 6 3 -7 -7 2 -5 8 8 -7 8 -8 9 7 -9 5 1 9 -4 -9 7 -9 -5 -8 0 0 1 -8 2 -4 2 -6 -9 0 1 7 -1 6 3 -5 9 7
		8 5 -5 7 -1 4 -9 5 -6 -4 8 2 3 2 0 -2 -7 4 5 10 -8 -8 -10 2 -1 -5 -2 1 -10 -6 -3 8 3 1 5 10 -6 5 -7 6 3 3 3 9 5 5 -2 -1 -6 0
		3 -1 10 -6 -4 9 -3 7 -9 3 9 -3 2 3 -9 -10 -2 6 5 10 9 3 8 3 0 9 -3 -2 -3 -2 -7 -3 0 8 6 7 5 -10 -7 3 5 9 -8 0 4 -1 3 4 7 0
		1 6 1 -10 -6 1 2 9 -1 9 -8 -3 3 -1 5 -10 -6 -2 -4 -3 10 8 7 -3 7 -1 -6 0 0 -7 0 -8 -9 -5 7 7 -5 -1 9 -9 -2 9 -6 8 5 -5 -3 4 8 4
		-1 3 4 8 0 -5 2 -2 6 7 9 -9 -8 -9 1 -4 -5 -9 -1 -8 3 8 -3 2 -6 0 -6 -8 9 1 2 -4 -4 7 2 3 8 1 -2 -2 -4 -1 7 -4 1 0 9 -1 -5 -5
		-7 -8 -7 4 -5 6 10 3 -4 -9 7 -6 3 1 -1 -6 7 0 8 7 -8 6 8 4 -9 5 -9 -4 -5 -9 9 1 3 -10 6 -9 -6 -4 -7 -4 5 5 3 -3 7 3 4 -7 9 1
		9 -8 7 -9 -6 3 -2 -3 -1 1 4 -2 -9 2 8 6 4 6 -1 -9 6 2 9 -2 7 -3 -2 1 -9 2 -1 2 1 5 3 10 -2 -4 -8 6 -9 9 -2 4 -2 -3 -8 6 -3 3
		-7 5 -5 -6 -1 -3 9 0 4 4 9 4 1 10 7 2 4 4 1 1 -7 9 -6 -5 0 -3 8 -5 8 8 -1 -5 0 -3 5 -4 -7 -6 -3 2 -2 10 -4 -6 10 8 -1 8 -2 -7
		-10 -8 0 -7 4 7 -8 -8 9 7 -7 3 6 -5 -2 3 2 0 1 4 0 -1 -7 7 4 5 6 2 1 -9 4 2 10 8 7 9 -2 5 -2 9 4 2 5 0 -6 9 7 -5 -4 -8
		3 -5 2 -10 8 -10 -8 -6 4 5 -10 -9 5 8 -6 5 2 -9 -6 -7 -8 1 2 8 1 8 7 -3 10 2 -2 -1 1 0 -10 7 8 5 -2 -9 -1 0 -2 6 7 -7 0 -4 6 2
		8 4 7 -8 -7 0 -9 4 -2 -10 -6 0 3 6 -4 -5 -2 -5 -9 -2 -5 -1 0 7 -6 9 6 -1 -9 4 -8 -10 8 -3 -9 -5 6 -9 9 6 0 -5 -9 9 8 5 -1 2 -7 7
		-5 8 9 9 9 0 -1 3 9 7 -5 -4 6 -1 4 4 -4 -2 -7 4 8 7 0 -9 10 -4 -9 -5 9 -9 3 -7 3 -1 5 -10 -9 -1 1 2 7 -6 -3 5 -2 -7 -7 -8 6 -2
		-6 4 7 3 -6 1 1 -3 -6 -5 0 -9 -1 8 1 -8 7 -2 2 -2 -2 -3 -5 5 -10 -9 4 -2 -9 1 5 -2 -6 6 -4 6 6 0 2 5 -2 8 0 8 -5 4 6 4 -9 -9
		6 -3 8 -10 6 -2 -5 -5 -4 8 5 8 7 3 -9 8 4 8 -2 8 0 4 9 -3 -10 6 -4 -6 9 1 5 4 4 2 5 -7 -10 9 1 -3 -1 -8 -3 4 6 -8 0 -2 -8 2
		-1 -1 4 9 -4 6 -6 5 8 2 7 7 -7 6 -10 -8 -6 1 0 -5 -2 8 -5 -6 10 0 2 6 -8 -5 9 -3 -6 -4 -6 -6 8 -10 -1 3 1 3 4 10 -8 -7 -3 2 3 9
		6 -5 -3 -1 1 -3 1 -3 8 -7 -7 -5 -5 -2 -6 -4 -6 7 3 -2 2 9 -2 5 4 0 2 -10 6 -9 -10 2 -7 3 -5 -1 -6 6 3 -8 8 1 1 3 -7 5 8 -6 -9 3
		-4 10 1 0 4 8 -7 -6 -6 8 0 -10 -10 -9 4 7 1 9 -8 8 1 0 -1 -1 6 -8 0 3 6 -8 -7 -8 8 -7 8 1 -3 3 -6 9 -2 2 8 -7 8 -8 -6 3 -3 6
		10 -10 10 -4 3 -5 5 -3 -9 -9 4 8 -9 4 3 -6 8 -9 -5 0 -2 -4 4 6 7 8 9 9 -7 7 7 1 -3 9 1 -8 -3 -2 10 5 -6 -3 5 -5 -9 -5 -7 6 -9 -5
		-9 6 8 9 -6 -1 3 -10 -8 8 0 -7 -10 9 -4 8 1 7 4 9 4 -2 -5 -9 -6 -1 9 0 -6 3 -2 5 8 9 8 -2 -2 -1 5 -4 -2 9 -1 -10 0 1 -4 -7 2 4
		-9 9 -3 -7 1 5 2 -8 1 0 10 -3 -1 -9 -3 0 1 -2 -6 3 1 5 5 -5 1 -4 1 8 -5 4 2 -8 10 -6 5 5 -10 -6 6 -8 -1 0 -9 7 0 -4 -3 -7 4 9
		-3 3 -8 3 -8 -6 -5 -4 1 -10 3 -9 -2 1 8 2 7 -2 -3 -9 -3 8 1 -9 3 6 3 0 -1 -6 -8 -1 4 4 2 -4 -3 8 7 1 -7 3 -9 -4 -7 -7 5 -9 -1 -7
		1 3 2 5 5 8 7 3 -1 -8 9 -8 3 -4 -10 -3 -9 0 4 -5 4 0 6 0 5 -9 -7 3 -7 2 5 -1 7 0 10 -1 -3 -5 4 -9 -9 4 -7 -2 8 -7 2 8 -9 -2
		5 1 -1 -7 0 -7 10 -2 1 -4 9 -5 -10 -3 -2 -3 8 0 7 -4 -8 -9 -5 -1 7 1 -1 -3 -4 0 0 3 -9 -2 -6 6 -7 9 6 -9 -8 10 2 -2 -3 -6 2 3 8 2
		3 -3 10 3 -1 -5 1 -3 2 8 7 8 -7 8 6 1 -8 0 5 -6 2 7 -7 9 -4 5 -3 4 0 7 -6 2 2 -5 6 3 -9 5 0 -5 -8 2 0 0 -3 -7 -1 8 6 6
		8 -5 7 4 -6 -5 9 0 4 -2 -10 -6 2 -8 -3 -4 -7 -6 2 -5 9 2 -1 3 -5 1 5 0 0 -9 -8 5 -8 -1 6 10 0 1 2 6 8 6 0 -8 4 -9 -9 3 10 -6
		6 1 -5 -8 6 -10 8 8 1 -6 -3 3 7 -3 8 -10 3 6 -7 -5 -5 -3 -2 -6 8 2 4 -1 -1 8 7 2 -6 -10 0 -7 -1 -4 -10 -1 5 2 -5 -1 2 -2 -7 -1 7 4
		3 1 8 8 1 7 3 8 4 -4 6 6 2 4 10 1 2 2 -7 10 -9 -2 7 -4 2 5 -4 -9 -3 -9 4 1 1 7 -2 1 6 8 4 5 8 -6 -8 3 1 -2 -3 6 -6 -3
		-4 7 -7 5 -2 -2 -9 6 1 -8 -1 3 -4 2 3 -3 8 -4 -9 9 3 9 4 -8 -8 -7 -4 8 7 -2 -1 -1 -8 9 9 -8 3 -9 -4 -1 0 6 2 -7 -4 5 9 -5 3 4
		5 -9 -8 -6 8 -6 2 8 -8 9 8 -10 -6 -2 -7 -4 -3 7 -9 7 -3 9 -9 -9 -6 -7 -8 -1 -4 7 -6 3 9 5 -8 -4 -1 8 -9 -6 8 -2 3 -7 -1 0 7 2 -8 -4
		-10 9 1 -7 -1 5 7 -5 0 -10 -4 -5 3 -9 -3 -7 6 1 -7 -9 4 1 -5 8 -6 3 5 -1 -3 8 -6 -7 -1 4 4 -10 -3 -8 -5 5 2 -9 9 0 2 -4 5 5 9 -7
		7 -9 3 -6 -9 0 1 -7 -4 0 5 3 -8 3 5 2 10 6 -8 8 1 -4 4 1 -4 9 1 0 8 -4 -5 -5 9 -3 -7 7 9 -3 -8 -3 1 1 4 -10 3 3 5 -6 6 4

wyniki
1: n = 1 m = 1, s = 144282404, mst = a[0..0][0..0]
2: n = 1 m = 1, s = 0, mst is empty
3: n = 1 m = 2, s = 2580191742, mst = a[0..0][0..1]
4: n = 4 m = 1, s = 2, mst = a[3..3][0..0]
5: n = 2 m = 2, s = 2, mst = a[0..1][0..0]
6: n = 1 m = 5, s = 5, mst = a[0..0][4..4]
7: n = 2 m = 3, s = 0, mst = a[0..0][1..1]
8: n = 50 m = 50, s = 329, mst = a[5..45][0..25]
 */