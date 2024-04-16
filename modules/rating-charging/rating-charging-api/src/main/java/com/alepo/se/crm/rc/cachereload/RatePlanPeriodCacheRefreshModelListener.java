/*
 * Alepo Copyright
 */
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
 * The class CacheRefreshModelListener interface receives cache refresh model events. The
 * class that is interested in processing a cache refresh model event implements this
 * interface and the object created with that class is registered with a component using
 * the component's <code>addCacheRefreshModelListener <code> method. When the cache
 * refresh model event occurs, that object's appropriate method is invoked.
 *
 * @see RatePlanPeriodCacheRefreshModelListener
 */
@Component(immediate = true, service = ModelListener.class)
public class RatePlanPeriodCacheRefreshModelListener extends BaseModelListener<RatePlanPeriod> implements CacheRefreshHelperInterface
{

    /** The logger. */
    private static final Log logger = LogFactoryUtil.getLog(RatePlanPeriodCacheRefreshModelListener.class);
    //
    @Reference
    CacheRefreshHelper helper;


    @Override
    public void onAfterCreate(RatePlanPeriod model) throws ModelListenerException
    {
        super.onAfterCreate(model);
        helper.sendDelayedRequest(getCommand(model, ADD), getPrimaryKey(model, ADD));
    }


    @Override
    public void onAfterUpdate(RatePlanPeriod model) throws ModelListenerException
    {
        super.onAfterUpdate(model);
        helper.sendDelayedRequest(getCommand(model, UPDATE), getPrimaryKey(model, UPDATE));
    }


    @Override
    public void onAfterRemove(RatePlanPeriod model) throws ModelListenerException
    {
        super.onAfterRemove(model);
        helper.sendDelayedRequest(getCommand(model, DELETE), getPrimaryKey(model, DELETE));
    }
}