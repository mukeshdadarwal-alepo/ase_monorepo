package com.alepo.se.crm.rc.cachereload;

import com.alepo.se.crm.rc.model.RatePlanPeriod;
import com.liferay.portal.kernel.exception.ModelListenerException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.BaseModelListener;
import com.liferay.portal.kernel.model.ModelListener;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


/**
 * Listens to events related to RatePlanPeriod models and refreshes the cache as needed.
 *
 * This class extends the BaseModelListener to listen for create, update, and remove
 * events on RatePlanPeriod models. It implements CacheRefreshHelperInterface to provide
 * cache refresh logic specific to RatePlanPeriod entities.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(immediate = true, service = ModelListener.class)
public class RatePlanPeriodCacheRefreshModelListener extends BaseModelListener<RatePlanPeriod> implements CacheRefreshHelperInterface
{

    private static final Log logger = LogFactoryUtil.getLog(RatePlanPeriodCacheRefreshModelListener.class);
    //
    @Reference
    CacheRefreshHelper helper;


    /**
     * Handles the logic after a new RatePlanPeriod model is created. This method is
     * triggered to perform tasks such as updating caches or notifying other systems of
     * the creation of a new RatePlanPeriod.
     *
     * @param model The newly created RatePlanPeriod model.
     * @throws ModelListenerException if there is an error in the post-creation process.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void onAfterCreate(RatePlanPeriod model) throws ModelListenerException
    {
        super.onAfterCreate(model);
        helper.sendDelayedRequest(getCommand(model, ADD), getPrimaryKey(model, ADD));
    }


    /**
     * Handles the logic after a RatePlanPeriod model is updated. This method is called to
     * perform operations such as cache refresh or related data synchronization that are
     * necessary after the update of a RatePlanPeriod.
     *
     * @param model The RatePlanPeriod model that has been updated.
     * @throws ModelListenerException if there is an issue executing the post-update
     *             operations.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void onAfterUpdate(RatePlanPeriod model) throws ModelListenerException
    {
        super.onAfterUpdate(model);
        helper.sendDelayedRequest(getCommand(model, UPDATE), getPrimaryKey(model, UPDATE));
    }


    /**
     * Handles the logic after a RatePlanPeriod model is removed. This method is invoked
     * to perform additional operations such as cache invalidation or related data updates
     * that need to occur after a RatePlanPeriod is removed.
     *
     * @param model The RatePlanPeriod model that has been removed.
     * @throws ModelListenerException if an error occurs during the post-remove
     *             operations.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void onAfterRemove(RatePlanPeriod model) throws ModelListenerException
    {
        super.onAfterRemove(model);
        helper.sendDelayedRequest(getCommand(model, DELETE), getPrimaryKey(model, DELETE));
    }
}