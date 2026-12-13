package com.mastermartini.backend.content;

import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class ContentSeeder implements CommandLineRunner {

    private final ContentRepository repository;

    public ContentSeeder(ContentRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() == 0) {
            repository.saveAll(initialContents());
        }
    }

    static List<Content> initialContents() {
        Content ganache = new Content("recipe-001", "RECIPE", "Ganache de chocolate semiamargo",
                "Base cremosa para rellenos y baños, ideal para vitrina.", "Chocolatería");
        ganache.setPortions(12);
        ganache.setIngredients("300 g de chocolate semiamargo\n200 ml de crema para batir\n30 g de mantequilla sin sal");
        ganache.setSteps("Calentar la crema sin llegar a hervir.\nVerter sobre el chocolate picado y reposar 1 minuto.\nIncorporar la mantequilla y emulsionar hasta brillar.");

        Content hojaldre = new Content("recipe-002", "RECIPE", "Hojaldre rápido para empanadas",
                "Masa de hoja simple para producción de bollería salada.", "Pastelería");
        hojaldre.setPortions(10);
        hojaldre.setIngredients("500 g de harina sin polvos\n250 g de mantequilla fría\n150 ml de agua helada\n5 g de sal");
        hojaldre.setSteps("Formar la masa sin amasar en exceso.\nHacer tres dobleces con descanso en frío.\nEstirar y cortar según el formato.");

        Content mousse = new Content("recipe-003", "RECIPE", "Mousse de chocolate con cobertura",
                "Postre aireado con cobertura de chocolate para servicio individual.", "Postres");
        mousse.setPortions(8);
        mousse.setIngredients("200 g de cobertura de chocolate\n4 huevos\n300 ml de crema para batir\n60 g de azúcar");
        mousse.setSteps("Derretir la cobertura a baño maría y templar.\nBatir las yemas con el azúcar e incorporar el chocolate.\nSumar la crema batida con movimientos envolventes y frío hasta cuajar.");

        Content templado = new Content("video-001", "VIDEO", "Templado de chocolate paso a paso",
                "Técnica de temperado por siembra para acabado brillante.", "Videos técnicos");
        templado.setDurationMinutes(8);
        templado.setUrl("https://ejemplo.mastermartini.cl/videos/templado");

        Content vitrina = new Content("video-002", "VIDEO", "Montaje de vitrina de pastelería",
                "Criterios de orden, altura y rotación de productos.", "Videos técnicos");
        vitrina.setDurationMinutes(12);
        vitrina.setUrl("https://ejemplo.mastermartini.cl/videos/vitrina");

        Content pasteleria = new Content("course-001", "COURSE", "Pastelería de vitrina",
                "Curso de especialidad para montaje y exhibición de tortas.", "Cursos");
        pasteleria.setDurationHours(20);
        pasteleria.setLevel("Intermedio");
        pasteleria.setLessons("Bizcochos base\nRellenos y coberturas\nMontaje de vitrina");

        Content chocolateria = new Content("course-002", "COURSE", "Chocolatería artesanal",
                "Bombones, coberturas y control de temperatura del chocolate.", "Cursos");
        chocolateria.setDurationHours(30);
        chocolateria.setLevel("Avanzado");
        chocolateria.setLessons("Materias primas\nAtemperado\nMoldes y bombones");

        return List.of(ganache, hojaldre, mousse, templado, vitrina, pasteleria, chocolateria);
    }
}
