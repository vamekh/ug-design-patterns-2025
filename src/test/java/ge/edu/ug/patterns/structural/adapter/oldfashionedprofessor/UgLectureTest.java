package ge.edu.ug.patterns.structural.adapter.oldfashionedprofessor;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UgLectureTest {

    @Test
    public void testAdapter(){
        OldFashionedLecture lecture = new OldFashionedLecture();
        UgLecture fakeUgLecture = new OldFashionedLectureToUgAdapter(lecture);

        fakeUgLecture.projectSlides();
    }
}
