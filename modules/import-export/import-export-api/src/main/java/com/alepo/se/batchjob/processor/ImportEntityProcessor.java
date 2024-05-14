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


public class ImportEntityProcessor extends GenericEntityRequest
{

    private static Log log = LogFactoryUtil.getLog(ImportEntityProcessor.class);


    public ImportEntityProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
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
                e.printStackTrace();
            }
            catch (ClassNotFoundException e)
            {
                e.printStackTrace();
            }
            return delegateResponse;
        }
        catch (JSONException e)
        {
            e.printStackTrace();
        }
        return null;
    }


    public DelegateResponse importData(JSONObject Jobj, List<ManyToMany> manyToManyList, Map<String, List<IndexMapper>> indexMapperFactory)
            throws AlepoCustomException, ClassNotFoundException
    {
        JSONObject uploadValue = null;
        DelegateContext context = new DelegateContext();
        String entity = Jobj.getString("entity");
        JSONArray uploadValues = Jobj.getJSONArray("uploadValues");
        DelegateResponse delegateResponse = new DelegateResponse();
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
            /**
             * creates a map with all the values to be added for the entity
             */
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
            /**
             * If the index is already present then add the index else add the entity
             */
            if (StringUtils.isEmpty(alreadyAddedIndex))
            {
                /**
                 * Special case handling for rate plan quota limit exceeds problem
                 */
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
            /**
             *
             * Imports the value of a child entity if present and returns the index of the
             * added entity
             */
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
     * Returns NULL in case there is no index, else wise returns index of previously added
     * same entity
     * 
     * @return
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
     * Creates a in memory cache of the objects that are already added
     * 
     * @param indexMapperFactory
     * @param entity
     * @param jsonObject
     * @param index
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
