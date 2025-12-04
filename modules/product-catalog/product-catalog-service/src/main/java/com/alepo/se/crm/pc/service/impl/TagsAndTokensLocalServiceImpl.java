package com.alepo.se.crm.pc.service.impl;

import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.pc.exception.NoSuchTagsAndTokensException;
import com.alepo.se.crm.pc.model.TagsAndTokens;
import com.alepo.se.crm.pc.service.TagsAndTokensLocalServiceUtil;
import com.alepo.se.crm.pc.service.base.TagsAndTokensLocalServiceBaseImpl;
import com.alepo.se.crm.pc.service.persistence.TagsAndTokensPK;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * Provides a local service implementation for managing tags and tokens. This class offers
 * methods to add, retrieve, and delete tags and tokens associated with various entities.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.TagsAndTokens", service = AopService.class)
public class TagsAndTokensLocalServiceImpl extends TagsAndTokensLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.pc.service.TagsAndTokensLocalService</code> via injection or
     * a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.pc.service.TagsAndTokensLocalServiceUtil</code>.
     */

    /**
     * Deletes tags associated with a given entity and entityIndex. This method can throw
     * a SystemException if there is an error during the deletion process.
     *
     * @param enitity The class of the entity from which tags will be deleted.
     * @param entityIndex The index of the entity whose tags are to be deleted.
     * @throws SystemException If a system-level error occurs during tag deletion.
     *
     * @AIGeneratedComment.
     */
    public void deleteTags(Class<?> enitity, long entityIndex) throws SystemException
    {
        List<TagsAndTokens> tags = getTagsAndTokens(entityIndex, enitity);
        if (tags.size() > 0)
        {
            for (TagsAndTokens tag : tags)
            {
                super.deleteTagsAndTokens(tag);
            }
        }
    }


    /**
     * Retrieves the tag associated with a specific entity and entityIndex. This method
     * can throw a SystemException if an error occurs during the retrieval.
     *
     * @param entityIndex The index of the entity whose tag is to be retrieved.
     * @param entity The class of the entity for which the tag is to be retrieved.
     * @return The tag as a String, or null if not found.
     * @throws SystemException If a system-level error occurs during retrieval.
     *
     * @AIGeneratedComment.
     */
    public String getTag(long entityIndex, Class<?> entity) throws SystemException
    {
        String tags = "";
        List<TagsAndTokens> list = getTagsAndTokens(entityIndex, entity);
        /**
         * Initializes an ArrayList to store tag strings.
         *
         * @AIGeneratedComment.
         */
        List<String> listTag = new ArrayList<String>();
        for (TagsAndTokens tagAndToken : list)
        {
            tags = tagAndToken.getTagToken();
            listTag.add(tags);
        }
        return StringUtils.join(listTag.toArray(), ",");
    }


    /**
     * Retrieves a list of TagsAndTokens for a given entity identified by entityIndex.
     * This method may throw a SystemException if there is an error during the retrieval
     * process.
     *
     * @param entityIndex The index that identifies the entity.
     * @param entity The class of the entity for which to retrieve TagsAndTokens.
     * @return A list of TagsAndTokens associated with the specified entity.
     * @throws SystemException If a system-level error occurs during retrieval.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings("unchecked")
    public List<TagsAndTokens> getTagsAndTokens(long entityIndex, Class<?> entity) throws SystemException
    {
        DynamicQuery queryToFatchTags = TagsAndTokensLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("primaryKey.entityIndex").eq(entityIndex))
                .add(PropertyFactoryUtil.forName("primaryKey.entity").eq(entity.getName())).add(PropertyFactoryUtil.forName("type").eq(0));
        return (List) TagsAndTokensLocalServiceUtil.dynamicQuery(queryToFatchTags);
    }


    /**
     * Fetches a list of TagsAndTokens objects associated with the plan specified by
     * planIndex. This method may throw a SystemException or NoSuchTagsAndTokensException
     * if the plan is not found or another issue occurs.
     *
     * @param planIndex The index of the plan for which to retrieve the TagsAndTokens
     *            objects.
     * @return A list of TagsAndTokens objects related to the specified plan.
     * @throws SystemException If a system-level error occurs during retrieval.
     * @throws NoSuchTagsAndTokensException If no TagsAndTokens are found for the
     *             specified plan index.
     *
     * @AIGeneratedComment.
     */
    public List<TagsAndTokens> getTagsAndTokensListByPlan(long planIndex) throws SystemException, NoSuchTagsAndTokensException
    {
        return (List<TagsAndTokens>) this.tagsAndTokensPersistence.findByTagsAndTokensByPlan(planIndex, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Adds tags and tokens to the entity specified by the entityIndex. This method may
     * throw a SystemException if there is a problem adding the tags and tokens.
     *
     * @param entityIndex The index identifying the entity to which tags and tokens will
     *            be added.
     * @param entity The class of the entity that will receive the tags and tokens.
     * @param tags The string containing the tags and tokens to be added.
     * @throws SystemException If a system-level error occurs during the addition process.
     *
     * @AIGeneratedComment.
     */
    public void addTagsAndTokens(long entityIndex, Class<?> entity, String tags) throws SystemException
    {
        if (!StringUtils.isEmpty(tags))
        {
            String[] tags1 = tags.split(",");
            for (String tag : tags1)
            {
                TagsAndTokensPK tagsAndTokensPK = new TagsAndTokensPK();
                TagsAndTokens tagAndTokens = TagsAndTokensLocalServiceUtil.createTagsAndTokens(tagsAndTokensPK);
                tagAndTokens.setEntityIndex(entityIndex);
                tagAndTokens.setEntity(entity.getName());
                tagAndTokens.setType(0);
                tagAndTokens.setTagToken(tag);
                TagsAndTokensLocalServiceUtil.addTagsAndTokens(tagAndTokens);
            }
        }
    }


    /**
     * Retrieves a list of service tags and tokens associated with the specified plan
     * name. This method may throw a SystemException if there is an issue during the
     * retrieval process.
     *
     * @param planName The name of the plan for which to retrieve tags and tokens.
     * @return A list of strings representing the service tags and tokens.
     * @throws SystemException If a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    public List<String> getServiceTagsAndTokensListByPlan(String planName) throws SystemException
    {
        /**
         * Initializes an empty ArrayList to hold tokens.
         *
         * @AIGeneratedComment.
         */
        //
        List<String> tokenList = new ArrayList<>();
        //
        /**
         * Initializes an empty HashMap to store filter clauses for queries.
         *
         * @AIGeneratedComment.
         */
        String sqlRoleQuery = SqlQueriesUtil.getInstance().getQuery("PLANS.SERVICETOKENS");
        Map<String, Object> filterClause = new HashMap<>();
        filterClause.put("planName", planName);
        tokenList = (List) CustomQueryLocalServiceUtil.queryResultSet(sqlRoleQuery, null, null, filterClause);
        return tokenList;
    }


    public boolean isTagAndTokenExists(String entity, long entityIndex, String tagToken)
    {
        TagsAndTokens tagsAndToken = this.tagsAndTokensPersistence.fetchByEntityAndEntityIndexAndTagName(entity, entityIndex, tagToken,
                CompanyThreadLocal.getCompanyId());
        return tagsAndToken != null;
    }
}
