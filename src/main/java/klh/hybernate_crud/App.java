package klh.hybernate_crud;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import klh.hybernate_crud.STUDENT;
public class App {

    public static void main(String[] args) {

        ApplicationContext context =
                new ClassPathXmlApplicationContext("applicationContext.xml");

        STUDENT student = context.getBean("student", STUDENT.class);
        student.display();
    }
}