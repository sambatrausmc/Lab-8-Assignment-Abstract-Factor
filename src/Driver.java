// Driver.java
// Tests the Abstract Factory pattern for garment families
public class Driver {
    public static void main(String[] args) {
        // create Professional set
        GarmentFactory professional = new ProfessionalFactory();
        System.out.println("Professional Set:");
        System.out.println(professional.createTop().getDescription());
        System.out.println(professional.createPants().getDescription());
        System.out.println(professional.createShoes().getDescription());

        System.out.println();

        // create Casual set
        GarmentFactory casual = new CasualFactory();
        System.out.println("Casual Set:");
        System.out.println(casual.createTop().getDescription());
        System.out.println(casual.createPants().getDescription());
        System.out.println(casual.createShoes().getDescription());

        System.out.println();

        // create Party set
        GarmentFactory party = new PartyFactory();
        System.out.println("Party Set:");
        System.out.println(party.createTop().getDescription());
        System.out.println(party.createPants().getDescription());
        System.out.println(party.createShoes().getDescription());
    }
}
