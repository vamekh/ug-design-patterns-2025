package ge.edu.ug.patterns.structural.adapter.oldfashionedprofessor;

public class OldFashionedLectureToUgAdapter implements UgLecture{
    private OldFashionedLecture lecture;

    public OldFashionedLectureToUgAdapter(OldFashionedLecture lecture) {
        this.lecture = lecture;
    }

    @Override
    public void readTheory() {
        lecture.readTheory();
    }

    @Override
    public void projectSlides() {
        lecture.drawOnBoard();
    }
}
