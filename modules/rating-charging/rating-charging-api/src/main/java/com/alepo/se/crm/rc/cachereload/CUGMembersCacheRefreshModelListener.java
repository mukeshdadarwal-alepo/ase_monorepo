package com.alepo.se.crm.rc.cachereload;

import com.alepo.se.crm.rc.model.CUGMembers;
import com.liferay.portal.kernel.exception.ModelListenerException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.BaseModelListener;
import com.liferay.portal.kernel.model.ModelListener;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


/**
 * The CUGMembersCacheRefreshModelListener class listens to model events for CUGMembers
 * and performs cache refresh operations.
 *
 * This class extends BaseModelListener to handle create, update, and remove events on
 * CUGMembers models. It ensures that the cache is consistent with the latest changes made
 * to the models.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(immediate = true, service = ModelListener.class)
public class CUGMembersCacheRefreshModelListener extends BaseModelListener<CUGMembers> implements CacheRefreshHelperInterface
{

    private static final Log logger = LogFactoryUtil.getLog(CUGMembersCacheRefreshModelListener.class);
    //
    @Reference
    CacheRefreshHelper helper;


    /**
     * Executes logic after a new CUGMembers model is created. This method is used for
     * post-creation tasks such as initializing related data, sending notifications, or
     * updating caches associated with the CUGMembers instance.
     *
     * @param model The newly created CUGMembers model.
     * @throws ModelListenerException if there is an issue during the post-creation
     *             processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void onAfterCreate(CUGMembers model) throws ModelListenerException
    {
        super.onAfterCreate(model);
        helper.sendDelayedRequest(getCommand(model, ADD), getPrimaryKey(model, ADD));
    }


    /**
     * Handles the logic after a CUGMembers model is updated. This method is invoked to
     * perform additional tasks such as cache refreshing or audit logging when a
     * CUGMembers instance has been modified in the system.
     *
     * @param model The CUGMembers model that has been updated.
     * @throws ModelListenerException if there is an issue during the post-update
     *             processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void onAfterUpdate(CUGMembers model) throws ModelListenerException
    {
        super.onAfterUpdate(model);
        helper.sendDelayedRequest(getCommand(model, UPDATE), getPrimaryKey(model, UPDATE));
    }


    /**
     * Handles the logic after a CUGMembers model is removed. This method is called to
     * perform additional operations such as cache invalidation or related data cleanup
     * once a CUGMembers instance is deleted from the system.
     *
     * @param model The CUGMembers model that has been removed.
     * @throws ModelListenerException if there is an issue during the post-remove
     *             processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void onAfterRemove(CUGMembers model) throws ModelListenerException
    {
        super.onAfterRemove(model);
        helper.sendDelayedRequest(getCommand(model, DELETE), getPrimaryKey(model, DELETE));
    }
}