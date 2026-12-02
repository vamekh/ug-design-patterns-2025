package ge.edu.ug.patterns.structural.adapter.oldfashionedprofessor;

public class ModernUgLecture implements UgLecture{

    @Override
    public void readTheory() {
        System.out.println("Reading theory");
    }

    @Override
    public void projectSlides() {
        System.out.println("Projecting Slides");
    }
}
