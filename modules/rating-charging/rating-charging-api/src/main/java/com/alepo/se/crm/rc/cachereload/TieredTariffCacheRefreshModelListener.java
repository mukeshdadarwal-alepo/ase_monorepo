package com.alepo.se.crm.rc.cachereload;

import com.alepo.se.crm.rc.model.TieredTariff;
import com.liferay.portal.kernel.exception.ModelListenerException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.BaseModelListener;
import com.liferay.portal.kernel.model.ModelListener;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


/**
 * Listens to changes in TieredTariff models and refreshes the cache accordingly.
 *
 * This class extends the BaseModelListener to provide specific cache refresh logic after
 * create, update, or remove operations on TieredTariff models. It ensures that the cache
 * is consistent with the current data state.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(immediate = true, service = ModelListener.class)
public class TieredTariffCacheRefreshModelListener extends BaseModelListener<TieredTariff> implements CacheRefreshHelperInterface
{

    private static final Log logger = LogFactoryUtil.getLog(TieredTariffCacheRefreshModelListener.class);
    //
    @Reference
    CacheRefreshHelper helper;


    /**
     * Handles the logic after a new TieredTariff model is created and persisted. This
     * method ensures that any cache associated with the TieredTariff model is updated to
     * include the newly created model.
     *
     * @param model The new TieredTariff model that has been created.
     * @throws ModelListenerException if there is an error in the cache refresh operation.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void onAfterCreate(TieredTariff model) throws ModelListenerException
    {
        super.onAfterCreate(model);
        helper.sendDelayedRequest(getCommand(model, ADD), getPrimaryKey(model, ADD));
    }


    /**
     * Handles the logic after a TieredTariff model is updated in persistence. This method
     * is responsible for updating the cache to ensure it reflects the new state of the
     * updated TieredTariff model.
     *
     * @param model The TieredTariff model that has been updated.
     * @throws ModelListenerException if there is an error in the cache update operation.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void onAfterUpdate(TieredTariff model) throws ModelListenerException
    {
        super.onAfterUpdate(model);
        helper.sendDelayedRequest(getCommand(model, UPDATE), getPrimaryKey(model, UPDATE));
    }


    /**
     * Handles the logic after a TieredTariff model is removed from persistence. This
     * method ensures that any cache associated with the TieredTariff model is invalidated
     * to reflect the removal of the model.
     *
     * @param model The TieredTariff model that has been removed.
     * @throws ModelListenerException if there is an error in the cache refresh operation.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void onAfterRemove(TieredTariff model) throws ModelListenerException
    {
        super.onAfterRemove(model);
        helper.sendDelayedRequest(getCommand(model, DELETE), getPrimaryKey(model, DELETE));
    }
}