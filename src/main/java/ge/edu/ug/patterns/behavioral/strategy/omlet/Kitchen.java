package ge.edu.ug.patterns.behavioral.strategy.omlet;

public class Kitchen {

    private CuisineStyle cuisineStyle;

    public Kitchen(CuisineStyle cuisineStyle) {
        this.cuisineStyle = cuisineStyle;
    }

    public void cookOmlet() {
        System.out.println("Cooking omlet in : " + cuisineStyle.getClass().getSimpleName() + " style");
        cuisineStyle.cookOmlet();
    }

    public void cookDumplings() {
        System.out.println("Cooking dumplings in : " + cuisineStyle.getClass().getSimpleName() + " style");
        cuisineStyle.cookDumplings();
    }
}
