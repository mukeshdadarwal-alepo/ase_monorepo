package com.alepo.se.workflow.annotations;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;


/**
 * Indicates that the annotated method should be logged.
 *
 * The Loggable annotation can be applied to methods to specify that their execution
 * should be logged. The logging level can be customized using the level element.
 *
 * This annotation is documented, and its retention policy is runtime, meaning it will be
 * available for reflection at runtime. It targets method declarations.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface Loggable {

    public String level();
}
