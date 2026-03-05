import employee.Cleaner;
import io.qameta.allure.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Epic("Office")
@Feature("Employee")
@Owner("Leo")
public class NegativeIncompatibleRolesTest {

    @Test
    @Story("Сотрудник с несовместимыми профессиями")
    @Description("Проверяем, что у сотрудника нет несовместимых профессий")
    @Severity(SeverityLevel.CRITICAL)
    void employeeShouldNotHaveIncompatibleProfessions() {
        Cleaner cleaner = new Cleaner();

        int professionsCount = cleaner.getSetProfessions().size();

        assertTrue(professionsCount <= 1,
                "Employee cannot have incompatible professions (business rule violation)");
    }
}