package com.alepo.se.batchjob.service.http;



import com.alepo.se.batchjob.model.BatchImportFiles;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;

import java.util.List;


/**
 * <a href="BatchImportFilesJSONSerializer.java.html"><b><i>View Source</i></b></a>
 *
 * <p>
 * ServiceBuilder generated this class. Modifications in this class will be
 * overwritten the next time is generated.
 * </p>
 *
 * <p>
 * This class is used by
 * <code>com.alepo.product.ase.service.http.BatchImportFilesServiceJSON</code>
 * to translate objects.
 * </p>
 *
 * @author Brian Wing Shun Chan
 *
 * @see com.alepo.product.ase.service.http.BatchImportFilesServiceJSON
 *
 */
public class BatchImportFilesJSONSerializer {
    public static JSONObject toJSONObject(BatchImportFiles model) {
        JSONObject jsonObj = JSONFactoryUtil.createJSONObject();

        jsonObj.put("batchImportLogIndex",
            String.valueOf(model.getBatchImportLogIndex()));
        jsonObj.put("importFileContents",
            String.valueOf(model.getImportFileContents()));

        return jsonObj;
    }

    public static JSONArray toJSONArray(
            com.alepo.se.batchjob.model.BatchImportFiles[] models) {
        JSONArray jsonArray = JSONFactoryUtil.createJSONArray();

        for (BatchImportFiles model : models) {
            jsonArray.put(toJSONObject(model));
        }

        return jsonArray;
    }

    public static JSONArray toJSONArray(
            com.alepo.se.batchjob.model.BatchImportFiles[][] models) {
        JSONArray jsonArray = JSONFactoryUtil.createJSONArray();

        for (BatchImportFiles[] model : models) {
            jsonArray.put(toJSONArray(model));
        }

        return jsonArray;
    }

    public static JSONArray toJSONArray(
        List<com.alepo.se.batchjob.model.BatchImportFiles> models) {
        JSONArray jsonArray = JSONFactoryUtil.createJSONArray();

        for (BatchImportFiles model : models) {
            jsonArray.put(toJSONObject(model));
        }

        return jsonArray;
    }
}
