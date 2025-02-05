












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
        DecimalFormat df = new DecimalFormat(constantsMap.get("UICurrencyFormat"));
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