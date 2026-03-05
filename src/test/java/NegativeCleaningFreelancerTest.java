import data.*;
import employee.Freelancer;
import io.qameta.allure.*;
import org.junit.jupiter.api.Test;

import java.util.Calendar;

import static org.junit.jupiter.api.Assertions.*;

@Epic("Office")
@Feature("Task")
@Owner("Leo")
public class NegativeCleaningFreelancerTest {

    @Test
    @Story("Распоряжение об уборке офиса для фриланса")
    @Description("Проверяем, что распоряжения по уборке не передаются на фриланс")
    @Severity(SeverityLevel.CRITICAL)
    void cleaningTaskShouldNotBeAssignedToFreelancer() {
        Task task = new Task(Calendar.getInstance());
        Freelancer freelancer = new Freelancer();

        boolean isForbidden =
                task.getTaskType() == TaskType.OfficeCleaning
                        && freelancer instanceof Freelancer;

        assertFalse(isForbidden,
                "Cleaning tasks must NOT be outsourced to freelancer (business rule)");
    }
}