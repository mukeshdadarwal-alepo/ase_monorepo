package com.alepo.se.crm.subscriber.enums;

import java.util.HashMap;
import java.util.Map;


public final class SwitchProductConfigEOPConstants
{

    public static final String cancelOperationType = "CANCELSERVICE_EOP";
    public static final String switchProductOperationType = "SWITCHPRODUCT_EOP";

    public enum CommandType {
        PURCHASE(0, "purchase"), CANCEL(1, "cancel"), CARRYFORWARD(2, "carryforward");

        private final int state;
        private final String commandName;
        private static final Map<Integer, CommandType> STATE_MAP = new HashMap<>();
        private static final Map<String, CommandType> NAME_MAP = new HashMap<>();
        static
        {
            for (CommandType commandType : values())
            {
                STATE_MAP.put(commandType.getState(), commandType);
                NAME_MAP.put(commandType.getCommandName().toLowerCase(), commandType);
            }
        }


        CommandType(int state, String commandName)
        {
            this.state = state;
            this.commandName = commandName;
        }


        public int getState()
        {
            return state;
        }


        public String getCommandName()
        {
            return commandName;
        }


        public static CommandType fromState(int state)
        {
            return STATE_MAP.get(state);
        }


        public static CommandType fromCommandName(String commandName)
        {
            return NAME_MAP.get(commandName.toLowerCase());
        }
    }


    public static int getStateForCommandName(String commandName)
    {
        CommandType commandType = CommandType.fromCommandName(commandName);
        return (commandType != null) ? commandType.getState() : -1;
    }


    public static String getCommandNameForState(int state)
    {
        CommandType commandType = CommandType.fromState(state);
        return (commandType != null) ? commandType.getCommandName() : null;
    }
}
