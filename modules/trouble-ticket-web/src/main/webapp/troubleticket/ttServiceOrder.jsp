<%@ include file="../init.jsp"%>
<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import="com.alepo.product.ase.common.utils.ConfUtil" />

<% 
    String recId = request.getParameter("recId");
	String omsURL = "";
	if (recId != null && !recId.isEmpty()) 
	{
	    Map<String, String> omsMap = ConfUtil.getInstance().getKeyValues("[ExternalSystems]", "admin.conf");
	    omsURL = omsMap.get("OMSServerEndPoint") + "?j_username=" + omsMap.get("OMSUsername") +
	       	            "&j_password=" + omsMap.get("OMSPassword") +
	           	        "&d-8073012-fn_TROUBLETICKETINDEX=" + recId;
	}
%>

<html>
<head>
    <style>
        table {
            width: 100%;
        }

        iframe {
            border-style: none;
            width: 100%;
            height: 600px;
        }

        .ui-dialog {
            top: 0px !important;
        }
    </style>
</head>
<body>
    <table>
        <tr>
            <td><iframe id="iframe" src="<%=omsURL%>"></iframe></td>
        </tr>
    </table>
</body>
</html>