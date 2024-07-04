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
 * Listens for changes to RatePlan models and handles cache refresh operations. This class
 * extends the BaseModelListener to react to create, update, or remove operations on
 * RatePlan objects. It implements CacheRefreshHelperInterface to ensure that
 * cache-related operations align with the defined interface.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(immediate = true, service = ModelListener.class)
public class RatePlanCacheRefreshModelListener extends BaseModelListener<RatePlan> implements CacheRefreshHelperInterface
{

    private static final Log logger = LogFactoryUtil.getLog(RatePlanCacheRefreshModelListener.class);
    //
    @Reference
    CacheRefreshHelper helper;


    /**
     * Handles the post-creation logic of a RatePlan model. This method is called after a
     * new RatePlan model has been inserted into the database. It is typically used to
     * perform additional operations such as cache refresh or synchronization with
     * external systems.
     *
     * @param model The new RatePlan model that has been created.
     * @throws ModelListenerException if there is an error during the post-creation
     *             processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void onAfterCreate(RatePlan model) throws ModelListenerException
    {
        super.onAfterCreate(model);
        helper.sendDelayedRequest(getCommand(model, ADD), getPrimaryKey(model, ADD));
    }


    /**
     * Handles the post-update logic of a RatePlan model. This method is invoked after a
     * RatePlan model has been updated in the database. It typically involves refreshing
     * caches and updating related systems to ensure consistency.
     *
     * @param model The RatePlan model that has been updated.
     * @throws ModelListenerException if there is an error during the post-update
     *             processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void onAfterUpdate(RatePlan model) throws ModelListenerException
    {
        super.onAfterUpdate(model);
        helper.sendDelayedRequest(getCommand(model, UPDATE), CacheRefreshHelperInterface.super.getPrimaryKey(model, UPDATE));
    }


    /**
     * Handles the post-removal logic of a RatePlan model. This method is called after a
     * RatePlan model has been removed from the database. It can be used to perform cache
     * refresh or other clean-up operations.
     *
     * @param model The RatePlan model that has been removed.
     * @throws ModelListenerException if there is an error during the post-removal
     *             processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void onAfterRemove(RatePlan model) throws ModelListenerException
    {
        super.onAfterRemove(model);
        helper.sendDelayedRequest(getCommand(model, DELETE), CacheRefreshHelperInterface.super.getPrimaryKey(model, DELETE));
    }


    /**
     * Retrieves the primary key for a given model based on the CRUD operation. This
     * method is intended to return the primary key used in cache operations to identify
     * the correct entry to update or invalidate.
     *
     * @param model The model from which to extract the primary key.
     * @param crudOperation The CRUD operation (Create, Read, Update, Delete) being
     *            performed.
     * @return The primary key as a String.
     *
     * @AIGeneratedComment.
     */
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