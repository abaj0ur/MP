//Dmytro Dombrovskyi - nr 3
import java.util.Scanner;

//Idea rozwiazania: Podczas obu konwersji usuwamy znaki, ktore nie moga wystepowac w zadanych wyrazeniach w taki sposob, ze, przegladajac wyrazenie, dokonujemy konwersje tylko w
//przypadku napotkania na operandy, operatory i nawiasy (tylko w notacji INF).
//Zaimplementowalem algorytmy konwersji z ONP do INF z minimalna liczba nawiasow i odwrotnej konwersji z usuwaniem zbednych znakow podczas konwersji o zlozonosci n, gdzie n -
// dlugosc wyrazenia aretmetycznego, bo w liniach 118 i 178 petle biegnia przez wyrazenie

//Regula:
//(1) - Jesli priorytet operatora w wezle poddrzewa > od priorytetu operatora w lewym potomku wezla to podwyrazenie w lewym potomku bierzemy w nawias
//(2) - Jesli priorytet operatora w wezle poddrzewa >= od priorytetu operatora w prawym potomku wezla to podwyrazenie w prawym potomku bierzemy w nawias

//Stosy w reprezentacji tablicowej:

class StackArray {
	private final int maxSize; //rozmiar tablicy zawierajacej stos
	private final int[] Elem; //tablica zawierajaca stos
	private int t; //indeks wierzcholku stosu

	public StackArray(int size) { //konstruktor
		maxSize = size; //ustawienie rozmiaru tablicy
		Elem = new int [maxSize]; //tworzenie tablicy dla elementow
		t = maxSize; //teraz brak elementow (rosnie w gore)
	}

	public void push(int x) { //wstawianie elementa x na stosu
		if (t!=0) { //stos nie jest pelny
			--t;
			Elem[t] = x;
		}
	}

	public int pop() { //usuniecie elementa ze stosu (i czasami zwracanie go)
		if (!is_empty()) {
			int x=Elem[t]; //zapisujemy element na wierzcholku stosu
			Elem[t]=0; //i usuwamy go
			t++;
			return x;
		}
		return 0;
	}

	public int top() { //funkcja zwracajaca element na wierzcholku stosu
		if (!is_empty()) return Elem[t];
		return 0;
	}

	public boolean is_empty() { //sprawdzenie czy stos jest pusty
		return (maxSize==t);
	}
}

class Stack_String {
	private final int maxSize; //rozmiar tablicy zawierajacej stos
	private final String[] Elem; //tablica zawierajaca stos
	private int t; //indeks wierzcholku stosu

	public Stack_String(int size) { //konstruktor
		maxSize = size; //ustawienie rozmiaru tablicy
		Elem = new String [maxSize]; //tworzenie tablicy dla elementow
		t = maxSize; //teraz brak elementow (rosnie w gore)
	}

	public void push(String x) { //wstawianie elementa x na stosu
		if (t!=0) { //stos nie jest pelny
			t--;
			Elem[t] = x;
		}
	}

	public String pop() { //usuniecie elementa ze stosu (i czasami zwracanie go)
		if (!is_empty()) {
			String x=Elem[t]; //zapisujemy element na wierzcholku stosu
			Elem[t]=""; //i "usuwamy" go
			t++;
			return x;
		}
		return "";
	}

	public String top() { //funkcja zwracajaca element na wierzcholku stosu
		if (!is_empty()) return Elem[t];
		return "";
	}

	public int counter() { //obliczenie ilosci elementow stosu
		return maxSize-t;
	}

	public boolean is_empty() { //sprawdzenie czy stos jest pusty
		return (maxSize==t);
	}
}

public class Source {
	//funkcja zwracajaca priorytet podanego znaku (im wyzszy priorytet, tym wyzszy kod priorytetu)
	static int priority(char ch) {
		if (ch=='=') return 1;
		else if (ch=='|') return 2;
		else if (ch=='&') return 3;
		else if (ch=='?') return 4; //relacja rownosci
		else if (ch=='<' || ch=='>') return 5;
		else if (ch=='+' || ch=='-') return 6;
		else if (ch=='*' || ch=='/' || ch=='%') return 7;
		else if (ch=='^') return 8;
		else if (ch=='!' || ch=='~') return 9; //negacja, minus unarny
		else if (ch >='a' && ch <='z') return 10;
		return 0; //kod bledu
	}

	//funkcja konwersji z ONP do INF z minimalna liczba nawiasow i z usuwaniem zbednych znakow podczas konwersji
	static void toINF(String input_expr) {
		int operatorsCount=0; //licznik operatorow
		int operandsCount=0; //licznik operandow
		String output_expr; //w wyniku (w przypadku poprawnosci) napis w postaci INF
		Stack_String stack=new Stack_String(input_expr.length()); //stos operandow, a potem i wyrazen, przy obliczeniu ktorych uzywane sa aktualny operator i 2 gorne elementy stosu
		StackArray prioritiesStack=new StackArray(input_expr.length()); //stos priorytetow operacji
		for (int i=0; i<input_expr.length(); i++) { //i in [0,input_expr.length())
			char character=input_expr.charAt(i); //aktualnie przegladany znak wyrazenia
			if (priority(character)!=0) { //podczas konwersji usuwamy znaki, ktore nie moga wystepowac w zadanych wyrazeniach
				if (priority(character)!=10) { //znak jest operatorem
					if (priority(character)!=9) { //dwuargumentowy operator
						//odkladamy ze stosu 2 elementy
						if (character!='=' && character!='^') { //dwuargumentowy lewostronny operator
							if (priority(character)<prioritiesStack.top()) output_expr=stack.pop(); //priorytet aktualnie przegladanego elementu mniejszy od priorytetu elementu
								// znajdujacego sie na stosie
							else output_expr="("+stack.pop()+")"; //Regula (2): priorytet character >= priorytet prioritiesStack.top()
						}
						else { //dwuargumentowy prawostronny operator
							if (priority(character)<=prioritiesStack.top()) output_expr=stack.pop(); //priorytet aktualnie przegladanego elementu nie wiekszy od priorytetu
								// elementu znajdujacego sie na stosie
							else output_expr="("+stack.pop()+")"; //dla dwuargumentowego prawostronnego operatora zmodyfikowana regula (2): priorytet character > priorytet
							// prioritiesStack.top()
						}
						prioritiesStack.pop(); //odkladamy element ze stosu priorytetow
						if (priority(character)<=prioritiesStack.top()) output_expr=stack.pop()+character+output_expr; //priorytet aktualnie przegladanego elementu nie wiekszy od priorytetu
							// elementu znajdujacego sie na stosie
						else output_expr="("+stack.pop()+")"+character+output_expr; //Regula (1): priorytet character > priorytet prioritiesStack.top()
						operatorsCount++; //aktualizacja liczby operatorow
					}
					else { //operator jest minusem unarnym
						String s = stack.pop(); //zapisujemy element z wierzcholku stosu, ktory bedzie usuniety
						if (priority(character)>prioritiesStack.top()) s="("+s+")"; //Regula: Jesli priorytet minusa unarnego w wezle poddrzewa > od priorytetu operatora w
						// potomku wezla to podwyrazenie w potomku bierzemy w nawias: priorytet character > priorytet prioritiesStack.top()
						output_expr=character+s; //aktualizacja wyjscia
					}
					prioritiesStack.pop(); //odkladamy element ze stosu priorytetow
					stack.push(output_expr); //wstawiamy na stos wyrazenie
				}
				else { //znak jest zmienna
					operandsCount++; //aktualizacja liczby operandow
					stack.push(String.valueOf(character));//kladziemy go na stos
				}
				prioritiesStack.push(priority(character)); //kladziemy na stos priorytetow priorytet znaku
			}
		} // koniec konwersji
		//drukowanie wartosci koncowych
		System.out.print("INF:");
		if (operatorsCount==operandsCount-1 && stack.counter()==1) { //nie ma niezgodnosci liczby operatorow i operandow, oraz na stosie znajduje sie dokladnie 1 element
			int len=stack.top().length(); //dlugosc wyniku w postaci INF, znajdujacego sie na stosie
			for (int j=0; j<2*len; j++) { //j in [0,2*len)
				if (j%2!=0) System.out.print(stack.top().charAt(j/2));
				else System.out.print(" ");
			}
			System.out.println();
		}
		else System.out.println(" error"); //inaczej wypisujemy informacje o bledzie
	}

	//funkcja konwersji z INF do ONP z usuwaniem zbednych znakow podczas konwersji
	public static void toONP(String input_expr) {
		String output_expr=""; //w wyniku (w przypadku poprawnosci) napis w postaci ONP
		Stack_String stack=new Stack_String(input_expr.length()); //stos ktory moze skladac sie z operatorow i nawiasu otwierajacego
		int openCount=0; //licznik nawiasow otwierajacych
		int closedCount=0; //licznik nawiasow otwierajacych
		int stan=0; //stan ze zbioru stanow Q={0,1,2}
		boolean f=true; //pomocnicza zmienna logiczna, ktora przyjmie wartosc false od razu jak znajdziemy niepoprawnie wstawiony nawias
		for (int i=0; i<input_expr.length(); i++) { //i in [0,input_expr.length())
			char character=input_expr.charAt(i); //aktualnie przegladany znak output_expr
			if (priority(character)!=0 || character=='(' || character==')') { //podczas konwersji usuwamy znaki, ktore nie moga wystepowac w zadanych wyrazeniach (nawiasy
				//moga wystepowac)
				//zmieniamy stany lub przerywamy dzialanie automatu, ktory jest podany w tresci zadania
				if (priority(character)>0 && priority(character)<9) { //dwuargumentowy operator
					if (stan==1) {
						stan=0;
						while (!stack.is_empty()) {	//petla wykona sie dopoki stos nie bedzie pusty
							String Top=stack.top(); //zapisujemy element ze stosu
							int Priority=priority(Top.charAt(0)); //priorytet zapisanego elementu
							if (priority(character)<=Priority) { //priorytet aktualnie przegladanego elementu nie wiekszy od priorytetu elementu znajdujacego sie na stosie
								if ((String.valueOf(character).equals("=") && Top.equals("=")) || (String.valueOf(character).equals("^") && Top.equals("^"))) break; //jesli
								//aktualnie przegladany i znajdujacy sie na stosie elementy sa dwuargumentowymi operatorami prawostronnymi, to wychodzimy z wewnetrzej petli
								else output_expr+=stack.pop(); //wrzucamy element dopiero znajdujacy sie na stosie do wyniku
							}
							else break; //jesli ten element jest mniejszy od aktualnie przegladanego, wychodzimy z wewnetrzej petli
						}
						stack.push(String.valueOf(character)); //kladziemy na stos element aktualnie przegladany
					}
					else { //jesli aktualny stan jest rozny od 1
						//nastepuje przerywanie dzialania automatu, wiec wychodzimy ze wszystkich petli
						f=false;
						break;
					}
				}
				else if (priority(character)==9) { //operator jest minusem unarnym
					if (stan!=1) {
						stan=2;
						while (!stack.is_empty()) { //petla wykona sie dopoki stos nie bedzie pusty
							String Top=stack.top(); //zapisujemy element ze stosu
							int Priority=priority(Top.charAt(0)); //priorytet zapisanego elementu
							if (priority(character)<Priority) { //priorytet aktualnie przegladanego elementu nie wiekszy od priorytetu elementu znajdujacego sie na stosie
								//if ((String.valueOf(character).equals("~") && Top.equals("~")) || (String.valueOf(character).equals("!") && Top.equals("!"))) break; //jesli
								//aktualnie przegladany i znajdujacy sie na stosie elementy sa minusem unarnym, to wychodzimy z wewnetrzej petli
								output_expr+=stack.pop(); //wrzucamy element dopiero znajdujacy sie na stosie do wyniku
							}
							else break; //jesli ten element jest mniejszy od aktualnie przegladanego, wychodzimy z wewnetrzej petli
						}
						stack.push(String.valueOf(character)); //kladziemy na stos element aktualnie przegladany
					}
					else { //jesli aktualny stan jest rowny 1
						//nastepuje przerywanie dzialania automatu, wiec wychodzimy ze wszystkich petli
						f=false;
						break;
					}
				}
				else if (priority(character)==10) { //znak jest zmienna
					if (stan!=1) {
						output_expr+=character; //wrzucamy zmienna do wyniku
						stan=1;
					}
					else { //jesli aktualny stan jest rowny 1
						//nastepuje przerywanie dzialania automatu, wiec wychodzimy ze wszystkich petli
						f=false;
						break;
					}
				}
				else if (character=='(') { //znak jest nawiasem otwierajacym
					if (stan!=1) {
						stack.push(Character.toString(character)); //kladziemy go na stos
						openCount++; //aktualizacja liczby nawiasow otwierajacych
						stan=0;
					}
					else { //jesli aktualny stan jest rowny 1
						//nastepuje przerywanie dzialania automatu, wiec wychodzimy ze wszystkich petli
						f=false;
						break;
					}
				}
				else if (character==')') { //znak jest nawiasem zamykajacym
					closedCount++; //aktualizacja liczby nawiasow otwierajacych
					while (!stack.is_empty()) { //petla wykona sie dopoki stos nie bedzie pusty
						String curr=stack.pop(); //zapisujemy element z wierzcholku stosu, ktory bedzie usuniety
						if (curr.equals("(")) break; //jesli zapisany element jest nawiasem zamykajacym, to wychodzimy ze wszystkich petli
						else output_expr+=curr; //inaczej wrzucamy zmienna do wyniku
					}
					if (stan!=1) { //jesli aktualny stan jest rozny od 1
						//nastepuje przerywanie dzialania automatu, wiec wychodzimy ze wszystkich petli
						f=false;
						break;
					}
				}
				if (closedCount>openCount) {  //znalezlismy nawias zamykajacy, ktory nie bedzie mial odpowiedniego mu nawiasa otwierajacego
					//wychodzimy ze wszystkich petli
					f=false;
					break;
				}
			}
		}
		//drukowanie wartosci koncowych
		System.out.print("ONP:");
		if (f && openCount==closedCount && stan==1) { //zmienna f ma wartosc true (jeszcze nie ma znalezionego bledu), ilosc nawiasow otwierajacych rowna sie ilosci nawiasow
			// otwierajacych oraz stan ma wartosc 1 (jest koncowy)
			while (!stack.is_empty()) //petla wykona sie dopoki stos nie bedzie pusty
				output_expr+=stack.pop(); //wrzucamy dopiero znajdujacy sie na stosie element do wyniku
			int len=output_expr.length(); //dlugosc wyniku w postaci INF, znajdujacego sie na wyjsciu
			for (int j=0; j<2*len; j++) { //j in [0,2*len)
				if (j% 2!=0) System.out.print(output_expr.charAt(j/2));
				else System.out.print(" ");
			}
			System.out.println();
		}
		else System.out.println(" error"); //inaczej wypisujemy informacje o bledzie
	}

	public static void main(String[] args) {
		int z; //ilosc linii
		String line; //linia
		Scanner in = new Scanner(System.in); //obiekt 'in'
		z = in.nextInt(); //podanie liczby zestawow
		for (int k = 1; k <= z; k++) { //wykona sie 'z' razy
			line = in.next(); //podanie typu notacji
			String input_expr = in.nextLine(); //podanie wyrazenia arytmetycznego lub instrukcji przypisania
			if (line.equals("ONP:")) toINF(input_expr); //wywolanie funkcji konwersji z ONP do INF
			else toONP(input_expr); //wywolanie funkcji konwersji z INF do ONP
		}
	}
}

/*
dane wejsciowe

6
ONP: ab+~
INF: a=b=c
ONP: a/bc-
INF: (a=b)=c
ONP: a
INF: a+b|cd

wyniki
INF: ~ ( a + b )
ONP: a b c = =
INF: error
ONP: a b = c =
INF: a
ONP: error
*/