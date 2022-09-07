package com.alepo.se.administrator.processor.list;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.model.DataTableViewPreferences;
import com.alepo.se.administrator.service.DataTableViewPreferencesLocalServiceUtil;
import com.alepo.se.administrator.service.persistence.DataTableViewPreferencesPK;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessor;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import org.osgi.service.component.annotations.Component;


@Component(service = RequestProcessorAbstract.class)
public class DatatablePreferencesProcessor extends RequestProcessor
{

    public DatatablePreferencesProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        try
        {
            long userId = GetterUtil.getLong(ctx.getStringValue("userId"), 0L);
            User userObj = UserLocalServiceUtil.getUser(userId);
            long plid = GetterUtil.getLong(ctx.getStringValue("plid"), 0L);
            String tableId = ctx.getStringValue("tableId");
            if (plid != 0 && userObj != null)
            {
                if ("SAVE".equalsIgnoreCase(ctx.getStringValue(StringPoolExt.COMMAND)))
                {
                    logger_.info("In save block");
                }
                else if ("CLEAR".equalsIgnoreCase(ctx.getStringValue(StringPoolExt.COMMAND)))
                {
                    logger_.info("In clear block");
                }
                else
                {
                    logger_.info("In else block");
                    DataTableViewPreferences currentPreference = DataTableViewPreferencesLocalServiceUtil
                            .getDataTableViewPreferences(new DataTableViewPreferencesPK(plid, userObj.getUserId(), tableId));
                    response.getKeyparamMap().putAll(currentPreference.getModelAttributes());
                }
            }
        }
        catch (Exception e)
        {
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_FAILED, e.getMessage());
        }
        return response;
    }
}
