// PartyFactory.java
// Concrete Factory that creates Party garments
public class PartyFactory implements GarmentFactory {
    // createTop
    public Top createTop() {
        return new PartyTop();
    }

    // createPants
    public Pants createPants() {
        return new PartyPants();
    }

    // createShoes
    public Shoes createShoes() {
        return new PartyShoes();
    }
}
