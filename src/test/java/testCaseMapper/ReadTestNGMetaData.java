package testCaseMapper;

import org.testng.annotations.Test;
import java.lang.reflect.Method;

public class ReadTestNGMetaData {

    public static void main(String[] args) {

        try {
            Class<?> testClass =
                    Class.forName("search_testcases.HomepageTest");

            for (Method method : testClass.getDeclaredMethods()) {

                if (method.isAnnotationPresent(Test.class)) {

                    Test test = method.getAnnotation(Test.class);

                    String output =
                            method.getName() + " | " +
                            test.testName() + " | " +
                            test.description() + " | " +
                            test.priority() + " | " +
                            String.join(",", test.groups());

                    System.out.println(output);
       
                }
            }

        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
