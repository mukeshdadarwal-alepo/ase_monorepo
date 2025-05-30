package com.alepo.se.batchjob.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.GenericEntityRequest;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;


/**
 * Handles the import of entities into the system. The ImportEntityProcessor extends the
 * GenericEntityRequest class to provide specialized functionality for importing entities
 * based on configuration parameters.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ImportEntityProcessor extends GenericEntityRequest
{

    private static Log log = LogFactoryUtil.getLog(ImportEntityProcessor.class);


    /**
     * Constructs a new ImportEntityProcessor with the specified configuration parameter.
     * This constructor initializes the processor with necessary configurations to handle
     * entity import.
     *
     * @param configurationParam The configuration parameter required to set up the
     *            processor.
     * @throws AlepoCustomException If there is an error during the initialization of the
     *             processor.
     *
     * @AIGeneratedComment.
     */
    public ImportEntityProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam);
    }


    /**
     * Processes the incoming request encapsulated by the DelegateContext. This method is
     * responsible for handling the request and returning an appropriate DelegateResponse.
     *
     * @param ctx The DelegateContext containing information about the request to be
     *            processed.
     * @return A DelegateResponse object representing the outcome of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        /**
         * Creates a new HashMap to store index mappings for various entities.
         *
         * @AIGeneratedComment.
         */
        Map<String, List<IndexMapper>> indexMapperFactory = new HashMap<String, List<IndexMapper>>();
        DelegateResponse delegateResponse = new DelegateResponse();
        try
        {
            JSONObject jObject = JSONFactoryUtil.createJSONObject(ctx.getValue("importObject").toString());
            Map<String, Object> Params = ctx.getKeyparamMap();
            String entityClass = Params.get("ENTITY").toString();
            String entity = ((String) entityClass).substring(((String) entityClass).lastIndexOf(".") + 1);
            if (!entity.equals(jObject.getString("entity")))
            {
                delegateResponse.setStatusKey("import", "MismatchData", "0");
                return delegateResponse;
            }
            try
            {
                List<ManyToMany> manyToManyList = new ArrayList<ManyToMany>();
                JSONArray manyTomanyObjects = jObject.getJSONArray("ManytoMany");
                if (manyTomanyObjects != null)
                {
                    for (int i = 0; i < manyTomanyObjects.length(); i++)
                    {
                        JSONObject mToMJsonObject = manyTomanyObjects.getJSONObject(i);
                        ManyToMany manyToMany = new ManyToMany(mToMJsonObject);
                        manyToManyList.add(manyToMany);
                    }
                }
                JSONArray array = jObject.getJSONArray("Others");
                if (array != null)
                {
                    for (int i = 0; i < array.length(); i++)
                    {
                        delegateResponse = importData(array.getJSONObject(i), manyToManyList, indexMapperFactory);
                    }
                }
                delegateResponse = importData(jObject, manyToManyList, indexMapperFactory);
                for (ManyToMany manyToMany : manyToManyList)
                {
                    log.debug("entity: " + manyToMany.getEntity() + ", jsonArray: " + manyToMany.getJsonArray());
                    if (manyToMany.getJSONArray().length() == 0)
                    {
                        return delegateResponse;
                    }
                    JSONObject object = JSONFactoryUtil.createJSONObject();
                    object.put("entity", manyToMany.getEntity());
                    object.put("uploadValues", manyToMany.getJsonArray());
                    delegateResponse = importData(object, new ArrayList<ManyToMany>(), indexMapperFactory);
                }
            }
            catch (AlepoCustomException e)
            {
                log.error("Error occurred: " + e.getMessage());
            }
            catch (ClassNotFoundException e)
            {
                log.error("Error occurred: " + e.getMessage());
            }
            return delegateResponse;
        }
        catch (JSONException e)
        {
            log.error("Error occurred: " + e.getMessage());
        }
        return null;
    }


    /**
     * Imports data from the given JSON object into the system, processing many-to-many
     * relationships and updating index mappings as necessary.
     *
     * @param Jobj The JSON object containing data to be imported.
     * @param manyToManyList A list of many-to-many relationships to be processed during
     *            import.
     * @param indexMapperFactory A map of index mappings to be updated with new entries
     *            during the import.
     * @return A DelegateResponse object indicating the result of the import operation.
     *
     * @AIGeneratedComment.
     */
    public DelegateResponse importData(JSONObject Jobj, List<ManyToMany> manyToManyList, Map<String, List<IndexMapper>> indexMapperFactory)
            throws AlepoCustomException, ClassNotFoundException
    {
        JSONObject uploadValue = null;
        DelegateContext context = new DelegateContext();
        String entity = Jobj.getString("entity");
        JSONArray uploadValues = Jobj.getJSONArray("uploadValues");
        DelegateResponse delegateResponse = new DelegateResponse();
        /**
         * Initializes a new ArrayList to hold strings.
         *
         * @AIGeneratedComment.
         */
        List<String> sList = new ArrayList<String>();
        for (int i = 0; i < uploadValues.length(); i++)
        {
            uploadValue = uploadValues.getJSONObject(i);
            JSONArray depEntitiesParent = uploadValue.getJSONArray("fk_parent");
            String[] parentKeys = uploadValue.getString("foreignKeys").split(",");
            String[] parentValues = new String[parentKeys.length];
            if (depEntitiesParent != null)
            {
                for (int f = 0; f < depEntitiesParent.length(); f++)
                {
                    JSONObject depObj = depEntitiesParent.getJSONObject(f);
                    delegateResponse = importData(depObj, manyToManyList, indexMapperFactory);
                    parentValues[f] = delegateResponse.getKeyparamMap().get(getIndexName(depObj.getString("entity"))).toString();
                    for (int k = 0; k < parentKeys.length; k++)
                    {
                        String[] entityKeyArray = parentKeys[k].split("\\.");
                        if (entityKeyArray[0].equals((depObj.getString("entity"))))
                        {
                            context.getKeyparamMap().put(entityKeyArray[1], parentValues[f].toString());
                        }
                    }
                }
            }
            Iterator<String> iterator = uploadValue.keys();
            while (iterator.hasNext())
            {
                String key = iterator.next();
                String value = uploadValue.getString(key);
                if (!key.equals("fk_parent") && !key.equals("fk_child") && !key.equals("foreignKeys"))
                {
                    context.getKeyparamMap().put(key, value);
                }
            }
            String alreadyAddedIndex = getIndexIfAlreadyAdded(indexMapperFactory, entity, uploadValue);
            String addedIndexValue = "";
            if (StringUtils.isEmpty(alreadyAddedIndex))
            {
                if (entity.equals("RatePlan") || entity.equals("RatePlanPeriod"))
                {
                    ImportExportHook ratePlanHook = null;
                    try
                    {
                        // TODO:CRM - fix dynamic class loading
                        ratePlanHook = (ImportExportHook) Class.forName("com.alepo.delegate.processor.base.RatePlanHook").newInstance();
                        delegateResponse = ratePlanHook.convert(context, entity);
                        addedIndexValue = UIHelper.getJSONObject(delegateResponse.getKeyparamMap().get("entity")).getString(getIndexName(entity));
                    }
                    catch (Exception e)
                    {
                        log.error(e);
                    }
                }
                else
                {
                    delegateResponse = addEntityData(context, Class.forName("com.alepo.product.ase.model." + entity), true);
                    addedIndexValue = UIHelper.getJSONObject(context.getValue("entity")).getString(getIndexName(entity));
                }
                addToFactory(indexMapperFactory, entity, uploadValue, addedIndexValue);
            }
            else
            {
                addedIndexValue = alreadyAddedIndex;
            }
            processManyToMany(entity, getIndexName(entity), addedIndexValue, manyToManyList);
            sList.add(addedIndexValue);
            JSONArray depEntitiesChild = uploadValue.getJSONArray("fk_child");
            if (depEntitiesChild != null)
            {
                for (int f = 0; f < depEntitiesChild.length(); f++)
                {
                    JSONObject depObj = depEntitiesChild.getJSONObject(f);
                    JSONArray uploadObjects = depObj.getJSONArray("uploadValues");
                    for (int k = 0; k < uploadObjects.length(); k++)
                    {
                        JSONObject uploadObject = uploadObjects.getJSONObject(k);
                        String[] foreignKeys = uploadObject.getString("foreignKeys").split(",");
                        for (int g = 0; g < foreignKeys.length; g++)
                        {
                            if (foreignKeys[g].split("\\.")[0].equals(entity))
                            {
                                uploadObject.put(foreignKeys[g].split("\\.")[1], addedIndexValue);
                            }
                        }
                    }
                    delegateResponse = importData(depObj, manyToManyList, indexMapperFactory);
                }
            }
        }
        delegateResponse.getKeyparamMap().put(getIndexName(entity), StringUtils.join(sList, ','));
        return delegateResponse;
    }


    /**
     * Checks if an index for a given entity is already added to the indexMapperFactory.
     * If so, returns the index; otherwise, returns null.
     *
     * @param indexMapperFactory The factory containing index mappings.
     * @param entity The entity to check for an existing index.
     * @param jsonObject The JSON object that may contain the index information.
     * @return The existing index for the entity if present, otherwise null.
     *
     * @AIGeneratedComment.
     */
    private String getIndexIfAlreadyAdded(Map<String, List<IndexMapper>> indexMapperFactory, String entity, JSONObject jsonObject)
    {
        if (!indexMapperFactory.containsKey(entity))
        {
            return null;
        }
        List<IndexMapper> list = indexMapperFactory.get(entity);
        if (list != null)
        {
            for (IndexMapper indexMapper : list)
            {
                if (indexMapper.getJsonObject() != null && indexMapper.getJsonObject().toString().equals(jsonObject.toString()))
                {
                    return indexMapper.getIndex();
                }
            }
        }
        return null;
    }


    /**
     * Adds an index mapping for a given entity to the indexMapperFactory. The mapping is
     * constructed from the provided jsonObject and index.
     *
     * @param indexMapperFactory The factory holding index mappings for various entities.
     * @param entity The entity for which the index mapping is to be added.
     * @param jsonObject The JSON object containing the index data.
     * @param index The index identifier to be used in the mapping.
     *
     * @AIGeneratedComment.
     */
    private void addToFactory(Map<String, List<IndexMapper>> indexMapperFactory, String entity, JSONObject jsonObject, String index)
    {
        if (!indexMapperFactory.containsKey(entity))
        {
            List<IndexMapper> list = new ArrayList<IndexMapper>();
            indexMapperFactory.put(entity, list);
        }
        List<IndexMapper> list = indexMapperFactory.get(entity);
        IndexMapper mapper = new IndexMapper();
        mapper.setIndex(index);
        mapper.setJsonObject(jsonObject);
        list.add(mapper);
    }


    /**
     * Processes many-to-many relationships for the given entity by updating the
     * manyToManyList with the provided keyName and value pairs.
     *
     * @param entity The entity involved in the many-to-many relationship.
     * @param keyName The key name representing the relationship.
     * @param value The value associated with the key in the relationship.
     * @param manyToManyList The list of ManyToMany objects to be updated with the
     *            relationship data.
     *
     * @AIGeneratedComment.
     */
    protected void processManyToMany(String entity, String keyName, String value, List<ManyToMany> manyToManyList)
    {
        for (ManyToMany manyToMany : manyToManyList)
        {
            if (manyToMany.getDependentEntities().contains(entity) && manyToMany.getDependentkeys().contains(keyName))
            {
                manyToMany.add(keyName, value);
            }
        }
    }


    /**
     * Retrieves the index name for the given entity from a predefined mapping.
     *
     * @param entity The entity for which the index name is to be retrieved.
     * @return The index name associated with the given entity.
     *
     * @AIGeneratedComment.
     */
    protected String getIndexName(String entity)
    {
        if (entity.endsWith("ies"))
        {
            return entity.substring(0, entity.length() - 3) + "yIndex";
        }
        else if (entity.charAt(entity.length() - 1) == 's')
        {
            return entity.substring(0, entity.length() - 1) + "Index";
        }
        return entity + "Index";
    }
}
