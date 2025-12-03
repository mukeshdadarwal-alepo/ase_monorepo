package com.alepo.se.crm.rc.cachereload;

import com.alepo.se.crm.rc.model.CUG;
import com.liferay.portal.kernel.exception.ModelListenerException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.BaseModelListener;
import com.liferay.portal.kernel.model.ModelListener;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


/**
 * Listens to changes in CUG (Closed User Group) models and handles cache refresh. This
 * class extends the base model listener functionality to include cache management
 * specific to CUG models. It ensures that any changes to CUG models are reflected in the
 * cache state, maintaining data consistency across the system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(immediate = true, service = ModelListener.class)
public class CUGCacheRefreshModelListener extends BaseModelListener<CUG> implements CacheRefreshHelperInterface
{

    private static final Log logger = LogFactoryUtil.getLog(CUGCacheRefreshModelListener.class);
    //
    @Reference
    CacheRefreshHelper helper;


    /**
     * Executes after a new CUG (Closed User Group) model is created. This method is
     * designed to perform post-creation operations such as updating caches, notifying
     * other system components, or logging the creation event.
     *
     * @param model The newly created CUG model.
     * @throws ModelListenerException if there is an issue with the post-creation process.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void onAfterCreate(CUG model) throws ModelListenerException
    {
        super.onAfterCreate(model);
        helper.sendDelayedRequest(getCommand(model, ADD), getPrimaryKey(model, ADD));
    }


    /**
     * Processes tasks after a CUG (Closed User Group) model is updated. This method is
     * invoked to handle any additional operations that need to occur right after a CUG
     * model has been updated, such as refreshing caches or updating related data.
     *
     * @param model The CUG model that has been updated.
     * @throws ModelListenerException if there is an error in the post-update execution.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void onAfterUpdate(CUG model) throws ModelListenerException
    {
        super.onAfterUpdate(model);
        helper.sendDelayedRequest(getCommand(model, UPDATE), getPrimaryKey(model, UPDATE));
    }


    /**
     * Handles the logic after a CUG (Closed User Group) model is removed. This method is
     * called to perform any necessary cleanup or cache refresh operations required after
     * a CUG model is deleted from the system.
     *
     * @param model The CUG model that has been removed.
     * @throws ModelListenerException if there is an error during the post-remove
     *             processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void onAfterRemove(CUG model) throws ModelListenerException
    {
        super.onAfterRemove(model);
        helper.sendDelayedRequest(getCommand(model, DELETE), getPrimaryKey(model, DELETE));
    }
}