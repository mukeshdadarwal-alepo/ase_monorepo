/*
 * Alepo Copyright
 */
package com.alepo.se.notification.utils;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.processor.ajax.GenericAjaxProcessor;
import com.alepo.se.notification.processors.factory.NotificationSchedulerFactory;
import com.alepo.se.notification.processors.pojo.SchedulerRequestNotification;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.DateUtil;
import com.liferay.portal.kernel.util.ParamUtil;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

import javax.servlet.http.HttpServletRequest;

import org.json.JSONObject;

// TODO: Auto-generated Javadoc
/**
 * The class SchedulerAjaxProcessor allows Ajax scheduling using the generic
 * Ajax processor.
 */
public class SchedulerAjaxProcessor extends GenericAjaxProcessor {

	/**
	 * Instantiates a new scheduler AJAX processor.
	 * 
	 * @param request   the request
	 * @param className the class name
	 */
	public SchedulerAjaxProcessor(HttpServletRequest request, Class<?> className) {
		super(request, className);
		initializeProcessor(request, className);
	}

	/**
	 * Initializes the processor.
	 * 
	 * @param request   the request
	 * @param className the class name
	 */
	private void initializeProcessor(HttpServletRequest request, Class<?> className) {
		logger = LogFactoryUtil.getLog(this.getClass());
		request_ = request;
		try {
			modelClass_ = className;
			Map<String, Method> methods = new TreeMap<String, Method>(String.CASE_INSENSITIVE_ORDER);
			Method[] mth = className.getDeclaredMethods();
			for (int i = 0; i < mth.length; i++) {
				if (mth[i].getName().startsWith("get")) {
					String columnName = mth[i].getName().replace("get", "").toUpperCase();
					methods.put(columnName, mth[i]);
				}
			}
			methodMap_ = methods;
			String sColumnList = request_.getParameter("sColumns");
			logger.debug("sCoumns=" + sColumns_);
			sColumns_ = Arrays.asList(sColumnList.split(","));
		} catch (Exception e) {
			logger.fatal(e.getMessage());
			logger.debug(e);
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.alepo.util.tools.ajax.AjaxProcessor#processRequest()
	 */
	@Override
	public JSONObject processRequest() {
		JSONObject result = new JSONObject();
		try {
			List<SchedulerRequestNotification> items = new ArrayList<>();
			String aValues = ParamUtil.getString(request_, "sSearch");
			List<String> searchValues = Arrays.asList(aValues.split(","));
			if (aValues.equals("")) {
				searchValues = new ArrayList<String>();
			}
			List<SchedulerRequestNotification> scheduledEvents = NotificationSchedulerFactory.getInstance()
					.getScheduledEvents();
			if (searchValues == null
					|| searchValues.size() == 0 && !ParamUtil.getBoolean(request_, "DISPLAY_ALL", true)) {
				items.addAll(scheduledEvents);
				logger.info("Advanced Search Not Required.. Returning");
			} else {
				for (SchedulerRequestNotification sReq : scheduledEvents) {
					Object obj = sReq;
					Iterator<String> keys = methodMap_.keySet().iterator();
					boolean add = false;
					while (keys.hasNext()) {
						String columnName = keys.next();
						String entityAttr = getColumnName(columnName);
						Object value = null;
						Method getMethod = methodMap_.get(entityAttr);
						value = getMethod.invoke(obj);
						if (!searchValues.isEmpty()) {
							if (value != null && searchValues.contains(String.valueOf(value))) {
								add = true;
								break;
							}
							if (add) {
								break;
							}
						} else {
							add = true;
							break;
						}
					}
					if (add) {
						items.add(sReq);
					}
				}
			}
			result.put("aaData", getJSONOArray(sColumns_, items));
			result.put("iTotalRecords", items.size());
			result.put("iTotalDisplayRecords", items.size());
			result.put("sEcho", ParamUtil.getInteger(request_, "sEcho"));
		} catch (Exception e) {
			logger.fatal(e.getMessage());
			logger.debug(e);
		}
		return result;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.alepo.util.tools.ajax.AjaxProcessor#getCheckBox(java.lang.Object)
	 */
	protected String getCheckBox(Object obj) throws IllegalArgumentException, SecurityException, IllegalAccessException,
			InvocationTargetException, NoSuchMethodException {
		return "";
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.alepo.util.tools.ajax.GenericAjaxProcessor#valueToDisplay(java.lang.
	 * String, java.lang.Object, java.lang.Object)
	 */
	@Override
	protected Object valueToDisplay(String sColumn, Object item, Object value) {
		String calculateValue = "";
		if (value == null) {
			calculateValue = "";
		}
		try {
			if (value != null) {
				if (value instanceof Date) {
					calculateValue = DateUtil.getDate((Date) value,
							ConfUtil.get("admin.date.format") + " " + ConfUtil.get("admin.time.format"),
							Locale.getDefault());
				} else if (value.getClass().equals(Float.class) || value.getClass().equals(float.class)) {
					calculateValue = String.valueOf(String.format("%.2f", (Float) value));
				} else {
					calculateValue = String.valueOf(value);
				}
			}
		} catch (Exception e) {
			logger.error(e.getMessage() + " sColumn=" + sColumn + ", value=" + calculateValue + ", item=" + item);
		}
		return calculateValue;
	}
}
