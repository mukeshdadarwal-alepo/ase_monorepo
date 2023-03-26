package com.alepo.stateful.demo;

import com.alepo.stateful.Transition;
import com.alepo.stateful.config.factory.FsmBuilder;
import com.alepo.stateful.impl.DefaultTransition;
import com.alepo.test.event.DoorEvent;
import com.alepo.test.event.Model1Event;
import com.alepo.test.event.ShipEvent;
import com.alepo.test.event.UserEvent;
import com.alepo.test.guard.FailureGuard;
import com.alepo.test.guard.Model1FailureGuard1;
import com.alepo.test.guard.Model1FailureGuard2;
import com.alepo.test.guard.Model1SuccessGuard;
import com.alepo.test.guard.SuccessGuard;
import com.alepo.test.model.Door;
import com.alepo.test.model.Model1;
import com.alepo.test.model.Ship;
import com.alepo.test.model.User;
import com.alepo.test.onentry.OnEntryIdleAnchorDropped;
import com.alepo.test.onentry.OnEntryIdleEngineStoped;
import com.alepo.test.onentry.OnEntryMovingShip;
import com.alepo.test.onexit.OnExitIdleShip;
import com.alepo.test.persister.DoorClosedPersister;
import com.alepo.test.persister.DoorOpenPersister;
import com.alepo.test.persister.Model1State3Persister;
import com.alepo.test.persister.Model1State4Persister;
import com.alepo.test.persister.ShipMovingPersister;
import com.alepo.test.persister.UserActivationPersister;
import com.alepo.test.persister.UserExpirationPersister;
import com.alepo.test.state.DoorState;
import com.alepo.test.state.Model1State;
import com.alepo.test.state.ShipState;
import com.alepo.test.state.UserState;
import com.alepo.test.transition.action.ExtendedTransition;
import com.alepo.test.transition.action.IdleToMovingTransitionAction;
import com.alepo.test.transition.action.RollBackAction;
import com.alepo.test.transition.action.UserExtendedTransition;

public class InitConfig {

  public static void load() {
    loadUserFSMConfig();
    loadShipFSMConfig();
    loadDoorFSMConfig();
    loadModel1FSMConfig();

  }

  private static void loadShipFSMConfig() {
    FsmBuilder<Ship, ShipState, ShipEvent> builder =
        new FsmBuilder<Ship, ShipState, ShipEvent>(Ship.class);
    Transition<Ship, ShipState, ShipEvent> transition_idle_moving =
        new DefaultTransition<Ship, ShipState, ShipEvent>(ShipState.IDLE, ShipState.MOVING,
            ShipEvent.START);
    Transition<Ship, ShipState, ShipEvent> transition_idle_idle =
        new DefaultTransition<Ship, ShipState, ShipEvent>(ShipState.IDLE, ShipState.IDLE,
            ShipEvent.INTERNAL_EVENT);
    
    Transition<Ship, ShipState, ShipEvent> transition_moving_idle =
        new DefaultTransition<Ship, ShipState, ShipEvent>(ShipState.MOVING, ShipState.IDLE,
            ShipEvent.STOP);
    builder.addTransition(transition_idle_idle);
    transition_idle_moving.addTransitionAction(new IdleToMovingTransitionAction());
    builder.addTransition(transition_idle_moving);
    builder.addTransition(transition_moving_idle);
    builder.addOnEntryAction(ShipState.IDLE, new OnEntryIdleAnchorDropped()).addOnEntryAction(
        ShipState.IDLE, new OnEntryIdleEngineStoped());
    builder.addOnExitAction(ShipState.IDLE, new OnExitIdleShip());
    builder.addOnExitAction(ShipState.IDLE, new OnExitIdleShip());
    builder.addOnEntryAction(ShipState.MOVING, new OnEntryMovingShip());
    builder.addPersister(ShipState.MOVING, new ShipMovingPersister());
    builder.done();

  }

  private static void loadUserFSMConfig() {
    FsmBuilder<User, UserState, UserEvent> builder =
        new FsmBuilder<User, UserState, UserEvent>(User.class);
    Transition<User, UserState, com.alepo.test.event.UserEvent> t_expire_active_doAcitivate =
        new UserExtendedTransition(UserState.EXPIRED, UserState.ACTIVE, UserEvent.DO_ACTIVATE);
    Transition<User, UserState, com.alepo.test.event.UserEvent> t_active_expire_doAcitivate =
        new UserExtendedTransition(UserState.ACTIVE, UserState.EXPIRED, UserEvent.DO_EXPIRE);
    builder.addPersister(UserState.ACTIVE, new UserActivationPersister());
    builder.addPersister(UserState.EXPIRED, new UserExpirationPersister());
    builder.addTransition(t_expire_active_doAcitivate).addTransition(t_active_expire_doAcitivate);

    builder.done();

  }

  @SuppressWarnings("unchecked")
  private static void loadDoorFSMConfig() {
    FsmBuilder<Door, DoorState, DoorEvent> dBuilder =
        new FsmBuilder<Door, DoorState, DoorEvent>(Door.class);
    Transition<Door, DoorState, DoorEvent> transition_twoGuardSuccess =
        new DefaultTransition<Door, DoorState, DoorEvent>(DoorState.OPEN, DoorState.CLOSED,
            DoorEvent.DO_OPEN_WITH_TWO_GUARDS_SUCCESS).addGuard(new SuccessGuard()).addGuard(
            new SuccessGuard());

    Transition<Door, DoorState, DoorEvent> transition_oneGuardSuccess =
        new DefaultTransition<Door, DoorState, DoorEvent>(DoorState.OPEN, DoorState.CLOSED,
            DoorEvent.DO_OPEN_WITH_ONE_SUCCESS_GUARD).addGuard(new SuccessGuard());

    Transition<Door, DoorState, DoorEvent> transition_oneGuardFailure =
        new DefaultTransition(DoorState.OPEN, DoorState.CLOSED,
            DoorEvent.DO_OPEN_WITH_ONE_FAILURE_GUARD).addGuard(new FailureGuard());

    Transition<Door, DoorState, DoorEvent> transition_twoGuardFailure =
        new DefaultTransition<Door, DoorState, DoorEvent>(DoorState.OPEN, DoorState.CLOSED,
            DoorEvent.DO_OPEN_WITH_TWO_GUARDS_FAILURE).addGuard(new FailureGuard()).addGuard(
            new FailureGuard());

    Transition<Door, DoorState, DoorEvent> transition_oneGuardSuccessOneGuardFailure =
        new DefaultTransition<Door, DoorState, DoorEvent>(DoorState.OPEN, DoorState.CLOSED,
            DoorEvent.DO_OPEN_WITH_SUCCESS_AND_FAILURE_GAURD).addGuard(new SuccessGuard())
            .addGuard(new FailureGuard());

    Transition<Door, DoorState, DoorEvent> transiton_oneGuardFailureOneGuardSuccess =
        new DefaultTransition<Door, DoorState, DoorEvent>(DoorState.OPEN, DoorState.CLOSED,
            DoorEvent.DO_OPEN_WITH_FAILURE_AND_SUCCESS_GUARD).addGuard(new FailureGuard())
            .addGuard(new SuccessGuard());

    dBuilder.addTransition(transition_oneGuardSuccess).addTransition(transition_oneGuardFailure)
        .addTransition(transition_twoGuardSuccess).addTransition(transition_twoGuardFailure)
        .addTransition(transition_oneGuardSuccessOneGuardFailure).addTransition(
            transiton_oneGuardFailureOneGuardSuccess);
    dBuilder.addPersister(DoorState.OPEN, new DoorOpenPersister());
    dBuilder.addPersister(DoorState.CLOSED, new DoorClosedPersister());

    dBuilder.done();
  }



  public static void loadModel1FSMConfig() {
    FsmBuilder<Model1, Model1State, Model1Event> mBuilder =
        new FsmBuilder<Model1, Model1State, Model1Event>(Model1.class);
    Transition<Model1, Model1State, Model1Event> transition1_with_failure_guard =
        new ExtendedTransition(Model1State.State1, Model1State.State2, Model1Event.EVENT1)
            .addGuard(new Model1FailureGuard1());
    Transition<Model1, Model1State, Model1Event> transition2_with_failure2_guard =
        new ExtendedTransition(Model1State.State1, Model1State.State1, Model1Event.EVENT1)
            .addGuard(new Model1FailureGuard2());
    Transition<Model1, Model1State, Model1Event> transition3_with_success_guard =
        new ExtendedTransition(Model1State.State1, Model1State.State3, Model1Event.EVENT1)
            .addGuard(new Model1SuccessGuard());
    Transition<Model1, Model1State, Model1Event> transition_with_no_target_persister =
        new ExtendedTransition(Model1State.State1, Model1State.State2, Model1Event.EVENT2)
            .addGuard(new Model1SuccessGuard());
    Transition<Model1, Model1State, Model1Event> transition_with_actionFailure =
        new ExtendedTransition(Model1State.State3, Model1State.State4, Model1Event.EVENT4)
            .addTransitionAction(new RollBackAction());
    mBuilder.addTransition(transition1_with_failure_guard).addTransition(
        transition2_with_failure2_guard).addTransition(transition3_with_success_guard)
        .addTransition(transition_with_no_target_persister).addTransition(
            transition_with_actionFailure).addPersister(Model1State.State3,
            new Model1State3Persister()).addPersister(Model1State.State4,
            new Model1State4Persister());
    mBuilder.done();



  }


}
