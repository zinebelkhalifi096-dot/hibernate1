package test;

import entities.Salle;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import services.SalleService;
import java.util.List;
import static org.junit.Assert.*;

public class SalleServiceTest {

    private SalleService salleService;
    private Salle salle;

    @Before
    public void setUp() {
        salleService = new SalleService();
        salle = new Salle();
        salle.setCode("A101");
        salleService.create(salle);
    }

    @After
    public void tearDown() {
        Salle found = salleService.findById(salle.getId());
        if (found != null) salleService.delete(found);
    }

    @Test
    public void testCreate() {
        assertNotNull(salle.getId());
    }

    @Test
    public void testFindById() {
        Salle found = salleService.findById(salle.getId());
        assertNotNull(found);
        assertEquals(salle.getCode(), found.getCode());
    }

    @Test
    public void testUpdate() {
        salle.setCode("B202");
        assertTrue(salleService.update(salle));
        assertEquals("B202", salleService.findById(salle.getId()).getCode());
    }

    @Test
    public void testDelete() {
        assertTrue(salleService.delete(salle));
        assertNull(salleService.findById(salle.getId()));
    }

    @Test
    public void testFindAll() {
        List<Salle> list = salleService.findAll();
        assertNotNull(list);
        assertTrue(list.size() > 0);
    }
}