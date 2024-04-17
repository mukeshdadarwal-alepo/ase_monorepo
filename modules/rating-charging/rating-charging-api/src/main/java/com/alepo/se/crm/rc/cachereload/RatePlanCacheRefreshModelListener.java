/*
 * Alepo Copyright
 */
package com.alepo.se.crm.rc.cachereload;

import com.alepo.se.crm.rc.model.RatePlan;
import com.alepo.se.crm.rc.service.RatePlanLocalServiceUtil;
import com.alepo.se.utils.constants.StringPoolExt;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.ModelListenerException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.BaseModel;
import com.liferay.portal.kernel.model.BaseModelListener;
import com.liferay.portal.kernel.model.ModelListener;

import java.util.List;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


/**
 * The class CacheRefreshModelListener interface receives cache refresh model events. The
 * class that is interested in processing a cache refresh model event implements this
 * interface and the object created with that class is registered with a component using
 * the component's <code>addCacheRefreshModelListener <code> method. When the cache
 * refresh model event occurs, that object's appropriate method is invoked.
 *
 * @see RatePlanCacheRefreshModelListener
 */
@Component(immediate = true, service = ModelListener.class)
public class RatePlanCacheRefreshModelListener extends BaseModelListener<RatePlan> implements CacheRefreshHelperInterface
{

    /** The logger. */
    private static final Log logger = LogFactoryUtil.getLog(RatePlanCacheRefreshModelListener.class);
    //
    @Reference
    CacheRefreshHelper helper;


    @Override
    public void onAfterCreate(RatePlan model) throws ModelListenerException
    {
        super.onAfterCreate(model);
        helper.sendDelayedRequest(getCommand(model, ADD), getPrimaryKey(model, ADD));
    }


    @Override
    public void onAfterUpdate(RatePlan model) throws ModelListenerException
    {
        super.onAfterUpdate(model);
        helper.sendDelayedRequest(getCommand(model, UPDATE), CacheRefreshHelperInterface.super.getPrimaryKey(model, UPDATE));
    }


    @Override
    public void onAfterRemove(RatePlan model) throws ModelListenerException
    {
        super.onAfterRemove(model);
        helper.sendDelayedRequest(getCommand(model, DELETE), CacheRefreshHelperInterface.super.getPrimaryKey(model, DELETE));
    }


    @Override
    public String getPrimaryKey(BaseModel<?> model, String crudOperation)
    {
        String columnName = "name";
        List<RatePlan> ratePlanList = RatePlanLocalServiceUtil.dynamicQuery(
                RatePlanLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName(columnName).eq(model.getModelAttributes().get(columnName))));
        if (ratePlanList.size() != 0)
        {
            return String.valueOf(ratePlanList.get(0).getRatePlanIndex());
        }
        return StringPoolExt.BLANK;
    }
}