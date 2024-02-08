/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under the terms
 * of the GNU Lesser General Public License as published by the Free Software Foundation;
 * either version 2.1 of the License, or (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT ANY
 * WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 * PARTICULAR PURPOSE. See the GNU Lesser General Public License for more details.
 */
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
 * The implementation of the affiliate hierarchy local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.reseller.service.AffiliateHierarchyLocalService</code>
 * interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see AffiliateHierarchyLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.reseller.model.AffiliateHierarchy", service = AopService.class)
public class AffiliateHierarchyLocalServiceImpl extends AffiliateHierarchyLocalServiceBaseImpl
{

    private static Log logger = LogFactoryUtil.getLog(AffiliateHierarchyLocalServiceImpl.class);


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
     * Updates RootParent affiliate for all children.
     * 
     * @param affiliateHierarchy
     * @throws Exception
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


    public boolean hasChild(Long affiliateIndex) throws SystemException, PortalException
    {
        return getImmediateChildAffiliate(affiliateIndex).size() == 0 ? false : true;
    }


    public List<AffiliateHierarchy> getImmediateChildAffiliate(Long affiliateIndex)
    {
        List<AffiliateHierarchy> list = new ArrayList<>();
        try
        {
            list = affiliateHierarchyPersistence.findByParentAffiliateIndex(affiliateIndex);
        }
        catch (SystemException e)
        {
            throw new AlepoRollBackException(ResellerErrorCode.KEY_FAILED_TO_GET_CHILD_AFFILIATE);
        }
        return list;
    }


    public String getChildHierarchyData(Long affiliateIndex) throws AlepoRollBackException
    {
        try
        {
            List<String> hierarchyDataList = new ArrayList<String>();
            if (affiliateIndex <= 0)
            {
                List<AffiliateHierarchy> rootAffiliate = affiliateHierarchyPersistence.findByIsRoot(true);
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


    public void getChildAffiliate(Long parentAffiliateIndex, Set<Long> childAffiliateSet) throws SystemException
    {
        logger.debug("parentRole is ------------------------------------" + parentAffiliateIndex);
        List<AffiliateHierarchy> parentAffiliateList = affiliateHierarchyPersistence.findByParentAffiliateIndex(parentAffiliateIndex);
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


    /*
     * provided all the children of the parent Affiliate. (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.AffiliateHierarchyLocalService#
     * getChildAffiliate(java.lang.Long, java.util.List)
     */
    public void getChildAffiliate(Long parentAffiliateIndex, List<AffiliateHierarchy> childAffiliateList) throws SystemException
    {
        getChildAffiliate(parentAffiliateIndex, childAffiliateList, 0);
    }


    public void getChildAffiliate(Long parentAffiliateIndex, List<AffiliateHierarchy> childAffiliateList, long numberOfAllowedChild)
            throws SystemException
    {
        logger.debug("parentRole is ------------------------------------" + parentAffiliateIndex);
        List<AffiliateHierarchy> parentAffiliateList = affiliateHierarchyPersistence.findByParentAffiliateIndex(parentAffiliateIndex);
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


    public List<AffiliateHierarchy> getAffiliateHierarchyByRootParentAndLevel(Long rootAffiliateIndex, int level)
    {
        List<AffiliateHierarchy> affiliateList = new ArrayList<>();
        try
        {
            affiliateList = affiliateHierarchyPersistence.findByRootParentAndLevel(rootAffiliateIndex, level);
        }
        catch (SystemException e)
        {
            logger.warn("Error while calling method ------------------------------------" + e.getMessage());
        }
        return affiliateList;
    }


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
     * 
     * @param parentAffiliateIndex
     * @param upwardAffiliateList
     * 
     */
    public void getAllUpwardActiveAffiliates(Long parentAffiliateIndex, List<Affiliates> upwardAffiliateList)
    {
        logger.debug("parentAffiliateIndex is ------------------------------------" + parentAffiliateIndex);
        boolean isRootNotReached = true;
        try
        {
            while (isRootNotReached)
            {
                List<AffiliateHierarchy> parentAffiliateList = affiliateHierarchyPersistence.findByParentAffiliateIndex(parentAffiliateIndex);
                for (AffiliateHierarchy affiliate : parentAffiliateList)
                {
                    Affiliates aff = AffiliatesLocalServiceUtil.getAffiliates(affiliate.getAffiliateIndex());
                    if (aff.getAccountStatus() == 0)
                    {
                        upwardAffiliateList.add(aff);
                    }
                }
                AffiliateHierarchy affiliateHierarchy = AffiliateHierarchyLocalServiceUtil.getAffiliateHierarchy(parentAffiliateIndex);
                if (affiliateHierarchy.getIsRoot())
                {
                    isRootNotReached = false;
                }
                parentAffiliateIndex = affiliateHierarchy.getParentAffiliateIndex();
            }
        }
        catch (PortalException | SystemException e)
        {
            logger.debug("Exception ------------------------------------" + e.getMessage());
        }
    }


    public List<Affiliates> getUpwardsAffiliateHierarchy(Long affiliateIndex)
    {
        List<Affiliates> affiliateList = new ArrayList<>();
        try
        {
            AffiliateHierarchy affiliateHierarchy = AffiliateHierarchyLocalServiceUtil.getAffiliateHierarchy(affiliateIndex);
            AffiliateHierarchy affiliateParentHierarchy = AffiliateHierarchyLocalServiceUtil
                    .getAffiliateHierarchy(affiliateHierarchy.getParentAffiliateIndex());
            getAllUpwardActiveAffiliates(affiliateParentHierarchy.getParentAffiliateIndex(), affiliateList);
            /*
             * List<AffiliateHierarchy> rootAffiliate =
             * affiliateHierarchyPersistence.findByIsRoot(true); for (AffiliateHierarchy
             * affiliate : rootAffiliate) { Affiliates aff =
             * AffiliatesLocalServiceUtil.getAffiliates(affiliate.getAffiliateIndex()); if
             * (aff.getAccountStatus() == 0) { affiliateList.add(aff); } }
             */
        }
        catch (PortalException | SystemException e)
        {
            logger.warn("There are no affiliates in the hierarchy ------------------------------------" + e.getMessage());
        }
        return affiliateList;
    }


    /**
     * Fetch all records having number of child Allowed are more than zero.
     * 
     * @return
     */
    public List<AffiliateHierarchy> getAllChildByRootParent(long rootParent)
    {
        try
        {
            return affiliateHierarchyPersistence.findByRootParent(rootParent);
        }
        catch (SystemException e)
        {
            logger.warn(e.getMessage());
        }
        return null;
    }


    /**
     * Fetch all records having number of child Allowed are more than zero.
     * 
     * @return
     */
    public List<AffiliateHierarchy> getAllParentsAffiliateHierarchies()
    {
        List<AffiliateHierarchy> affiliateList = null;
        try
        {
            affiliateList = affiliateHierarchyPersistence.findByNoOfChildAllowed(0);
        }
        catch (SystemException e)
        {
            logger.info(e.getMessage());
        }
        return affiliateList;
    }


    /**
     * Fetch all active records having number of child Allowed are more than zero.
     * 
     * @return List<AffiliateHierarchy>
     * 
     */
    public List<AffiliateHierarchy> getAllActiveParentsAffiliateHierarchies()
    {
        List<AffiliateHierarchy> affiliateList = null;
        try
        {
            affiliateList = affiliateHierarchyPersistence.findByNoOfChildAllowed(0).stream().filter(affiliateHierarchichList -> {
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
     * fetches list of active affiliates hierarchy records starting from parent affiliate
     * to the end point affiliate passed
     * 
     * @param parentAffiliateIndex
     * @param childAffiliateList
     * @param endPointAffiliateIndex
     */
    public void getAllActiveChildAffiliateUptoCurrentAffiliate(Long parentAffiliateIndex, List<AffiliateHierarchy> childAffiliateList,
            Long endPointAffiliateIndex)
    {
        logger.debug("parentRole is ------------------------------------" + parentAffiliateIndex + "::" + endPointAffiliateIndex);
        try
        {
            List<AffiliateHierarchy> parentAffiliateList = affiliateHierarchyPersistence.findByParentAndChildAllowed(parentAffiliateIndex, 0);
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
     * check child affiliates with input status exists or not
     * 
     * @param parentAffiliateIndex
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
     * fetches list of child affiliates with account status
     * 
     * @param parentAffiliateIndex
     * @param accountStatus
     * @param isExistStatus
     * @param childStatesExist
     * 
     */
    public void checkChildAffiliateExistWithAccountStatus(Long parentAffiliateIndex, BooleanHolder isExistStatus, List<Integer> childStatesExist)
    {
        logger.debug("parentRole is ------------------------------------" + parentAffiliateIndex);
        try
        {
            List<AffiliateHierarchy> parentAffiliateList = affiliateHierarchyPersistence.findByParentAffiliateIndex(parentAffiliateIndex);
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
     * fetches list of active affiliates records of the given parent affiliate
     * 
     * @param parentAffiliateIndex
     * @param childAffiliateList
     * 
     */
    public void getAllActiveChildAffiliates(Long parentAffiliateIndex, List<Affiliates> childAffiliateList)
    {
        logger.debug("parentRole is ------------------------------------" + parentAffiliateIndex);
        try
        {
            List<AffiliateHierarchy> parentAffiliateList = affiliateHierarchyPersistence.findByParentAffiliateIndex(parentAffiliateIndex);
            for (AffiliateHierarchy affiliate : parentAffiliateList)
            {
                Affiliates aff = AffiliatesLocalServiceUtil.getAffiliates(affiliate.getAffiliateIndex());
                if (aff.getAccountStatus() == 0)
                {
                    childAffiliateList.add(aff);
                }
            }
            /*
             * for (AffiliateHierarchy hierarchy : parentAffiliateList) {
             * getAllActiveChildAffiliates(hierarchy.getAffiliateIndex(),
             * childAffiliateList); }
             */
        }
        catch (PortalException | SystemException e)
        {
            logger.debug("Exception ------------------------------------" + e.getMessage());
        }
    }


    /**
     * fetches list of active affiliates records of the given parent affiliate
     * 
     * @param parentAffiliateIndex
     * @param childAffiliateList
     * 
     */
    public void getAllActiveChildAffiliates(Long parentAffiliateIndex, List<Affiliates> childAffiliateList, int partnerType)
    {
        logger.debug("parentRole is ------------------------------------" + parentAffiliateIndex);
        try
        {
            List<AffiliateHierarchy> parentAffiliateList = affiliateHierarchyPersistence.findByParentAffiliateIndex(parentAffiliateIndex);
            for (AffiliateHierarchy affiliate : parentAffiliateList)
            {
                Affiliates aff = AffiliatesLocalServiceUtil.getAffiliates(affiliate.getAffiliateIndex());
                if (aff.getAccountStatus() == 0 && aff.getPartnerType() == partnerType)
                {
                    childAffiliateList.add(aff);
                }
            }
            /*
             * for (AffiliateHierarchy hierarchy : parentAffiliateList) {
             * getAllActiveChildAffiliates(hierarchy.getAffiliateIndex(),
             * childAffiliateList); }
             */
        }
        catch (PortalException | SystemException e)
        {
            logger.debug("Exception ------------------------------------" + e.getMessage());
        }
    }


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