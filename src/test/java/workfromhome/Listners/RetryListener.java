package workfromhome.Listners;

import org.testng.IAnnotationTransformer;
import org.testng.annotations.ITestAnnotation;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

public class RetryListener implements IAnnotationTransformer {
    //

    @Override // this is the method we override provided by the interface
    public void transform(ITestAnnotation annotation,
                            Class testClass,
                            Constructor testConstructor,
                            Method testMethod) {
        annotation.setRetryAnalyzer(RetryAnalyzer.class);

        // here we can write the condition we w.r.t which we want to include or exclude the test for annotation
        // 1️⃣ Safety check (check if the testMethd(details below) is null or not)
//        if (testMethod == null) {
//            return;
//        }
//
//        // 2️⃣ Skip retry for payment / critical tests. (check if the method is not meant to run once or not meant to retry)
//        if (testMethod.getName().contains("Payment")) {
//            return;
//        }
//
//        // 3️⃣ Skip retry for @NoRetry. (check if the method already has annotation which is related to not run again)
//        if (testMethod.isAnnotationPresent(NoRetry.class)) {
//            return;
//        }
//        // 4️⃣ Retry only for flaky group. (checking for a particular group)
//        String[] groups = annotation.getGroups();
//        if (!Arrays.asList(groups).contains("flaky")) {
//            return;
//        }
//        // 5️⃣ Manual override via system property.()
//        if ("false".equalsIgnoreCase(System.getProperty("retry.enabled"))) {
//            return;
//        }
//
//        // ✅ Attach retry analyzer  this line set the RetryAnalyzer to the methods.
//        annotation.setRetryAnalyzer(RetryAnalyzer.class);
    }

}

