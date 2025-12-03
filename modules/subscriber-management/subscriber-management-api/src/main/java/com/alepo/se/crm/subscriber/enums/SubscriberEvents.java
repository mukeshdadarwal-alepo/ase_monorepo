package com.alepo.se.crm.subscriber.enums;

/**
 * The SubscriberEvents enum defines the set of possible events that can occur to a
 * subscriber within a telecommunication system. This may include events such as
 * activation, deactivation, suspension, and restoration. Each event is represented as an
 * enum constant.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public enum SubscriberEvents {
    POSTAMOUNT("Post Amount"), POSTAMOUNTWSRC("Post Amount"), EXTENDVALIDITY("Extend Validity"), ADJUSTBANK("Adjust Bank"), SUSPENDSUBSCRIBER(
            "Suspend Subscriber"), GIFTCREDIT("Gift Credit"), SWITCHPRODUCTEOP("switch product EOP"), CREDITLINEPURCHASE("creditLine Purchase");

    private String operationCode;


    private SubscriberEvents(String operationCode)
    {
        this.operationCode = operationCode;
    }


    @Override
    public String toString()
    {
        return operationCode;
    }


    public static SubscriberEvents fromString(String event)
    {
        return SubscriberEvents.valueOf(event.toUpperCase());
    }
}
