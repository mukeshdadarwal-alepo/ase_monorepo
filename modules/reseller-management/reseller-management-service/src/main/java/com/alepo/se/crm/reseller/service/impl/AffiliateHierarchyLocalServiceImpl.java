package com.alepo.se.crm.reseller.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.reseller.constants.ResellerErrorCode;
import com.alepo.se.crm.reseller.model.AffiliateHierarchy;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliateHierarchyLocalServiceUtil;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.crm.reseller.service.base.AffiliateHierarchyLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.ORMException;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import javax.xml.rpc.holders.BooleanHolder;

import org.apache.commons.lang.StringUtils;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.osgi.service.component.annotations.Component;


/**
 * Provides the local service implementation for managing affiliate hierarchy records.
 *
 * This class handles business logic associated with adding, updating, and retrieving
 * affiliate hierarchy data. It extends the base service implementation class to use
 * common service layer functionality.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.reseller.model.AffiliateHierarchy", service = AopService.class)
public class AffiliateHierarchyLocalServiceImpl extends AffiliateHierarchyLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.reseller.service.AffiliateHierarchyLocalService</code> via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.reseller.service.AffiliateHierarchyLocalServiceUtil</code>.
     */

    private static Log logger = LogFactoryUtil.getLog(AffiliateHierarchyLocalServiceImpl.class);


    /**
     * Adds a new affiliate hierarchy record to the system.
     *
     * @param affiliateHierarchy The affiliate hierarchy object to add.
     * @return The AffiliateHierarchy object that was added, with updated information
     *         (such as a new ID).
     * @throws AlepoRollBackException if there is an error during the addition process
     *             requiring a transaction rollback.
     *
     * @AIGeneratedComment.
     */
    @Override
    public AffiliateHierarchy addAffiliateHierarchy(AffiliateHierarchy affiliateHierarchy) throws AlepoRollBackException
    {
        try
        {
            affiliateHierarchy.setChildHierarchyData(setJsonData(affiliateHierarchy));
            // Level of child affiliate will be incremental (+1) that of parent affiliate.
            affiliateHierarchy.setLevel(getLevel(affiliateHierarchy));
            affiliateHierarchy = super.addAffiliateHierarchy(affiliateHierarchy);
            createOrUpdateHierarchy(affiliateHierarchy.getAffiliateIndex(), affiliateHierarchy.getParentAffiliateIndex(),
                    affiliateHierarchy.getLevel());
        }
        catch (SystemException | PortalException e)
        {
            throw new AlepoRollBackException(ResellerErrorCode.KEY_FAIL_TO_ADD_AFFILIATE);
        }
        catch (AlepoRollBackException e)
        {
            throw e;
        }
        catch (Exception e)
        {
            throw new AlepoRollBackException(ResellerErrorCode.KEY_FAIL_TO_ADD_AFFILIATE);
        }
        return affiliateHierarchy;
    }


    /**
     * Adds a new affiliate hierarchy or updates an existing one. This method is used when
     * an affiliate hierarchy is being added with the intention to perform an update.
     *
     * @param affiliateHierarchy The AffiliateHierarchy to add or update.
     * @return The newly added or updated AffiliateHierarchy object.
     * @throws AlepoRollBackException If the add or update operation fails or needs to be
     *             rolled back.
     *
     * @AIGeneratedComment.
     */
    @Override
    public AffiliateHierarchy addAffiliateHierarchyForUpdate(AffiliateHierarchy affiliateHierarchy) throws AlepoRollBackException
    {
        try
        {
            affiliateHierarchy.setChildHierarchyData(updateChildHierarchyData(affiliateHierarchy));
            affiliateHierarchy.setLevel(getLevel(affiliateHierarchy));
            affiliateHierarchy = super.updateAffiliateHierarchy(affiliateHierarchy);
            createOrUpdateHierarchy(affiliateHierarchy.getAffiliateIndex(), affiliateHierarchy.getParentAffiliateIndex(),
                    affiliateHierarchy.getLevel());
        }
        catch (SystemException | PortalException e)
        {
            if (e.getCause() instanceof ORMException)
            {
                throw new AlepoRollBackException(ResellerErrorCode.KEY_COLUMN_LEN_ISSUE, e, e.getCause().getMessage());
            }
            throw new AlepoRollBackException(ResellerErrorCode.KEY_FAIL_TO_ADD_AFFILIATE);
        }
        catch (AlepoRollBackException e)
        {
            throw e;
        }
        catch (Exception e)
        {
            throw new AlepoRollBackException(ResellerErrorCode.KEY_FAIL_TO_ADD_AFFILIATE);
        }
        return affiliateHierarchy;
    }


    /**
     * Updates the data of child hierarchies related to the given affiliate hierarchy.
     * This method may perform multiple updates and ensures that all child data is
     * consistent.
     *
     * @param affiliateHierarchy The AffiliateHierarchy that has undergone changes.
     * @return A string message indicating the outcome of the update operation.
     * @throws Exception If the update fails or encounters an unexpected error.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings("unchecked")
    private String updateChildHierarchyData(AffiliateHierarchy affiliateHierarchy) throws Exception
    {
        JSONParser jsonParser = new JSONParser();
        JSONObject jObject = (JSONObject) jsonParser.parse(affiliateHierarchy.getChildHierarchyData());
        jObject.put("level", getLevel(affiliateHierarchy));
        jObject.put("isParent", (affiliateHierarchy.getNoOfChildAllowed() > 0 ? true : false));
        jObject.put("iconSkin", affiliateHierarchy.getNoOfChildAllowed() > 0 ? "diy01" : "diy02");
        return jObject.toString();
    }


    /**
     * Updates the root parent status of all child affiliates based on the given
     * hierarchy. If the affiliate was previously a root, the method adjusts the child
     * affiliates accordingly.
     *
     * @param affiliateHierarchy The hierarchy to update.
     * @param wasRoot A boolean indicating if the affiliate was previously considered a
     *            root.
     *
     * @AIGeneratedComment.
     */
    public void updateRootParentOfAllChildren(AffiliateHierarchy affiliateHierarchy, boolean wasRoot)
    {
        List<Affiliates> affiliateList;
        try
        {
            long rootIndex = affiliateHierarchy.getRootParent();
            logger.info("Root affiliate index to set : " + rootIndex);
            affiliateList = getChildAffiliate(affiliateHierarchy.getAffiliateIndex());
            for (Affiliates affiliates : affiliateList)
            {
                AffiliateHierarchy affiliateH = AffiliateHierarchyLocalServiceUtil.getAffiliateHierarchy(affiliates.getAffiliateIndex());
                affiliateH.setRootParent(rootIndex);
                affiliateH.setLevel(getLevel(affiliateH));
                affiliateHierarchyLocalService.updateAffiliateHierarchy(affiliateH);
            }
            if (wasRoot)
            {
                List<AffiliateHierarchy> affiliateHierarchyList = getAllChildByRootParent(affiliateHierarchy.getAffiliateIndex());
                for (AffiliateHierarchy affiliateH : affiliateHierarchyList)
                {
                    affiliateH.setRootParent(rootIndex);
                    affiliateH.setLevel(getLevel(affiliateH));
                    affiliateHierarchyLocalService.updateAffiliateHierarchy(affiliateH);
                }
            }
        }
        catch (Exception e)
        {
            logger.info(e.getMessage());
        }
    }


    /**
     * Retrieves the level of the given affiliate hierarchy.
     *
     * @param affiliateHierarchy The AffiliateHierarchy from which to extract the level.
     * @return The level of the affiliate hierarchy.
     * @throws AlepoRollBackException If the level cannot be determined or if an error
     *             occurs during the process.
     *
     * @AIGeneratedComment.
     */
    private int getLevel(AffiliateHierarchy affiliateHierarchy) throws AlepoRollBackException
    {
        int level = 0;
        try
        {
            level = affiliateHierarchy.getParentAffiliateIndex() == 0
                    ? 0
                    : AffiliateHierarchyLocalServiceUtil.getAffiliateHierarchy(affiliateHierarchy.getParentAffiliateIndex()).getLevel() + 1;
        }
        catch (PortalException | SystemException e)
        {
            throw new AlepoRollBackException(ResellerErrorCode.KEY_PARENT_AFFILIATE_NOT_FOUND);
        }
        return level;
    }


    /**
     * Deletes the specified affiliate hierarchy from the system.
     *
     * @param affiliateHierarchy The AffiliateHierarchy to be deleted.
     * @return The deleted AffiliateHierarchy object, which can be used for further
     *         operations if necessary.
     * @throws AlepoRollBackException If the deletion process fails or if the operation
     *             needs to be rolled back.
     *
     * @AIGeneratedComment.
     */
    @Override
    public AffiliateHierarchy deleteAffiliateHierarchy(AffiliateHierarchy affiliateHierarchy) throws AlepoRollBackException
    {
        try
        {
            if (hasChild(affiliateHierarchy.getAffiliateIndex()))
            {
                throw new AlepoRollBackException(ResellerErrorCode.KEY_HAS_CHILD_AFFILIATES, affiliateHierarchy.getAffiliateName());
            }
            AffiliateHierarchy deleteAffiliateHierarchy = super.deleteAffiliateHierarchy(affiliateHierarchy);
            deleteOrUpdateHierarchy(affiliateHierarchy.getAffiliateIndex(), affiliateHierarchy.getParentAffiliateIndex(),
                    affiliateHierarchy.getLevel());
            return deleteAffiliateHierarchy;
        }
        catch (SystemException | PortalException e)
        {
            throw new AlepoRollBackException(ResellerErrorCode.KEY_FAILED_TO_DELETE_AFFILIATE_HIERARCHY);
        }
        catch (AlepoRollBackException e)
        {
            throw e;
        }
        catch (Exception e)
        {
            throw new AlepoRollBackException(ResellerErrorCode.KEY_FAILED_TO_DELETE_AFFILIATE_HIERARCHY);
        }
    }


    /**
     * Deletes the given affiliate hierarchy in preparation for an update operation. This
     * method ensures that the hierarchy is properly removed before a new one is set.
     *
     * @param affiliateHierarchy The AffiliateHierarchy to delete.
     * @return The deleted AffiliateHierarchy object.
     * @throws AlepoRollBackException If deletion fails or if the operation needs to be
     *             rolled back.
     *
     * @AIGeneratedComment.
     */
    @Override
    public AffiliateHierarchy deleteAffiliateHierarchyForUpdate(AffiliateHierarchy affiliateHierarchy) throws AlepoRollBackException
    {
        try
        {
            AffiliateHierarchy deleteAffiliateHierarchy = super.deleteAffiliateHierarchy(affiliateHierarchy);
            deleteOrUpdateHierarchy(affiliateHierarchy.getAffiliateIndex(), affiliateHierarchy.getParentAffiliateIndex(),
                    affiliateHierarchy.getLevel());
            return deleteAffiliateHierarchy;
        }
        catch (SystemException | PortalException e)
        {
            throw new AlepoRollBackException(ResellerErrorCode.KEY_FAILED_TO_DELETE_AFFILIATE_HIERARCHY);
        }
        catch (AlepoRollBackException e)
        {
            throw e;
        }
        catch (Exception e)
        {
            throw new AlepoRollBackException(ResellerErrorCode.KEY_FAILED_TO_DELETE_AFFILIATE_HIERARCHY);
        }
    }


    /**
     * Serializes the given AffiliateHierarchy object into a JSON string.
     *
     * @param affiliateHierarchy The AffiliateHierarchy object to serialize.
     * @return A JSON string representing the given AffiliateHierarchy object.
     * @throws AlepoRollBackException If serialization fails or if the data is invalid.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings("unchecked")
    private String setJsonData(AffiliateHierarchy affiliateHierarchy) throws AlepoRollBackException
    {
        JSONObject jObject = new JSONObject();
        jObject.put("name", affiliateHierarchy.getAffiliateName());
        jObject.put("id", affiliateHierarchy.getAffiliateIndex());
        jObject.put("level", getLevel(affiliateHierarchy));
        jObject.put("isParent", affiliateHierarchy.getNoOfChildAllowed() > 0 ? true : false);
        jObject.put("children", new JSONArray());
        jObject.put("iconSkin", affiliateHierarchy.getNoOfChildAllowed() > 0 ? "diy01" : "diy02");
        return jObject.toJSONString();
    }


    /**
     * Creates a new hierarchy or updates an existing one using the provided child and
     * parent affiliate indices and level.
     *
     * @param childAffiliateIndex The index of the child affiliate in the hierarchy.
     * @param parentAffiliateIndex The index of the parent affiliate in the hierarchy.
     * @param level The hierarchical level at which to place the child affiliate.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings("unchecked")
    public void createOrUpdateHierarchy(long childAffiliateIndex, long parentAffiliateIndex, long level)
            throws SystemException, Exception, PortalException
    {
        JSONParser jsonParser = new JSONParser();
        if (parentAffiliateIndex > 0L)
        {
            AffiliateHierarchy parentAffiliate = affiliateHierarchyLocalService.getAffiliateHierarchy(parentAffiliateIndex);
            AffiliateHierarchy childAffiliate = affiliateHierarchyLocalService.getAffiliateHierarchy(childAffiliateIndex);
            JSONObject jParentObject = null;
            if (StringUtils.isNotEmpty(parentAffiliate.getChildHierarchyData()))
            {
                jParentObject = (JSONObject) jsonParser.parse(parentAffiliate.getChildHierarchyData());
                logger.debug(jParentObject.toJSONString());
                if (jParentObject.containsKey("children"))
                {
                    JSONArray jChildArray = (JSONArray) jParentObject.get("children");
                    logger.debug("jChildArray:" + jChildArray.toJSONString());
                    boolean newChild = true;
                    for (int index = 0; index < jChildArray.size(); index++)
                    // for (Object object : jChildArray)
                    {
                        JSONObject childObject = (JSONObject) jChildArray.get(index);
                        if (Long.parseLong(childObject.get("id").toString()) == childAffiliate.getAffiliateIndex())
                        {
                            jChildArray.remove(childObject);
                            jChildArray.add((JSONObject) jsonParser.parse(childAffiliate.getChildHierarchyData()));
                            newChild = false;
                        }
                    }
                    if (newChild)
                    {
                        jChildArray.add((JSONObject) jsonParser.parse(childAffiliate.getChildHierarchyData()));
                    }
                    jParentObject.put("children", jChildArray);
                }
                else
                {
                    JSONObject jChildObject = (JSONObject) jsonParser.parse(childAffiliate.getChildHierarchyData());
                    JSONArray jsonArray = new JSONArray();
                    jsonArray.add(jChildObject);
                    jParentObject.put("children", jsonArray);
                }
            }
            parentAffiliate.setChildHierarchyData(jParentObject.toJSONString());
            affiliateHierarchyLocalService.updateAffiliateHierarchy(parentAffiliate);
            if (parentAffiliate.getParentAffiliateIndex() != 0)
            {
                createOrUpdateHierarchy(parentAffiliate.getAffiliateIndex(), parentAffiliate.getParentAffiliateIndex(), parentAffiliate.getLevel());
            }
        }
        else
        {
            return;
        }
    }


    /**
     * Deletes or updates the hierarchy based on the given child and parent affiliate
     * indices and level. The specific operation performed is determined internally based
     * on the hierarchy state.
     *
     * @param childAffiliateIndex The index of the child affiliate in the hierarchy.
     * @param parentAffiliateIndex The index of the parent affiliate in the hierarchy.
     * @param level The level in the hierarchy at which the update or deletion is to be
     *            performed.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings("unchecked")
    private void deleteOrUpdateHierarchy(Long childAffiliateIndex, Long parentAffiliateIndex, int level)
            throws SystemException, Exception, PortalException
    {
        JSONParser jsonParser = new JSONParser();
        if (parentAffiliateIndex > 0L)
        {
            AffiliateHierarchy parentAffiliate = affiliateHierarchyLocalService.getAffiliateHierarchy(parentAffiliateIndex);
            JSONObject jParentObject = null;
            if (StringUtils.isNotEmpty(parentAffiliate.getChildHierarchyData()))
            {
                jParentObject = (JSONObject) jsonParser.parse(parentAffiliate.getChildHierarchyData());
                logger.debug(jParentObject.toJSONString());
                if (jParentObject.containsKey("children"))
                {
                    JSONArray jChildArray = (JSONArray) jParentObject.get("children");
                    logger.debug("jChildArray:" + jChildArray.toJSONString());
                    for (int index = 0; index < jChildArray.size(); index++)
                    // for (Object object : jChildArray)
                    {
                        JSONObject childObject = (JSONObject) jChildArray.get(index);
                        if (Long.parseLong(childObject.get("id").toString()) == childAffiliateIndex)
                        {
                            jChildArray.remove(childObject);
                        }
                    }
                    jParentObject.put("children", jChildArray);
                }
            }
            parentAffiliate.setChildHierarchyData(jParentObject.toJSONString());
            affiliateHierarchyLocalService.updateAffiliateHierarchy(parentAffiliate);
            if (parentAffiliate.getParentAffiliateIndex() != 0)
            {
                createOrUpdateHierarchy(parentAffiliate.getAffiliateIndex(), parentAffiliate.getParentAffiliateIndex(), parentAffiliate.getLevel());
            }
        }
        else
        {
            return;
        }
    }


    /**
     * Checks if the affiliate identified by the given index has any child affiliates.
     *
     * @param affiliateIndex The index of the affiliate to check for children.
     * @return True if the affiliate has one or more children, false otherwise.
     * @throws SystemException If a system-level error occurs.
     * @throws PortalException If a portal-level error occurs.
     *
     * @AIGeneratedComment.
     */
    public boolean hasChild(Long affiliateIndex) throws SystemException, PortalException
    {
        return getImmediateChildAffiliate(affiliateIndex).size() == 0 ? false : true;
    }


    /**
     * Retrieves a list of immediate child affiliates for a given affiliate index. This is
     * used to obtain the next level of children in the affiliate hierarchy.
     *
     * @param affiliateIndex The index of the affiliate for which to retrieve immediate
     *            child affiliates.
     * @return A list of AffiliateHierarchy representing the immediate child affiliates.
     *
     * @AIGeneratedComment.
     */
    public List<AffiliateHierarchy> getImmediateChildAffiliate(Long affiliateIndex)
    {
        List<AffiliateHierarchy> list = new ArrayList<>();
        try
        {
            list = affiliateHierarchyPersistence.findByParentAffiliateIndex(affiliateIndex, CompanyThreadLocal.getCompanyId());
        }
        catch (SystemException e)
        {
            throw new AlepoRollBackException(ResellerErrorCode.KEY_FAILED_TO_GET_CHILD_AFFILIATE);
        }
        return list;
    }


    /**
     * Retrieves the hierarchy data for a child affiliate given its index. This method
     * throws an AlepoRollBackException if there is an error during data retrieval.
     *
     * @param affiliateIndex The index of the affiliate for which to retrieve hierarchy
     *            data.
     * @return A string representing the hierarchy data of the specified child affiliate.
     * @throws AlepoRollBackException If there is an error during the retrieval of
     *             hierarchy data.
     *
     * @AIGeneratedComment.
     */
    public String getChildHierarchyData(Long affiliateIndex) throws AlepoRollBackException
    {
        try
        {
            // Initializes a new ArrayList to hold hierarchy data strings.
            List<String> hierarchyDataList = new ArrayList<String>();
            if (affiliateIndex <= 0)
            {
                List<AffiliateHierarchy> rootAffiliate = affiliateHierarchyPersistence.findByIsRoot(true, CompanyThreadLocal.getCompanyId());
                for (AffiliateHierarchy affiliateHierarchy : rootAffiliate)
                {
                    hierarchyDataList.add(affiliateHierarchy.getChildHierarchyData());
                }
            }
            else
            {
                AffiliatesLocalServiceUtil.getAffiliates(affiliateIndex);
                AffiliateHierarchy affiliateHierarchy = getAffiliateHierarchy(affiliateIndex);
                hierarchyDataList.add(affiliateHierarchy.getChildHierarchyData());
            }
            return hierarchyDataList.toString();
        }
        catch (SystemException | PortalException e)
        {
            throw new AlepoRollBackException(ResellerErrorCode.KEY_FAIL_TO_ADD_AFFILIATE);
        }
        catch (Exception e)
        {
            throw new AlepoRollBackException(ResellerErrorCode.KEY_FAIL_TO_ADD_AFFILIATE);
        }
    }


    /**
     * Retrieves the indices of all child affiliates for a given parent affiliate index
     * and populates the provided set. This method is useful for avoiding duplicate
     * entries and throws a SystemException if the retrieval fails.
     *
     * @param parentAffiliateIndex The index of the parent affiliate for which to retrieve
     *            child affiliate indices.
     * @param childAffiliateSet The set to populate with the indices of the retrieved
     *            child affiliates.
     * @throws SystemException If there is an exception during the retrieval process.
     *
     * @AIGeneratedComment.
     */
    public void getChildAffiliate(Long parentAffiliateIndex, Set<Long> childAffiliateSet) throws SystemException
    {
        logger.debug("parentRole is ------------------------------------" + parentAffiliateIndex);
        List<AffiliateHierarchy> parentAffiliateList = affiliateHierarchyPersistence.findByParentAffiliateIndex(parentAffiliateIndex,
                CompanyThreadLocal.getCompanyId());
        parentAffiliateList.forEach(affiliate -> childAffiliateSet.add(affiliate.getAffiliateIndex()));
        parentAffiliateList.forEach(hierarchy -> {
            try
            {
                getChildAffiliate(hierarchy.getAffiliateIndex(), childAffiliateSet);
            }
            catch (SystemException e)
            {
                logger.debug("Exception ------------------------------------" + e.getMessage());
            }
        });
    }


    /**
     * Retrieves all child affiliates for a given parent affiliate index and populates the
     * provided list. This method throws a SystemException if the retrieval process fails.
     *
     * @param parentAffiliateIndex The index of the parent affiliate for which to retrieve
     *            child affiliates.
     * @param childAffiliateList The list to populate with the retrieved child affiliates.
     * @throws SystemException If there is an exception during the retrieval process.
     *
     * @AIGeneratedComment.
     */
    public void getChildAffiliate(Long parentAffiliateIndex, List<AffiliateHierarchy> childAffiliateList) throws SystemException
    {
        getChildAffiliate(parentAffiliateIndex, childAffiliateList, 0);
    }


    /**
     * Retrieves child affiliates for the given parent affiliate index and populates the
     * provided list up to a specified limit. This method is limited by the
     * numberOfAllowedChild parameter to control the number of child affiliates retrieved.
     *
     * @param parentAffiliateIndex The index of the parent affiliate for which to retrieve
     *            child affiliates.
     * @param childAffiliateList The list to populate with the retrieved child affiliates.
     * @param numberOfAllowedChild The maximum number of child affiliates to retrieve.
     *
     * @AIGeneratedComment.
     */
    public void getChildAffiliate(Long parentAffiliateIndex, List<AffiliateHierarchy> childAffiliateList, long numberOfAllowedChild)
            throws SystemException
    {
        logger.debug("parentRole is ------------------------------------" + parentAffiliateIndex);
        List<AffiliateHierarchy> parentAffiliateList = affiliateHierarchyPersistence.findByParentAffiliateIndex(parentAffiliateIndex,
                CompanyThreadLocal.getCompanyId());
        parentAffiliateList.forEach(affiliate -> {
            if (affiliate.getNoOfChildAllowed() >= numberOfAllowedChild)
            {
                childAffiliateList.add(affiliate);
            }
        });
        parentAffiliateList.forEach(hierarchy -> {
            try
            {
                getChildAffiliate(hierarchy.getAffiliateIndex(), childAffiliateList, numberOfAllowedChild);
            }
            catch (SystemException e)
            {
                logger.debug("Exception ------------------------------------" + e.getMessage());
            }
        });
    }


    /**
     * Retrieves a list of child affiliates for a given parent affiliate index. This
     * method throws a SystemException if the retrieval process fails.
     *
     * @param parentAffiliateIndex The index of the parent affiliate for which to retrieve
     *            child affiliates.
     * @return A list of Affiliates that are direct children of the specified parent
     *         affiliate.
     * @throws SystemException If there is an exception during the retrieval process.
     *
     * @AIGeneratedComment.
     */
    public List<Affiliates> getChildAffiliate(Long parentAffiliateIndex) throws SystemException
    {
        logger.debug("parentRole is ------------------------------------" + parentAffiliateIndex);
        List<AffiliateHierarchy> childAffiliateList = new ArrayList<>();
        List<Affiliates> affiliateList = new ArrayList<>();
        getChildAffiliate(parentAffiliateIndex, childAffiliateList);
        childAffiliateList.forEach(hierarchy -> {
            try
            {
                affiliateList.add(AffiliatesLocalServiceUtil.getAffiliates(hierarchy.getAffiliateIndex()));
            }
            catch (PortalException | SystemException e)
            {
            }
        });
        return affiliateList;
    }


    /**
     * Retrieves the affiliate hierarchy for a specific root parent affiliate index and
     * level. This method is used to obtain a subset of the affiliate hierarchy tree up to
     * a certain depth.
     *
     * @param rootAffiliateIndex The index of the root parent affiliate.
     * @param level The level in the hierarchy to which the retrieval should be limited.
     * @return A list of AffiliateHierarchy representing the affiliates up to the
     *         specified level.
     *
     * @AIGeneratedComment.
     */
    public List<AffiliateHierarchy> getAffiliateHierarchyByRootParentAndLevel(Long rootAffiliateIndex, int level)
    {
        List<AffiliateHierarchy> affiliateList = new ArrayList<>();
        try
        {
            affiliateList = affiliateHierarchyPersistence.findByRootParentAndLevel(rootAffiliateIndex, level, CompanyThreadLocal.getCompanyId());
        }
        catch (SystemException e)
        {
            logger.warn("Error while calling method ------------------------------------" + e.getMessage());
        }
        return affiliateList;
    }


    /**
     * Retrieves a list of co-affiliates that share the same parent in the affiliate
     * hierarchy.
     *
     * @param affiliateIndex The index of the affiliate for which to find co-affiliates.
     * @return A list of Affiliates that are on the same level and share the same parent
     *         in the hierarchy.
     *
     * @AIGeneratedComment.
     */
    public List<Affiliates> getCoAffiliateInHierarchy(Long affiliateIndex)
    {
        List<Affiliates> affiliateList = new ArrayList<>();
        try
        {
            AffiliateHierarchy affiliateHierarchy = AffiliateHierarchyLocalServiceUtil.getAffiliateHierarchy(affiliateIndex);
            // getAllActiveChildAffiliates(affiliateHierarchy.getParentAffiliateIndex(),
            // affiliateList);
            if (affiliateHierarchy.getRootParent() != 0)
                affiliateList.add(AffiliatesLocalServiceUtil.getAffiliates(affiliateHierarchy.getRootParent()));
            affiliateList.add(AffiliatesLocalServiceUtil.getAffiliates(affiliateHierarchy.getParentAffiliateIndex()));
        }
        catch (PortalException | SystemException e)
        {
            logger.warn("There are no affiliates in the hierarchy ------------------------------------" + e.getMessage());
        }
        return affiliateList;
    }


    /**
     * Recursively retrieves all active affiliates in the upward hierarchy starting from
     * the given parent affiliate index. The results are accumulated in the provided list
     * of upward affiliates.
     *
     * @param parentAffiliateIndex The index of the parent affiliate from which to start
     *            the upward traversal.
     * @param upwardAffiliateList The list to populate with the active affiliates found
     *            during the upward traversal.
     *
     * @AIGeneratedComment.
     */
    public void getAllUpwardActiveAffiliates(Long parentAffiliateIndex, List<Affiliates> upwardAffiliateList)
    {
        boolean isRootNotReached = parentAffiliateIndex != 0;
        try
        {
            while (isRootNotReached)
            {
                List<AffiliateHierarchy> parentAffiliateList = affiliateHierarchyPersistence.findByParentAffiliateIndex(parentAffiliateIndex,
                        CompanyThreadLocal.getCompanyId());
                for (AffiliateHierarchy affiliate : parentAffiliateList)
                {
                    Affiliates aff = AffiliatesLocalServiceUtil.getAffiliates(affiliate.getAffiliateIndex());
                    if (aff.getAccountStatus() == 0)
                    {
                        logger.info("Adding active affiliate: " + aff.getAffiliateName() + " to upwardAffiliateList");
                        upwardAffiliateList.add(aff);
                    }
                    else
                    {
                        logger.info("Affiliate " + aff.getAffiliateName() + " is not active, skipping.");
                    }
                }
                AffiliateHierarchy affiliateHierarchy = AffiliateHierarchyLocalServiceUtil.getAffiliateHierarchy(parentAffiliateIndex);
                logger.info("Retrieved AffiliateHierarchy with ParentAffiliateIndex: " + affiliateHierarchy.getParentAffiliateIndex() + ", IsRoot: "
                        + affiliateHierarchy.getIsRoot());
                if (affiliateHierarchy.getIsRoot())
                {
                    isRootNotReached = false;
                }
                else
                {
                    parentAffiliateIndex = affiliateHierarchy.getParentAffiliateIndex();
                }
            }
        }
        catch (PortalException | SystemException e)
        {
            logger.info("Exception occurred during getAllUpwardActiveAffiliates: " + e.getMessage());
        }
        logger.info("Completed getAllUpwardActiveAffiliates. Total active affiliates found: " + upwardAffiliateList.size());
    }


    /**
     * Retrieves the hierarchy of affiliates above the given affiliate index, moving
     * upwards. This method returns a list of Affiliates that are part of the hierarchy
     * above the specified affiliate.
     *
     * @param affiliateIndex The affiliate index from which to start the upward hierarchy
     *            retrieval.
     * @return A list of Affiliates representing the upward hierarchy.
     *
     * @AIGeneratedComment.
     */
    public List<Affiliates> getUpwardsAffiliateHierarchy(Long affiliateIndex)
    {
        List<Affiliates> affiliateList = new ArrayList<>();
        try
        {
            AffiliateHierarchy affiliateHierarchy = AffiliateHierarchyLocalServiceUtil.getAffiliateHierarchy(affiliateIndex);
            AffiliateHierarchy affiliateParentHierarchy = AffiliateHierarchyLocalServiceUtil
                    .getAffiliateHierarchy(affiliateHierarchy.getParentAffiliateIndex());
            affiliateList.add(AffiliatesLocalServiceUtil.getAffiliates(affiliateParentHierarchy.getAffiliateIndex()));
            getAllUpwardActiveAffiliates(affiliateParentHierarchy.getParentAffiliateIndex(), affiliateList);
        }
        catch (PortalException | SystemException e)
        {
            logger.warn("There are no affiliates in the hierarchy ------------------------------------" + e.getMessage());
        }
        return affiliateList;
    }


    /**
     * Retrieves the entire hierarchy of child affiliates for a given root parent
     * affiliate. This method returns a list of AffiliateHierarchy objects for all
     * descendants of the specified root parent.
     *
     * @param rootParent The index of the root parent affiliate.
     * @return A list of AffiliateHierarchy objects representing the descendants
     *         hierarchy.
     *
     * @AIGeneratedComment.
     */
    public List<AffiliateHierarchy> getAllChildByRootParent(long rootParent)
    {
        try
        {
            return affiliateHierarchyPersistence.findByRootParent(rootParent, CompanyThreadLocal.getCompanyId());
        }
        catch (SystemException e)
        {
            logger.warn(e.getMessage());
        }
        return null;
    }


    /**
     * Retrieves all affiliate hierarchies for parent affiliates regardless of their
     * active status. This method returns a list of AffiliateHierarchy objects
     * representing the complete structure of parents.
     *
     * @return A list of AffiliateHierarchy objects for all parent affiliates.
     *
     * @AIGeneratedComment.
     */
    public List<AffiliateHierarchy> getAllParentsAffiliateHierarchies()
    {
        List<AffiliateHierarchy> affiliateList = null;
        try
        {
            affiliateList = affiliateHierarchyPersistence.findByNoOfChildAllowed(0, CompanyThreadLocal.getCompanyId());
        }
        catch (SystemException e)
        {
            logger.info(e.getMessage());
        }
        return affiliateList;
    }


    /**
     * Retrieves all affiliate hierarchies for active parent affiliates. This method
     * returns a list of AffiliateHierarchy objects representing the structure of active
     * parents.
     *
     * @return A list of AffiliateHierarchy objects for active parent affiliates.
     *
     * @AIGeneratedComment.
     */
    public List<AffiliateHierarchy> getAllActiveParentsAffiliateHierarchies()
    {
        List<AffiliateHierarchy> affiliateList = null;
        try
        {
            affiliateList = affiliateHierarchyPersistence.findByNoOfChildAllowed(0, CompanyThreadLocal.getCompanyId()).stream()
                    .filter(affiliateHierarchichList -> {
                        try
                        {
                            return AffiliatesLocalServiceUtil.isCurrentStatus(affiliateHierarchichList.getAffiliateIndex(), 0);
                        }
                        catch (PortalException | SystemException e)
                        {
                            logger.info(e.getMessage());
                        }
                        return false;
                    }).collect(Collectors.toList());
        }
        catch (SystemException e)
        {
            logger.info(e.getMessage());
        }
        return affiliateList;
    }


    /**
     * Retrieves all active child affiliates up to a certain point in the affiliate
     * hierarchy. The method populates a list with the child affiliates starting from a
     * parent index up to a specified endpoint.
     *
     * @param parentAffiliateIndex The starting index of the parent affiliate.
     * @param childAffiliateList The list to be populated with the child affiliate
     *            hierarchy.
     * @param endPointAffiliateIndex The endpoint index in the hierarchy to stop
     *            populating the list.
     *
     * @AIGeneratedComment.
     */
    public void getAllActiveChildAffiliateUptoCurrentAffiliate(Long parentAffiliateIndex, List<AffiliateHierarchy> childAffiliateList,
            Long endPointAffiliateIndex)
    {
        logger.debug("parentRole is ------------------------------------" + parentAffiliateIndex + "::" + endPointAffiliateIndex);
        try
        {
            List<AffiliateHierarchy> parentAffiliateList = affiliateHierarchyPersistence.findByParentAndChildAllowed(parentAffiliateIndex, 0,
                    CompanyThreadLocal.getCompanyId());
            for (AffiliateHierarchy affiliate : parentAffiliateList)
            {
                boolean isActive = AffiliatesLocalServiceUtil.isCurrentStatus(affiliate.getAffiliateIndex(), 0);
                if (isActive)
                {
                    childAffiliateList.add(affiliate);
                }
            }
            for (AffiliateHierarchy hierarchy : parentAffiliateList)
            {
                if (endPointAffiliateIndex.compareTo(hierarchy.getAffiliateIndex()) != 0)
                {
                    getAllActiveChildAffiliateUptoCurrentAffiliate(hierarchy.getAffiliateIndex(), childAffiliateList, endPointAffiliateIndex);
                }
            }
        }
        catch (PortalException | SystemException e)
        {
            logger.debug("Exception ------------------------------------" + e.getMessage());
        }
    }


    /**
     * Determines if any child affiliates with specific account statuses exist for the
     * given parent affiliate index. Returns a boolean indicating the presence of such
     * child affiliates.
     *
     * @param parentAffiliateIndex The index of the parent affiliate to check.
     * @param childStatesExist The list of account statuses to check against the child
     *            affiliates.
     * @return True if child affiliates with the specified statuses exist, false
     *         otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean checkChildAffiliateExistWithStatus(Long parentAffiliateIndex, List<Integer> childStatesExist)
    {
        BooleanHolder isExistStatus = new BooleanHolder(false);
        checkChildAffiliateExistWithAccountStatus(parentAffiliateIndex, isExistStatus, childStatesExist);
        if (isExistStatus.value)
            return true;
        return false;
    }


    /**
     * Checks whether there are any child affiliates with specific account statuses for
     * the given parent affiliate index. The result is stored in a BooleanHolder to
     * indicate the existence of such child affiliates.
     *
     * @param parentAffiliateIndex The index of the parent affiliate to check.
     * @param isExistStatus The BooleanHolder to store the result of the existence check.
     * @param childStatesExist The list of account statuses to check against the child
     *            affiliates.
     *
     * @AIGeneratedComment.
     */
    public void checkChildAffiliateExistWithAccountStatus(Long parentAffiliateIndex, BooleanHolder isExistStatus, List<Integer> childStatesExist)
    {
        logger.debug("parentRole is ------------------------------------" + parentAffiliateIndex);
        try
        {
            List<AffiliateHierarchy> parentAffiliateList = affiliateHierarchyPersistence.findByParentAffiliateIndex(parentAffiliateIndex,
                    CompanyThreadLocal.getCompanyId());
            for (AffiliateHierarchy affiliate : parentAffiliateList)
            {
                int currentStatus = AffiliatesLocalServiceUtil.getAffiliates(affiliate.getAffiliateIndex()).getAccountStatus();
                if (childStatesExist.stream().anyMatch(state -> state == currentStatus))
                {
                    isExistStatus.value = true;
                    return;
                }
            }
            for (AffiliateHierarchy hierarchy : parentAffiliateList)
            {
                if (!isExistStatus.value)
                {
                    checkChildAffiliateExistWithAccountStatus(hierarchy.getAffiliateIndex(), isExistStatus, childStatesExist);
                }
                else
                {
                    break;
                }
            }
        }
        catch (PortalException | SystemException e)
        {
            logger.debug("Exception ------------------------------------" + e.getMessage());
        }
    }


    /**
     * Populates a list with all active child affiliates for a given parent affiliate
     * index. This method fetches all active child affiliates without filtering by partner
     * type.
     *
     * @param parentAffiliateIndex The index of the parent affiliate for which to find
     *            active child affiliates.
     * @param childAffiliateList The list to be populated with the active child
     *            affiliates.
     *
     * @AIGeneratedComment.
     */
    public void getAllActiveChildAffiliates(Long parentAffiliateIndex, List<Affiliates> childAffiliateList)
    {
        logger.debug("parentRole is ------------------------------------" + parentAffiliateIndex);
        try
        {
            List<AffiliateHierarchy> parentAffiliateList = affiliateHierarchyPersistence.findByParentAffiliateIndex(parentAffiliateIndex,
                    CompanyThreadLocal.getCompanyId());
            for (AffiliateHierarchy affiliate : parentAffiliateList)
            {
                Affiliates aff = AffiliatesLocalServiceUtil.getAffiliates(affiliate.getAffiliateIndex());
                if (aff.getAccountStatus() == 0)
                {
                    childAffiliateList.add(aff);
                }
            }
        }
        catch (PortalException | SystemException e)
        {
            logger.debug("Exception ------------------------------------" + e.getMessage());
        }
    }


    /**
     * Populates a list with all active child affiliates for a given parent affiliate
     * index and partner type. This method looks for child affiliates that are active and
     * match the specified partner type.
     *
     * @param parentAffiliateIndex The index of the parent affiliate for which to find
     *            active child affiliates.
     * @param childAffiliateList The list to be populated with the active child
     *            affiliates.
     * @param partnerType The specific partner type to filter the child affiliates.
     *
     * @AIGeneratedComment.
     */
    public void getAllActiveChildAffiliates(Long parentAffiliateIndex, List<Affiliates> childAffiliateList, int partnerType)
    {
        logger.debug("parentRole is ------------------------------------" + parentAffiliateIndex);
        try
        {
            List<AffiliateHierarchy> parentAffiliateList = affiliateHierarchyPersistence.findByParentAffiliateIndex(parentAffiliateIndex,
                    CompanyThreadLocal.getCompanyId());
            for (AffiliateHierarchy affiliate : parentAffiliateList)
            {
                Affiliates aff = AffiliatesLocalServiceUtil.getAffiliates(affiliate.getAffiliateIndex());
                if (aff.getAccountStatus() == 0 && aff.getPartnerType() == partnerType)
                {
                    childAffiliateList.add(aff);
                }
            }
        }
        catch (PortalException | SystemException e)
        {
            logger.debug("Exception ------------------------------------" + e.getMessage());
        }
    }


    /**
     * Retrieves a list of all parent affiliate IDs in the hierarchy for the given
     * affiliate index. The method recursively explores the affiliate hierarchy upwards
     * and accumulates the parent IDs.
     *
     * @param affiliateIndex The index of the affiliate for which to find the parent
     *            hierarchy.
     * @param parents The list to accumulate the parent IDs into.
     * @return A list of parent affiliate IDs.
     *
     * @AIGeneratedComment.
     */
    public List<Long> getAllParentHierarchyOfAffiliate(Long affiliateIndex, List<Long> parents)
    {
        try
        {
            AffiliateHierarchy affiliateHierarchy = getAffiliateHierarchy(affiliateIndex);
            if (affiliateHierarchy.getParentAffiliateIndex() == 1)
            {
            }
            else
            {
                parents.add(affiliateHierarchy.getParentAffiliateIndex());
                getAllParentHierarchyOfAffiliate(affiliateHierarchy.getParentAffiliateIndex(), parents);
            }
        }
        catch (PortalException | SystemException e)
        {
            logger.debug("Exception ------------------------------------" + e.getMessage());
        }
        logger.debug("parents of passed affilaite " + parents);
        return parents;
    }
}
