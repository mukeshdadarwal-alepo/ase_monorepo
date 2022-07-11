package com.alepo.se.batchjob.service.http;



import com.alepo.se.batchjob.model.BatchImportLogs;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;


import java.util.Date;
import java.util.List;


/**
 * <a href="BatchImportLogsJSONSerializer.java.html"><b><i>View Source</i></b></a>
 *
 * <p>
 * ServiceBuilder generated this class. Modifications in this class will be
 * overwritten the next time is generated.
 * </p>
 *
 * <p>
 * This class is used by
 * <code>com.alepo.product.ase.service.http.BatchImportLogsServiceJSON</code>
 * to translate objects.
 * </p>
 *
 * @author Brian Wing Shun Chan
 *
 * @see com.alepo.product.ase.service.http.BatchImportLogsServiceJSON
 *
 */
public class BatchImportLogsJSONSerializer {
    public static JSONObject toJSONObject(BatchImportLogs model) {
        JSONObject jsonObj = JSONFactoryUtil.createJSONObject();

        jsonObj.put("batchImportLogIndex",
            String.valueOf(model.getBatchImportLogIndex()));
        jsonObj.put("identifier", String.valueOf(model.getIdentifier()));
        jsonObj.put("numOfThreads", String.valueOf(model.getNumOfThreads()));
        jsonObj.put("status", String.valueOf(model.getStatus()));
        jsonObj.put("importInfo", String.valueOf(model.getImportInfo()));

        Date importDate = model.getImportDate();

        String importDateJSON = StringPool.BLANK;

        if (importDate != null) {
            importDateJSON = String.valueOf(importDate.getTime());
        }

        jsonObj.put("importDate", importDateJSON);
        jsonObj.put("importedBy", String.valueOf(model.getImportedBy()));
        jsonObj.put("importFileName", String.valueOf(model.getImportFileName()));

        return jsonObj;
    }

    public static JSONArray toJSONArray(
            com.alepo.se.batchjob.model.BatchImportLogs[] models) {
        JSONArray jsonArray = JSONFactoryUtil.createJSONArray();

        for (BatchImportLogs model : models) {
            jsonArray.put(toJSONObject(model));
        }

        return jsonArray;
    }

    public static JSONArray toJSONArray(
            com.alepo.se.batchjob.model.BatchImportLogs[][] models) {
        JSONArray jsonArray = JSONFactoryUtil.createJSONArray();

        for (BatchImportLogs[] model : models) {
            jsonArray.put(toJSONArray(model));
        }

        return jsonArray;
    }

    public static JSONArray toJSONArray(
        List<com.alepo.se.batchjob.model.BatchImportLogs> models) {
        JSONArray jsonArray = JSONFactoryUtil.createJSONArray();

        for (BatchImportLogs model : models) {
            jsonArray.put(toJSONObject(model));
        }

        return jsonArray;
    }
}
