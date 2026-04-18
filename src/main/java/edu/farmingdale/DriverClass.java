package edu.farmingdale;

public class DriverClass {
    static void main() {


        GarmentFactory professionalFactory = new ProfessionalFactory();
        Top top = professionalFactory.createTop();
        Pants pants = professionalFactory.createPants();
        Shoes shoes = professionalFactory.createShoes();

        top.wear();
        pants.wear();
        shoes.wear();

        GarmentFactory casualFactory = new CasualFactory();
        Top top2 = casualFactory.createTop();
        Pants pants2 = casualFactory.createPants();
        Shoes shoes2 = casualFactory.createShoes();

        top2.wear();
        pants2.wear();
        shoes2.wear();

        GarmentFactory partyFactory = new PartyFactory();
        Top top3 = partyFactory.createTop();
        Pants pants3 = partyFactory.createPants();
        Shoes shoes3 = partyFactory.createShoes();

        top3.wear();
        pants3.wear();
        shoes3.wear();
    }
}
