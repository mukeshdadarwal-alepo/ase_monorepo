package com.alepo.se.crm.rc.cachereload;

import com.alepo.se.utils.constants.StringPoolExt;
import com.liferay.portal.kernel.model.BaseModel;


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
