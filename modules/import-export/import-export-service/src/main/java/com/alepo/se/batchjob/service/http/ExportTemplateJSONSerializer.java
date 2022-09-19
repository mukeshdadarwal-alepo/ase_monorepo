package com.alepo.se.batchjob.service.http;




import com.alepo.se.batchjob.model.ExportTemplate;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;


import java.util.Date;
import java.util.List;


/**
 * <a href="ExportTemplateJSONSerializer.java.html"><b><i>View Source</i></b></a>
 *
 * <p>
 * ServiceBuilder generated this class. Modifications in this class will be
 * overwritten the next time is generated.
 * </p>
 *
 * <p>
 * This class is used by
 * <code>com.alepo.product.ase.service.http.ExportTemplateServiceJSON</code>
 * to translate objects.
 * </p>
 *
 * @author Brian Wing Shun Chan
 *
 * @see com.alepo.product.ase.service.http.ExportTemplateServiceJSON
 *
 */
public class ExportTemplateJSONSerializer {
    public static JSONObject toJSONObject(ExportTemplate model) {
        JSONObject jsonObj = JSONFactoryUtil.createJSONObject();

        jsonObj.put("templateIndex", String.valueOf(model.getTemplateIndex()));
        jsonObj.put("templateName", String.valueOf(model.getTemplateName()));
        jsonObj.put("templateDescription",
            String.valueOf(model.getTemplateDescription()));
        jsonObj.put("createdBy", String.valueOf(model.getCreatedBy()));
        jsonObj.put("lastUpdatedBy", String.valueOf(model.getLastUpdatedBy()));

        Date lastUpdatedOn = model.getLastUpdatedOn();

        String lastUpdatedOnJSON = StringPool.BLANK;

        if (lastUpdatedOn != null) {
            lastUpdatedOnJSON = String.valueOf(lastUpdatedOn.getTime());
        }

        jsonObj.put("lastUpdatedOn", lastUpdatedOnJSON);
        jsonObj.put("tplTables", String.valueOf(model.getTplTables()));
        jsonObj.put("selectedFields", String.valueOf(model.getSelectedFields()));
        jsonObj.put("whereClause", String.valueOf(model.getWhereClause()));

        return jsonObj;
    }

    public static JSONArray toJSONArray(
            com.alepo.se.batchjob.model.ExportTemplate[] models) {
        JSONArray jsonArray = JSONFactoryUtil.createJSONArray();

        for (ExportTemplate model : models) {
            jsonArray.put(toJSONObject(model));
        }

        return jsonArray;
    }

    public static JSONArray toJSONArray(
            com.alepo.se.batchjob.model.ExportTemplate[][] models) {
        JSONArray jsonArray = JSONFactoryUtil.createJSONArray();

        for (ExportTemplate[] model : models) {
            jsonArray.put(toJSONArray(model));
        }

        return jsonArray;
    }

    public static JSONArray toJSONArray(
        List<com.alepo.se.batchjob.model.ExportTemplate> models) {
        JSONArray jsonArray = JSONFactoryUtil.createJSONArray();

        for (ExportTemplate model : models) {
            jsonArray.put(toJSONObject(model));
        }

        return jsonArray;
    }
}
