public class Hanoj {
    static int tahy = 0;

    static void presun(int n, char odkud, char kam, char pomocny) {
        if (n == 0) return;
        presun(n - 1, odkud, pomocny, kam);
        tahy++;
        System.out.println(tahy + ". disk " + n + ": " + odkud + " -> " + kam);
        presun(n - 1, pomocny, kam, odkud);
    }

    public static void main(String[] args) {
        presun(3, 'A', 'B', 'C');
    }
}
