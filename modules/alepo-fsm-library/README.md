# Alepo FSM Library

![Java](https://img.shields.io/badge/java-11-blue)
![Liferay](https://img.shields.io/badge/liferay-7.4.2-orange)

A comprehensive Finite State Machine (FSM) library designed for the Alepo Service Enabler platform, providing robust state management capabilities for business entities and workflow orchestration.

## Module Overview

The Alepo FSM Library is a core infrastructure module that enables state-driven business logic implementation across the Alepo Service Enabler ecosystem. It provides a framework for defining, configuring, and executing finite state machines that manage entity lifecycle transitions, enforce business rules through guard conditions, and execute actions during state transitions.

This library serves as the foundation for stateful behavior in subscriber management, billing workflows, service provisioning, and other business processes that require reliable state transition management with rollback capabilities and comprehensive event handling.

## Module Features

### Core Capabilities
- **Finite State Machine Implementation**: Complete FSM framework with states, events, and transitions
- **Guard Conditions**: Configurable validation logic that controls when transitions can occur
- **Transition Actions**: Custom business logic execution during state transitions
- **State Entry/Exit Handlers**: Automatic execution of business logic when entering or leaving states
- **Entity Persistence**: State change persistence through configurable persisters
- **Rollback Support**: Automatic rollback on errors with entity state restoration
- **Context Management**: Shared context for passing data across FSM components
- **JSON Serialization**: FSM configuration export to JSON format for debugging and documentation

### Advanced Features
- **Internal Transitions**: Support for self-transitions that don't trigger entry/exit actions
- **Multiple Guards**: Chain multiple guard conditions with AND logic
- **Exception Handling**: Comprehensive error handling with configurable cleanup actions
- **Execution Phases**: Detailed tracking of FSM execution phases for debugging
- **Builder Pattern**: Fluent API for FSM configuration and registration
- **Factory Registration**: Centralized FSM configuration management per entity class

## Architecture & Components

### Core Architecture

The library follows a modular architecture with clear separation of concerns:

```
StateFul<M,S,E> (Abstract Base)
├── Guard Validation Layer
├── Transition Execution Layer
├── State Management Layer
└── Persistence Layer
```

### Key Components

#### 1. StateFul Abstract Class
The central component that entities extend to gain stateful behavior:

```java
public abstract class StateFul<M, S extends Enum<?>, E extends Enum<?>>
```

- **M**: Model entity type (e.g., User, Subscriber, Order)
- **S**: State enumeration type (e.g., UserState.ACTIVE, UserState.EXPIRED)  
- **E**: Event enumeration type (e.g., UserEvent.DO_ACTIVATE, UserEvent.DO_EXPIRE)

#### 2. Transition Management
```java
public abstract class Transition<M, S, E>
```
Represents state transitions with associated guards, actions, and metadata.

#### 3. Guard Conditions
```java
public interface Guard<M, S, E>
```
Validates whether a transition should be allowed based on business rules.

#### 4. State Actions
- **OnEntry**: Executed when entering a state
- **OnExit**: Executed when leaving a state  
- **TransitionAction**: Executed during transition processing
- **Persister**: Handles state persistence to storage

#### 5. Configuration Framework
- **FsmBuilder**: Fluent API for building FSM configurations
- **ConfigFactory**: Registry for FSM configurations per entity class
- **StateConfigExecutor**: Execution engine for FSM operations

### Execution Flow

1. **Event Triggering**: `fire(event)` method initiates transition
2. **Guard Validation**: All configured guards are checked
3. **State Exit**: OnExit handlers are executed for current state
4. **State Entry**: OnEntry handlers are executed for target state
5. **Transition Actions**: Custom business logic is executed
6. **State Persistence**: Entity state is persisted to storage
7. **Verification**: Final state is validated against expected state

## Implementation Details

### Entity Integration Pattern

Entities gain stateful behavior by extending the `StateFul` abstract class:

```java
public class User extends StateFul<User, UserState, UserEvent> {
    @Override
    public UserState getCurrentState() {
        // Map internal state to enum
        if (this.getStatus() == 0) {
            return UserState.ACTIVE;
        } else {
            return UserState.EXPIRED;
        }
    }
    
    @Override
    public User getEntity() {
        return this;
    }
}
```

### FSM Configuration via Builder

FSM configurations are defined using the fluent builder pattern:

```java
FsmBuilder<User, UserState, UserEvent> builder = 
    new FsmBuilder<User, UserState, UserEvent>(User.class);

Transition<User, UserState, UserEvent> activateTransition =
    new DefaultTransition<>(UserState.EXPIRED, UserState.ACTIVE, UserEvent.DO_ACTIVATE);

builder.addTransition(activateTransition)
       .addPersister(UserState.ACTIVE, new UserActivationPersister())
       .addPersister(UserState.EXPIRED, new UserExpirationPersister())
       .done();
```

### Guard Implementation

Guards implement validation logic for transitions:

```java
public class SuccessGuard implements Guard<Door, DoorState, DoorEvent> {
    @Override
    public boolean isStatisfied(Door entity, DoorState sourceState, 
                              DoorState targetState, DoorEvent event, 
                              StateFullContext context) {
        // Validation logic here
        return true;
    }
    
    @Override
    public String getDescription() {
        return "Validates successful condition";
    }
}
```

### Persister Implementation

Persisters handle the actual state changes:

```java
public class UserActivationPersister implements Persister<User> {
    @Override
    public User perform(User user, StateFullContext context) {
        user.setStatus(0); // Set to ACTIVE state
        return user;
    }
}
```

### Transition Actions

Custom business logic during transitions:

```java
public class IdleToMovingTransitionAction implements TransitionAction<Ship, ShipState, ShipEvent> {
    @Override
    public void process(Ship ship, ShipState sourceState, ShipState finalState, 
                       ShipEvent event, StateFullContext context) throws Exception {
        ship.notify("Started moving");
        if (context != null && context.containsKey("speed")) {
            ship.setSpeed(context.getValue("speed"));
        }
    }
}
```

## Usage Examples

### Basic Entity State Management

```java
// Initialize FSM configuration (typically done at startup)
InitConfig.load();

// Create entity instance
User user = new User();
user.setStatus(1); // EXPIRED state

// Fire transition event
try {
    user.fire(UserEvent.DO_ACTIVATE);
    // User is now in ACTIVE state
} catch (NoTransitionPossibleExeption e) {
    // Handle invalid transition
}
```

### Advanced Usage with Context

```java
// Create context for passing data
StateFullContext context = new StateFullContextImpl();
context.setValue("activationReason", "manual_activation");
context.setValue("operatorId", "admin_001");

// Fire event with context
ship.fire(ShipEvent.START, context);
```

### Complex FSM with Guards and Actions

```java
FsmBuilder<Door, DoorState, DoorEvent> builder = 
    new FsmBuilder<>(Door.class);

Transition<Door, DoorState, DoorEvent> openTransition =
    new DefaultTransition<>(DoorState.CLOSED, DoorState.OPEN, DoorEvent.DO_OPEN)
        .addGuard(new SecurityGuard())
        .addGuard(new MaintenanceGuard())
        .addTransitionAction(new LogOpeningAction());

builder.addTransition(openTransition)
       .addOnEntryAction(DoorState.OPEN, new StartVentilationAction())
       .addOnExitAction(DoorState.CLOSED, new DisarmSecurityAction())
       .addPersister(DoorState.OPEN, new DoorOpenPersister())
       .done();
```

### Error Handling and Rollback

```java
try {
    subscriber.fire(SubscriberEvent.UPGRADE_PLAN);
} catch (FSMRollBackException e) {
    // Entity automatically rolled back to previous state
    logger.error("Plan upgrade failed, subscriber restored to previous state");
} catch (NoTransitionPossibleExeption e) {
    // No valid transition found
    logger.error("Upgrade not allowed from current state: " + subscriber.getCurrentState());
}
```

## Dependencies

### Module-Specific Dependencies
- **Liferay Portal API**: Core platform integration
- **SLF4J**: Logging framework (version 1.7.26)
- **Apache Commons BeanUtils**: Bean property manipulation (version 1.9.4)
- **Google Gson**: JSON serialization (version 2.8.5)

### Runtime Dependencies
- **Liferay BaseModel**: Required for entity integration
- **OSGi Framework**: For service component management

### Development Dependencies
- **JUnit 4**: Unit testing framework (version 4.12)

## Configuration

### OSGi Bundle Configuration

The module is packaged as an OSGi bundle with the following configuration:

```properties
Bundle-Name: Alepo FSM Library
Bundle-SymbolicName: com.alepo.stateful
Bundle-Version: 12.3.1
```

### Exported Packages

The library exports the following packages for use by other modules:

- `com.alepo.stateful` - Core FSM classes
- `com.alepo.stateful.config` - Configuration interfaces
- `com.alepo.stateful.config.factory` - Builder and factory classes
- `com.alepo.stateful.config.impl` - Configuration implementations  
- `com.alepo.stateful.context` - Context management
- `com.alepo.stateful.exception` - Custom exceptions
- `com.alepo.stateful.impl` - Default implementations

### Code Quality Configuration

The module includes comprehensive code quality checks:

- **PMD**: Static code analysis (version 6.47.0)
- **Checkstyle**: Code style validation
- **SonarQube**: Code quality metrics with coverage reporting
- **JaCoCo**: Test coverage analysis

## Development & Deployment

### Building the Module

```bash

# Build the module
cd ase/
./gradlew :modules:alepo-fsm-library:build

# Run code quality checks
./gradlew :modules:alepo-fsm-library:check
```

### Deployment

```bash
# Deploy to local Liferay environment
./gradlew :modules:alepo-fsm-library:deploy

# The module JAR will be deployed to:
# $LIFERAY_HOME/osgi/modules/com.alepo.stateful-12.3.1.jar
```
## Exception Handling

The library provides specialized exceptions for different error scenarios:

### FSMRollBackException
```java
// Triggers automatic rollback to previous entity state
throw new FSMRollBackException();
```

### NoTransitionDefinedException
```java
// Thrown when no transition is defined for current state + event
throw new NoTransitionDefinedException(fromState, event);
```

### NoTransitionPossibleExeption
```java
// Thrown when transitions exist but guards prevent execution
throw new NoTransitionPossibleExeption(currentState, event, failedGuards);
```

### TargetStateMisMatchException
```java
// Thrown when entity state doesn't match expected final state
throw new TargetStateMisMatchException(expectedState, actualState);
```

## Performance Considerations

- **Configuration Caching**: FSM configurations are cached per entity class
- **Lazy Loading**: State executors are created only when needed
- **Memory Management**: Entity cloning for rollback is optimized with synchronization
- **Guard Evaluation**: Guards are evaluated in order and stop on first failure
- **Context Sharing**: StateFullContext enables efficient data passing between components

## Integration with Alepo Platform

This library integrates seamlessly with other Alepo Service Enabler modules:

- **Subscriber Management**: User lifecycle and state management
- **Billing System**: Payment and billing workflow states
- **Service Provisioning**: Service activation and deactivation workflows
- **Product Catalog**: Product lifecycle management
- **Workflow Engine**: Integration with pipeline processors for complex business logic

The FSM library serves as the state management foundation, ensuring consistent and reliable state transitions across all business processes in the Alepo ecosystem.