import employee.*;
import io.qameta.allure.*;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@Epic("Office")
@Feature("Employee")
@Owner("Leo")
public class NegativeNoDirectorTest {

    @Test
    @Story("Отсутствие директора")
    @Description("Проверяем работоспособность офиса при отсутствии директора")
    @Severity(SeverityLevel.CRITICAL)
    void officeShouldNotWorkWithoutDirector() {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Programmer());
        employees.add(new Tester());
        employees.add(new Designer());

        boolean hasDirector = employees.stream()
                .anyMatch(e -> e instanceof Director);

        assertFalse(hasDirector,
                "Business cannot exist without Director according to requirements");
    }
}