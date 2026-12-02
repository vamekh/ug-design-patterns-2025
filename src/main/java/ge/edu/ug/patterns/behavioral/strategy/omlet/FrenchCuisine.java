package ge.edu.ug.patterns.behavioral.strategy.omlet;

public class FrenchCuisine implements CuisineStyle {
    @Override
    public void cookOmlet() {
        System.out.println("Cooking French Omlet with greens and cheese");
    }

    @Override
    public void cookDumplings() {
        System.out.println("Cooking French Dumplings with potatoes and cheese");
    }
}
