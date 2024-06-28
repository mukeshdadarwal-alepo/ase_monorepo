package com.alepo.se.crm.subscriber.activity.processor.userhierarchy;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.pc.constants.ProductCatalogErrorKeys;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberHierarchyException;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.model.SubscriberHierarchy;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberHierarchyLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.apache.commons.collections.MapUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.springframework.util.CollectionUtils;


/**
 * The SubscriberHierarchyProcessor class handles the processing of requests related to
 * subscriber hierarchy.
 *
 * This class extends RequestProcessorAbstract and provides specific implementations for
 * adding, deleting, and synchronizing subscriber hierarchy data. It is responsible for
 * managing the lifecycle of subscriber data within the system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class SubscriberHierarchyProcessor extends RequestProcessorAbstract
{

    private final static Log logger = LogFactoryUtil.getLog(SubscriberHierarchyProcessor.class);
    private static final String ADD_CMD = "ADD";
    private static final String DELETE_CMD = "DELETE";
    private static final String UPDATE_CMD = "UPDATE";
    private static final String GET_USER_HIERARCHY = "GETHIERARCHY";
    private static final String LOAD_CHILD_SUBSCRIBERS = "LOADCHILD";
    private int customerHierarchyControlValue;
    private String contextPaymentResponsibleValue;


    /**
     * Initializes a new instance of the SubscriberHierarchyProcessor. This constructor
     * might perform initial setup and checks necessary for the processor.
     *
     * @throws AlepoCustomException If an error occurs during the initialization of the
     *             processor.
     *
     * @AIGeneratedComment.
     */
    public SubscriberHierarchyProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and returns a response. This method is the entry
     * point for handling requests related to subscriber hierarchy.
     *
     * @param ctx The context of the request to be processed.
     * @return A DelegateResponse object containing the outcome of the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        delegateResponse.setStatusKey(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_SUCCESS);
        try
        {
            String subscriberHierarchySupportedOps = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc",
                    "CustomerHierarchySupportedOps");
            String operation = ctx.getOperationCode();
            JSONParser parser = new JSONParser();
            org.json.simple.JSONObject inputJO = (org.json.simple.JSONObject) parser.parse(subscriberHierarchySupportedOps);
            logger.info("Supported Ops:" + inputJO);
            logger.info("Operation:" + operation + " contains:" + inputJO.containsKey(operation));
            contextPaymentResponsibleValue = ctx.getStringValue("paymentResponsible");
            customerHierarchyControlValue = Integer
                    .parseInt(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc", "CustomerHierarchyControl"));
            if (ctx.getOperationCode().equalsIgnoreCase("updatePersonalDetails"))
            {
                syncSubscriberHierarchyWithSubscriber(ctx, delegateResponse);
            }
            if (inputJO.containsKey(operation))
            {
                String command = (String) inputJO.get(operation);
                switch (command)
                {
                    case ADD_CMD :
                        addSubscriberHierarchy(ctx, delegateResponse);
                        break;
                    case DELETE_CMD :
                        deleteSubscriberHierarchy(ctx, delegateResponse);
                        break;
                    case UPDATE_CMD :
                        updateSubscriberHierarchy(ctx, delegateResponse);
                        break;
                    case GET_USER_HIERARCHY :
                        getUserHierarchy(ctx, delegateResponse);
                        break;
                    case LOAD_CHILD_SUBSCRIBERS :
                        loadChildSubscribers(ctx, delegateResponse);
                        break;
                    default :
                        logger.error("Operation " + operation + " not supported by " + this.getClass().getName());
                        logger.error("Please add this operation into CustomerHierarchySupportedOps system configurations");
                }
            }
        }
        catch (PortalException | SystemException | ParseException | JSONException e)
        {
            logger.error("Error", e);
        }
        return delegateResponse;
    }


    /**
     * Synchronizes the subscriber hierarchy with the individual subscriber details. This
     * method ensures that the hierarchy reflects the current state of the subscriber's
     * information.
     *
     * @param ctx The context containing the subscriber information to be synchronized.
     * @param delegateResponse The response object to update with the synchronization
     *            results.
     *
     * @AIGeneratedComment.
     */
    private void syncSubscriberHierarchyWithSubscriber(DelegateContext ctx, DelegateResponse delegateResponse)
            throws NoSuchSubscriberException, PortalException, SystemException
    {
        SubscriberDetail subscriberDetail = (SubscriberDetail) ctx.getValue(SubscriberDetail.class.getName());
        String subscriberId = ctx.getStringValue("subscriberId");
        if (subscriberDetail == null)
        {
            subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetails(subscriberId);
        }
        SubscriberHierarchy hierarchy = SubscriberHierarchyLocalServiceUtil.getSubscriberHierarchy(subscriberDetail.getUserIndex());
        hierarchy.setSubscriberName(subscriberDetail.getFirstName() + " " + subscriberDetail.getLastName());
    }


    /**
     * Adds a new subscriber hierarchy based on the context provided. This method handles
     * the creation of a new subscriber in the system's hierarchy structure.
     *
     * @param ctx The context containing the necessary information to add the subscriber.
     * @param delegateResponse The response object to populate with the result of the
     *            addition.
     *
     * @AIGeneratedComment.
     */
    private void addSubscriberHierarchy(DelegateContext ctx, DelegateResponse delegateResponse)
            throws NoSuchSubscriberException, PortalException, SystemException
    {
        SubscriberDetail subscriberDetail = (SubscriberDetail) ctx.getValue(SubscriberDetail.class.getName());
        String subscriberId = ctx.getStringValue("subscriberId");
        if (subscriberDetail == null)
        {
            subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetails(subscriberId);
        }
        logger.info("MBR:" + subscriberDetail.getIsMbr() + " MBR User Index:" + subscriberDetail.getMbrUserIndex());
        if (subscriberDetail.getIsMbr() || subscriberDetail.getMbrUserIndex() != 0)
        {
            boolean parentPaymentResponsibleValue = true;
            if (subscriberDetail.getMbrUserIndex() != 0)
            {
                SubscriberDetail parentSubscriberDetail = SubscriberDetailLocalServiceUtil
                        .getSubscriberDetail((long) subscriberDetail.getMbrUserIndex());
                parentPaymentResponsibleValue = parentSubscriberDetail.getPaymentResponsible();
            }
            switch (customerHierarchyControlValue)
            {
                case 0 :
                    createSubscriberHierarchy(subscriberDetail, subscriberId);
                    break;
                case 1 :
                    if (parentPaymentResponsibleValue == false && contextPaymentResponsibleValue.equalsIgnoreCase("false"))
                    {
                        delegateResponse.setStatusKey(ctx.getOperationCode(),
                                SubscriberActivityErrorKeys.KEY_FAILED_TO_ADD_CHILD_FOR_CUSTOMERHIERARCHYVALUE_ONE);
                    }
                    else
                    {
                        createSubscriberHierarchy(subscriberDetail, subscriberId);
                    }
                    break;
                case 2 :
                    if (parentPaymentResponsibleValue == false)
                    {
                        delegateResponse.setStatusKey(ctx.getOperationCode(),
                                SubscriberActivityErrorKeys.KEY_FAILED_TO_ADD_CHILD_FOR_CUSTOMERHIERARCHYVALUE_TWO);
                    }
                    else
                    {
                        createSubscriberHierarchy(subscriberDetail, subscriberId);
                    }
                    break;
                default :
                    logger.error("Failed to add , Please check the Customer Hierarchy Value and Payment Responsible value for child and parent");
            }
        }
    }


    /**
     * Deletes the subscriber hierarchy based on the context provided. This method
     * performs the necessary clean-up in the system when a subscriber is removed.
     *
     * @param ctx The context containing information for the deletion process.
     * @param delegateResponse The response object to populate with the result of the
     *            deletion.
     * @throws PortalException If a portal-related error occurs during the deletion.
     * @throws SystemException If a system-level error occurs that prevents deletion.
     *
     * @AIGeneratedComment.
     */
    private void deleteSubscriberHierarchy(DelegateContext ctx, DelegateResponse delegateResponse) throws PortalException, SystemException
    {
        long subscriberIndex = Long.parseLong(ctx.getStringValue("subscriberIndex"));
        SubscriberDetail subscriberDetail = (SubscriberDetail) ctx.getValue(SubscriberDetail.class.getName());
        if (subscriberDetail == null)
        {
            logger.info("SubscriberDetails is null, getting from database");
            subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriberIndex);
        }
        logger.info("MBR:" + subscriberDetail.getIsMbr() + " MBR User Index:" + subscriberDetail.getMbrUserIndex());
        if (subscriberDetail.getIsMbr() || subscriberDetail.getMbrUserIndex() != 0)
        {
            deleteSubscriberHierarchy(subscriberIndex, ctx, delegateResponse);
            logger.info("Deleted from DB");
        }
    }


    /**
     * Updates the subscriber hierarchy based on the information provided in the delegate
     * context. This method applies changes to the hierarchy and updates the delegate
     * response with the outcome.
     *
     * @param ctx The delegate context containing the data for the hierarchy update.
     * @param delegateResponse The response object to be updated with the results of the
     *            hierarchy update.
     * @throws PortalException If a portal-specific issue prevents the update.
     * @throws SystemException If there is an error accessing the backend system to
     *             perform the update.
     *
     * @AIGeneratedComment.
     */
    private void updateSubscriberHierarchy(DelegateContext ctx, DelegateResponse delegateResponse) throws PortalException, SystemException
    {
        Long subscriberIndex = Long.valueOf(ctx.getStringValue("subscriberIndex"));
        String subscriberId = ctx.getStringValue("subscriberId");
        SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriberIndex);
        boolean isMbr = subscriberDetail.getIsMbr();
        long mbrUserIndex = subscriberDetail.getMbrUserIndex();
        logger.info("MBR:" + isMbr + " MBR User Index:" + mbrUserIndex);
        SubscriberHierarchy subscriberHierarchy = SubscriberHierarchyLocalServiceUtil.findBySubscriberIndex(subscriberIndex);
        if (subscriberHierarchy == null)
        {
            logger.info("No record found in subscriber hierarchy");
            if (isMbr || mbrUserIndex != 0)
            {
                createSubscriberHierarchy(subscriberDetail, subscriberId);
            }
        }
        else
        {
            logger.info("Record found in subscriber hierarchy");
            long oldParentIndex = subscriberHierarchy.getParentSubscriberIndex();
            if (!isMbr && mbrUserIndex == 0)
            {
                logger.info("Subscriber converted as individual account");
                deleteSubscriberHierarchy(subscriberIndex, ctx, delegateResponse);
            }
            else if (mbrUserIndex != oldParentIndex)
            {
                logger.info("Subscriber moved from one parent to another");
                if (!validateForChangeOfParent(subscriberIndex, mbrUserIndex))
                {
                    delegateResponse.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SELECTED_PARENT_IS_CHILD);
                }
                else
                {
                    boolean parentPaymentResponsible = true;
                    if (mbrUserIndex != 0)
                    {
                        SubscriberDetail parentSubscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(mbrUserIndex);
                        parentPaymentResponsible = parentSubscriberDetail.getPaymentResponsible();
                    }
                    // update parent index
                    switch (customerHierarchyControlValue)
                    {
                        case 0 :
                            updateParentIndex(mbrUserIndex, subscriberHierarchy, oldParentIndex);
                            break;
                        case 1 :
                            if (!subscriberDetail.getPaymentResponsible() && !parentPaymentResponsible)
                                delegateResponse.setStatusKey(ctx.getOperationCode(),
                                        SubscriberActivityErrorKeys.KEY_FAILED_TO_UPDATE_CHILD_FOR_CUSTOMERHIERARCHYVALUE_ONE);
                            else
                                updateParentIndex(mbrUserIndex, subscriberHierarchy, oldParentIndex);
                            break;
                        case 2 :
                            if (!parentPaymentResponsible)
                                delegateResponse.setStatusKey(ctx.getOperationCode(),
                                        SubscriberActivityErrorKeys.KEY_FAILED_TO_UPDATE_CHILD_FOR_CUSTOMERHIERARCHYVALUE_TWO);
                            else
                                updateParentIndex(mbrUserIndex, subscriberHierarchy, oldParentIndex);
                            break;
                        default :
                            logger.error(
                                    "Failed to update the Account Type , Please check the Customer Hierarchy Value and Payment Responsible value for child and parent ");
                    }
                }
            }
        }
    }


    /**
     * Updates the parent index of a subscriber hierarchy entry. This method is used to
     * reassign a subscriber to a new parent within the hierarchy.
     *
     * @param mbrUserIndex The index of the member subscriber whose parent is being
     *            updated.
     * @param subscriberHierarchy The subscriber hierarchy object that needs to be
     *            updated.
     * @param oldParentIndex The index of the old parent, used for reference or additional
     *            processing.
     *
     * @AIGeneratedComment.
     */
    private void updateParentIndex(long mbrUserIndex, SubscriberHierarchy subscriberHierarchy, long oldParentIndex)
            throws SystemException, PortalException
    {
        subscriberHierarchy.setParentSubscriberIndex(mbrUserIndex);
        SubscriberHierarchy parentSubscriberHierarchy = SubscriberHierarchyLocalServiceUtil.findBySubscriberIndex(mbrUserIndex);
        long rootUserIndex = 0;
        int level = 0;
        int levelDifference = 0;
        if (parentSubscriberHierarchy != null)
        {
            // update root index
            if (parentSubscriberHierarchy.getIsRoot() == 1)
            {
                rootUserIndex = mbrUserIndex;
            }
            else
            {
                rootUserIndex = parentSubscriberHierarchy.getRootUserIndex();
            }
            // update level
            level = parentSubscriberHierarchy.getLevel();
            // find difference in level by subtracting new level - old level
            levelDifference = (level + 1) - subscriberHierarchy.getLevel();
        }
        subscriberHierarchy.setRootUserIndex(rootUserIndex);
        subscriberHierarchy.setLevel(level + 1);
        SubscriberHierarchyLocalServiceUtil.updateSubscriberHierarchy(subscriberHierarchy);
        // Update old parents isParent flag, if this was the only child of previous
        // parent, we need to reset its flag
        updateOldParentFlag(oldParentIndex);
        // Set new parents isParent flag to true
        parentSubscriberHierarchy.setIsParent(1);
        SubscriberHierarchyLocalServiceUtil.updateSubscriberHierarchy(parentSubscriberHierarchy);
        // if parent update children root
        // if parent update children level
        if (subscriberHierarchy.getIsParent() == 1)
        {
            updateChildrenRootAndLevel(subscriberHierarchy.getSubscriberIndex(), rootUserIndex, levelDifference);
        }
    }


    /**
     * Updates the flag of the old parent subscriber to reflect the change in its child
     * subscribers. This method is typically called when a subscriber is moved from one
     * parent to another.
     *
     * @param oldParentIndex The index of the old parent subscriber whose flag needs to be
     *            updated.
     * @throws SystemException If there is an error updating the flag in the system.
     * @throws PortalException If a portal-specific error occurs during the update.
     *
     * @AIGeneratedComment.
     */
    private void updateOldParentFlag(long oldParentIndex) throws SystemException, PortalException
    {
        List<SubscriberHierarchy> children = SubscriberHierarchyLocalServiceUtil.findByParentSubscriberIndex(oldParentIndex);
        logger.info("Children:" + children.size());
        if (children.size() == 0)
        {
            SubscriberHierarchy parentHierarchy = SubscriberHierarchyLocalServiceUtil.getSubscriberHierarchy(oldParentIndex);
            parentHierarchy.setIsParent(0);
            parentHierarchy = SubscriberHierarchyLocalServiceUtil.updateSubscriberHierarchy(parentHierarchy);
        }
    }


    /**
     * Validates whether a subscriber can change its parent to a new parent in the
     * hierarchy. This method checks for any constraints or rules that may prevent
     * changing the parent subscriber.
     *
     * @param subscriberIndex The index of the subscriber requesting the parent change.
     * @param newParentIndex The index of the proposed new parent subscriber.
     * @return True if the change of parent is valid, false otherwise.
     * @throws PortalException If a portal-specific validation fails.
     * @throws SystemException If there is an error accessing the backend system for
     *             validation.
     *
     * @AIGeneratedComment.
     */
    private boolean validateForChangeOfParent(long subscriberIndex, long newParentIndex) throws PortalException, SystemException
    {
        Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberIndex);
        for (Subscriber child : subscriber.getAllChildrenInHierarchy())
        {
            if (child.getSubscriberIndex() == newParentIndex)
            {
                logger.error("The selected parent is a child of the current subscriber.");
                return false;
            }
        }
        return true;
    }


    /**
     * Updates the root index and level of all child subscribers of a given subscriber.
     * This method is used when there is a change in the hierarchy which affects the
     * descendants of a subscriber.
     *
     * @param subscriberIndex The index of the subscriber whose children need to be
     *            updated.
     * @param rootUserIndex The new root index to be set for the children.
     * @param difference The difference to be applied to the current level of the
     *            children.
     * @throws SystemException If there is an error updating the information in the
     *             backend system.
     *
     * @AIGeneratedComment.
     */
    private void updateChildrenRootAndLevel(long subscriberIndex, long rootUserIndex, int difference) throws SystemException
    {
        List<SubscriberHierarchy> children = SubscriberHierarchyLocalServiceUtil.findByParentSubscriberIndex(subscriberIndex);
        for (SubscriberHierarchy child : children)
        {
            child.setRootUserIndex(rootUserIndex);
            child.setLevel(child.getLevel() + difference);
            SubscriberHierarchyLocalServiceUtil.updateSubscriberHierarchy(child);
        }
    }


    /**
     * Creates a new subscriber hierarchy object using the provided subscriber details and
     * ID. This method assembles the hierarchy object which can later be used for various
     * operations like adding to the database.
     *
     * @param subscriberDetail The detailed information of the subscriber.
     * @param subscriberId The unique identifier for the subscriber.
     * @return The newly created SubscriberHierarchy object.
     *
     * @AIGeneratedComment.
     */
    private SubscriberHierarchy createSubscriberHierarchy(SubscriberDetail subscriberDetail, String subscriberId)
            throws SystemException, PortalException
    {
        SubscriberHierarchy subscriberHierarchy = SubscriberHierarchyLocalServiceUtil.createSubscriberHierarchy(subscriberDetail.getUserIndex());
        subscriberHierarchy.setSubscriberId(subscriberId);
        subscriberHierarchy.setSubscriberName(subscriberDetail.getFirstName() + " " + subscriberDetail.getLastName());
        subscriberHierarchy.setParentSubscriberIndex(subscriberDetail.getMbrUserIndex());
        subscriberHierarchy.setIsRoot(subscriberDetail.getIsMbr() ? 1 : 0);
        subscriberHierarchy.setIsParent(0);
        // if its a root user set root user index and level as 0
        if (subscriberDetail.getIsMbr())
        {
            subscriberHierarchy.setRootUserIndex(0);
            subscriberHierarchy.setLevel(0);
        }
        else
        {
            // If its a non root index then check if parent is root and set root
            // accordingly
            // also set level one more than the parent level also set parents isParent
            // flag
            try
            {
                SubscriberHierarchy parentHierarchy = SubscriberHierarchyLocalServiceUtil.getSubscriberHierarchy(subscriberDetail.getMbrUserIndex());
                subscriberHierarchy.setRootUserIndex(
                        parentHierarchy.getIsRoot() == 1 ? parentHierarchy.getSubscriberIndex() : parentHierarchy.getRootUserIndex());
                subscriberHierarchy.setLevel(parentHierarchy.getLevel() + 1);
                parentHierarchy.setIsParent(1);
                parentHierarchy = SubscriberHierarchyLocalServiceUtil.updateSubscriberHierarchy(parentHierarchy);
            }
            catch (NoSuchSubscriberHierarchyException e)
            {
                logger.error("Parent subscriber entry not found in hierarchy");
            }
        }
        return SubscriberHierarchyLocalServiceUtil.addSubscriberHierarchy(subscriberHierarchy);
    }


    /**
     * Deletes a subscriber hierarchy from the system based on the subscriber index. It
     * updates the delegate response with the result of the deletion process.
     *
     * @param subscriberIndex The index of the subscriber whose hierarchy is to be
     *            deleted.
     * @param ctx The delegate context containing additional information required for the
     *            deletion.
     * @param delegateResponse The response object to be updated with the deletion result.
     *
     * @AIGeneratedComment.
     */
    private void deleteSubscriberHierarchy(long subscriberIndex, DelegateContext ctx, DelegateResponse delegateResponse)
            throws PortalException, SystemException
    {
        try
        {
            SubscriberHierarchy subscriberHierarchy = SubscriberHierarchyLocalServiceUtil.getSubscriberHierarchy(subscriberIndex);
            if (subscriberHierarchy != null)
            {
                // if current subscriber is marked as parent, cannot delete
                if (subscriberHierarchy.getIsParent() != 0)
                {
                    logger.error("Cannot delete this record as it has associated child accounts");
                    delegateResponse.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_TO_DELETE_PARENT);
                }
                else if (subscriberHierarchy.getIsRoot() == 0)
                {
                    // if current subscriber is not a root
                    // check the count of children under this subscribers parent, if its
                    // empty set
                    // parents isParent to 0
                    List<SubscriberHierarchy> children = SubscriberHierarchyLocalServiceUtil
                            .findByParentSubscriberIndex(subscriberHierarchy.getParentSubscriberIndex());
                    logger.info("Children:" + children.size());
                    if (children.size() == 1)
                    {
                        SubscriberHierarchy parentHierarchy = SubscriberHierarchyLocalServiceUtil
                                .getSubscriberHierarchy(subscriberHierarchy.getParentSubscriberIndex());
                        parentHierarchy.setIsParent(0);
                        parentHierarchy = SubscriberHierarchyLocalServiceUtil.updateSubscriberHierarchy(parentHierarchy);
                    }
                }
                SubscriberHierarchyLocalServiceUtil.deleteSubscriberHierarchy(subscriberIndex);
            }
        }
        catch (NoSuchSubscriberHierarchyException e)
        {
            logger.error("Subscriber entry not found in hierarchy to delete");
        }
    }


    /**
     * Retrieves the user hierarchy based on the delegate context and updates the delegate
     * response with this information. This method is responsible for fetching the
     * hierarchy data and converting it into a structured format.
     *
     * @param ctx The delegate context containing the user information.
     * @param delegateResponse The response object where the user hierarchy will be
     *            stored.
     * @throws SystemException If there is an issue with the backend system during data
     *             retrieval.
     * @throws JSONException If there is an error in processing the JSON data.
     *
     * @AIGeneratedComment.
     */
    private void getUserHierarchy(DelegateContext ctx, DelegateResponse delegateResponse) throws SystemException, JSONException
    {
        if (!ctx.containsKey("subscriberIndex"))
        {
            throw new SystemException("Subscriber Index Not Present in request.");
        }
        long subscriberIndex = Long.parseLong(ctx.getStringValue("subscriberIndex"));
        Map<Integer, SubscriberHierarchy> hierarchyMap = SubscriberHierarchyLocalServiceUtil.getHierarchyForSubscriber(subscriberIndex);
        if (MapUtils.isEmpty(hierarchyMap))
        {
            logger.info("Subscriber entry not found in hierarchy");
            return;
        }
        Map<Integer, SubscriberHierarchy> reverseMap = new TreeMap<>(Collections.reverseOrder());
        reverseMap.putAll(hierarchyMap);
        List<SubscriberHierarchy> hierarchies = new ArrayList<>();
        for (Map.Entry<Integer, SubscriberHierarchy> entry : reverseMap.entrySet())
        {
            SubscriberHierarchy value = entry.getValue();
            hierarchies.add(value);
        }
        createJsonResponse(hierarchies, delegateResponse, subscriberIndex);
    }


    /**
     * Creates a JSON response from the provided list of subscriber hierarchies. It
     * populates the delegate response with the JSON representation of the subscriber
     * hierarchies.
     *
     * @param hierarchies The list of subscriber hierarchy objects to be converted to JSON
     *            format.
     * @param delegateResponse The response object to which the JSON data will be added.
     * @param subscriberIndex The index of the subscriber for whom the hierarchy is being
     *            created.
     *
     * @AIGeneratedComment.
     */
    private void createJsonResponse(List<SubscriberHierarchy> hierarchies, DelegateResponse delegateResponse, Long subscriberIndex)
            throws JSONException
    {
        SubscriberHierarchy rootSunscriber = null;
        JSONObject children = new JSONObject();
        logger.info("Iterating on the list");
        for (SubscriberHierarchy hierarchy : hierarchies)
        {
            boolean isRoot = hierarchy.getIsRoot() == 1 ? true : false;
            if (isRoot)
            {
                logger.info("Root subscriber not adding in current");
                rootSunscriber = (SubscriberHierarchy) hierarchy.clone();
                continue;
            }
            String name = hierarchy.getSubscriberName();
            String id = hierarchy.getSubscriberId();
            Long userIndex = hierarchy.getSubscriberIndex();
            boolean isParent = hierarchy.getIsParent() == 1 ? true : false;
            String details = name + " (" + id + ")";
            int level = hierarchy.getLevel();
            JSONObject json = new JSONObject();
            json.put("name", details);
            json.put("id", id);
            json.put("isParent", isParent);
            json.put("isRoot", isRoot);
            json.put("level", level);
            json.put("userIndex", userIndex);
            JSONArray childrenArray = new JSONArray();
            int len = children.length();
            if (children != null && len > 0)
            {
                childrenArray.put(children);
            }
            json.put("children", childrenArray);
            json.put("iconSkin", "diy01");
            children = json;
        }
        JSONObject response = new JSONObject();
        if (rootSunscriber != null)
        {
            String name = rootSunscriber.getSubscriberName();
            String id = rootSunscriber.getSubscriberId();
            Long userIndex = rootSunscriber.getSubscriberIndex();
            String details = name + " (" + id + ")";
            int level = rootSunscriber.getLevel();
            response.put("name", details);
            response.put("id", id);
            response.put("isParent", true);
            response.put("isRoot", true);
            response.put("level", level);
            response.put("userIndex", userIndex);
            JSONArray childrenArray = new JSONArray();
            int len = children.length();
            if (children != null && len > 0)
            {
                childrenArray.put(children);
            }
            response.put("children", childrenArray);
            response.put("iconSkin", "diy01");
            response.put("size", hierarchies.size());
        }
        delegateResponse.setValue("additional", response);
    }


    /**
     * Loads the child subscribers associated with the current delegate context into the
     * delegate response. This method fetches the child subscribers from the database and
     * populates the delegate response with the information.
     *
     * @param ctx The delegate context containing necessary information to load child
     *            subscribers.
     * @param delegateResponse The response object where the child subscribers data will
     *            be stored.
     * @throws SystemException If there is a failure in the database operation.
     *
     * @AIGeneratedComment.
     */
    private void loadChildSubscribers(DelegateContext ctx, DelegateResponse delegateResponse) throws SystemException
    {
        if (!ctx.containsKey("subscriberIndex"))
        {
            throw new SystemException("Subscriber Index Not Present in request.");
        }
        long subscriberIndex = Long.parseLong(ctx.getStringValue("subscriberIndex"));
        JSONArray childArray = new JSONArray();
        try
        {
            List<SubscriberHierarchy> childSubscriberHierarchyList = SubscriberHierarchyLocalServiceUtil.findByParentSubscriberIndex(subscriberIndex);
            if (CollectionUtils.isEmpty(childSubscriberHierarchyList))
            {
                return;
            }
            for (SubscriberHierarchy hierarchy : childSubscriberHierarchyList)
            {
                JSONObject json = new JSONObject();
                String name = hierarchy.getSubscriberName();
                String id = hierarchy.getSubscriberId();
                Long userIndex = hierarchy.getSubscriberIndex();
                boolean isParent = hierarchy.getIsParent() == 1 ? true : false;
                String details = name + " (" + id + ")";
                int level = hierarchy.getLevel();
                json.put("name", details);
                json.put("id", id);
                json.put("userIndex", userIndex);
                json.put("isParent", isParent);
                json.put("isRoot", false);
                json.put("level", level);
                JSONArray array = new JSONArray();
                json.put("children", array);
                json.put("iconSkin", "diy01");
                childArray.put(json);
            }
        }
        catch (Exception e)
        {
            logger.error("Error while fetching child subscribers of subscriberindex " + subscriberIndex, e);
        }
        logger.info("Total number of child subscribers found = " + childArray.length());
        delegateResponse.setValue("additional", childArray);
    }
}
