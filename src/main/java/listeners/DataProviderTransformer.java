package listeners;
import org.testng.IAnnotationTransformer;
import org.testng.annotations.ITestAnnotation;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;


public class DataProviderTransformer implements IAnnotationTransformer  {

	    @Override
	    public void transform(
	            ITestAnnotation annotation,
	            Class testClass,
	            Constructor testConstructor,
	            Method testMethod) {

	        // Skip if class is not HomepageTest
	        if (!testClass.getSimpleName().equals("HomepageTest")) {
	            return;
	        }

	        // Add DataProvider only if not already present
	        if (annotation.getDataProvider() == null || annotation.getDataProvider().isEmpty()) {
	            annotation.setDataProvider("DataProviders");
	            annotation.setDataProviderClass(utils.DataProviders.class);
	        }
	    }
	}


