package sn.isi.biblio;

import org.junit.jupiter.api.Test;
import sn.isi.biblio.dao.StudentDAO;
import sn.isi.biblio.model.Student;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class StudentDAOTest {

    private final StudentDAO studentDAO = new StudentDAO();

    @Test
    void testFindAllStudents() {

        List<Student> students = studentDAO.findAll();

        assertNotNull(students);
        assertFalse(students.isEmpty(),
                "La liste des étudiants ne doit pas être vide.");
    }
}