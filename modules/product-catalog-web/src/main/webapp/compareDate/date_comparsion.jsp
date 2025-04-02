<%@ page import="java.util.Date" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.alepo.se.workflow.utils.DateParserHelper" %>
<%@ page import="com.alepo.se.administrator.conf.ConfUtil" %>
<%@ page import="com.alepo.se.utils.constants.StringPoolExt" %>
<%@ page import="com.liferay.portal.kernel.log.Log" %>
<%@ page import="com.liferay.portal.kernel.log.LogFactoryUtil" %>


<%!
private static final Log _log = LogFactoryUtil.getLog("date_comparsion.jsp");
public boolean showActiveDiscountPolicy(Date startDate, Date endDate) {
    if (startDate == null && endDate == null) {
        return true;
    }

    try 
    {
        Date currentDate = new Date();
        SimpleDateFormat dateFormat = new SimpleDateFormat(
            ConfUtil.get("admin.date.format") + " " + 
            ConfUtil.get("admin.time.format")
        );

        Date parsedStartDate = null;
        Date parsedEndDate = null;

        if (startDate != null) {
            String startDateRange = dateFormat.format(startDate);
            parsedStartDate = DateParserHelper.getInstance().parseDate(startDateRange, StringPoolExt.EQ, "startDate");
        }

        if (endDate != null) {
            String endDateRange = dateFormat.format(endDate);
            parsedEndDate = DateParserHelper.getInstance().parseDate(endDateRange, StringPoolExt.EQ, "endDate");
        }

        if (startDate == null && parsedEndDate != null) {
            return currentDate.before(parsedEndDate) || currentDate.equals(parsedEndDate);
        } else if (parsedStartDate != null && endDate == null) {
            return currentDate.after(parsedStartDate) || currentDate.equals(parsedStartDate);
        } else if (parsedStartDate != null && parsedEndDate != null) {
            return (currentDate.after(parsedStartDate) || currentDate.equals(parsedStartDate)) && 
                   (currentDate.before(parsedEndDate) || currentDate.equals(parsedEndDate));
        }
        
        return false;
    } catch (Exception e) {
        _log.error(e.getMessage(), e);
        return false;
    }
}
%>