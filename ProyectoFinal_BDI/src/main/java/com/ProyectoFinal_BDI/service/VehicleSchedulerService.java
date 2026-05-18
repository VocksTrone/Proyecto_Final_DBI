package com.ProyectoFinal_BDI.service;

import com.ProyectoFinal_BDI.entity.Vehicle;
import com.ProyectoFinal_BDI.repository.VehicleRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class VehicleSchedulerService {

    private final VehicleRepository vehicleRepository;

    public VehicleSchedulerService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    // Se ejecuta todos los días a la medianoche
    @Scheduled(cron = "0 0 0 * * ?")
    @Transactional
    public void expireOldVehicles() {
        LocalDate oneYearAgo = LocalDate.now().minusYears(1);
        
        List<Vehicle> vehiclesToExpire = vehicleRepository.findByStatusAndActivationDateBefore("ACTIVO", oneYearAgo);
        
        for (Vehicle v : vehiclesToExpire) {
            v.setStatus("INACTIVO_VENCIDO");
            v.setActive(false);
            vehicleRepository.save(v);
        }
        
        if (!vehiclesToExpire.isEmpty()) {
            System.out.println("Scheduler: Se han vencido automáticamente " + vehiclesToExpire.size() + " tarjetas de circulación.");
        }
    }

    /**
     * Demo inteligente: divide los vehiculos activos en 3 grupos:
     * - 1er tercio: 13 meses atras -> quedan VENCIDOS
     * - 2do tercio: 11 meses atras -> proximos a vencer (~30 dias)
     * - 3er tercio: sin cambio    -> siguen ACTIVOS normales
     */
    @Transactional
    public void simulateTimePassageAndExpire() {
        List<Vehicle> active = vehicleRepository.findByStatus("ACTIVO");
        if (active.isEmpty()) return;

        int total = active.size();
        int third = Math.max(1, total / 3);

        for (int i = 0; i < total; i++) {
            Vehicle v = active.get(i);
            if (i < third) {
                v.setActivationDate(LocalDate.now().minusMonths(13));
            } else if (i < third * 2) {
                v.setActivationDate(LocalDate.now().minusMonths(11));
            }
            vehicleRepository.save(v);
        }
        expireOldVehicles();
    }

    /** Resetea todas las fechas a hoy para poder repetir el demo */
    @Transactional
    public void resetAllDates() {
        List<Vehicle> all = vehicleRepository.findAll();
        for (Vehicle v : all) {
            v.setActivationDate(LocalDate.now());
            v.setStatus("ACTIVO");
            v.setActive(true);
            vehicleRepository.save(v);
        }
    }
}
