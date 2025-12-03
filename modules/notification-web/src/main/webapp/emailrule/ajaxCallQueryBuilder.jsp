<%@page import="org.apache.commons.lang.StringUtils"%>
<%@page import="java.util.List"%>

<%@page import="com.liferay.portal.kernel.json.JSONFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.json.JSONObject"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>

<%@page import="com.alepo.product.ase.service.ExportTemplateLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.ExportTemplate"%>

<%
	Log logger = LogFactoryUtil.getLog("ajaxCallQueryBuilder.jsp");
	JSONObject json = JSONFactoryUtil.createJSONObject();
	try
	{
		String templateIndex = request.getParameter("templateIndex");
		StringBuilder templateQuery = new StringBuilder();
		String selectedFields = "*";
		String tables = "";
		String whereClauseFields = "";
		
		ExportTemplate expTemp = ExportTemplateLocalServiceUtil.getExportTemplate(new Long(templateIndex));
		
		templateQuery.append("Select ");
		if(!StringUtils.isEmpty(expTemp.getSelectedFields()))
		{
		    selectedFields = expTemp.getSelectedFields();
		}
		templateQuery.append(selectedFields);
		templateQuery.append(" from ");
		if(!StringUtils.isEmpty(expTemp.getTplTables()))
		{
		    tables = expTemp.getTplTables();
		}
		templateQuery.append(tables);
		
		if(!StringUtils.isEmpty(expTemp.getWhereClause()))
		{
		    templateQuery.append(" where ");
		    whereClauseFields = expTemp.getWhereClause();
		    templateQuery.append(whereClauseFields);
		}

		logger.info("Query : " + templateIndex.toString());
		
		json.put("templateQuery" , templateQuery.toString());
		json.put("statusCode" , "0");
	}		
	catch (Exception e) 
	{
		logger.debug(e.getMessage());
		json.put("statusCode" , "999999");
	}
	
	out.print(json.toString());
%>