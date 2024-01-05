/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.stateful.definer;

import com.alepo.se.crm.subscriber.enums.SubscriberState;
import com.liferay.portal.kernel.model.BaseModel;


// TODO: Auto-generated Javadoc
/**
 * The Interface SubscriberExtendedStateDefiner.
 */
public interface SubscriberExtendedStateDefiner
{

    /**
     * Evaluate extend state.
     *
     * @param subscriber the subscriber
     * @return the subscriber state
     */
    SubscriberState evaluateExtendState(BaseModel<?> subscriber);
}
