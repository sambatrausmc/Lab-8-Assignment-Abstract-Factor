// CasualFactory.java
// Concrete Factory that creates Casual garments
public class CasualFactory implements GarmentFactory {
    // createTop
    public Top createTop() {
        return new CasualTop();
    }

    // createPants
    public Pants createPants() {
        return new CasualPants();
    }

    // createShoes
    public Shoes createShoes() {
        return new CasualShoes();
    }
}
