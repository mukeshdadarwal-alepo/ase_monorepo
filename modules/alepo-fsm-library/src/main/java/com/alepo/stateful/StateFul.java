package com.alepo.stateful;

import com.alepo.stateful.Transition.GuardResult;
import com.alepo.stateful.config.StateConfigExecutor;
import com.alepo.stateful.config.factory.ConfigFactory;
import com.alepo.stateful.context.StateFullContext;
import com.alepo.stateful.exception.FSMRollBackException;
import com.alepo.stateful.exception.ImproperConfigurationException;
import com.alepo.stateful.exception.NoTransitionDefinedException;
import com.alepo.stateful.exception.NoTransitionPossibleExeption;
import com.alepo.stateful.exception.TargetStateMisMatchException;
import com.liferay.portal.kernel.model.BaseModel;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.apache.commons.beanutils.BeanUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


/**
 * 
 * The class abstracts the information of wrapping up the entity with stateful behavior.
 * The class extending this abstract class has to implement the abstract method getState.
 * There is no getState method in this class!! are you referring to getCurrentState?
 * 
 * @author ManMohan Vyas
 * 
 * @param <M> Represents model entity for which stateful behavior needs to be implemented.
 * @param <E> E represents the events that are allowed for the FSM of <M>
 * @param <S> S represents the state object for state machine which is allowed for the
 *            FSM.
 */
public abstract class StateFul<M, S extends Enum<?>, E extends Enum<?>>
{

    private static Logger _logger = LoggerFactory.getLogger(StateFul.class.getName());
    private StateConfigExecutor<M, Enum<?>, Enum<?>> _configExecutor = null;
    protected M _entity = null;
    private ExecutionPhase _ePhase = null;
    private M _initialObject;


    @SuppressWarnings("unchecked")
    public StateFul(M m, Class<?> clas)
    {
        _entity = m;
        BaseModel baseModel = (BaseModel) _entity;
        _configExecutor = (StateConfigExecutor<M, Enum<?>, Enum<?>>) ConfigFactory.getConfig(baseModel.getModelClass());
    }


    /**
     * one liner desc for the methods
     * 
     * @return
     */
    public ExecutionPhase getExecutionPhase()
    {
        return _ePhase;
    }


    @SuppressWarnings("unchecked")
    public StateFul()
    {
        _entity = (M) this;
        BaseModel baseModel = (BaseModel) _entity;
        _configExecutor = (StateConfigExecutor<M, Enum<?>, Enum<?>>) ConfigFactory.getConfig(baseModel.getModelClass());
    }


    @SuppressWarnings("unchecked")
    public StateFul(M entity)
    {
        _entity = (M) entity;
        BaseModel baseModel = (BaseModel) _entity;
        _configExecutor = (StateConfigExecutor<M, Enum<?>, Enum<?>>) ConfigFactory.getConfig(baseModel.getModelClass());
    }


    /**
     * Derives and returns the current state of Stateful entity.
     * 
     * @return the current state of StateFulObject
     */
    public abstract S getCurrentState();


    /**
     * Derives and returns the current entity
     * 
     * @return the current state of StateFulObject
     */
    public abstract M getEntity();


    /**
     * Triggers the given event to the stateFul Object.
     * 
     * @param event
     * @return
     * @throws NoTransitionDefinedException
     * @throws NoTransitionPossibleExeption
     * @throws TargetStateMisMatchException
     */
    public final StateFul<M, S, E> fire(E event)
            throws NoTransitionDefinedException, NoTransitionPossibleExeption, TargetStateMisMatchException, Exception
    {
        return fire(event, null);
    }


    @SuppressWarnings("unchecked")
    private Transition<M, Enum<?>, Enum<?>> getValidTransition(List<Transition<M, Enum<?>, Enum<?>>> possibleTransitions, StateFullContext context,
            E event) throws NoTransitionPossibleExeption
    {
        Set<Class<? extends Guard>> failedGuards = new HashSet<Class<? extends Guard>>();
        for (Transition<M, Enum<?>, Enum<?>> transition : possibleTransitions)
        {
            GuardResult result = transition.areGuardsSatified(_entity, context);
            failedGuards.add(result.getFailedGuard());
            if (result.isSuccess())
            {
                return transition;
            }
        }
        throw new NoTransitionPossibleExeption(getCurrentState().toString(), event.toString(), failedGuards);
    }


    private void executeOnExit(S finalState, E event, StateFullContext context, boolean isInternal)
    {
        if (!isInternal)
        {
            _logger.info("executing on Exit for state : " + getCurrentState());
            _configExecutor.executeOnExit(getCurrentState(), finalState, context, _entity, event);
        }
        else
        {
            _logger.info("onExitPerformers NOT executed as the transition is Internal, event: " + event + ", state: " + finalState);
        }
    }


    private void executeOnEntry(S finalState, E event, StateFullContext context, boolean isInternal)
    {
        if (!isInternal)
        {
            _configExecutor.executeOnEntry(getCurrentState(), finalState, context, _entity, event);
        }
        else
        {
            _logger.info("OnEntry Performers NOT executed as the transition is internal, event: " + event + ", state: " + finalState);
        }
    }


    private void executePersister(S finalState, E event, StateFullContext context, boolean isInternal) throws ImproperConfigurationException
    {
        if (!isInternal)
        {
            _configExecutor.executePerformer(finalState, context, _entity);
        }
        else
        {
            _logger.info("Performer NOT executed as the transition is Internal, event: " + event + ", state: " + finalState);
        }
    }


    private boolean isInternal(S currentState, S finalState, E event)
    {
        if (currentState == finalState)
        {
            _logger.info("Transisiton is internal transition, for state: " + finalState + ", event: " + event);
            return true;
        }
        return false;
    }


    /**
     * details of what this method does like fires new event or changes state based on
     * event
     * 
     * 
     * @param event
     * @param context
     * @return
     * @throws NoTransitionDefinedException
     * @throws NoTransitionPossibleExeption
     * @throws TargetStateMisMatchException
     */
    @SuppressWarnings("unchecked")
    public final StateFul<M, S, E> fire(E event, StateFullContext context)
            throws NoTransitionDefinedException, NoTransitionPossibleExeption, TargetStateMisMatchException, RuntimeException
    {
        createEntityClone();
        boolean isInternal = false;
        Transition<M, Enum<?>, Enum<?>> transition = null;
        try
        {
            List<Transition<M, Enum<?>, Enum<?>>> possibleTransitions = _configExecutor.getPossibleTransition(getCurrentState(), event);
            _ePhase = ExecutionPhase.ON_GUARD_CHECK;
            transition = getValidTransition(possibleTransitions, context, event);
            _logger.info("selected transition: " + transition);
            S finalState = (S) transition.getToState();
            isInternal = isInternal(getCurrentState(), finalState, event);
            _ePhase = ExecutionPhase.ON_EXIT;
            executeOnExit(finalState, event, context, isInternal);
            _ePhase = ExecutionPhase.ON_ENTRY;
            executeOnEntry(finalState, event, context, isInternal);
            _ePhase = ExecutionPhase.IN_PERSISTING;
            _ePhase = ExecutionPhase.ON_TRANSITION_ACTION;
            transition.executeAllTransitionActions(_entity, context);
            _ePhase = ExecutionPhase.ON_TRANSITION_COMPLETE;
            executePersister(finalState, event, context, isInternal);
            if (getCurrentState() != finalState)
            {
                throw new TargetStateMisMatchException(getCurrentState() + "", finalState + "");
            }
        }
        catch (FSMRollBackException fe)
        {
            if (transition != null)
            {
                transition.executeOnException(_entity, context, fe, _ePhase);
            }
            rollback();
            throw fe;
        }
        catch (NoTransitionPossibleExeption te)
        {
            if (transition != null)
            {
                transition.executeOnException(_entity, context, te, _ePhase);
            }
            throw te;
        }
        catch (NoTransitionDefinedException td)
        {
            if (transition != null)
            {
                transition.executeOnException(_entity, context, td, _ePhase);
            }
            throw td;
        }
        catch (TargetStateMisMatchException tsm)
        {
            if (transition != null)
            {
                transition.executeOnException(_entity, context, tsm, _ePhase);
            }
            throw tsm;
        }
        catch (ImproperConfigurationException ice)
        {
            if (transition != null)
            {
                transition.executeOnException(_entity, context, ice, _ePhase);
            }
            throw ice;
        }
        catch (Exception ex)
        {
            if (transition != null)
            {
                transition.executeOnException(_entity, context, ex, _ePhase);
            }
            throw new RuntimeException(ex);
        }
        return this;
    }


    private void rollback()
    {
        try
        {
            BeanUtils.copyProperties(_entity, _initialObject);
        }
        catch (Exception e)
        {
            _logger.error(e.getMessage());
        }
    }


    @SuppressWarnings("unchecked")
    private void createEntityClone()
    {
        synchronized (this)
        {
            if (_initialObject != null)
            {
                return;
            }
        }
        M temp = null;
        try
        {
            temp = (M) Class.forName(_entity.getClass().getName(), true, _entity.getClass().getClassLoader()).newInstance();
            BeanUtils.copyProperties(temp, _entity);
        }
        catch (Exception e)
        {
            _logger.error("Due to error rollback may not work properly: " + e.getMessage());
        }
        _initialObject = temp;
    }

    public enum ExecutionPhase {
        ON_GUARD_CHECK, ON_EXIT, ON_ENTRY, IN_PERSISTING, ON_TRANSITION_ACTION, ON_TRANSITION_COMPLETE
    }
}
