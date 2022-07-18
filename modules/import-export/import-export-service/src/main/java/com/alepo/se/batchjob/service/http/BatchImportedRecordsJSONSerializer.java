package com.alepo.se.batchjob.service.http;



import com.alepo.se.batchjob.model.BatchImportedRecords;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;

import java.util.List;


/**
 * <a href="BatchImportedRecordsJSONSerializer.java.html"><b><i>View Source</i></b></a>
 *
 * <p>
 * ServiceBuilder generated this class. Modifications in this class will be
 * overwritten the next time is generated.
 * </p>
 *
 * <p>
 * This class is used by
 * <code>com.alepo.product.ase.service.http.BatchImportedRecordsServiceJSON</code>
 * to translate objects.
 * </p>
 *
 * @author Brian Wing Shun Chan
 *
 * @see com.alepo.product.ase.service.http.BatchImportedRecordsServiceJSON
 *
 */
public class BatchImportedRecordsJSONSerializer {
    public static JSONObject toJSONObject(BatchImportedRecords model) {
        JSONObject jsonObj = JSONFactoryUtil.createJSONObject();

        jsonObj.put("recordIndex", String.valueOf(model.getRecordIndex()));
        jsonObj.put("batchImportLogIndex",
            String.valueOf(model.getBatchImportLogIndex()));
        jsonObj.put("errorCode", String.valueOf(model.getErrorCode()));
        jsonObj.put("errorMessage", String.valueOf(model.getErrorMessage()));
        jsonObj.put("recordData", String.valueOf(model.getRecordData()));

        return jsonObj;
    }

    public static JSONArray toJSONArray(
            com.alepo.se.batchjob.model.BatchImportedRecords[] models) {
        JSONArray jsonArray = JSONFactoryUtil.createJSONArray();

        for (BatchImportedRecords model : models) {
            jsonArray.put(toJSONObject(model));
        }

        return jsonArray;
    }

    public static JSONArray toJSONArray(
            com.alepo.se.batchjob.model.BatchImportedRecords[][] models) {
        JSONArray jsonArray = JSONFactoryUtil.createJSONArray();

        for (BatchImportedRecords[] model : models) {
            jsonArray.put(toJSONArray(model));
        }

        return jsonArray;
    }

    public static JSONArray toJSONArray(
        List<com.alepo.se.batchjob.model.BatchImportedRecords> models) {
        JSONArray jsonArray = JSONFactoryUtil.createJSONArray();

        for (BatchImportedRecords model : models) {
            jsonArray.put(toJSONObject(model));
        }

        return jsonArray;
    }
}
