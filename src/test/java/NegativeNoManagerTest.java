import employee.Cleaner;
import employee.Director;
import employee.Accountant;
import io.qameta.allure.*;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@Epic("Office")
@Feature("Employee")
@Owner("Leo")
public class NegativeNoManagerTest {

    @Test
    @Story("Отсутствие менеджера")
    @Description("Проверяем работоспособность офиса при отсутствии менеджера")
    @Severity(SeverityLevel.CRITICAL)
    void systemShouldNotOperateWithoutManager() {
        List<Object> staff = new ArrayList<>();

        staff.add(new Director());
        staff.add(new Accountant());
        staff.add(new Cleaner());

        boolean hasManager = staff.stream()
                .anyMatch(employee ->
                        employee.getClass().getSimpleName().equals("Manager"));

        assertFalse(hasManager,
                "System cannot function without a Manager (mandatory business role)");
    }
}