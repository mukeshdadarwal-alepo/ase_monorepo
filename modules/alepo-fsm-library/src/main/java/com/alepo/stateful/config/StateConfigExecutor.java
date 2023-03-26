package com.alepo.stateful.config;

import java.util.List;

import com.alepo.stateful.Transition;
import com.alepo.stateful.context.StateFullContext;
import com.alepo.stateful.exception.ImproperConfigurationException;
import com.alepo.stateful.exception.NoTransitionDefinedException;
import com.google.gson.JsonArray;

/**
 * The interface contains methods to execute guards, execute performers, and onExitMethod for FSM.
 * Write more about executor rather than methods available. Also give desc about methods
 * Suggestion - Add Intf in the class name. Interface Executor is bit confusing
 *  
 * 
 * @author ManMohan Vyas
 * 
 * @param <M> Represents model entity for which stateful behavior needs to be implemented.
 * 
 * @param <S> Represents the state class valid for the of the wrapped transition.
 * 
 * @param <E> E represents the events that are allowed for the FSM of <M>
 *
 */
public interface StateConfigExecutor<M, S extends Enum<?>, E extends Enum<?>> {

    /** Add javadoc for all the methods*/
    
  void executePerformer(S to, StateFullContext context, M entity) throws ImproperConfigurationException;

  void executeOnExit(S from, S to, StateFullContext context, M entity, E event);

  List<Transition<M, S, E>> getPossibleTransition(S from, E event) throws NoTransitionDefinedException;

  

  void executeOnEntry(S sourceState, S finalState, StateFullContext context, M entity, E event);

  JsonArray getJSONPresentation();

}
