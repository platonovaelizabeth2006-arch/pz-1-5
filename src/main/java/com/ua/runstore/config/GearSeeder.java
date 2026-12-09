package com.ua.runstore.config;

import com.ua.runstore.domain.RunningGear;
import com.ua.runstore.domain.SpecItem;
import com.ua.runstore.repository.GearRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
public class GearSeeder implements ApplicationRunner {

    private final GearRepository repository;

    public GearSeeder(GearRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(ApplicationArguments args) {
        repository.save(new RunningGear(
                null,
                "Garmin Forerunner 55",
                "Garmin",
                "GPS-годинники",
                new BigDecimal("8499.00"),
                "Легкий біговий GPS-годинник для відстеження темпу, дистанції та пульсу без смартфона.",
                "/images/forerunner55-main.jpg",
                List.of("/images/forerunner55-main.jpg", "/images/forerunner55-side.jpg"),
                List.of(
                        new SpecItem("Вага", "37 г"),
                        new SpecItem("Автономність GPS", "до 20 годин"),
                        new SpecItem("Водозахист", "5 ATM")
                )
        ));

        repository.save(new RunningGear(
                null,
                "ASICS Novablast 4",
                "ASICS",
                "Бігові кросівки",
                new BigDecimal("6290.00"),
                "Кросівки з високою амортизацією FF BLAST PLUS ECO для щоденних пробіжок та інтервалів.",
                "/images/novablast4-main.jpg",
                List.of("/images/novablast4-main.jpg"),
                List.of(
                        new SpecItem("Перепад (Drop)", "8 мм"),
                        new SpecItem("Вага", "260 г"),
                        new SpecItem("Покриття", "Асфальт / стадіон")
                )
        ));

        repository.save(new RunningGear(
                null,
                "Nike Dri-FIT Miler",
                "Nike",
                "Біговий одяг",
                new BigDecimal("1490.00"),
                "Дихаюча бігова футболка з технологією відведення вологи для інтенсивних тренувань.",
                "/images/nike-miler-main.jpg",
                List.of("/images/nike-miler-main.jpg"),
                List.of(
                        new SpecItem("Матеріал", "100% перероблений поліестер"),
                        new SpecItem("Світловідбивні елементи", "Так")
                )
        ));

        repository.save(new RunningGear(
                null,
                "Salomon Pulse Belt",
                "Salomon",
                "Аксесуари",
                new BigDecimal("1350.00"),
                "Еластичний пояс-сумка для ключів, гелів та телефону під час пробіжок у парку.",
                "/images/salomon-belt-main.jpg",
                List.of("/images/salomon-belt-main.jpg"),
                List.of(
                        new SpecItem("Вага", "62 г"),
                        new SpecItem("Кріплення для номера", "Так")
                )
        ));

        repository.save(new RunningGear(
                null,
                "Polar H10",
                "Polar",
                "Датчики пульсу",
                new BigDecimal("4190.00"),
                "Нагрудний датчик серцевого ритму з високою точністю вимірювання під час спринтів.",
                "/images/polar-h10-main.jpg",
                List.of("/images/polar-h10-main.jpg"),
                List.of(
                        new SpecItem("Інтерфейси", "Bluetooth, ANT+"),
                        new SpecItem("Батарея", "CR2025 (до 400 год)")
                )
        ));
    }
}
