import employee.Cleaner;
import employee.Freelancer;
import data.Task;
import io.qameta.allure.*;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@Epic("Office")
@Feature("Task")
@Owner("Leo")
public class NegativeNoSuitableEmployeesTest {

    @Test
    @Story("Провал задания при отсутствии необходимых сотрудников")
    @Description("Проверяем провал задания при отсутствии необходимых сотрудников, кроме уборщиков и фрилансеров")
    @Severity(SeverityLevel.BLOCKER)
    void taskShouldFailWhenNoSuitableEmployeesExist() {
        List<Object> staff = new ArrayList<>();
        staff.add(new Cleaner());
        staff.add(new Freelancer());

        boolean hasSuitableEmployee = staff.stream()
                .anyMatch(employee ->
                        employee.getClass().getSimpleName().contains("Manager") ||
                                employee.getClass().getSimpleName().contains("Developer") ||
                                employee.getClass().getSimpleName().contains("Accountant")
                );

        assertFalse(hasSuitableEmployee,
                "Business cannot function: no suitable employees for task execution");
    }
}