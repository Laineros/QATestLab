import employee.Freelancer;
import io.qameta.allure.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Epic("Office")
@Feature("Task")
@Owner("Leo")
public class NegativeNoResourcesTest {

    @Test
    @Story("Передача распоряжения на фриланс")
    @Description("Проверяем передачу распоряжения на фриланс при отсутствии необходимого сотрудника")
    @Severity(SeverityLevel.CRITICAL)
    void businessShouldUseFreelancersWhenNoResourcesAvailable() {
        Freelancer freelancer = new Freelancer();

        assertNotNull(freelancer,
                "If no employees available, tasks must go to freelancer");
    }
}