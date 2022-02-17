<%@page import="java.util.regex.Matcher"%>
<%@page import="java.util.regex.Pattern"%>
<%@page import="com.alepo.product.ase.service.ConfNodeLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.ConfNode"%>
<%@page import="com.alepo.product.ase.model.ConfNodeType"%>
<%@page
	import="com.alepo.product.ase.service.ConfNodeTypeLocalServiceUtil"%>
<%@ include file="../init.jsp"%>
<%
    ConfNode node = ConfNodeLocalServiceUtil.getConfNode(Integer.parseInt(request.getParameter("nodeId")));
    ConfNodeType nodeType = ConfNodeTypeLocalServiceUtil.getConfNodeType(node.getNodeType());
    String probeParamString = nodeType.getParams();
    Matcher mat = Pattern.compile("PROBE\\[(.*?)\\]").matcher(probeParamString);
    if (mat.find())
    {
        //Pattern pat1 = Pattern.compile("(.*?)=(.*?),");
        Matcher mat1 = Pattern.compile("url=(.*?),").matcher(mat.group(1));
        if (mat1.find())
        {
            String url = mat1.group(1);
            url = url.replace("HOST", node.getHostAddress());
%>
<iframe src="<%=url%>" height="100%"
	style="width: 100%; border: none; height: 100%;">

</iframe>

<%
    }
  }
%>