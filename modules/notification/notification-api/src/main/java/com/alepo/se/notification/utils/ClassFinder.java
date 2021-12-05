/*
 * Alepo Copyright
 */
package com.alepo.se.notification.utils;

/*
 * ClassFinder.java
 */
import java.util.HashSet;
import java.util.Set;

import org.reflections.Reflections;

// TODO: Auto-generated Javadoc
/**
 * The class ClassFinder is used to find the classes or sub classes.
 */
public class ClassFinder {

	/**
	 * Finds the sub-classes.
	 *
	 * @param packageName the package name
	 * @param className   the class name
	 * @return the sets the
	 */
	public Set<String> findSubclasses(String packageName, String className) {
		Set<String> sets = new HashSet<String>();
		try {
			Reflections reflections = new Reflections(packageName);
			Set<?> subTypesOf = reflections.getSubTypesOf(Class.forName(className));
			for (Object driver : subTypesOf) {
				String driverName = ((Class) driver).getName();
				sets.add(driverName);
			}
		} catch (Exception e) {
			System.out.println(e);
		}
		return sets;
	}
}