package sn.isi.biblio;

import org.junit.jupiter.api.Test;
import sn.isi.biblio.dao.LoanDAO;
import sn.isi.biblio.model.Loan;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LoanDAOTest {

    private final LoanDAO loanDAO = new LoanDAO();

    @Test
    void testFindAllLoans() {

        List<Loan> loans = loanDAO.findAll();

        assertNotNull(loans);
        assertFalse(loans.isEmpty(),
                "La liste des emprunts ne doit pas être vide.");
    }

    @Test
    void testFindActiveLoans() {

        List<Loan> loans = loanDAO.findActiveLoans();

        assertNotNull(loans);
    }
}