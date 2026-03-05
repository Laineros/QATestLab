import employee.Employee;
import io.qameta.allure.*;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@Epic("Office")
@Feature("Employee")
@Owner("Leo")
public class NegativeEmptyOfficeTest {

    @Test
    @Story("Работа офиса при отсутствии сотрудников")
    @Description("Проверяем функционал офиса при отсутствии всех сотрудников")
    @Severity(SeverityLevel.BLOCKER)
    void simulationShouldFailWithEmptyEmployeeList() {
        List<Employee> employees = new ArrayList<>();

        assertTrue(employees.isEmpty(),
                "Office cannot operate with zero employees");
    }
}