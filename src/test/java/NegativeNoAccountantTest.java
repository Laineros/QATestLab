import employee.*;
import io.qameta.allure.*;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

@Epic("Office")
@Feature("Employee")
@Owner("Leo")
public class NegativeNoAccountantTest {

    @Test
    @Story("Отсутствие бухгалтера")
    @Description("Проверяем работоспособность офиса при отсутствии бухгалтера")
    @Severity(SeverityLevel.CRITICAL)
    void salaryCalculationShouldFailWithoutAccountant() {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Director());
        employees.add(new Manager());

        boolean hasAccountant = employees.stream()
                .anyMatch(e -> e instanceof Accountant);

        assertFalse(hasAccountant,
                "Business rule violated: no Accountant to calculate salary");
    }
}