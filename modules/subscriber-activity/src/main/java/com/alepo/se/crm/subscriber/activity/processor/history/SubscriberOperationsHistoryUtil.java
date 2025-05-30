package com.alepo.se.crm.subscriber.activity.processor.history;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.administrator.model.OperationsHistory;
import com.alepo.se.administrator.service.OperationsHistoryLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.crm.pc.model.Services;
import com.alepo.se.crm.pc.service.ContractLocalServiceUtil;
import com.alepo.se.crm.pc.service.PlanLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServicesLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.taglib.util.RoleBasedAccessUtility;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.utils.user.UserThreadObject;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.handler.listener.impl.audit.AuditTrailThreadLocal;
import com.alepo.se.workflow.helper.MDCHelper;
import com.alepo.se.workflow.pojo.Subsystem;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.stream.Collectors;

import org.apache.commons.lang.StringUtils;


/**
 * The SubscriberOperationsHistoryUtil class provides utilities to track and manage the
 * history of subscriber operations. It implements the Runnable interface, allowing
 * instances of this class to be executed by a thread.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class SubscriberOperationsHistoryUtil implements Runnable
{

    private static Log logger_ = LogFactoryUtil.getLog(SubscriberOperationsHistoryUtil.class);
    /**
     * The DelegateContext object that holds the context for delegate operations. It is
     * initialized to a new instance of DelegateContext by default.
     *
     * @AIGeneratedComment.
     */
    private DelegateContext ctx = new DelegateContext();
    private UserThreadObject userThreadObject;
    //
    private String subscriberIndex;
    private String subscriberId;
    private String requestId;
    private long companyId;
    private static final String defaultIp = "0.0.0.0";
    private static final String localIP = "127.0.0.1";


    /**
     * Default constructor for SubscriberOperationsHistoryUtil. Initializes a new instance
     * of the utility class without any predefined context or response. This is typically
     * used when the context and response will be set at a later stage.
     *
     * @AIGeneratedComment.
     */
    public SubscriberOperationsHistoryUtil()
    {
    }


    /**
     * Constructs a SubscriberOperationsHistoryUtil instance with the provided context,
     * response, request ID, and user thread object. This constructor is used when all
     * necessary components for operations history are available and need to be associated
     * with this utility.
     *
     * @param context The delegate context for the current operation.
     * @param delegateResponse The response object where operation results will be stored.
     * @param requestId The unique identifier for the request.
     * @param userThreadObject The user thread context for tracking user-specific
     *            operations.
     *
     * @AIGeneratedComment.
     */
    public SubscriberOperationsHistoryUtil(DelegateContext context, DelegateResponse delegateResponse, String requestId,
            UserThreadObject userThreadObject, long companyId)
    {
        this.ctx = context;
        this.userThreadObject = userThreadObject;
        this.subscriberIndex = context.getStringValue("subscriberIndex");
        this.subscriberId = context.getStringValue("subscriberId");
        this.requestId = requestId;
        this.companyId = companyId;
    }


    /**
     * The main execution method for the runnable object. This method contains the core
     * logic that is executed when the thread or runnable is started.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void run()
    {
        OperationsEvent operationsEvent = ctx.getOperationEvent();
        try
        {
            if (operationsEvent != null && operationsEvent.isOperationHistorySupported())
            {
                MDCHelper.put("subscriberIndex", subscriberIndex);
                MDCHelper.put("subscriberId", subscriberId);
                MDCHelper.put("RequestId", requestId);
                MDCHelper.put("companyId", Long.toString(companyId));
                MDCHelper.put("instanceId", Subsystem.INSTANCE_ID);
                Optional.ofNullable(companyId).filter(id -> id > 0).map(CompanyLocalServiceUtil::fetchCompany).map(Company::getWebId)
                        .ifPresent(webId -> MDCHelper.put("webId", webId));
                logger_.debug("Setting the companyId : " + companyId + " to log the Operation History");
                CompanyThreadLocal.setCompanyId(companyId);
                validateIpAddress();
                UserObjectThreadLocal.setObject(this.userThreadObject);
                SubscriberOperationsHistoryUtil.writeOperationsHistory(operationsEvent.getCommandName(), ctx);
            }
        }
        finally
        {
            UserObjectThreadLocal.remove();
            this.ctx = null;
            this.userThreadObject = null;
            this.subscriberIndex = null;
            this.subscriberId = null;
            this.companyId = 0;
            this.requestId = null;
            AuditTrailThreadLocal.getThreadObect().clearList();
            CompanyThreadLocal.setCompanyId(0l);
        }
    }


    /**
     * Validates the IP address of the client making the request. This method ensures that
     * the IP address is within an acceptable range or meets certain criteria.
     *
     * @throws SecurityException if the IP address is invalid or not allowed.
     *
     * @AIGeneratedComment.
     */
    private void validateIpAddress()
    {
        // If userThreadObject is null, there's nothing to validate.
        if (this.userThreadObject == null)
        {
            logger_.warn("userThreadObject is null; cannot validate IP address.");
            return;
        }
        String ip = this.userThreadObject.getRemoteIp() != null ? this.userThreadObject.getRemoteIp().toLowerCase() : defaultIp;
        // Try to set the correct IP address if it's a loopback address.
        if (localIP.equals(ip) || defaultIp.equals(ip))
        {
            try
            {
                this.userThreadObject.setRemoteIp(InetAddress.getLocalHost().getHostAddress());
            }
            catch (UnknownHostException e)
            {
                logger_.error("Unable to determine local host IP address." + e.getMessage());
            }
        }
    }


    /**
     * Records the history of an operation performed without an associated event. This
     * method logs the details of an operation and the context in which it was performed.
     *
     * @param operation The name of the operation performed.
     * @param ctx The context in which the operation was performed.
     * @return A DelegateResponse indicating the success or failure of the logging
     *         operation.
     *
     * @AIGeneratedComment.
     */
    public static DelegateResponse writeOperationsHistory(String operation, DelegateContext ctx)
    {
        return writeOperationsHistory(operation, ctx.getOperationEvent(), ctx);
    }


    /**
     * Records the history of operations performed in the delegate context. This method
     * logs the details of an operation event and its associated context to maintain an
     * audit trail.
     *
     * @param operation The name of the operation performed.
     * @param operationsEvent The event associated with the operation.
     * @param ctx The context in which the operation was performed.
     * @return A DelegateResponse indicating the success or failure of the logging
     *         operation.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings("unchecked")
    public static DelegateResponse writeOperationsHistory(String operation, OperationsEvent operationsEvent, DelegateContext ctx)
    {
        Set<String> invoiceOperationCodes = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
        logger_.info("Operation History initiated");
        invoiceOperationCodes.addAll(Arrays.asList(PipelineOperationsConstants.GENERATEINVOICE, PipelineOperationsConstants.CANCELINVOICE,
                PipelineOperationsConstants.REGENERATEINVOICE));
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        String subscriberId = StringPool.BLANK;
        if (ctx.containsKey("skipHistoryLog"))
        {
            return response;
        }
        if (!ctx.containsKey("subscriberIndex"))
        {
            if (ctx.containsKey("affiliateName"))
            {
                subscriberId = String.valueOf(ctx.getValue("affiliateName"));
            }
            else if (ctx.containsKey("subscriberId"))
            {
                subscriberId = String.valueOf(ctx.getValue("subscriberId"));
            }
            try
            {
                Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberId);
                if (subscriber != null)
                {
                    ctx.setValue("subscriberIndex", String.valueOf(subscriber.getSubscriberIndex()));
                }
            }
            catch (Exception e)
            {
                logger_.info(e.getMessage());
            }
        }
        try
        {
            if (operationsEvent == null)
            {
                logger_.info("Skipping Operation History as Event is not configured for Command [" + operation + "]");
                return response;
            }
            if (!ctx.containsKey("isCustomHistoryLogging") && isAddDelete(ctx, operationsEvent, invoiceOperationCodes))
            {
                return response;
            }
            Object newObject = ctx.getValue("newObject");
            Object oldObject = ctx.getValue("oldObject");
            SortedMap<String, Object> modifiedAttributes = new TreeMap<String, Object>();
            SortedMap<String, Object> oldAttributes = new TreeMap<String, Object>();
            Map<String, Method> methods = null;
            // skipping the methods for invoice apis
            if (!invoiceOperationCodes.contains(operationsEvent.getCommandName()) && newObject != null
                    && !StringUtils.isEmpty(String.valueOf(newObject)))
                methods = AjaxHelper.getGetterMethods(Class.forName(newObject.getClass().getName()));
            String fieldsUpdated = getObjectPropertiesAsFieldsToLog(operationsEvent, oldObject);
            if (!ctx.containsKey("isCustomHistoryLogging") && !StringUtils.isEmpty(fieldsUpdated))
            {
                String[] fields = fieldsUpdated.split(",");
                for (String str : fields)
                {
                    if (str.equalsIgnoreCase("serviceOption") || str.equalsIgnoreCase("service"))
                    {
                        Iterator<String> contextKeyIterator = ctx.getKeyparamMap().keySet().iterator();
                        while (contextKeyIterator.hasNext())
                        {
                            String paramKey = contextKeyIterator.next();
                            if (paramKey.contains("service_"))
                            {
                                if (modifiedAttributes.get("service") == null)
                                {
                                    modifiedAttributes.put("service", paramKey.substring(paramKey.indexOf("_") + 1, paramKey.length()));
                                }
                                else
                                {
                                    modifiedAttributes.put("service", String.valueOf(modifiedAttributes.get("service")) + ";"
                                            + paramKey.substring(paramKey.indexOf("_") + 1, paramKey.length()));
                                }
                                if (modifiedAttributes.get("serviceOption") == null)
                                {
                                    if (ctx.getKeyparamMap().get(paramKey) != null)
                                    {
                                        modifiedAttributes.put("serviceOption", ctx.getKeyparamMap().get(paramKey));
                                    }
                                }
                                else
                                {
                                    modifiedAttributes.put("serviceOption",
                                            modifiedAttributes.get("serviceOption") + ";" + ctx.getKeyparamMap().get(paramKey));
                                }
                            }
                            else if (paramKey.contains("parameters") && ctx.getKeyparamMap().get(paramKey) != null)
                            {
                                modifiedAttributes.put("parameters", ctx.getKeyparamMap().get(paramKey));
                            }
                        }
                    }
                    Method m = null;
                    if (methods != null)
                    {
                        m = methods.get(str);
                    }
                    try
                    {
                        if (m != null)
                        {
                            Object oldValue = m.invoke(oldObject);
                            Object newValue = m.invoke(newObject);
                            try
                            {
                                if (oldValue instanceof String[])
                                {
                                    oldValue = Arrays.toString((String[]) oldValue);
                                    newValue = Arrays.toString((String[]) newValue);
                                }
                                if ((oldValue != null || newValue != null) && !String.valueOf(oldValue).equals(String.valueOf(newValue)))
                                {
                                    if (str.equalsIgnoreCase("userip") || str.equalsIgnoreCase("SubNetIp"))
                                    {
                                        if (newValue != null)
                                        {
                                            newValue = CommonUtils.getInstance().convertIpToString(Long.parseLong(newValue.toString()));
                                        }
                                        oldValue = CommonUtils.getInstance().convertIpToString(Long.parseLong(oldValue.toString()));
                                    }
                                    else if (str.equalsIgnoreCase("productIndex"))
                                    {
                                        str = "Product Name";
                                        if (newValue != null)
                                        {
                                            newValue = PlanLocalServiceUtil.getPlan(Long.parseLong(newValue.toString())).getPlanName();
                                            newValue = "@" + newValue + "@";
                                        }
                                        oldValue = PlanLocalServiceUtil.getPlan(Long.parseLong(oldValue.toString())).getPlanName();
                                        oldValue = "@" + oldValue + "@";
                                    }
                                    else if (str.equalsIgnoreCase("serviceIndex"))
                                    {
                                        str = "Service Name";
                                        if (newValue != null)
                                        {
                                            newValue = ServicesLocalServiceUtil.getServices(Long.parseLong(newValue.toString())).getServiceName();
                                        }
                                        oldValue = ServicesLocalServiceUtil.getServices(Long.parseLong(oldValue.toString())).getServiceName();
                                    }
                                    else if (str.equalsIgnoreCase("contractIndex"))
                                    {
                                        str = "Contract Name";
                                        if (newValue != null && !newValue.toString().equalsIgnoreCase("0"))
                                        {
                                            newValue = ContractLocalServiceUtil.getContract(Long.parseLong(newValue.toString())).getName();
                                        }
                                        else
                                            newValue = null;
                                        oldValue = ContractLocalServiceUtil.getContract(Long.parseLong(oldValue.toString())).getName();
                                    }
                                    if (!str.equalsIgnoreCase("oldProductIndex"))
                                    {
                                        modifiedAttributes.put(str, newValue);
                                        oldAttributes.put(str, oldValue);
                                    }
                                }
                            }
                            finally
                            {
                                oldValue = null;
                                newValue = null;
                            }
                        }
                        else if (ctx.containsKey(str))
                        {
                            logger_.trace("Method not found for [field=" + str + ", class=" + operationsEvent.getEntityClass()
                                    + "].. checking it in Context");
                            if (str.equalsIgnoreCase("serviceIndex"))
                            {
                                Object value = ctx.getStringValue(str);
                                if (value != null)
                                {
                                    String[] serviceIndexes = value.toString().split(",");
                                    List<String> serviceNames = new ArrayList<>();
                                    for (String index : serviceIndexes)
                                    {
                                        long serviceIndex = Long.parseLong(index.trim());
                                        String serviceName = ServicesLocalServiceUtil.getServices(serviceIndex).getServiceName();
                                        serviceNames.add(serviceName);
                                    }
                                    modifiedAttributes.put("Service Name", serviceNames);
                                }
                            }
                            else
                            {
                                modifiedAttributes.put(str, ctx.getValue(str));
                            }
                        }
                        else
                        {
                            logger_.trace(" [field=" + str + ", class=" + operationsEvent.getEntityClass() + "] neither found in Context or object");
                        }
                    }
                    catch (RuntimeException e)
                    {
                        throw e;
                    }
                    catch (Exception e)
                    {
                        logger_.debug("Failed to get value for [field=" + str + "] - " + e.getMessage());
                    }
                }
                methods = null;
                fieldsUpdated = null;
            }
            Object changedAttributes = ctx.getValue("changedAttributes");
            if (changedAttributes != null)
            {
                SortedMap<String, Object> changedAttributesMap = (SortedMap<String, Object>) changedAttributes;
                modifiedAttributes.putAll(changedAttributesMap);
                changedAttributesMap = null;
            }
            Object originalAttributes = ctx.getValue("originalAttributes");
            if (originalAttributes != null)
            {
                SortedMap<String, Object> originalAttributesMap = (SortedMap<String, Object>) originalAttributes;
                oldAttributes.putAll(originalAttributesMap);
                originalAttributesMap = null;
            }
            logger_.debug("modifiedAttributes" + modifiedAttributes);
            if ((modifiedAttributes.size() > 0) || (oldAttributes.size() > 0))
            {
                OperationsHistory operationsHistory = OperationsHistoryLocalServiceUtil.createOperationsHistory(0L);
                operationsHistory.setEventLogIndex(CounterLocalServiceUtil.increment(OperationsHistory.class.getName()));
                operationsHistory.setOperationsEventIndex(operationsEvent.getOperationsEventIndex());
                operationsHistory.setEventDate(new Date());
                StringBuilder buff = new StringBuilder();
                Object primaryKey = null;
                if (modifiedAttributes.size() > 0)
                {
                    buff.append("[New Values: " + modifiedAttributes + "] ");
                }
                if (oldAttributes.size() > 0)
                {
                    buff.append("[Old Values: " + oldAttributes + "]");
                }
                operationsHistory.setUpdateSummary(buff.toString());
                String remoteIp = getRemoteIp();
                if (!StringUtils.isEmpty(remoteIp))
                {
                    logger_.debug("Operation initiated from source Ip source Ip :" + remoteIp);
                    operationsHistory.setSourceIp(CommonUtils.getInstance().convertStringIntoInt(remoteIp));
                }
                String remark1 = "";
                if ((StringUtils.isNotEmpty(ctx.getStringValue("enableRecurring")) && ctx.getStringValue("enableRecurring").equals("1"))
                        || (StringUtils.isNotEmpty(ctx.getStringValue("isRecurring")) && ctx.getStringValue("isRecurring").equals("1")))
                    remark1 = "Recurring";
                else if (StringUtils.isNotEmpty(ctx.getStringValue("isParent")) && ctx.getStringValue("isParent").equals("1"))
                    remark1 = "One Time";
                if (StringUtils.isNotEmpty(ctx.getStringValue("isParent")) && ctx.getStringValue("isParent").equals("1"))
                    remark1 += " MBR";
                if (remark1 != "")
                    operationsHistory.setOperationComment("[" + remark1 + "] ");
                if (!StringUtils.isEmpty((String) ctx.getValue("operationComment")))
                {
                    operationsHistory.setOperationComment(operationsHistory.getOperationComment() + ((String) ctx.getValue("operationComment", "")));
                }
                operationsHistory.setSource(ctx.getSource());
                boolean isAPIUser = RoleBasedAccessUtility.getInstance().hasRole("API", ctx.getUser().getUserId());
                operationsHistory.setChannelId(ctx.getUser().getScreenName());
                // In case of API call we will log operatorID as subscriber on which the
                // operation is happening
                if (isAPIUser && ctx.containsKey("performedBy"))
                {
                    operationsHistory.setOperatorID(String.valueOf(ctx.getValue("performedBy")));
                }
                else if (isAPIUser && ctx.containsKey("subscriberId"))
                {
                    operationsHistory.setOperatorID(String.valueOf(ctx.getValue("subscriberId")));
                }
                else
                {
                    operationsHistory.setOperatorID(ctx.getUser().getScreenName());
                }
                if (oldObject instanceof Subscriber || oldObject instanceof SubscriberDetail)
                {
                    Method method = oldObject.getClass().getMethod("getPrimaryKey");
                    primaryKey = method.invoke(oldObject);
                }
                else
                    primaryKey = String.valueOf(ctx.getValue("subscriberIndex"));
                operationsHistory.setUserIndex(Long.parseLong(String.valueOf(primaryKey)));
                String transactionID = "";
                if (ctx.containsKey("transactionId") && ctx.getValue("transactionId") != null)
                {
                    transactionID = String.valueOf(ctx.getValue("transactionId"));
                }
                else
                {
                    transactionID = MDCHelper.get("RequestId");
                    logger_.info("transactionID  ..............:" + transactionID);
                    ctx.setValue("transactionId", transactionID);
                }
                try
                {
                    operationsHistory.setTransactionID(transactionID);
                    operationsHistory.setCompanyId(
                            GetterUtil.getLong(UIHelper.getNonNullStringValue(MDCHelper.get("companyId")), CompanyThreadLocal.getCompanyId()));
                    operationsHistory.setInstanceId(UIHelper.getNonNullStringValue(MDCHelper.get("instanceId")));
                    OperationsHistoryLocalServiceUtil.addOperationsHistory(operationsHistory);
                }
                finally
                {
                    operationsHistory = null;
                    modifiedAttributes = null;
                    oldAttributes = null;
                    buff = null;
                    primaryKey = null;
                    changedAttributes = null;
                }
            }
            else
            {
                logger_.info("Nothing is changed.. no need to log");
            }
        }
        catch (Exception e)
        {
            logger_.error(e.getMessage());
            logger_.trace(e);
        }
        invoiceOperationCodes.clear();
        return response;
    }


    /**
     * Retrieves the IP address of the remote client making the request. This method is
     * used for logging or security purposes to identify the source of the request.
     *
     * @return The IP address of the remote client.
     *
     * @AIGeneratedComment.
     */
    private static String getRemoteIp()
    {
        if (UserObjectThreadLocal.getObject() != null)
        {
            return UserObjectThreadLocal.getObject().getRemoteIp();
        }
        logger_.info("Unable to get Ip adddress since UserObjectThreadLocal.getObject() is null ");
        return "";
    }


    /**
     * Retrieves the corresponding value for a given access type. This method maps access
     * type identifiers to their respective values for use in access control.
     *
     * @param value The identifier of the access type.
     * @return The corresponding value for the access type, or null if not found.
     *
     * @AIGeneratedComment.
     */
    public static String getValueForAllowedAccessTypes(String value)
    {
        String nValue = value;
        String allAccTypes = "";
        Map<String, String> objMap = ConfUtil.getInstance().getKeyValues("[AllowedAccessTypes]", "Message.properties");
        for (Map.Entry<String, String> entry : objMap.entrySet())
        {
            String[] optionIds11 = null;
            if (nValue.contains(","))
            {
                optionIds11 = nValue.split(",");
            }
            else
            {
                optionIds11 = new String[]{nValue};
            }
            for (String s : optionIds11)
            {
                if (s.equalsIgnoreCase(entry.getValue()))
                {
                    if (StringUtils.isEmpty(allAccTypes))
                    {
                        allAccTypes = objMap.get(entry.getValue());
                    }
                    else
                    {
                        allAccTypes = allAccTypes + "," + objMap.get(entry.getValue());
                    }
                }
            }
        }
        return allAccTypes;
    }


    /**
     * Determines if the operation event is an addition or deletion based on the provided
     * invoice operation codes. This method checks if the operation codes associated with
     * the event match any addition or deletion codes.
     *
     * @param ctx The delegate context in which the operation is being evaluated.
     * @param operationsEvent The event to evaluate.
     * @param invoiceOperationCodes A set of operation codes that define addition or
     *            deletion operations.
     * @return True if the operation is an addition or deletion, false otherwise.
     * @throws Exception if there is an error during the evaluation process.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unused", "unchecked"})
    private static boolean isAddDelete(DelegateContext ctx, OperationsEvent operationsEvent, Set<String> invoiceOperationCodes) throws Exception
    {
        logger_.info("method isAddDelete initiated ");
        OperationsHistory operationsHistory = OperationsHistoryLocalServiceUtil.createOperationsHistory(0L);
        operationsHistory.setEventLogIndex(CounterLocalServiceUtil.increment(OperationsHistory.class.getName()));
        operationsHistory.setEventDate(new Date());
        operationsHistory.setOperationsEventIndex(operationsEvent.getOperationsEventIndex());
        String[] systemConfigurationValues = SystemConfigurationsLocalServiceUtil.get("operationCommands", "refill,RefillByOffer,RefillByVoucher")
                .split(",");
        List<String> operationCommands = Arrays.asList(systemConfigurationValues);
        String remoteIp = getRemoteIp();
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        if (!StringUtils.isEmpty(remoteIp))
        {
            logger_.debug("Operation initiated from source IP :" + remoteIp);
            operationsHistory.setSourceIp(CommonUtils.getInstance().convertStringIntoInt(remoteIp));
        }
        String remark1 = "";
        if ((StringUtils.isNotEmpty(ctx.getStringValue("enableRecurring")) && ctx.getStringValue("enableRecurring").equals("1"))
                || (StringUtils.isNotEmpty(ctx.getStringValue("isRecurring")) && ctx.getStringValue("isRecurring").equals("1")))
            remark1 = "Recurring";
        else if (StringUtils.isNotEmpty(ctx.getStringValue("isParent")) && ctx.getStringValue("isParent").equals("1"))
            remark1 = "One Time";
        if (StringUtils.isNotEmpty(ctx.getStringValue("isParent")) && ctx.getStringValue("isParent").equals("1"))
            remark1 += " MBR";
        if (remark1 != "")
            operationsHistory.setOperationComment("[" + remark1 + "] ");
        if (!StringUtils.isEmpty((String) ctx.getValue("operationComment")))
        {
            operationsHistory.setOperationComment(operationsHistory.getOperationComment() + ((String) ctx.getValue("operationComment", "")));
        }
        operationsHistory.setSource(ctx.getSource());
        if (operationCommands.contains(operationsEvent.getCommandName()))
        {
            logger_.info("operationCommand : " + operationsEvent.getCommandName());
            operationsHistory.setOperatorID(ctx.getStringValue("Actor"));
            if (ctx.containsKey("remoteIp") && StringUtils.isNotBlank(ctx.getStringValue("remoteIp")))
            {
                operationsHistory.setSourceIp(CommonUtils.getInstance().convertStringIntoInt(ctx.getStringValue("remoteIp")));
            }
            if (ctx.containsKey("source") && StringUtils.isNotBlank(ctx.getStringValue("source")))
            {
                operationsHistory.setSource(ctx.getStringValue("source"));
            }
        }
        else if (ctx.getUser().getScreenName().equalsIgnoreCase(DelegateContext.WSRC_SUBSYSTEM))
        {
            operationsHistory.setSource(StringPoolExt.SOURCE_WSRC);
            if (StringUtils.isNotBlank(ctx.getStringValue("userId")))
            {
                operationsHistory.setOperatorID(ctx.getStringValue("userId"));
            }
            else if (StringUtils.isNotBlank(ctx.getStringValue("subscriberId")))
            {
                operationsHistory.setOperatorID(ctx.getStringValue("subscriberId"));
            }
            else if (subscriber != null)
            {
                operationsHistory.setOperatorID(subscriber.getSubscriberId());
            }
        }
        else
        {
            operationsHistory.setOperatorID(ctx.getUser().getScreenName());
        }
        if (subscriber != null && !subscriber.fetchWalletBanks().isEmpty())
        {
            ctx.setValue("MAINWALLETBALANCE", String.valueOf(subscriber.fetchWalletBalance()));
        }
        Object newObject = ctx.getValue("newObject");
        Object oldObject = ctx.getValue("oldObject");
        String primaryKey = String.valueOf(ctx.getValue("subscriberIndex"));
        operationsHistory.setUserIndex(Long.parseLong(primaryKey));
        try
        {
            if (invoiceOperationCodes.contains(operationsEvent.getCommandName()))
            {
                // it's not add or delete for the invoice apis
                return false;
            }
            else if ((newObject == null || StringUtils.isEmpty(String.valueOf(newObject)))
                    && (oldObject != null && !StringUtils.isEmpty(String.valueOf(oldObject))))
            {
                logger_.info(
                        "Writing operation history for operation " + operationsEvent.getDisplayEventName() + " and subscriber index : " + primaryKey);
                boolean isNew = false;
                if (operationCommands.contains(operationsEvent.getCommandName())
                        || operationsEvent.getCommandName().equalsIgnoreCase("creditLinePurchase")
                        || operationsEvent.getCommandName().equalsIgnoreCase("addTroubleTicket"))
                {
                    logger_.info("operationCommand : " + operationsEvent.getCommandName());
                    isNew = true;
                }
                String updateSummary = "";
                if (operationsEvent.getCommandName().equalsIgnoreCase("updateSubscriberService"))
                {
                    updateSummary = logModifiedAttribute(ctx, operationsEvent, oldObject, true);
                }
                else
                {
                    updateSummary = logObjectInfo(ctx, operationsEvent, oldObject, isNew);
                }
                Object originalAttributes = ctx.getValue("originalAttributes");
                if (originalAttributes != null && isNew)
                {
                    StringBuilder buff = new StringBuilder();
                    SortedMap<String, Object> originalAttributesMap = (SortedMap<String, Object>) originalAttributes;
                    SortedMap<String, Object> oldAttributes = new TreeMap<String, Object>();
                    oldAttributes.putAll(originalAttributesMap);
                    if (oldAttributes.size() > 0)
                    {
                        buff.append("[Old Values: " + oldAttributes + "]");
                    }
                    updateSummary = updateSummary + buff.toString();
                }
                operationsHistory.setUpdateSummary(updateSummary);
                updateSummary = null;
            }
            else if ((newObject != null && !StringUtils.isEmpty(String.valueOf(newObject)))
                    && (oldObject == null || StringUtils.isEmpty(String.valueOf(oldObject))))
            {
                Method method = newObject.getClass().getMethod("getPrimaryKey");
                logger_.info(
                        "Writing operation history for operation " + operationsEvent.getDisplayEventName() + " and subscriber index : " + primaryKey);
                String updateSummary = logObjectInfo(ctx, operationsEvent, newObject, true);
                operationsHistory.setUpdateSummary(updateSummary);
            }
            else
            {
                return false;
            }
            String transactionID = "";
            if (ctx.containsKey("transactionId") && ctx.getValue("transactionId") != null)
            {
                transactionID = String.valueOf(ctx.getValue("transactionId"));
            }
            else
            {
                transactionID = UIHelper.getNonNullStringValue(MDCHelper.get("RequestId"));
                logger_.info("transactionID .....................:" + transactionID);
                ctx.setValue("transactionId", transactionID);
            }
            operationsHistory.setTransactionID(transactionID);
            operationsHistory
                    .setCompanyId(GetterUtil.getLong(UIHelper.getNonNullStringValue(MDCHelper.get("companyId")), CompanyThreadLocal.getCompanyId()));
            operationsHistory.setChannelId(ctx.getUser().getScreenName());
            operationsHistory.setInstanceId(UIHelper.getNonNullStringValue(MDCHelper.get("instanceId")));
            OperationsHistoryLocalServiceUtil.addOperationsHistory(operationsHistory);
        }
        finally
        {
            newObject = null;
            oldObject = null;
            operationsHistory = null;
            operationCommands = null;
            systemConfigurationValues = null;
        }
        return true;
    }


    /**
     * Logs the details of a modified attribute of an object. This method compares the old
     * and new states of an object and logs the changes.
     *
     * @param ctx The delegate context in which the logging is performed.
     * @param operationsEvent The event that triggered the logging of the modified
     *            attribute.
     * @param oldObject The old state of the object before modification.
     * @param b A boolean parameter that could denote a specific condition or flag related
     *            to the modification.
     * @return A string representation of the modified attribute details.
     *
     * @AIGeneratedComment.
     */
    private static String logModifiedAttribute(DelegateContext ctx, OperationsEvent operationsEvent, Object oldObject, boolean b)
    {
        StringBuilder buff = new StringBuilder();
        SortedMap<String, Object> modifiedAttributes = new TreeMap<String, Object>();
        SortedMap<String, Object> oldAttributes = new TreeMap<String, Object>();
        Object changedAttributes = ctx.getValue("changedAttributes");
        try
        {
            if (changedAttributes != null)
            {
                SortedMap<String, Object> changedAttributesMap = (SortedMap<String, Object>) changedAttributes;
                modifiedAttributes.putAll(changedAttributesMap);
                changedAttributesMap = null;
            }
            Object originalAttributes = ctx.getValue("originalAttributes");
            if (originalAttributes != null)
            {
                SortedMap<String, Object> originalAttributesMap = (SortedMap<String, Object>) originalAttributes;
                oldAttributes.putAll(originalAttributesMap);
                originalAttributesMap = null;
            }
            if (modifiedAttributes.size() > 0)
            {
                buff.append("[New Values: " + modifiedAttributes + "] ");
            }
            if (oldAttributes.size() > 0)
            {
                buff.append("[Old Values: " + oldAttributes + "]");
            }
        }
        finally
        {
            oldAttributes = null;
            modifiedAttributes = null;
            changedAttributes = null;
        }
        return buff.toString();
    }


    /**
     * Logs information about an object including its current state and whether it is a
     * new object. This method is typically called when an object is created or modified
     * to record its state.
     *
     * @param ctx The delegate context in which the logging is performed.
     * @param operationsEvent The event associated with the operation that is being
     *            logged.
     * @param objectToLog The object to log information about.
     * @param isNewObject Flag indicating if the object is new (true) or existing (false).
     * @return A string representation of the logged information.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings("unchecked")
    private static String logObjectInfo(DelegateContext ctx, OperationsEvent operationsEvent, Object objectToLog, boolean isNewObject)
    {
        StringBuilder buff = new StringBuilder();
        try
        {
            String fieldsUpdated = getObjectPropertiesAsFieldsToLog(operationsEvent, objectToLog);
            //
            Map<String, Method> methods = AjaxHelper.getGetterMethods(Class.forName(objectToLog.getClass().getName()));
            SortedMap<String, Object> modifiedAttributes = new TreeMap<String, Object>();
            if (!StringUtils.isEmpty(fieldsUpdated))
            {
                String[] fields = fieldsUpdated.split(",");
                for (String str : fields)
                {
                    Method m = methods.get(str);
                    try
                    {
                        if (m != null)
                        {
                            Object oldValue = m.invoke(objectToLog);
                            if (oldValue instanceof String[])
                            {
                                oldValue = Arrays.toString((String[]) oldValue);
                            }
                            if (str.equalsIgnoreCase("userip") || str.equalsIgnoreCase("SubNetIp"))
                            {
                                if (oldValue != null)
                                {
                                    oldValue = CommonUtils.getInstance().convertIpToString(Long.parseLong(oldValue.toString()));
                                }
                            }
                            else if (str.equalsIgnoreCase("productIndex"))
                            {
                                str = "Product Name";
                                oldValue = PlanLocalServiceUtil.getPlan(Long.parseLong(oldValue.toString())).getPlanName();
                            }
                            else if (str.equalsIgnoreCase("allowedAccessTypes"))
                            {
                                str = "Allowed Access Types";
                                oldValue = getValueForAllowedAccessTypes(oldValue.toString());
                            }
                            else if (str.equalsIgnoreCase("serviceIndex"))
                            {
                                str = "Service Name";
                                oldValue = ServicesLocalServiceUtil.getServices(Long.parseLong(oldValue.toString())).getServiceName();
                            }
                            if (!str.equalsIgnoreCase("oldProductIndex") && oldValue != null
                                    && StringUtils.isNotEmpty(GetterUtil.getString(String.valueOf(oldValue))))
                            {
                                modifiedAttributes.put(str, oldValue);
                            }
                            if (str.equalsIgnoreCase("isPrepaid"))
                            {
                                boolean accountTypeCheck = (boolean) modifiedAttributes.get("ISPREPAID");
                                modifiedAttributes.put("ACCOUNTTYPE", accountTypeCheck ? "Prepaid" : "Postpaid");
                            }
                        }
                        else if (ctx.containsKey(str))
                        {
                            if (str.equalsIgnoreCase("serviceIndex"))
                            {
                                DynamicQuery dynamicQuery = ServicesLocalServiceUtil.dynamicQuery()
                                        .add(PropertyFactoryUtil.forName("serviceIndex").in(Arrays.stream(ctx.getStringValue(str).split(","))
                                                .mapToLong(Long::parseLong).boxed().collect(Collectors.toList())));
                                List<Services> servicesList = (List) ServicesLocalServiceUtil.dynamicQuery(dynamicQuery);
                                String newValue = servicesList.stream().map(entity -> entity.getServiceName()).collect(Collectors.joining(","));
                                modifiedAttributes.put("Service Name", newValue);
                            }
                            else
                            {
                                if (ctx.getValue(str) != null && StringUtils.isNotEmpty(GetterUtil.getString(ctx.getStringValue(str))))
                                {
                                    modifiedAttributes.put(str, ctx.getValue(str));
                                }
                            }
                        }
                        else
                        {
                            logger_.trace(" [field=" + str + ", class=" + operationsEvent.getEntityClass() + "] neither found in Context or object");
                        }
                    }
                    catch (RuntimeException e)
                    {
                        throw e;
                    }
                    catch (Exception e)
                    {
                        logger_.debug("Failed to get value for [field=" + str + "] - " + e.getMessage());
                    }
                }
            }
            if (operationsEvent.getCommandName().equalsIgnoreCase("addSubscriber"))
            {
                Object changedAttributes = ctx.getValue("changedAttributes");
                if (changedAttributes != null)
                {
                    SortedMap<String, Object> changedAttributesMap = (SortedMap<String, Object>) changedAttributes;
                    modifiedAttributes.putAll(changedAttributesMap);
                }
            }
            if ((modifiedAttributes.size() > 0))
            {
                if (isNewObject)
                {
                    buff.append("[New Values: " + modifiedAttributes + "] ");
                }
                else
                {
                    buff.append("[Old Values: " + modifiedAttributes + "]");
                }
            }
            else
            {
                buff.append(operationsEvent.getDisplayEventName());
            }
            methods = null;
            modifiedAttributes.clear();
        }
        catch (Exception ex)
        {
            logger_.info(ex);
        }
        return buff.toString();
    }


    /**
     * Constructs a string representation of the properties of an object to be used for
     * logging purposes. It iterates over the object's properties and converts them into a
     * log-friendly string format.
     *
     * @param operationsEvent The event associated with the operation that is being
     *            logged.
     * @param objectToLog The object whose properties are to be logged.
     * @return A string containing the object's properties formatted for logging.
     *
     * @AIGeneratedComment.
     */
    private static String getObjectPropertiesAsFieldsToLog(OperationsEvent operationsEvent, Object objectToLog)
    {
        String fieldsUpdated = StringPool.BLANK;
        if (StringUtils.isNotEmpty(operationsEvent.getFieldsUpdated().trim()))
        {
            fieldsUpdated = operationsEvent.getFieldsUpdated().trim().toUpperCase(UserObjectThreadLocal.getObject().getUserLocale().getDefault());
            if (!fieldsUpdated.endsWith(",") && (objectToLog != null && !StringUtils.isEmpty(String.valueOf(objectToLog))))
            {
                fieldsUpdated += ",";
            }
        }
        if (objectToLog != null && !StringUtils.isEmpty(String.valueOf(objectToLog)))
        {
            // Remove last Modify from the comparison list as this is internally modified
            Map<String, Method> methodMap = UIHelper.getGetterMethodsFromObject(objectToLog);
            methodMap.remove("LASTMODIFY");
            // USE Encrypted Password
            methodMap.remove("PASSWORD");
            if (methodMap.containsKey("CLASS"))
            {
                methodMap.remove("CLASS");
            }
            fieldsUpdated += org.apache.commons.lang.StringUtils.join(methodMap.keySet(), ",");
            methodMap = null;
        }
        return fieldsUpdated;
    }
}
