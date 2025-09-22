public class main {
   public static void main(String[] args) {
      // System.out.println("etape 4");
      Fraction f = new Fraction();
      System.out.println(f.toString());
      assert f.toString().equals("Je suis une fraction.") : "Erreur toString";
   }
}
