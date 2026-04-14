// GarmentFactory.java
// Abstract Factory for creating a matching family of garments
public interface GarmentFactory {
    // createTop
    Top createTop();
    // createPants
    Pants createPants();
    // createShoes
    Shoes createShoes();
}
