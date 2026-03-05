import employee.Cleaner;
import io.qameta.allure.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Epic("Office")
@Feature("Task")
@Owner("Leo")
public class NegativeInvalidRolesTest {

    @Test
    @Story("Уборщик с совмещением профессии")
    @Description("Профессия уборщика несовместима с другими профессиями")
    @Severity(SeverityLevel.CRITICAL)
    void cleanerShouldNotHaveMultipleProfessions() {
        Cleaner cleaner = new Cleaner();

        assertEquals(1, cleaner.getSetProfessions().size(),
                "Cleaner cannot combine with other jobs (business rule violation)");
    }
}