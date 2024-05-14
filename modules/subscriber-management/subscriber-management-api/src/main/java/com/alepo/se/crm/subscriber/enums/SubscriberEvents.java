/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.enums;

/**
 * The Enum SubscriberEvents.
 */
public enum SubscriberEvents {
    /** The postamount. */
    POSTAMOUNT("Post Amount"),
    /** The postamountwsrc. */
    POSTAMOUNTWSRC("Post Amount"),
    /** The adjustvalidity. */
    EXTENDVALIDITY("Extend Validity"),
    /** The adjustbank. */
    ADJUSTBANK("Adjust Bank"),
    /** The suspendsubscriber. */
    SUSPENDSUBSCRIBER("Suspend Subscriber"),
    /** The giftcredit. */
    GIFTCREDIT("Gift Credit"),
    /** the switchProductEOP */
    SWITCHPRODUCTEOP("switch product EOP"),
    /** The creditLinePurchase */
    CREDITLINEPURCHASE("creditLine Purchase");

    /** The operation code. */
    private String operationCode;


    /**
     * Instantiates a new subscriber events.
     *
     * @param operationCode the operation code
     */
    private SubscriberEvents(String operationCode)
    {
        this.operationCode = operationCode;
    }


    /*
     * (non-Javadoc)
     * 
     * @see java.lang.Enum#toString()
     */
    @Override
    public String toString()
    {
        return operationCode;
    }


    /**
     * From string.
     *
     * @param event the event
     * @return the subscriber events
     */
    public static SubscriberEvents fromString(String event)
    {
        return SubscriberEvents.valueOf(event.toUpperCase());
    }
}
