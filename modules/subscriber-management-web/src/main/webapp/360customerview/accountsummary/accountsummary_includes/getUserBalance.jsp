<%@page import="com.alepo.product.ase.model.BillingPolicy"%>
<%@page import="com.alepo.product.ase.service.BillingPolicyLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.service.SubscriberLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.Subscriber"%>
<%@page import="java.util.Map"%>
<%@page import="java.text.DecimalFormat"%>
<%@page import="com.liferay.portal.kernel.json.JSONFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.json.JSONObject"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.liferay.portal.kernel.util.ParamUtil"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>


<%
    String totalBalance = "0";
    String usersTotalBalance = "<font color='RED'>Failed to retrieve.</font>";
    JSONObject json = JSONFactoryUtil.createJSONObject();

    Map<String, String> constantsMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
    String currencySymbol = constantsMap.get("CurrencySymbol");
    String userId = ParamUtil.getString(request, "userid");
    try
    { // External Charging gateway
		Subscriber subscriber=SubscriberLocalServiceUtil.getSubscriber(userId);
        double userTotalBalance = subscriber.getUserPaymentBalance();
        BillingPolicy billingPolicy=BillingPolicyLocalServiceUtil.getBillingPolicy(subscriber.getBillingPolicyIndex());
        DecimalFormat df = new DecimalFormat(constantsMap.get("currencyFormat"));
        totalBalance = df.format(userTotalBalance);
        usersTotalBalance = currencySymbol + " " + totalBalance + "/"+billingPolicy.getMaxPaymentDebt();
        
        json.put("usersTotalBalance", usersTotalBalance);
        out.print(json.toString());
    }
    catch (Exception e)
    {
        totalBalance = "<font color='RED'>Failed to retrieve.</font>";
        json.put("usersTotalBalance", totalBalance);
        out.print(json.toString());       
    }
    finally
    {
        out.close();
    }
%>