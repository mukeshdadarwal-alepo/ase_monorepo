package com.alepo.se.crm.subscriber.stateful.definer;

import com.alepo.se.crm.subscriber.enums.SubscriberState;
import com.liferay.portal.kernel.model.BaseModel;


/**
 * The SubscriberExtendedStateDefiner interface provides a contract for defining extended
 * state properties and behaviors for a subscriber within a telecommunication framework.
 *
 * Implementations of this interface should provide methods to access and manipulate
 * additional state information that is not covered by the standard subscriber state
 * definition. This may include custom states, flags, or other identifiers that are
 * specific to the system's needs.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public interface SubscriberExtendedStateDefiner
{

    SubscriberState evaluateExtendState(BaseModel<?> subscriber);
}
