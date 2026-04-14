// ProfessionalFactory.java
// Concrete Factory that creates Professional garments
public class ProfessionalFactory implements GarmentFactory {
    // createTop
    public Top createTop() {
        return new ProfessionalTop();
    }

    // createPants
    public Pants createPants() {
        return new ProfessionalPants();
    }

    // createShoes
    public Shoes createShoes() {
        return new ProfessionalShoes();
    }
}
