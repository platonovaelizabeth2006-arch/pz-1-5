# RunStore — Тестування застосунку та глобальна обробка помилок (Заняття 1.4)

Продовження проєкту `runstore`: реалізовано валідацію вхідних даних (`@Valid`, Bean Validation), глобальну обробку помилок у форматі `ErrorResponse` (`404 Not Found`, `400 Bad Request`) та всі 3 рівні піраміди тестування:
1. **Unit-тести** (`GearServiceImplTest`, `GearMapperTest`) із Mockito;
2. **Integration slice-тести** (`GearControllerTest` з `@WebMvcTest`);
3. **End-to-end тести** (`GearApiIntegrationTest` з `@SpringBootTest`), повністю автономні (`@BeforeEach repository.deleteAll()` + хелпер `givenGear(...)`).

## Запуск тестів
```bash
mvn test
mvn test -Djunit.jupiter.testmethod.order.default=org.junit.jupiter.api.MethodOrderer$Random
```
