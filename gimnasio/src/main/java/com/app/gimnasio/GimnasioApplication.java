package com.app.gimnasio;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;


import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.app.gimnasio.model.Plan;
import com.app.gimnasio.model.Sesion;
import com.app.gimnasio.model.Socio;
import com.app.gimnasio.repository.*;

@SpringBootApplication
public class GimnasioApplication implements CommandLineRunner {

	private final AccesoRepository accesoRepository;
	private final ActividadRepository actividadRepository;
	private final MonitorRepository monitorRepository;
	private final PlanRepository planRepository;
	private final ReservaClaseRepository reservaClaseRepository;
	private final SalaRepository salaRepository;
	private final SesionRepository sesionRepository;
	private final SocioRepository socioRepository;
	private final SuscripcionRepository suscripcionRepository;

	public GimnasioApplication(
			AccesoRepository accesoRepository,
			ActividadRepository actividadRepository,
			MonitorRepository monitorRepository,
			PlanRepository planRepository,
			ReservaClaseRepository reservaClaseRepository,
			SalaRepository salaRepository,
			SesionRepository sesionRepository,
			SocioRepository socioRepository,
			SuscripcionRepository suscripcionRepository) {
		this.accesoRepository = accesoRepository;
		this.actividadRepository = actividadRepository;
		this.monitorRepository = monitorRepository;
		this.planRepository = planRepository;
		this.reservaClaseRepository = reservaClaseRepository;
		this.salaRepository = salaRepository;
		this.sesionRepository = sesionRepository;
		this.socioRepository = socioRepository;
		this.suscripcionRepository = suscripcionRepository;
	}

	public static void main(String[] args) {
		SpringApplication.run(GimnasioApplication.class, args);
	}

	@Override
	public void run(String... args) {
		Scanner sc = new Scanner(System.in);
		//System.out.print("Ingrese el DNI del socio: ");
		//String dni = sc.nextLine();

		//Socio socio = socioRepository.findByDni(dni);
		//System.out.println(socio);
		/*System.out.println("Elige una opcion");
		System.out.println("--------------------");
		int opc = sc.nextInt();
		switch (opc) {
			case 1 -> {}
			case 2 -> {}
			case 3 -> {}
			case 4 -> {}
			case 5 -> {}
			case 6 -> {}
			case 7 -> {}
			case 8 -> {}
			case 9 -> {}
			case 10 -> {}
		}*/
		List<Object[]> g = suscripcionRepository.findSociosWithActiveSuscriptions();
		for (Object[] o : g) {
			Long id = (Long) o[0];
			String nombre = (String) o[1];
			String apellidos = (String) o[2];
			String dniSocio = (String) o[3];
			String nombrePlan = (String) o[4];
			BigDecimal cuota = (BigDecimal) o[5];
			BigDecimal precio = (BigDecimal) o[6];
			System.out.println(id + " " + nombre + " " + apellidos + " " + dniSocio + " " + nombrePlan + " " + cuota + " " + precio);
            
        }
		List<Object[]> s = suscripcionRepository.findSocio(5L);
		for (Object[] o : s) {
			String nombre = (String) o[0];
			String dniSocio = (String) o[1];
			System.out.println("Nombre: " + nombre + " DNI: " + dniSocio);
		}
		List<Object[]> sesionList = sesionRepository.findSesionActividadMonitorSala();
		for (Object[] o : sesionList) {
			String nombreActividad = (String) o[0];
			String nombreMonitor = (String) o[1];
			String nombreSala = (String) o[2];
			System.out.println("Actividad: " + nombreActividad + " Monitor: " + nombreMonitor + " Sala: " + nombreSala);
		}

		List<Object[]> accesosConSocios = accesoRepository.mostrarAccesosConSociosOrdenados();
		for (Object[] o : accesosConSocios) {
			Long idAcceso = (Long) o[0];
			String entrada = (String) o[1];
			String salida = (String) o[2];
			Long idSocio = (Long) o[3];
			String dni = (String) o[4];
			String nombre = (String) o[5];
			String apellidos = (String) o[6];
			String email = (String) o[7];
			String fechaNacimiento = (String) o[8];
			String fechaAlta = (String) o[9];

			System.out.println(idAcceso+" " + salida +" "+ entrada +" "+ idSocio +" "+ dni +" "+ nombre+ " "+apellidos+ " "+ email+ " "+ fechaAlta +  " "+fechaNacimiento);
		}
		
		List<Plan[]> planes = planRepository.getImporteTotalPorPlan();
		planes.forEach(System.out::println);
		


		//List<Object[]> reservas = reservaClaseRepository.findSesionAndActivityForSocio(2);
		//reservas.forEach(System.out::println);
	}
}