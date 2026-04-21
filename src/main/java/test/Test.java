package test;

import entities.Machine;
import entities.Salle;
import services.MachineService;
import services.SalleService;
import java.util.Date;
import java.util.List;

public class Test {
    public static void main(String[] args) {

        SalleService salleService = new SalleService();
        MachineService machineService = new MachineService();

        // --- Créer une salle ---
        Salle salle = new Salle("A101");
        salleService.create(salle);
        System.out.println("Salle créée : " + salle);

        // --- Créer une machine ---
        Machine machine = new Machine();
        machine.setRef("MACH-001");
        machine.setDateAchat(new Date());
        machine.setSalle(salle);
        machineService.create(machine);
        System.out.println("Machine créée : " + machine);

        // --- Lister toutes les salles ---
        List<Salle> salles = salleService.findAll();
        System.out.println("Toutes les salles : " + salles);

        // --- Lister toutes les machines ---
        List<Machine> machines = machineService.findAll();
        System.out.println("Toutes les machines : " + machines);
    }
}