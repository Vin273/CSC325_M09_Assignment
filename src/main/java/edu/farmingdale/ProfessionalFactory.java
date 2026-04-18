package edu.farmingdale;

public class ProfessionalFactory implements GarmentFactory{

    @Override
    public Top createTop() {
        return new ProfesstionalTop();
    }

    @Override
    public Pants createPants() {
        return new ProfesstionalPants();
    }

    @Override
    public Shoes createShoes() {
        return new ProfesstionalShoes();
    }
}
