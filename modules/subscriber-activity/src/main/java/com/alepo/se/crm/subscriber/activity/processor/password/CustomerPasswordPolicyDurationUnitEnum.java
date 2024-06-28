package com.alepo.se.crm.subscriber.activity.processor.password;

/**
 * Defines the units of measurement for customer password policy durations. This
 * enumeration is used to specify the time units (e.g., DAYS, MONTHS) that can be applied
 * to password expiration policies.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public enum CustomerPasswordPolicyDurationUnitEnum {
    SECONDS(1), MINUTES(2), HOURS(3), DAYS(4), MONTHS(5);

    public final Integer value;


    CustomerPasswordPolicyDurationUnitEnum(int value)
    {
        this.value = value;
    }


    public static CustomerPasswordPolicyDurationUnitEnum nameForValue(Integer value)
    {
        for (CustomerPasswordPolicyDurationUnitEnum e : values())
        {
            if (e.value.equals(value))
            {
                return e;
            }
        }
        return null;
    }
}
