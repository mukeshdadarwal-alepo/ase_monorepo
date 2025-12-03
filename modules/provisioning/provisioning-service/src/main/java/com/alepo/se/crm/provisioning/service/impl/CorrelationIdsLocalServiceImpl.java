package com.alepo.se.crm.provisioning.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.provisioning.constants.ProvisioningErrorKeys;
import com.alepo.se.crm.provisioning.model.CorrelationIds;
import com.alepo.se.crm.provisioning.service.CorrelationIdsLocalServiceUtil;
import com.alepo.se.crm.provisioning.service.base.CorrelationIdsLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The CorrelationIdsLocalServiceImpl class provides a concrete implementation for
 * managing correlation IDs within the system. This class extends
 * CorrelationIdsLocalServiceBaseImpl to provide custom business logic for creating,
 * updating, and retrieving correlation IDs that are used to track and correlate different
 * entities across various system components and services.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.provisioning.model.CorrelationIds", service = AopService.class)
public class CorrelationIdsLocalServiceImpl extends CorrelationIdsLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.provisioning.service.CorrelationIdsLocalService</code> via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.provisioning.service.CorrelationIdsLocalServiceUtil</code>.
     */

    /**
     * Retrieves a unique transaction index for a given subscription. This method is used
     * to generate a transaction index that correlates service usage with a specific
     * subscription. It ensures that each transaction is uniquely identifiable and can be
     * tracked for billing and auditing purposes.
     * 
     * @param subscriptionIndex The index of the subscription for which to generate a
     *            transaction index.
     * @return A unique long value representing the transaction index.
     * @throws SystemException If there is a system-level failure during the index
     *             retrieval.
     * @throws AlepoRollBackException If there is a failure that necessitates transaction
     *             rollback.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public long getServiceTransactionIndex(long subscriptionIndex) throws SystemException, AlepoRollBackException
    {
        DynamicQuery query = CorrelationIdsLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("primaryKey.externalSystemName").eq("OCS"))
                .add(PropertyFactoryUtil.forName("externalSystemId").eq(String.valueOf(subscriptionIndex)));
        List<CorrelationIds> CorrelationIds = (List) CorrelationIdsLocalServiceUtil.dynamicQuery(query);
        if (CorrelationIds.isEmpty())
        {
            throw new AlepoRollBackException(ProvisioningErrorKeys.KEY_NO_SERVICE_TRANSACTION_FOUND);
        }
        else
        {
            return CorrelationIds.get(0).getServiceTransactionIndex();
        }
    }
}
