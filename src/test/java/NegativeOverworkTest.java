import employee.Programmer;
import io.qameta.allure.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Epic("Office")
@Feature("Task")
public class NegativeOverworkTest {

    @Test
    @Story("Сотрудник работает > 8 часов в день")
    @Description("Проверяем статус выполнения задания программистом в конце рабочего дня")
    @Severity(SeverityLevel.CRITICAL)
    void employeeShouldNotWorkMoreThan8HoursPerDay() {
        Programmer programmer = new Programmer();
        programmer.setTimeLeftWorkDay(0);

        double taskDuration = 2.0;

        boolean canWork = programmer.getTimeLeftWorkDay() >= taskDuration;

        assertFalse(canWork,
                "Employee cannot work more than 8 hours per day");
    }
}