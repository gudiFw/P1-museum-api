package com.joyfe.museumapi.repository;

import com.joyfe.museumapi.model.Exhibit;
import com.joyfe.museumapi.model.ExhibitCategory;
import com.joyfe.museumapi.model.ExhibitStatus;
import com.joyfe.museumapi.model.Museum;
import com.joyfe.museumapi.model.MuseumType;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

/** Carga los datos de ejemplo cada vez que arranca la aplicación (6 museos y 10 exposiciones). */
@Component
public class DataLoader implements CommandLineRunner {

    private final MuseumRepository museumRepository;
    private final ExhibitRepository exhibitRepository;

    public DataLoader(MuseumRepository museumRepository, ExhibitRepository exhibitRepository) {
        this.museumRepository = museumRepository;
        this.exhibitRepository = exhibitRepository;
    }

    @Override
    public void run(String... args) {
        Museum prado = museumRepository.save(new Museum(null, "Museo del Prado", "Madrid", 15.0,
                MuseumType.ART, LocalDate.of(1819, 11, 19), true));
        Museum archaeological = museumRepository.save(new Museum(null, "Museo Arqueológico Nacional", "Madrid", 3.0,
                MuseumType.ARCHAEOLOGY, LocalDate.of(1867, 3, 9), true));
        Museum cosmo = museumRepository.save(new Museum(null, "CosmoCaixa", "Barcelona", 6.0,
                MuseumType.SCIENCE, LocalDate.of(2004, 9, 24), true));
        Museum guggenheim = museumRepository.save(new Museum(null, "Museo Guggenheim Bilbao", "Bilbao", 16.0,
                MuseumType.ART, LocalDate.of(1997, 10, 18), true));
        // Estos dos museos no tienen exposiciones: sirven para probar el DELETE con 204.
        museumRepository.save(new Museum(null, "Museo Naval", "Madrid", 3.0,
                MuseumType.HISTORY, LocalDate.of(1843, 1, 1), true));
        museumRepository.save(new Museum(null, "Museo de la Ciudad", "Parla", 0.0,
                MuseumType.HISTORY, LocalDate.of(2027, 6, 1), false));

        exhibitRepository.save(new Exhibit(null, "Las Meninas", ExhibitCategory.PAINTING,
                ExhibitStatus.ON_DISPLAY, 1656, 500_000_000.0, prado.id()));
        exhibitRepository.save(new Exhibit(null, "El jardín de las delicias", ExhibitCategory.PAINTING,
                ExhibitStatus.ON_DISPLAY, 1503, 400_000_000.0, prado.id()));
        exhibitRepository.save(new Exhibit(null, "La maja desnuda", ExhibitCategory.PAINTING,
                ExhibitStatus.IN_STORAGE, 1800, 150_000_000.0, prado.id()));
        exhibitRepository.save(new Exhibit(null, "Tesoro de Guarrazar", ExhibitCategory.ARTIFACT,
                ExhibitStatus.ON_DISPLAY, 650, 20_000_000.0, archaeological.id()));
        exhibitRepository.save(new Exhibit(null, "Cabeza de Augusto", ExhibitCategory.SCULPTURE,
                ExhibitStatus.ON_DISPLAY, 14, 5_000_000.0, archaeological.id()));
        exhibitRepository.save(new Exhibit(null, "Muro geológico", ExhibitCategory.ARTIFACT,
                ExhibitStatus.ON_DISPLAY, 2004, 800_000.0, cosmo.id()));
        exhibitRepository.save(new Exhibit(null, "Péndulo de Foucault", ExhibitCategory.ARTIFACT,
                ExhibitStatus.ON_DISPLAY, 2004, 120_000.0, cosmo.id()));
        exhibitRepository.save(new Exhibit(null, "Puppy", ExhibitCategory.SCULPTURE,
                ExhibitStatus.ON_DISPLAY, 1992, 25_000_000.0, guggenheim.id()));
        exhibitRepository.save(new Exhibit(null, "Maman", ExhibitCategory.SCULPTURE,
                ExhibitStatus.ON_LOAN, 1999, 30_000_000.0, guggenheim.id()));
        exhibitRepository.save(new Exhibit(null, "Serie de torres de agua", ExhibitCategory.PHOTOGRAPHY,
                ExhibitStatus.IN_STORAGE, 1975, 900_000.0, guggenheim.id()));
    }
}
