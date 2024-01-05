<%@page import="com.alepo.product.ase.utils.SubscriberIndexerHelper"%>
<%@page import="com.liferay.portal.security.auth.UserObjectThreadLocal"%>
<%@page import="com.liferay.portal.PortalException"%>
<%@page import="com.liferay.portal.security.auth.CompanyThreadLocal"%>
<%@page import="com.liferay.portal.kernel.language.LanguageUtil"%>
<%@page import="com.liferay.portlet.PortletURLImpl"%>
<%@page import="com.liferay.portal.kernel.dao.search.ResultRow"%>
<%@page import="com.liferay.portal.kernel.dao.search.SearchContainer"%>
<%@page import="com.alepo.product.ase.utils.SubscriberIndexer"%>

<%
/**
 * Copyright (c) 2000-2009 Liferay, Inc. All rights reserved.
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */
%>

<%@include file="../init.jsp" %>

<%
	String redirect = ParamUtil.getString(request, "redirect");
	String keywords = ParamUtil.getString(request, "keywords");
	Map<String, String> additionalIndexerFieldsMap = ConfUtil.getInstance().getKeyValues("[AdditionalIndexerFields]", "admin.conf");
	String PORTLET_ID = "subscriberdetails";
%>

<liferay-portlet:renderURL varImpl="searchURL">
	<portlet:param name="struts_action" value="/ase/subscriberdetails_action" />
	<portlet:param name="CMD" value="searchGlobal" />
</liferay-portlet:renderURL>
<form action="<%= searchURL %>" method="get" name="<portlet:namespace />fm" onSubmit="submitForm(this); return false;">
	<liferay-portlet:renderURLParams varImpl="searchURL" />
	<input name="<portlet:namespace />redirect" type="hidden" value="<%= HtmlUtil.escape(redirect) %>" />

<liferay-ui:tabs names="List" backURL="<%= redirect %>"/>

<%
	PortletURL portletURL = renderResponse.createRenderURL();
	long plidVal = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "customerview_WAR_subscribermanagement5231");
	List<String> fileds = SubscriberIndexerHelper.getInstance().getConfiguredFields();
	String[] searchColumns = SubscriberIndexerHelper.getSearchColumns();
	
	portletURL.setParameter("struts_action", "/ase/subscriberdetails_action");
	portletURL.setParameter("CMD", "searchGlobal");
	portletURL.setParameter("redirect", redirect);
	portletURL.setParameter("keywords", keywords);
	
	List<String> headerNames = new ArrayList<String>();
	
	headerNames.add("#");
	headerNames.add(LanguageUtil.get(pageContext, "CUSTOMER_DETAILS_USERID"));
	headerNames.add(LanguageUtil.get(pageContext, "FULL_NAME"));
	headerNames.add(LanguageUtil.get(pageContext, "CUSTOMER_DETAILS_PRODUCTTYPE"));
	headerNames.add(LanguageUtil.get(pageContext, "MOBILE"));
	headerNames.add(LanguageUtil.get(pageContext, "EMAIL"));
	headerNames.add(LanguageUtil.get(pageContext, "PASSPORT"));
	
	if(fileds != null && !fileds.isEmpty())
	{
	    for(String field : fileds)
	    {
	        String header = PORTLET_ID + StringPool.UNDERLINE + field.toUpperCase();
			headerNames.add(header);
	    }
	}
	if(searchColumns.length > 0)
	{
	    for(String searchColumn : searchColumns)
	    {
			//out.println(searchColumn);
	        String header = searchColumn.toUpperCase();
			headerNames.add(header);
	    }
	}
	
	long companyId = CompanyThreadLocal.getCompanyId();
    long groupId = 10321L;
    long userId = 10712L;
    logger.info("From Search Current Company Id : " + companyId);
	try
	{
	    Group globalGroup = GroupLocalServiceUtil.getGroup(companyId, "admin");
	    groupId = globalGroup.getGroupId();
	    userId = UserObjectThreadLocal.getObject().getUser().getUserId();
	}
	catch (Exception e)
	{
	    logger.fatal(e.getMessage());
        logger.debug(e);
	}
	
	SearchContainer searchContainer = new SearchContainer(renderRequest, null, null, SearchContainer.DEFAULT_CUR_PARAM, 10, portletURL, headerNames, LanguageUtil.format(pageContext, "no-entries-were-found-that-matched-the-keywords-x", "<b>" + HtmlUtil.escape(keywords) + "</b>"));

	try {
		Hits results = SubscriberLocalServiceUtil.search(companyId, groupId, userId, keywords, searchContainer.getStart(), searchContainer.getEnd());
		int total = results.getLength();
		logger.debug("Total search count : " + total);
		searchContainer.setTotal(total);
		SubscriberIndexer subscriberIndexer = new SubscriberIndexer();
		List<ResultRow> resultRows = (List<ResultRow>) searchContainer.getResultRows();
		logger.info("resultRows : " + resultRows.size());
		for (int i = 0; i < results.getDocs().length; i++) 
		{
			Document doc = results.doc(i);
			ResultRow row = new ResultRow(doc, i, i);
	
			// Position
			row.addText(searchContainer.getStart() + i + 1 + StringPool.PERIOD);
	
			// Entry
			long entryId = GetterUtil.getLong(doc.get(Field.ENTRY_CLASS_PK));
			Subscriber entry = null;
			try {
				entry = SubscriberLocalServiceUtil.getSubscriber(entryId);
			}
			catch (Exception e) {
				if (logger.isWarnEnabled()) {
				    logger.warn("Subscriber search index is stale and contains entry " + entryId);
				}
				logger.info("Deleting stale index " + entryId);
				subscriberIndexer.deleteEntry(entryId);
				continue;
			}
	
			String pName = "customerview_WAR_subscribermanagement5231";
			PortletURL rowURL = new PortletURLImpl(request, pName, plidVal, PortletRequest.RENDER_PHASE);
			rowURL.setWindowState(WindowState.NORMAL);
			rowURL.setParameter("struts_action", "/ase/customerview_action");
			rowURL.setParameter("redirect", currentURL);
			rowURL.setParameter("CMD", "view");
			rowURL.setParameter("userIndex", String.valueOf(entry.getSubscriberIndex()));
			rowURL.setParameter("userId", entry.getSubscriberId());
			rowURL.setParameter("&_", pName);
			rowURL.setParameter("recId", String.valueOf(entry.getSubscriberIndex()));
			
			String editSubscriberUrl =  rowURL.toString() + "&userIndex=" + String.valueOf(entry.getSubscriberIndex()) + "&userId=" + entry.getSubscriberId();
			row.addText(entry.getSubscriberId(), editSubscriberUrl);
			
			SubscriberDetail sd = SubscriberDetailLocalServiceUtil.getSubscriberDetail(entry.getSubscriberIndex());
			row.addText(sd.getFirstName() + " " + sd.getLastName());
			row.addText(entry.getProductName());
			row.addText(sd.getMobile());
			row.addText(sd.getEmail());
			row.addText(sd.getUserIdentificationNo());
			if(fileds != null && !fileds.isEmpty())
			{
			    for(String field : fileds)
			    	row.addText(GetterUtil.getString(doc.get(field), StringPool.BLANK));
			}
			if(searchColumns.length >0)
			{
				for(String searchColumn : searchColumns)
				{
					row.addText(String.join(",",Arrays.asList(doc.getValues(searchColumn))));
				}
			}
			// Add result row
			resultRows.add(row);
		}
%>
		<div class="portlet-toolbar search-form" align="left">
			<input id="internalCustomerSearchKeywords" name="<portlet:namespace />keywords" size="45" placeholder="Customer Search" type="text" class="globalSearchInput"  value="<%= HtmlUtil.escape(keywords) %>"/>
			<input type="submit" value="" id="internalAlepoCustomerSearch" class="alepoGlobalSearch" border="0" style="vertical-align:top;"/>
		</div>
		<br />
		<liferay-ui:search-iterator searchContainer="<%= searchContainer %>" />
<%	}
	catch (Exception e) {
	    logger.error(e.getMessage());
	}
%>

</form>

<%!
	private static Log logger = LogFactoryUtil.getLog("search.jsp");
%>