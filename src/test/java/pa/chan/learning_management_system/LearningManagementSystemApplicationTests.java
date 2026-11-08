package pa.chan.learning_management_system;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import pa.chan.learning_management_system.controller.*;

import static org.assertj.core.api.Assertions.assertThat;

class LearningManagementSystemApplicationTests extends BaseIT {

    @Autowired
    private ApplicationContext applicationContext;

    @Test
    void contextLoads() {
        assertThat(applicationContext).isNotNull();
        assertThat(postgreSQLContainer.isRunning()).isTrue();
        assertThat(applicationContext.getBean(CourseController.class)).isNotNull();
        assertThat(applicationContext.getBean(GroupController.class)).isNotNull();
        assertThat(applicationContext.getBean(ScheduleController.class)).isNotNull();
        assertThat(applicationContext.getBean(StudentController.class)).isNotNull();
        assertThat(applicationContext.getBean(TeacherController.class)).isNotNull();
    }

}
