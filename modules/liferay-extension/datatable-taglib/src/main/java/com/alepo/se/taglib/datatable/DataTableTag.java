/*
 * Alepo Copyright
 */
package com.alepo.se.taglib.datatable;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.model.DataTableViewPreferences;
import com.alepo.se.administrator.service.DataTableViewPreferencesLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.service.persistence.DataTableViewPreferencesPK;
import com.alepo.se.taglib.util.FetchRoles;
import com.alepo.se.taglib.util.PortletMapClass;
import com.alepo.se.taglib.util.TagInf;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Portlet;
import com.liferay.portal.kernel.portlet.LiferayWindowState;
import com.liferay.portal.kernel.portlet.PortletURLFactoryUtil;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.ArrayUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.StringUtil;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.portal.model.impl.PortletImpl;

import java.net.URLDecoder;
import java.util.*;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.portlet.PortletRequest;
import javax.portlet.PortletURL;
import javax.portlet.ResourceURL;
import javax.portlet.WindowStateException;
import javax.servlet.jsp.JspException;
import javax.servlet.jsp.JspWriter;
import javax.servlet.jsp.tagext.BodyContent;

import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang.StringUtils;


/**
 * The class DataTableTag allows to create custom data table to identify tables with
 * unique ID and associated options like list and search to get the data.
 * 
 */
public class DataTableTag extends DataTableTagAttributes implements TagInf
{

    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    /** The Constant logger. */
    protected static final Log logger = LogFactoryUtil.getLog(DataTableTag.class);
    /** The decimalPlaces for currency Format configuration **/
    protected static String decimalPlaces = StringPool.BLANK;
    protected static String dtConstant = "[d]";
    protected static String ipConstant = "[ip]";
    protected static String aipConstant = "[aip]";
    protected static String cfConstant = "[cf]";

    public DataTableTag()
    {
        try
        {
            decimalPlaces = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Constants", "currencyFormat");
        }
        catch (SystemException e)
        {
            logger.debug(e.getMessage());
        }
    }


    /*
     * (non-Javadoc)
     * 
     * @see javax.servlet.jsp.tagext.BodyTagSupport#doStartTag()
     */
    @Override
    public int doStartTag() throws JspException
    {
        try
        {
            serviceContext = ServiceContextThreadLocal.getServiceContext();
            user = UserLocalServiceUtil.getUser(serviceContext.getUserId());
            if (sAjaxSource == null)
            {
                ResourceURL resourceURL = PortletURLFactoryUtil.create(serviceContext.getRequest(),
                        serviceContext.getThemeDisplay().getPortletDisplay().getId(), serviceContext.getThemeDisplay().getPlid(),
                        PortletRequest.RESOURCE_PHASE);
                // resourceURL.setParameter("struts_action", getStrutsPath());
                // resourceURL.setParameter("BLOCK_MODE", "true");
                sAjaxSourceInternal = resourceURL.toString();
            }
            else
            {
                sAjaxSourceInternal = sAjaxSource;
            }
            // populate columns data
            String[] splitText = StringUtil.split(getDatatableColumns());
            for (String text : splitText)
            {
                text = text.trim();
                String[] tmp = text.split("\\.");
                String searchColumnLanguage = StringPool.BLANK;
                if (tmp.length > 2)
                {
                    searchColumnLanguage = tmp[1] + StringPool.UNDERLINE + tmp[2];
                }
                else if (tmp.length > 1)
                {
                    searchColumnLanguage = tmp[1];
                }
                else
                {
                    searchColumnLanguage = tmp[0];
                }
                columnDataMap.put(text, searchColumnLanguage);
            }
            // hidden column index set
            if (Validator.isNotNull(getHiddenColumnsIndex()))
            {
                CollectionUtils.addAll(hiddenColumns, StringUtils.split(getHiddenColumnsIndex(), ","));
            }
            if (Validator.isNotNull(getSortedColumnIndex()))
            {
                CollectionUtils.addAll(sortedColumns, StringUtils.split(getSortedColumnIndex(), ","));
            }
            else
            {
                CollectionUtils.addAll(sortedColumns, StringUtils.split("2", ","));
            }
        }
        catch (Throwable tx)
        {
            logger.error("DataTable :" + tx);
        }
        return super.doStartTag();
    }


    /*
     * (non-Javadoc)
     * 
     * @see javax.servlet.jsp.tagext.BodyTagSupport#doAfterBody()
     */
    @Override
    public int doAfterBody() throws JspException
    {
        try
        {
            if (logger.isTraceEnabled())
            {
                logger.trace("DataTable: Attributes - " + super.toString());
            }
            BodyContent bodyContent = getBodyContent();
            String bodyString = bodyContent.getString();
            if (logger.isTraceEnabled())
            {
                logger.trace("DataTable: Body String - " + bodyString);
            }
            parseTagBody(bodyString);
            JspWriter out = bodyContent.getEnclosingWriter();
            if (logger.isTraceEnabled())
            {
                logger.trace("DataTable: Printing JSP contents - " + getDataTableString());
            }
            out.print(getDataTableString());
            bodyContent.clear(); // empty buffer for next evaluation
        }
        catch (Throwable e)
        {
            logger.error("DataTable :", e);
        }
        return SKIP_BODY;
    }


    /**
     * Returns the data table string.
     *
     * @return the data table string
     * @throws AlepoCustomException
     */
    private String getDataTableString()
    {
        String AccordionId = tableIdentifier + "-Acc-searchtab";
        StringBuilder out = new StringBuilder();
        out.append("<div id=\"search-list-panel\">");
        String prefString = preferenceSearchConditions();
        if ((getSearchColumns() != null && !getSearchColumns().equals(StringPool.BLANK))
                || (prefString != null && !prefString.equals(StringPool.BLANK)))
        {
            out.append(String.format(
                    "<div class=\"accordion\" id=\"alepo-search-accordion-%s\"><div class=\"card\"><div class=\"alepo-list-search alepo-card-header card-header\" data-toggle=\"collapse\" data-target=\"#collapse-%s\" aria-expanded=\"false\"><a class=\"accordion-toggle collapsed generic-text-color\" data-toggle=\"collapse\" data-parent=\"#accordion\" aria-expanded=\"false\" href=\"#collapse-%s\" >%s</a></div><div id=\"collapse-%s\" class=\"collapse \" data-parent=\"#alepo-search-accordion-%s\"><div class=\"card-body\">",
                    AccordionId, AccordionId, AccordionId, getLanguageValue("SEARCH"), AccordionId, AccordionId));
            getSearchTableHTMLForm(out, prefString);
            out.append("</div></div></div></div>");
        }
        out.append("<div" + (isShowListCard() ? " class=\"card\"" : "") + ">");
        getSearchTableHTML(out);
        getSearchTableJavaScript(out);
        out.append("</div></div>");
        out.append("</div>");
        out.append("<div id=\"view-content-panel\" style=\"display:none\"></div>");
        out.append("<div id='preferences-dialog' style='display:none' title='Basic dialog'><p>This is the default dialog </p></div>");
        return out.toString();
    }


    /**
     * Returns the language value.
     *
     * @param key the key
     * @return the language value
     */
    private String getLanguageValue(String key)
    {
        // If column key startsWith [i] , remove it
        if (key.startsWith(dtConstant))
        {
            key = key.replace(dtConstant, StringPool.BLANK);
        }
        else if (key.startsWith(ipConstant))
        {
            key = key.replace(ipConstant, StringPool.BLANK);
        }
        else if (key.startsWith(aipConstant))
        {
            key = key.replace(aipConstant, StringPool.BLANK);
        }
        else if (key.startsWith(cfConstant))
        {
            key = key.replace(cfConstant, StringPool.BLANK);
        }
        key = key.replace("group_concat", StringPool.BLANK).replace(StringPool.OPEN_PARENTHESIS, StringPool.BLANK)
                .replace(StringPool.CLOSE_PARENTHESIS, StringPool.BLANK).replace(StringPool.SPACE, StringPool.BLANK);
        return LanguageUtil.get(serviceContext.getLocale(), key);
    }


    /**
     * Returns the search table html form.
     *
     * @param out the out
     * @param prefString the pref string
     * @return the search table html form
     */
    private void getSearchTableHTMLForm(StringBuilder out, String prefString)
    {
        String searchFormId = tableIdentifier + "-search";
        out.append(String.format("<form id=\"%s\" class=\"searchForm\"> <div class=\"form-group\">  <div class=\"row px-4\">", searchFormId));
        String searchColumnArray[] = StringUtils.split(getSearchColumns(), ",");
        searchColumnArray = mergeSearchConditions(searchColumnArray, prefString);
        String searchColumns = StringUtils.join(searchColumnArray, ",");
        int searchColumnCountLocal = getSearchColumnCount();
        int dateFieldCount = StringUtils.countMatches(searchColumns, dtConstant) + StringUtils.countMatches(searchColumns, "[ms]")
                + StringUtils.countMatches(searchColumns, "[dib]");
        int hiddenFieldCount = StringUtils.countMatches(searchColumns, "[hidden]");
        int defaultFieldsCount = searchColumnArray.length - dateFieldCount - hiddenFieldCount;
        if (autoAlignDates && dateFieldCount > 0)
        {
            searchColumnCountLocal = searchColumnCountLocal - 1;
        }
        List<String> dateFields = new ArrayList<String>();
        List<String> hiddenFields = new ArrayList<String>();
        if (defaultFieldsCount > 0)
        {
            for (int i = 0; i < searchColumnArray.length; i++)
            {
                String searchColumnNameOrig = searchColumnArray[i];
                String searchColumnNameTmp[] = searchColumnArray[i].split("=", -1);
                String searchColumnName = searchColumnNameTmp[0];
                if (StringUtils.countMatches(searchColumnName, "[hidden]") <= 0 && !searchColumnName.startsWith(dtConstant)
                        && !searchColumnName.startsWith("[ms]") && !searchColumnName.startsWith("[dib]"))
                {
                    String[] tmp = searchColumnName.split("\\.");
                    String searchColumnLanguage = StringPool.BLANK;
                    if (tmp.length > 2)
                    {
                        searchColumnLanguage = tmp[1] + StringPool.UNDERLINE + tmp[2];
                    }
                    else if (tmp.length > 1)
                    {
                        searchColumnLanguage = tmp[1];
                    }
                    else
                    {
                        searchColumnLanguage = tmp[0];
                    }
                    if (searchFieldHTML.containsKey(searchColumnName))
                    {
                        out.append(String.format("<div class=\"col-md-4\"><label for='%s'>%s</label><br>%s</div>", searchColumnName,
                                getLanguageValue(searchColumnLanguage), searchFieldHTML.get(searchColumnName)));
                    }
                    else
                    {
                        String searchColumnId = searchColumnLanguage.toUpperCase();
                        if (searchColumnNameTmp.length > 1)
                        {
                            searchColumnId = searchColumnNameTmp[1];
                        }
                        String searchClass = StringPool.BLANK;
                        if (searchColumnName.contains(ipConstant))
                        {
                            searchColumnName = searchColumnName.replace(ipConstant, StringPool.BLANK);
                            searchClass = "ipAddress";
                        }
                        if (searchColumnName.contains(aipConstant))
                        {
                            searchColumnName = searchColumnName.replace(aipConstant, StringPool.BLANK);
                            searchClass = "aipAddress";
                        }
                        searchColumnName = searchColumnName.replaceAll("@.*$", StringPool.BLANK);
                        searchColumnId = searchColumnId.replaceAll("@.*$", StringPool.BLANK);
                        boolean isHiddenCriteria = false;
                        StringBuilder selectTextBuilder = new StringBuilder(
                                "<option value=\"eq\">Is</option><option value=\"sw\">StartsWith</option><option value=\"ew\">EndsWith</option><option value=\"like\">Contains</option><option value=\"ne\">Not Equals</option>");
                        if (searchColumnCriterias.containsKey(searchColumnName))
                        {
                            selectTextBuilder.setLength(0);
                            String searchValue = GetterUtil.getString(searchColumnCriterias.get(searchColumnName)).trim();
                            if (searchValue.startsWith("[hidden]"))
                            {
                                isHiddenCriteria = true;
                                searchValue = searchValue.replace("[hidden]", StringPool.BLANK);
                            }
                            String values[] = StringUtils.split(searchValue, ",");
                            for (String value : values)
                            {
                                String optVal[] = GetterUtil.getString(value).split("=", -1);
                                selectTextBuilder.append(String.format("<option value=\"%s\">%s</option>", optVal[0], optVal[1]));
                            }
                        }
                        String hiddenTextTmp = StringPool.BLANK;
                        if (isHiddenCriteria)
                        {
                            hiddenTextTmp = "style=\"border-top-right-radius: 4px;border-bottom-right-radius: 4px;\"";
                        }
                        StringBuilder selectValueText = new StringBuilder(
                                String.format("<input class=\"search %s\" type=\"text\" size=\"25\" name=\"%s\" searchCondition=\"%s\" %s>",
                                        searchClass, searchColumnName, searchColumnId, hiddenTextTmp));
                        if (searchColumnValues.containsKey(searchColumnName))
                        {
                            String searchValue = GetterUtil.getString(searchColumnValues.get(searchColumnName)).trim();
                            searchValue = searchValue.replace(StringPool.COMMA_AND_SPACE, "-commaandspace-");
                            String multipleText = StringPool.BLANK;
                            if (searchValue.startsWith("[multiselect]"))
                            {
                                searchValue = searchValue.replace("[multiselect]", StringPool.BLANK);
                                searchClass += " searchMultiSelect ";
                                multipleText = "multiple=\"multiple\"";
                                multipleText += "id=\"" + searchColumnId + "\"";
                                selectTextBuilder.setLength(0);
                                selectTextBuilder.append("<option value=\"in\">IN</option>");
                                isHiddenCriteria = true;
                            }
                            if (isHiddenCriteria)
                            {
                                hiddenTextTmp = "style=\"border-top-right-radius: 4px;border-bottom-right-radius: 4px;\"";
                            }
                            selectValueText = new StringBuilder(String.format("<select class=\"search %s\" %s name=\"%s\" searchCondition=\"%s\" %s>",
                                    searchClass, multipleText, searchColumnName, searchColumnId, hiddenTextTmp));
                            String values[] = StringUtils.split(searchValue, ",");
                            for (String value : values)
                            {
                                String optVal[] = GetterUtil.getString(value).split("=", -1);
                                optVal[1] = optVal[1].replace("-commaandspace-", StringPool.COMMA_AND_SPACE);
                                selectValueText.append(String.format("<option value=\"%s\">%s</option>", optVal[0], optVal[1]));
                            }
                            selectValueText.append("</select>");
                        }
                        if (selectTextBuilder.length() > 0)
                        {
                            if (isHiddenCriteria)
                            {
                                hiddenTextTmp = "style=\"display:none \"";
                            }
                            out.append(String.format(
                                    "<div class=\"col-md-4\"><label for='%s'>%s</label><br/> <div class=\"form-group search-field-group input-group \"><div class=\"input-group-prepend\"> <select class=\"search-condition-select\" id=\"%s\" %s >%s</select></div> %s</div></div>",
                                    searchColumnName, getLanguageValue(searchColumnLanguage), searchColumnId, hiddenTextTmp,
                                    selectTextBuilder.toString(), selectValueText.toString()));
                        }
                        else
                        {
                            selectValueText = new StringBuilder(selectValueText.toString().replace("size=\"25\"", "size=\"39\""));
                            out.append(String.format("<div class=\"col-md-4\"><label for='%s'>%s</label><br/>%s</div>", searchColumnName,
                                    getLanguageValue(searchColumnLanguage), selectValueText.toString()));
                        }
                    }
                }
                else if (StringUtils.countMatches(searchColumnName, "[hidden]") > 0)
                {
                    hiddenFields.add(searchColumnNameOrig);
                }
                else
                {
                    dateFields.add(searchColumnNameOrig);
                }
            }
        }
        else
        {
            CollectionUtils.addAll(dateFields, searchColumnArray);
        }
        if (dateFieldCount > 0)
        {
            for (String searchColumnName : dateFields)
            {
                String searchColumnFromId = searchColumnName.substring(searchColumnName.lastIndexOf(StringPool.PERIOD) + 1) + "FromCheck";
                String searchColumnToId = searchColumnName.substring(searchColumnName.lastIndexOf(StringPool.PERIOD) + 1) + "ToCheck";
                String[] tmp = searchColumnName.split("\\.");
                String searchColumnLanguage = StringPool.BLANK;
                if (tmp.length > 2)
                {
                    searchColumnLanguage = tmp[1] + StringPool.UNDERLINE + tmp[2];
                }
                else if (tmp.length > 1)
                {
                    searchColumnLanguage = tmp[1];
                }
                else
                {
                    searchColumnLanguage = tmp[0];
                }
                String cssClass = "";
                if (searchColumnName.trim().startsWith("[dib]"))
                {
                    cssClass = "sqlDateInBetween";
                }
                else
                {
                    cssClass = "sqlDate";
                }
                searchColumnName = searchColumnName.replaceAll("\\[d\\]", StringPool.BLANK);
                searchColumnName = searchColumnName.replaceAll("\\[ms\\]", StringPool.BLANK);
                searchColumnName = searchColumnName.replaceAll("\\[dib\\]", "");
                if (searchFieldHTML.containsKey(searchColumnName))
                {
                    out.append(String.format("<div class=\"col-md-4\">%s</div>", searchFieldHTML.get(searchColumnName)));
                }
                else
                {
                    out.append(String.format("<div class=\"col-md-4\"><label for='%s'>%s</label><br/>", searchColumnName,
                            getLanguageValue(searchColumnLanguage + "_FROM")));
                    out.append(String.format(
                            "<div class=\"form-group search-date-group search-field-group input-group\"> <select id=\"%s\" style=\"display: none;\"><option value=\"ge\">Greater Than Equals</option></select> <input type=\"text\" class=\"fromDate search sqlDate inp-bdr-rad\" readonly=\"readonly\" name=\"%s\" searchCondition=\"%s\" size=\"20\"></div></div>",
                            searchColumnFromId, searchColumnName, searchColumnFromId));
                    out.append(String.format("<div class=\"col-md-4\"><label for='%s'>%s</label><br/>"
                            + "<div class=\"form-group search-date-group input-group\"> <select id=\"%s\" style=\"display: none;\">"
                            + "<option value=\"le\">Less Than Equals</option>" + "</select><input type=\"text\" class=\"toDate search " + cssClass
                            + " sqlDate inp-bdr-rad\" readonly=\"readonly\"  name=\"%s\" searchCondition=\"%s\"" + " size=\"20\"></div></div>",
                            searchColumnName, getLanguageValue(searchColumnLanguage + "_TO"), searchColumnToId, searchColumnName, searchColumnToId));
                    if (getDefaultDate() != null && !getDefaultDate().equalsIgnoreCase(StringPool.BLANK)
                            && getDataColumnToAddDefaultDateSearch() != null
                            && getDataColumnToAddDefaultDateSearch().equalsIgnoreCase(searchColumnName))
                    {
                        setDefaultDateSetText(String.format(" setDefaultSearchDate('%s','%s','%s','%s'); ", searchFormId, searchColumnFromId,
                                searchColumnToId, getDefaultDate()));
                    }
                }
            }
        }
        if (hiddenFields.size() > 0)
        {
            for (String searchColumnName : hiddenFields)
            {
                String searchColumnNameTmp[] = searchColumnName.split("=", -1);
                searchColumnName = searchColumnNameTmp[0];
                searchColumnName = searchColumnName.replace("[hidden]", StringPool.BLANK);
                String[] tmp = searchColumnName.split("\\.");
                String searchColumnLanguage = StringPool.BLANK;
                if (tmp.length > 2)
                {
                    searchColumnLanguage = tmp[1] + StringPool.UNDERLINE + tmp[2];
                }
                else if (tmp.length > 1)
                {
                    searchColumnLanguage = tmp[1];
                }
                else
                {
                    searchColumnLanguage = tmp[0];
                }
                if (searchFieldHTML.containsKey(searchColumnName))
                {
                    out.append(String.format("<div class=\"col-md-4\">%s</div>", searchFieldHTML.get(searchColumnName)));
                }
                else
                {
                    String searchColumnId = searchColumnLanguage.toUpperCase();
                    if (searchColumnNameTmp.length > 1)
                    {
                        searchColumnId = searchColumnNameTmp[1];
                    }
                    String searchClass = StringPool.BLANK;
                    if (searchColumnName.contains(ipConstant))
                    {
                        searchColumnName = searchColumnName.replace(ipConstant, StringPool.BLANK);
                        searchClass = "ipAddress";
                    }
                    StringBuilder selectText = new StringBuilder(
                            "<option value=\"eq\">Is</option><option value=\"sw\">StartsWith</option><option value=\"ew\">EndsWith</option><option value=\"like\">Contains</option>");
                    if (searchColumnCriterias.containsKey(searchColumnName))
                    {
                        selectText = new StringBuilder();
                        String values[] = StringUtils.split(GetterUtil.getString(searchColumnCriterias.get(searchColumnName)), ",");
                        for (String value : values)
                        {
                            String optVal[] = StringUtils.split(value, "=");
                            selectText.append(String.format("<option value=\"%s\">%s</option>", optVal[0], optVal[1]));
                        }
                    }
                    StringBuilder selectValueText = new StringBuilder(
                            String.format("<input class=\"search %s\" type=\"text\" size=\"25\" name=\"%s\" searchCondition=\"%s\">", searchClass,
                                    searchColumnName, searchColumnId));
                    if (searchColumnValues.containsKey(searchColumnName))
                    {
                        selectValueText = new StringBuilder(String.format("<select class=\"search %s\" name=\"%s\" searchCondition=\"%s\">",
                                searchClass, searchColumnName, searchColumnId));
                        String values[] = StringUtils.split(GetterUtil.getString(searchColumnValues.get(searchColumnName)), ",");
                        for (String value : values)
                        {
                            String optVal[] = StringUtils.split(value, "=");
                            selectValueText.append(String.format("<option value=\"%s\">%s</option>", optVal[0], optVal[1]));
                        }
                        selectValueText.append("</select>");
                    }
                    out.append(String.format(
                            "<div style='display:none' class=\"col-md-4\"><label for='%s'>%s</label><br/> <select id=\"%s\">%s</select> %s</div>",
                            searchColumnName, getLanguageValue(searchColumnLanguage), searchColumnId, selectText.toString(),
                            selectValueText.toString()));
                }
            }
            out.append("</div></div></div>");
        }
        out.append("</div><br/>");
        out.append("<div class=\"alepo-card-footer px-3 pt-3\">");
        out.append(String.format("<button type='submit' id='search-button' class='search-button' onclick='%s.draw(true);return false;'><i class=\"fa-solid fa-magnifying-glass btn-icon\"></i> " + getLanguageValue("SEARCH_BUTTON") + "</button>", tableIdentifier));
        out.append(
                String.format("<button type='button' class='reset-button' onclick='doReset(%s,\"%s\");'><i class=\"fa-solid fa-arrows-rotate btn-outline-icon\"></i> " + getLanguageValue("RESET") + "</button>",
                        tableIdentifier, searchFormId, tableIdentifier));
        out.append("</div>");
        // if (Boolean.valueOf(searchVisible) && !StringUtils.isEmpty(getSearchColumns()))
        // {
        // String listformId = tableIdentifier + "-list";
        // out.append(String.format("&nbsp;<input class='hide-search' TYPE='button'" + "
        // value='%s' onclick=\"hideSearch('#%s','#%s');\"/>&nbsp;",
        // getLanguageValue("HIDE_SEARCH"), searchFormId, listformId));
        // }
        out.append("</form>");
    }


    /**
     * Merges the search conditions.
     *
     * @param searchColumnArray the search column array
     * @param prefString the pref string
     * @return the string[]
     */
    private String[] mergeSearchConditions(String[] searchColumnArray, String prefString)
    {
        String SearchColumns[] = GetterUtil.getString(prefString).split(",");
        for (String searchCol : SearchColumns)
        {
            if (searchCol != null && !searchCol.equals(StringPool.BLANK))
            {
                if (!ArrayUtil.contains(searchColumnArray, searchCol))
                {
                    searchColumnArray = ArrayUtil.append(searchColumnArray, searchCol);
                }
            }
        }
        return searchColumnArray;
    }


    /**
     * Preferences the search conditions.
     *
     * @return the string
     */
    private String preferenceSearchConditions()
    {
        try
        {
            long plid = serviceContext.getPlid();
            String tableId = tableIdentifier + "-table";
            DataTableViewPreferences viewPref = DataTableViewPreferencesLocalServiceUtil
                    .getDataTableViewPreferences(new DataTableViewPreferencesPK(plid, user.getUserId(), tableId));
            return viewPref.getSearchColumns();
        }
        catch (PortalException e)
        {
            logger.trace("DataTable" + e.getMessage());
        }
        catch (SystemException e)
        {
            logger.trace("DataTable" + e.getMessage());
        }
        return null;
    }


    /**
     * Parses the tag body.
     *
     * @param bodyString the body string
     */
    private void parseTagBody(String bodyString)
    {
        if (bodyString != null && !bodyString.trim().equalsIgnoreCase(StringPool.BLANK))
        {
            bodyString = bodyString.replaceAll(StringPool.NEW_LINE, StringPool.BLANK);
            bodyString = bodyString.replaceAll("\r", StringPool.BLANK);
            bodyString = bodyString.replaceAll("\t", StringPool.BLANK);
            Pattern pattern = Pattern.compile("<([A-Z][A-Z0-9]*) columnIndex=\"([\\d]+)\">(.*?)</\\1>",
                    Pattern.DOTALL | Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE);
            Matcher matcher = pattern.matcher(bodyString);
            while (matcher.find())
            {
                fnRenderFunctions.put(matcher.group(2), matcher.group(3));
            }
            Pattern regex = Pattern.compile("<([A-Z][A-Z0-9]*)>(.*?)</\\1>", Pattern.DOTALL | Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE);
            Matcher regexMatcher = regex.matcher(bodyString);
            while (regexMatcher.find())
            {
                String tagName = regexMatcher.group(1);
                if (tagName.equalsIgnoreCase("actionHTML"))
                {
                    actionHTML = (regexMatcher.group(2));
                    if (!actionHTML.contains("float-right") && actionHTML.toLowerCase().contains("button"))
                    {
                        actionHTML = actionHTML.replaceAll("class='(.*?)'", "class='$1 float-right'");
                        actionHTML = actionHTML.replaceAll("class=\"(.*?)\"", "class=\"$1 float-right\"");
                    }
                }
                else if (tagName.equalsIgnoreCase("dataTableAdditionalJs"))
                {
                    dataTableAdditionalJs = (regexMatcher.group(2));
                }
                else if (tagName.equalsIgnoreCase("fnServerDataAdditionalJS"))
                {
                    fnServerDataAdditionalJS = (regexMatcher.group(2));
                }
                else if (tagName.equalsIgnoreCase("deleteParameters"))
                {
                    setDeleteParameters((regexMatcher.group(2)));
                }
            }
            Pattern patternExt = Pattern.compile("<([A-Z][A-Z0-9]*) columnName=\"(.*?)\">(.*?)</\\1>",
                    Pattern.DOTALL | Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE);
            Matcher matcherExt = patternExt.matcher(bodyString);
            while (matcherExt.find())
            {
                String tagName = matcherExt.group(1);
                if (tagName.equalsIgnoreCase("searchColumnValues"))
                {
                    searchColumnValues.put(matcherExt.group(2), matcherExt.group(3));
                }
                else if (tagName.equalsIgnoreCase("searchColumnCriterias"))
                {
                    searchColumnCriterias.put(matcherExt.group(2), matcherExt.group(3));
                }
                else if (tagName.equalsIgnoreCase("searchFieldHTML"))
                {
                    searchFieldHTML.put(matcherExt.group(2), matcherExt.group(3));
                }
                else if (tagName.equalsIgnoreCase("rowGroupingJS"))
                {
                    rowGroupingJS.put(matcherExt.group(2), matcherExt.group(3));
                }
            }
        }
    }


    /**
     * Returns the key value.
     *
     * @param str the str
     * @return the key values
     */
    private Map<String, String> getKeyValues(String str)
    {
        Map<String, String> map = new HashMap<String, String>();
        if (StringUtils.isEmpty(str))
        {
            return map;
        }
        String arr[] = str.split("#");
        for (String s : arr)
        {
            String a[] = s.split("=");
            map.put(a[0], a[1]);
        }
        return map;
    }


    /**
     * Returns the search table java script.
     *
     * @param out the out
     * @return the search table java script
     * @throws AlepoCustomException
     */
    @SuppressWarnings("deprecation")
    private void getSearchTableJavaScript(StringBuilder out)
    {
        ThemeDisplay themeDisplay = serviceContext.getThemeDisplay();
        String nameSpace = themeDisplay.getPortletDisplay().getNamespace();
        String portletId = nameSpace.substring(1, nameSpace.length() - 1);
        String tableId = tableIdentifier + "-table";
        String listFormId = tableIdentifier + "-list";
        String searchFormId = tableIdentifier + "-search";
        out.append("<script type=\"text/javascript\">");
        if (Boolean.valueOf(searchVisible) || !StringUtils.isEmpty(getSearchColumns()))
        {
            out.append(String.format("hideSearch('#%s', '#%s');", searchFormId, listFormId));
        }
        if (!StringUtils.isEmpty(getDefaultDateSetText()))
        {
            out.append(getDefaultDateSetText());
        }
        out.append("var " + tableIdentifier + "; ");
        out.append("jQuery(document).ready(function() {");
        out.append(String.format(" %s = jQuery('#%s').DataTable({ ", tableIdentifier, tableId));
        out.append(String.format("'processing': %s , ", bProcessing));
        out.append(String.format("'serverSide': %s ,", bServerSide));
        out.append("'lengthMenu': [[10, 50, 100, 1000, 5000], [10, 50, 100, 1000, 5000]],");
        out.append("'fnFormatNumber': function ( iIn ) {return iIn + '';},");
        // Buttons can be added here, as per requirement in futture
        // out.append("'buttons': [ 'copy', 'excel', 'pdf', 'colvis'],");
        out.append("'buttons': [" +
        "{" +
        "    extend: 'excel'," +
        "    text: '<i class=\"fa-solid fa-file-excel gear-icon\"></i>'," +
        "    action: function (e, dt, button, config) {" +
        "        var datatb = this;" +
        "        var oldStart = dt.settings()[0]._iDisplayStart;" +
        "        var oldLength = dt.settings()[0]._iDisplayLength;" +
        "        dt.one('preXhr', function (e, s, data) {" +
        "            data.start = 0;" +
        "            data.length = -1;" +
        "            dt.one('preDraw', function (e, settings) {" +
        "                if (button[0].className.indexOf('buttons-excel') >= 0) {" +
        "                    $.fn.dataTable.ext.buttons.excelHtml5.action.call(datatb, e, dt, button, config);" +
        "                }" +
        "                dt.one('preXhr', function (e, s, data) {" +
        "                    settings._iDisplayStart = oldStart;" +
        "                    data.start = oldStart;" +
        "                    data.length = oldLength;" +
        "                });" +
        "                setTimeout(dt.ajax.reload, 0);" +
        "                return false;" +
        "            });" +
        "        });" +
        "        dt.ajax.reload();" +
        "    }," +
        "    titleAttr: 'Excel'" +
        "}");
        if(showSearchColumnPreferences() == true)
        {
            out.append(
                    ",{extend:'colvis',text:'<i class=\"fa-solid fa-gear gear-icon\"></i>',titleAttr:'Columns', action: function ( e, dt, node, config ) {extendVisibility(e, dt, node, config, '"
                            + tableId + "', '" + themeDisplay.getPortletDisplay().getId() + "'," + themeDisplay.getPlid() + ","
                            + themeDisplay.getUserId() + " , '" + getSearchColumns().replaceAll("\\p{Cc}", "").strip() + "','"
                            + GetterUtil.getString(preferenceSearchConditions(), StringPool.BLANK) + "')}}");
        }
        out.append("],");
        out.append("'colReorder': true,");
        out.append(String.format("'pagingType': '%s','dom': '%s','autoWidth':%s,", sPaginationType, getsDom(), bAutoWidth));
        if (aaSorting != null)
        {
            out.append(String.format("'order':%s ,", aaSorting)); 
        }
        out.append(String.format("'sTaglibTable': '%s' ,", sTaglibTable));
        out.append(String.format("'sTaglibSearchColumns': '%s' ,", getSearchColumns()));
        String usePostMethod = GetterUtil.getBoolean(getUsePostMethod(), false) ? "'type': 'POST'," : StringPool.BLANK;
        out.append(String.format("'ajax': { 'url': '%s', " + usePostMethod + " 'data': function ( data, callback ) {", sAjaxSourceInternal));
        out.append(String.format("jQuery('.delete-button','%s').css('display', 'none'); ", listFormId));
        // BSSI-95:Changes done for capability to change queryID at runtime
        out.append(String.format(" data['queryId']  = '%s'; ", queryId));
        if (!StringUtils.isEmpty(getBeforecallbackfunction()))
        {
            out.append("try{");
            out.append(String.format("parent['%s']('%s',data); ", getBeforecallbackfunction(), searchFormId));
            out.append("}catch(err){ ");
            out.append(String.format("this['%s']('%s',data); ", getBeforecallbackfunction(), searchFormId));
            out.append("}");
        }
        out.append(String.format(" data['processorType']  = '%s'; ", processorClass));
        if (!StringUtils.isEmpty(getPushVariables()))
        {
            Map<String, String> map = getKeyValues(getPushVariables());
            for (Entry<String, String> entry : map.entrySet())
            {
                out.append(" data['" + entry.getKey() + "']  = '" + entry.getValue() + "';");
            }
        }
        StringBuffer dateRestrictionBuffer = new StringBuffer();
        // This will not add search criteria automatically and it must be provided in this
        // case
        if (!isExternalSearchEnabled())
        {
            if (!StringUtils.isEmpty(getDefaultDateSetText()))
            {
                out.append(getDefaultDateSetText());
            }
            out.append(String.format("var search = getSearchCriteria('%s');", searchFormId));
            
            out.append(
                    " data['searchColumns']  = searchColumns; data['searchValues']  =  searchValues; data['searchConditions']  =  searchConditions;");
            // Adding function for date range restriction
            if (StringUtils.isNotBlank(getDateRangeRestriction()))
            {
                dateRestrictionBuffer
                        .append("var search = validateAndGetSearchData('" + tableIdentifier + "-search','" + getDateRangeRestrictionFromColumn()
                                + "','" + getDateRangeRestrictionToColumn() + "','" + getDateRangeRestrictionLimit() + "');");
                dateRestrictionBuffer.append("data['searchColumns'] = search['SEARCH_COLUMNS'];");
                dateRestrictionBuffer.append("data['searchValues'] = search['SEARCH_VALUES'];");
                dateRestrictionBuffer.append("data['searchConditions'] = search['SEARCH_CONDITIONS'];");
                dateRestrictionBuffer.append("data['RESTRICT'] = search['RESTRICT'];");
                dateRestrictionBuffer.append("data['DISPLAY_ALL']='false';");
            }
        }
        out.append(dateRestrictionBuffer.toString());
        out.append(" return data; } },");
        //
        out.append("'drawCallback': function( settings ) { var api = new $.fn.dataTable.Api( settings ); datatableDrawCallback('" + tableId + "', '"
                + themeDisplay.getPortletDisplay().getId() + "'," + themeDisplay.getPlid() + ", settings," + themeDisplay.getUserId() + ");");
        if (Boolean.valueOf(searchVisible) || !StringUtils.isEmpty(getSearchColumns()))
        {
            out.append(String.format(" if(api.rows().data().length == 0){  showSearch('#%s','#%s'); } ", searchFormId, listFormId));
            out.append(String.format(" else { hideSearch('#%s','#%s'); } ", searchFormId, listFormId));
        }
        if (!StringUtils.isEmpty(getAfterCallBackFunction()))
        {
            out.append(getAfterCallBackFunction() + "();");
        }
        out.append("},");
        if (!StringUtils.isEmpty(getInitCallBackFunction()))
        {
            out.append("'initComplete': function (settings, json) { ");
            out.append(getInitCallBackFunction() + "();");
            out.append("},");
        }
        out.append(String.format(" 'columnDefs': [%s],", getColumnDefinations()));
        out.append(String.format(" 'columns': [%s],", getColumns()));
        if (rowGroupingJS != null && rowGroupingJS.size() > 0)
        {
            Iterator<String> iterator = rowGroupingJS.keySet().iterator();
            boolean groupdAdded = false;
            while (!groupdAdded && iterator.hasNext())
            {
                String groupColumn = iterator.next();
                out.append("'rowGroup': {startRender: function ( rows, group ) {" + rowGroupingJS.get(groupColumn) + "},");
                out.append("'dataSrc': '" + groupColumn + "'}");
                groupdAdded = true;
            }
        }
        out.append("}); ");
        out.append("}); ");
        // Add URL Creation -- starts
        PortletURL createFormURL = PortletURLFactoryUtil.create(serviceContext.getRequest(),
                serviceContext.getThemeDisplay().getPortletDisplay().getId(), serviceContext.getThemeDisplay().getPlid(),
                PortletRequest.RENDER_PHASE);
        boolean renderAjaxFormForAdd = true;
        String mvcPathForAdd = addMvcPath != null ? addMvcPath : StringPool.BLANK;
        if (addMvcPath != null && GetterUtil.getBoolean(addMvcPath.contains("?"), false))
        {
            mvcPathForAdd = addMvcPath.split("\\?")[0];
            renderAjaxFormForAdd = GetterUtil.getBoolean(getValueFromQueryString(addMvcPath, "renderAjaxForm"), true);
        }
        createFormURL.setParameter("mvcPath", mvcPathForAdd);
        createFormURL.setParameter("CMD", addCMD);
        createFormURL.setParameter("ENTITY", entityClass);
        // Add URL Creation -- ends
        //
        // Update URL Creation -- starts
        boolean renderAjaxFormForUpdate = true;
        PortletURL updateFormURL = PortletURLFactoryUtil.create(serviceContext.getRequest(),
                serviceContext.getThemeDisplay().getPortletDisplay().getId(), serviceContext.getThemeDisplay().getPlid(),
                PortletRequest.RENDER_PHASE);
        String mvcPathForUpdate = updateMvcPath != null ? updateMvcPath : StringPool.BLANK;
        if (updateMvcPath != null && GetterUtil.getBoolean(updateMvcPath.contains("?"), false))
        {
            mvcPathForUpdate = updateMvcPath.split("\\?")[0];
            renderAjaxFormForUpdate = GetterUtil.getBoolean(getValueFromQueryString(updateMvcPath, "renderAjaxForm"), true);
        }
        updateFormURL.setParameter("mvcPath", mvcPathForUpdate);
        updateFormURL.setParameter("CMD", updateCMD);
        updateFormURL.setParameter("ENTITY", entityClass);
        // Update URL Creation -- ends
        try
        {
            if (renderAjaxFormForAdd)
            {
                createFormURL.setWindowState(LiferayWindowState.POP_UP);
            }
            if (renderAjaxFormForUpdate)
            {
                updateFormURL.setWindowState(LiferayWindowState.POP_UP);
            }
        }
        catch (Exception e)
        {
            logger.trace(e);
            logger.error("unable to create url for form and update" + e.getMessage());
        }
        // with popup
        if (isAddUpdateWithPopup())
        {
            out.append("function " + portletId + "updateRecord(recId){" + "modalPopup('Edit','" + updateFormURL.toString() + "&recId='+recId,"
                    + getPopupWidth() + "," + getPopupHeight() + ");" + "return false; } ");
            out.append("function " + portletId + "addRecord(){ " + "modalPopup('" + getLanguageValue(languageKeyPrefix + "_ADD") + "','"
                    + createFormURL.toString() + "'," + getPopupWidth() + "," + getPopupHeight() + ");" + "return false;} ");
        }
        else
        {
            out.append("function " + portletId + "updateRecord(recId){");
            // + "location.href='"+updateFormURL.toString()+"&recId='+recId'"
            //
            if (renderAjaxFormForUpdate)
            {
                out.append("displayPage('" + updateFormURL.toString()
                        + "&recId='+recId,'view-content-panel','showPageData','search-list-panel');return false; ");
            }
            else
            {
                out.append("location.href='" + updateFormURL.toString() + "&recId='+recId;");
            }
            //
            out.append("} ");
            out.append("function " + portletId + "addRecord(){ ");
            //
            if (renderAjaxFormForAdd)
            {
                out.append("displayPage('" + createFormURL.toString() + "','view-content-panel','showPageData','search-list-panel');return false;");
            }
            else
            {
                out.append("location.href='" + createFormURL.toString() + "';");
            }
            //
            out.append("} ");
            out.append("$(document).ready(function() {" +
                    "$('.alepo-list-search').on('shown.bs.collapse hidden.bs.collapse', function() {" +
                    "    syncAccordionIcon();" +
                    "});" +
                    "syncAccordionIcon();" +
                    "});");
            out.append("function showPageData(data) {" +
                    "$(\"#search-list-panel\").hide();" +
                    "$(\"#view-content-panel\").show();" +
                    "syncAccordionIcon();" +
                    "}");
            out.append("function " + tableIdentifier + "_cancelPage() {" +
                    "$(\"#search-list-panel\").show();" +
                    "$(\"#view-content-panel\").html(\"\");" +
                    "$(\"#view-content-panel\").hide();" +
                    tableIdentifier + ".draw(false);" +
                    "syncAccordionIcon();" +
                    "} ");
        }
        // with next page...
        out.append("</script>");
    }


    private String getValueFromQueryString(String path, String key)
    {
        try
        {
            Map<String, String> map = new HashMap<String, String>();
            String[] parameters = URLDecoder.decode(path.split("\\?")[1], "UTF-8").split("&");
            for (int i = 0; i < parameters.length; i++)
            {
                String firstPair = parameters[i];
                String[] nameValue = firstPair.split("=");
                map.put(nameValue[0], nameValue[1]);
            }
            return map.get(key);
        }
        catch (Exception e)
        {
            return StringPool.BLANK;
        }
    }


    /**
     * Returns the column definition.
     *
     * @return the column definations
     * @throws AlepoCustomException
     */
    private String getColumns()
    {
        String portletId = serviceContext.getThemeDisplay().getPortletDisplay().getId();
        StringBuilder outText = new StringBuilder();
        Integer linkColumnIndex = GetterUtil.getInteger(getLinkColumnIndex(), 1);
        int i = 0, totalColumns = columnDataMap.size() - 1;
        for (Map.Entry<String, String> entry : columnDataMap.entrySet())
        {
            String columnNameKey = entry.getKey().trim();
            String columnLangKey = getColumnLangKey(columnNameKey);
            // Derived columns
            String deleteItemColumnName = getColumnNameByIndex(GetterUtil.getInteger(getDeleteKeyColumnIndex(), 0));
            //
            String currentColumnName = getColumnNameByIndex(i);
            if (columnNameKey.equalsIgnoreCase("null") || columnNameKey.equalsIgnoreCase("details"))
            {
                outText.append("{'className':'dt-control','orderable':false,'data':null,'defaultContent':'<i class=\"fa-solid fa-angle-down\"></i>'} ");
            }
            else if (columnNameKey.equalsIgnoreCase("checkBox"))
            {
                String fnRenderString = ", \"render\": function ( data, type, row ) {"
                        + "return '<input type=\"checkbox\" name=\"deleteItem\" value=\"'+ row['" + deleteItemColumnName
                        + "'] + '\" onClick=\"checkAllRev(\\'deleteItem\\',\\'check\\',\\'" + tableIdentifier + "_delete-button\\',\\'"
                        + tableIdentifier + "-table\\');\" />'; " + "}";
                if (fnRenderFunctions.containsKey(StringPool.BLANK + i))
                {
                    fnRenderString = ", \"render\": function ( data, type, row ) { " + fnRenderFunctions.get(StringPool.BLANK + i) + " }";
                }
                outText.append(String.format("{ 'className':'chkbx-width','orderable': false, 'data': null, 'defaultContent': '' %s} ", fnRenderString));
            }
            else if (columnNameKey.startsWith("[eval]"))
            {
                columnNameKey = columnNameKey.replace("&sp&", StringPool.DOUBLE_SPACE);
                currentColumnName = currentColumnName.replace("[eval]", StringPool.BLANK).replace("&sp&", StringPool.DOUBLE_SPACE);
                String fnRenderString = StringPool.BLANK;
                if (fnRenderFunctions.containsKey(StringPool.BLANK + i))
                {
                    fnRenderString = ", \"render\": function (  data, type, row  ) { " + fnRenderFunctions.get(StringPool.BLANK + i) + " }";
                }
                outText.append(String.format("{'data' : '%s'  , 'name': '%s', 'title': '%s'  %s} ", currentColumnName, columnNameKey,
                        currentColumnName, fnRenderString));
            }
            else if (columnNameKey.equalsIgnoreCase("noLabel"))
            {
                String fnRenderString = StringPool.BLANK;
                if (fnRenderFunctions.containsKey(StringPool.BLANK + i))
                {
                    fnRenderString = ", \"render\": function (  data, type, row  ) { " + fnRenderFunctions.get(StringPool.BLANK + i) + " }";
                }
                outText.append(String.format("{'data': null, 'defaultContent': '' %s} ", fnRenderString));
            }
            else
            {
                String fnRenderString = StringPool.BLANK;
                if (fnRenderFunctions.containsKey(StringPool.BLANK + i))
                {
                    fnRenderString = ", \"render\": function (  data, type, row  ) { " + fnRenderFunctions.get(StringPool.BLANK + i) + " }";
                }
                else if (i == linkColumnIndex && fnRenderString.equals(StringPool.BLANK) && isShowUpdateLink())
                {
                    fnRenderString = ", \"render\": function (  data, type, row ) { return '<a href=\"#\" onclick=\"javascript:return " + portletId
                            + "updateRecord(\\''+row['" + deleteItemColumnName + "']+'\\');\">'+row['"
                            + getColumnNameByIndex(linkColumnIndex) + "']+'</a>' }";
                }
                else if (fnRenderString.equals(StringPool.BLANK) && columnNameKey.startsWith(dtConstant))
                {
                    fnRenderString = ", \"render\": function ( data, type, row ) { return toDateTimeFormat(row['" + currentColumnName + "']); }";
                }
                else if (fnRenderString.equals(StringPool.BLANK) && columnNameKey.startsWith(cfConstant))
                {
                    fnRenderString = getCurrencyFormater(i);
                    columnNameKey = columnNameKey.replace(cfConstant, StringPool.BLANK);
                }
                outText.append(String.format("{'data' : '%s'  , 'name': '%s', 'title': '%s'  %s} ", currentColumnName, columnNameKey,
                        getLanguageValue(columnLangKey), fnRenderString));
            }
            if (totalColumns != i)
            {
                outText.append(",");
            }
            i++;
        }
        return outText.toString();
    }


    private String getColumnLangKey(String columnNameKey)
    {
        try
        {
            if (columnNameKey.toUpperCase().contains(" AS "))
            {
                columnNameKey = getAliasColumnName(columnNameKey.toUpperCase());
            }
            return columnNameKey.replace("table.", StringPool.BLANK).replace(StringPool.PERIOD, StringPool.UNDERLINE);
        }
        catch (RuntimeException e)
        {
            return columnNameKey;
        }
    }


    private String getAliasColumnName(String columnNameKey)
    {
        Pattern pattern = Pattern.compile(" AS ");
        String[] splitParts = pattern.split(columnNameKey);
        return splitParts[1].trim();
    }


    private String getColumnNameByIndex(int index)
    {
        String columnName = ((String) columnDataMap.keySet().toArray()[index]);
        columnName = columnName.substring(columnName.lastIndexOf(StringPool.PERIOD) + 1, columnName.length());
        if (columnName.toUpperCase().contains(" AS "))
        {
            columnName = getAliasColumnName(columnName);
        }
        return columnName;
    }


    /**
     * Returns the column definition.
     *
     * @return the column definations
     */
    private String getColumnDefinations()
    {
        StringBuilder outText = new StringBuilder();
        int i = 0, totalColumns = columnDataMap.size() - 1;
        /**
         * Iterated over to get the column name
         */
        for (Map.Entry<String, String> entry : columnDataMap.entrySet())
        {
            String columnNameKey = entry.getKey();
            logger.debug("columnNameKey  : " + columnNameKey);
            String bVisible = String.valueOf(!hiddenColumns.contains(String.valueOf(i)));
            String bSortable = String.valueOf(sortedColumns.contains(String.valueOf(i)));
            // Derived columns
            String zerothColumn = ((String) columnDataMap.keySet().toArray()[0]);
            zerothColumn = zerothColumn.substring(zerothColumn.lastIndexOf(StringPool.PERIOD) + 1, zerothColumn.length());
            //
            String firstColumn = ((String) columnDataMap.keySet().toArray()[0]);
            firstColumn = firstColumn.substring(firstColumn.lastIndexOf(StringPool.PERIOD) + 1, firstColumn.length());
            //
            String currentColumn = ((String) columnDataMap.keySet().toArray()[0]);
            currentColumn = currentColumn.substring(currentColumn.lastIndexOf(StringPool.PERIOD) + 1, currentColumn.length());
            //
            outText.append(String.format("{'targets': %d, 'visible' : %s,'orderable': %s } ", i, bVisible, bSortable));
            //
            if (totalColumns != i)
            {
                outText.append(",");
            }
            i++;
        }
        return outText.toString();
    }


    /**
     * Returns the display.
     *
     * @param fldName the fld name
     * @return the display
     */
    public String getDisplay(String fldName)
    {
        fldName += "display";
        PortletMapClass portletMapClass = null;
        try
        {
            portletMapClass = FetchRoles.getPortletMapClass(getPortletId(serviceContext.getRequest()), serviceContext.getRequest(), user);
            Map<String, String> portletFieldAttrMap = portletMapClass.getPortletFieldAttrMap();
            if (portletFieldAttrMap.get(fldName) != null && !portletFieldAttrMap.get(fldName).equals(StringPool.BLANK))
                return portletFieldAttrMap.get(fldName);
            else
                return StringPool.BLANK;
        }
        catch (PortalException e)
        {
            logger.error("Exception while adding role base to data table add button because ," + e.getCause());
        }
        catch (SystemException e)
        {
            logger.error("Exception while adding role base to data table add button because ," + e.getCause());
        }
        catch (Exception e)
        {
            logger.error("Exception while adding role base to data table add button because ," + e.getCause());
        }
        return StringPool.BLANK;
    }


    @SuppressWarnings("deprecation")
    private PortletURL getImportURL()
    {
        PortletURL importUrl = null;
        try
        {
            String portletId = "importexport_WAR_liferayextension";
            Portlet portlet = new PortletImpl(serviceContext.getCompanyId(), portletId);
            importUrl = PortletURLFactoryUtil.create(serviceContext.getRequest(), portletId, portlet.getId(), PortletRequest.RESOURCE_PHASE);
            importUrl.setParameter("ENTITY", entityClass);
            importUrl.setParameter("struts_action", "/ase/importexport_action");
            importUrl.setParameter("CMD", "upload");
            importUrl.setWindowState(LiferayWindowState.POP_UP);
        }
        catch (WindowStateException e)
        {
            logger.error("Error occurred: " + e.getMessage());
        }
        catch (SystemException e1)
        {
            logger.error(e1);
            logger.error("Error occurred: " + e1.getMessage());
        }
        return importUrl;
    }


    @SuppressWarnings("deprecation")
    private PortletURL getExportURL()
    {
        PortletURL exportURL = null;
        try
        {
            String portletId = "importexport_WAR_liferayextension";
            Portlet portlet = new PortletImpl(serviceContext.getCompanyId(), portletId);
            exportURL = PortletURLFactoryUtil.create(serviceContext.getRequest(), portletId, portlet.getId(), PortletRequest.RESOURCE_PHASE);
            exportURL.setParameter("ENTITY", entityClass);
            exportURL.setParameter("struts_action", "/ase/importexport_action");
            exportURL.setParameter("CMD", "export");
            exportURL.setParameter("indices", "INDEX_HOLDER");
        }
        catch (SystemException e1)
        {
            logger.error(e1);
            e1.printStackTrace();
        }
        return exportURL;
    }


    /**
     * Returns the search table html.
     *
     * @param out the out
     * @return the search table html
     */
    @SuppressWarnings("deprecation")
    private String getSearchTableHTML(StringBuilder out)
    {
        // delete url
        PortletURL deleteURL = PortletURLFactoryUtil.create(serviceContext.getRequest(), serviceContext.getThemeDisplay().getPortletDisplay().getId(),
                serviceContext.getThemeDisplay().getPlid(), PortletRequest.ACTION_PHASE);
        deleteURL.setParameter("CMD", deleteCMD);
        deleteURL.setParameter("ENTITY", entityClass);
        if (!StringUtils.isEmpty(getDeleteParameters()))
        {
            String[] splitArr = StringUtils.split(getDeleteParameters(), ";");
            for (int i = 0; i < splitArr.length; i++)
            {
                String param = splitArr[i];
                if (!StringUtils.isEmpty(param))
                {
                    String[] params = StringUtils.split(param, "=");
                    if (params.length > 1)
                    {
                        deleteURL.setParameter(params[0], params[1]);
                    }
                }
            }
        }
        // form param
        String formId = tableIdentifier + "-list";
        out.append(String.format("<form id=\"%s\" name=\"" + serviceContext.getThemeDisplay().getPortletDisplay().getNamespace()
                + "fm\" action=\"%s\" method=\"post\">", formId, deleteURL.toString()));
        out.append(String.format(
                "<div class=\"alepo-list-header\"><div class=\"row\"><div class=\"col-auto generic-text-color list-header-align\">%s</div>",
                getLanguageValue(languageKeyPrefix + "_LIST")));
        String addButtonHTML = StringPool.BLANK;
        String deleteButtonHTML = StringPool.BLANK;
        String searchButtonHTML = StringPool.BLANK;
        String importButtonHTML = StringPool.BLANK;
        String exportButtonHTML = StringPool.BLANK;
        if (Boolean.valueOf(addVisible))
        {
            addButtonHTML = "<span " + getDisplay(tableIdentifier + "-" + "addbutton") + "><button type='button' id=\"add-button\" class=\"add-button float-right "
                    + formId + "_addbutton\" onclick=\"" + serviceContext.getThemeDisplay().getPortletDisplay().getId()
                    + "addRecord()\"><i class=\"fa-solid fa-plus btn-icon\"></i> " + getLanguageValue(languageKeyPrefix + "_ADD") + "</button></span>";
        }
        if (!StringUtils.isEmpty(enableImportExport))
        {
            importButtonHTML = "<button type='button' id=\"import-button\" class=\"import-button float-right\" onClick=\"javascript:openPopUpForImport('" + enableImportExport + "','" + getImportURL() + "',"
                    + tableIdentifier + ",'#" + formId + "','','json');\"><i class=\"fa-solid fa-file-import btn-icon\"></i> "
                    + getLanguageValue("IMPORT") + "</button>";
            exportButtonHTML = "<button type='button' id=\"export-button\"  style=\"display: none;\" class=\"export-button float-right\" onClick=\"javascript:confirmExport('delmultiple','" + getExportURL() + "'," + tableIdentifier
                    + ",'#" + formId + "','','json');\"><i class=\"fa-solid fa-file-export btn-icon\"></i> "
                    + getLanguageValue("EXPORT") + "</button>";
        }
        if (Boolean.valueOf(deleteVisible))
        {
            deleteButtonHTML = "<button type='button' id=\"" + tableIdentifier + "_delete-button\" class=\"delete-button float-right\" style=\"display: none;\" onClick=\"javascript:confirmDelRecords('delmultiple','" + deleteURL + "',"
                    + tableIdentifier + ",'#" + formId + "','','json');\"><i class=\"fa-regular fa-trash-can btn-icon\"></i> "
                    + getLanguageValue(languageKeyPrefix + "_DELETE") + "</button>";
        }
        // if (Boolean.valueOf(searchVisible) && !StringUtils.isEmpty(getSearchColumns()))
        // {
        // String searchFormId = tableIdentifier + "-search";
        // searchButtonHTML = String.format("<input id=\"search-button\"
        // class=\"search-button show-search\" type=\"Button\" value=\""
        // + getLanguageValue("SHOW_SEARCH") + "\" onClick=\"showSearch('#%s','#%s');\"
        // />", searchFormId, formId);
        // }
        out.append(String.format("<div class=\"col actions list-button-padding\">%s %s %s %s %s %s</div></div></div><div class=\"alepo-list-body\">",
                addButtonHTML, searchButtonHTML, importButtonHTML, exportButtonHTML, deleteButtonHTML, GetterUtil.getString(actionHTML)));
        // table processing
        String tableId = tableIdentifier + "-table";
        out.append("<table id=\"" + tableId + "\" class=\"display\"> <thead> <tr class=\"portlet-section-header results-header\">");
        // get
        for (Map.Entry<String, String> entry : columnDataMap.entrySet())
        {
            if (entry.getKey().equalsIgnoreCase("checkBox"))
            {
                String checkBox = "<input type=\"checkbox\" name=\"check\" onClick=\"checkAll(this,'deleteItem','" + tableIdentifier
                        + "_delete-button');\"/>";
                logger.info("checkBox" + checkBox);
                out.append("<th>" + checkBox + "</th>");
            }
            else if (entry.getKey().startsWith("[eval]"))
            {
                String evalString = entry.getKey().replace("[eval]", StringPool.BLANK).replace("&sp&", StringPool.DOUBLE_SPACE);
                logger.info("evalString :" + evalString);
                out.append("<th>" + evalString + "</th>");
            }
            else if (entry.getKey().equalsIgnoreCase("null") || entry.getKey().equalsIgnoreCase("noLabel"))
            {
                out.append("<th></th>");
            }
            else
            {
                out.append("<th>" + getLanguageValue(entry.getValue()) + "</th>");
            }
        }
        out.append("</tr></thead><tbody><tr><td colspan='" + columnDataMap.size()
                + "'class=\"dataTables_empty\">Loading data from server</td></tr></tbody></table></form></div>");
        return tableId;
    }


    private String getCurrencyFormater(int i)
    {
        String columnName = getColumnNameByIndex(i);
        String fnRenderString = ", \"fnRender\": function ( data, type, row ) { return currencyFormater( row['" + columnName + "'],\"" + decimalPlaces
                + "\"); }";
        return fnRenderString;
    }
}
