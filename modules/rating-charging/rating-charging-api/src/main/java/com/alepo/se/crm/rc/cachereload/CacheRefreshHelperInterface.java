package com.alepo.se.crm.rc.cachereload;

import com.alepo.se.utils.constants.StringPoolExt;
import com.liferay.portal.kernel.model.BaseModel;


/**
 * The CacheRefreshHelperInterface defines the contract for cache refresh operations.
 *
 * Implementing classes are expected to provide mechanisms to refresh or invalidate cache
 * entries based on specific triggers or conditions. This interface is crucial for
 * maintaining data consistency and ensuring high availability of up-to-date information
 * across the system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public interface CacheRefreshHelperInterface
{

    CacheObjectProperties configurationObj = CacheObjectProperties.getInstance();
    String COLUMNS = "Columns";
    String COMMAND = "Command";
    String ADD = "Add";
    String UPDATE = "Update";
    String DELETE = "Delete";


    default String getPrimaryKey(BaseModel<?> model, String crudOperation)
    {
        String className = getClassName(model);
        String primaryKeyColumn = configurationObj.getConfig(className + StringPoolExt.PERIOD + crudOperation + COLUMNS);
        return model.getModelAttributes().get(primaryKeyColumn).toString();
    }


    default String getCommand(BaseModel<?> model, String crudOperation)
    {
        String className = getClassName(model);
        return configurationObj.getConfig(className + StringPoolExt.PERIOD + crudOperation + COMMAND);
    }


    default String getClassName(BaseModel<?> model)
    {
        return model.getModelClass().getSimpleName();
    }
}
