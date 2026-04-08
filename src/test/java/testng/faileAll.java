package testng;

import java.lang.reflect.Constructor;

import java.lang.reflect.Method;

import org.testng.IAnnotationTransformer;
import org.testng.annotations.ITestAnnotation;

public class faileAll implements IAnnotationTransformer{
	
	@Override
	public void transform(ITestAnnotation a, Class testClass, Constructor testConstructor, Method testMethod) {
		a.getRetryAnalyzerClass();
		
		a.setRetryAnalyzer(failed.class);
		
	}
	

	
}
