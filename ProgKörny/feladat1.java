public class feladat1 {
    public static void main(String[] args) {
        int szam1 = Integer.parseInt(System.console().readLine("Adja meg az első számot: "));
        int szam2 = Integer.parseInt(System.console().readLine("Adja meg a második számot: "));

        if(szam1>szam2) {
            System.out.println("Az első szám nagyobb");
        }
        else if(szam1<szam2) {
            System.out.println("A második szám nagyobb");
        }
        else {
            System.out.println("A két szám egyenlő");
        }
    }
}
