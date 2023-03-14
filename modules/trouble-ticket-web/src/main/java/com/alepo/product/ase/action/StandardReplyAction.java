/*
 * Alepo Copyright
 */
package com.alepo.product.ase.action;
import java.util.List;
import javax.portlet.ActionRequest;
import javax.portlet.PortletURL;
import com.alepo.action.GenericCRUDPortlet;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.processor.base.BasicErrorCodes;
import com.alepo.se.workflow.processor.base.TroubleTicketErrorKeys;
import com.alepo.se.crm.tt.model.TTReplyDept;
import com.alepo.se.crm.tt.model.TTStandardReply;
import com.alepo.product.ase.model.impl.TTStandardReplyImpl;
import com.alepo.product.ase.service.persistence.TTStandardReplyPersistenceImpl;
import com.alepo.se.crm.tt.service.TTReplyDeptLocalServiceUtil;
import com.alepo.se.crm.tt.service.TTStandardReplyLocalServiceUtil;
import com.alepo.product.ase.utils.TroubleTicketUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
/**
 * 
 * The class StandardReplyAction handles all the operations for standard reply screens(add/update/delete/list) and extends all the functionalities of Generic Action class.
 */
public class StandardReplyAction extends GenericCRUDPortlet
{
    private static Log logger = LogFactoryUtil.getLog(StandardReplyAction.class);
    /** The process specific method is used because the standard reply component deals with more than one entity operations, those entities are TTStandardReply & TTReplyDept.
	 * 
     * @param ActionRequest
     * @param PortletURL
     * @param Class
     * @return ActionResponseClass
     * @throws Exception 
     */
    @Override
    public ActionResponseClass processSpecific(ActionRequest req, PortletURL url, Class<?> entity) throws Exception
    {
        ActionResponseClass response = null;
        // CMD is a operation command e.g process,edit,delete,list,....etc
        String operation = GetterUtil.getString(req.getParameter("CMD"));
        logger.info("In processSpecific with CMD value = " + operation);
        if (operation.trim().equalsIgnoreCase("createReply"))
        {
            response = createReply(req, url, entity);
        }
        else if (operation.trim().equalsIgnoreCase("updateReply"))
        {
            response = updateReply(req, url, entity);
        }
        else if (operation.trim().equalsIgnoreCase("deleteReply"))
        {
            response = processDelete(req, entity);
        }
        return response;
    }
    /** Adds a record into TTStandardReply table and corresponding reference record in TTReplyDept with selected or more user group indexes.
	 * 
     * @param ActionRequest
     * @param PortletURL
     * @param Class
     * @return ActionResponseClass
     * @throws Exception 
     */
    private ActionResponseClass createReply(ActionRequest req, PortletURL url, Class<?> entity) throws Exception
    {
        logger.info("Adding standard reply");
        ActionResponseClass response = new ActionResponseClass();
        // Adding record to ttstandardreply table
        try
        {
            //req.getParameter("title");
            TTStandardReply ttStandardReply = TTStandardReplyLocalServiceUtil.getTTStandardReplyByTitle(req.getParameter("title"));
            if (ttStandardReply != null)
            {
               response.setStatusKey("TTStandardReply",TroubleTicketErrorKeys.KEY_DUPLICATE_TICKET_REPLY_TITLE);
               return response;
            }
            response = processCreate(req, TTStandardReply.class);
            if (response.getStatusCode() == 0)
            {
                String userGroupIndex[] = ((req.getParameter("userGroupIndex")).split(","));
                TTReplyDept replyDept = null;
                logger.debug("Adding record(s) to ttreplydept table ");
                TTStandardReply replyObj = (TTStandardReply) response.getEntity();
                logger.debug("reply index to add " + replyObj.getTtStandardReplyIndex());
                // Below for loop adds the corresponding records in ttreplydept table
                try
                {
                    for (int i = 0; i < userGroupIndex.length; i++)
                    {
                        long recId = CounterLocalServiceUtil.increment(TTReplyDept.class.getName());
                        replyDept = TTReplyDeptLocalServiceUtil.createTTReplyDept(recId);
                        replyDept.setTtStandardReplyIndex(replyObj.getTtStandardReplyIndex());
                        replyDept.setUserGroupIndex(GetterUtil.getLong(userGroupIndex[i]));
                        TTReplyDeptLocalServiceUtil.addTTReplyDept(replyDept);
                    }
                    response.setStatusKey("Create_Reply",BasicErrorCodes.KEY_SUCCESS);
                    logger.info("Record added successfully.");
                }
                catch (Exception e)
                {
                    logger.error(e.getMessage());
                    logger.trace(e);
                    response.setStatusKey("Create_Reply", TroubleTicketErrorKeys.KEY_FAILED_TO_ADD_REPLY);
                    TroubleTicketUtil.getInstance().deleteReplyReferences(replyObj.getTtStandardReplyIndex());
                }
            }
            else
            {
                response.setStatusKey("Create_Reply", TroubleTicketErrorKeys.KEY_FAILED_TO_ADD_REPLY);
            }
        }
        catch (Exception e)
        {
            logger.error(e.getMessage());
            logger.trace(e);
            response.setStatusKey("Create_Reply", TroubleTicketErrorKeys.KEY_FAILED_TO_ADD_REPLY);
        }
        return response;
    }
    /** Updates the standard reply records and dependent records.
     * 
     * @param ActionRequest
     * @param PortletURL
     * @param Class
     * @return ActionResponseClass
     * @throws Exception 
     */
    private ActionResponseClass updateReply(ActionRequest req, PortletURL url, Class<?> entity)
    {
        logger.info("Updating standard reply");
        ActionResponseClass response = new ActionResponseClass();
        // Updating record from ttstandardreply table
        try
        {
            response = processUpdate(req, TTStandardReply.class);
            if (response.getStatusCode() == 0)
            {
                String userGroupIndex[] = ((req.getParameter("userGroupIndex")).split(","));
                long ttStandardReplyIndex = GetterUtil.getLong(req.getParameter("ttStandardReplyIndex"));
                TTReplyDept replyDept = null;
                logger.debug("Updating record(s) from ttreplydept table ");
                logger.debug("reply index to update " + ttStandardReplyIndex);
                // Below for loop updates the corresponding records in ttreplydept table
                try
                {
                    DynamicQuery updateDependent = TTReplyDeptLocalServiceUtil.dynamicQuery()
                            .add(PropertyFactoryUtil.forName("ttStandardReplyIndex").eq(ttStandardReplyIndex));
                    List<Object> ttReplyDeptList = TTReplyDeptLocalServiceUtil.dynamicQuery(updateDependent);
                    if (!ttReplyDeptList.isEmpty())
                    {
                        for (Object object : ttReplyDeptList)
                        {
                            TTReplyDept replyDeptObj = (TTReplyDept) object;
                            TTReplyDeptLocalServiceUtil.deleteTTReplyDept(replyDeptObj.getTtReplyDeptIndex());
                        }
                    }
                    if (userGroupIndex != null)
                    {
                        for (int i = 0; i < userGroupIndex.length; i++)
                        {
                            long recId = CounterLocalServiceUtil.increment(TTReplyDept.class.getName());
                            replyDept = TTReplyDeptLocalServiceUtil.createTTReplyDept(recId);
                            replyDept.setTtStandardReplyIndex(ttStandardReplyIndex);
                            replyDept.setUserGroupIndex(GetterUtil.getLong(userGroupIndex[i]));
                            TTReplyDeptLocalServiceUtil.addTTReplyDept(replyDept);
                        }
                    }
                    response.setStatusKey("Update_Reply", BasicErrorCodes.KEY_SUCCESS);
                    logger.info("Record updated successfully.");
                }
                catch (Exception e)
                {
                    logger.error(e.getMessage());
                    logger.trace(e);
                    response.setStatusKey("Update_Reply", TroubleTicketErrorKeys.KEY_FAILED_TO_UPDATE_REPLY);
                }
            }
            else
            {
                response.setStatusKey("Update_Reply", TroubleTicketErrorKeys.KEY_FAILED_TO_UPDATE_REPLY);
            }
        }
        catch (AlepoCustomException e)
        {
            logger.error(e.getMessage());
            logger.trace(e);
            response.setStatusKey("Update_Reply", e.getErrorKey(), e.getArgs());
        }
        return response;
    }
    /** Deletes the record from TTStandardReply table and corresponding dependent record in TTReplyDept with selected user group indexes.
     * 
     * @param ActionRequest
     * @param Class
     * @return ActionResponseClass
     * @throws Exception 
     */
    public ActionResponseClass processDelete(ActionRequest req, Class<?> entity) throws AlepoCustomException
    {
        logger.info("Deleting standard reply");
        ActionResponseClass response = new ActionResponseClass();
        // Deleting record from ttstandardreply table
        try
        {
            String[] fKeys = req.getParameterValues("deleteItem");
            for (int j = 0; j < fKeys.length; j++)
            {
                TroubleTicketUtil.getInstance().deleteReplyReferences(GetterUtil.getLong(fKeys[j]));
            }
            response.setStatusKey("Delete_Reply", BasicErrorCodes.KEY_SUCCESS);
        }
        catch (Exception e)
        {
            logger.error(e.getMessage());
            logger.trace(e);
            response.setStatusKey("Delete_Reply", TroubleTicketErrorKeys.KEY_FAILED_TO_DELETE_REPLY);
        }
        return response;
    }
}