<%@ include file="../init.jsp"%>
<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import="com.liferay.portal.service.LayoutLocalServiceUtil"/>

<%
	String customerType;
	String recId1 = (String) request.getParameter("recId");
	Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(recId1));
%>



<%if(subscriber.isPrepaid()){%>
	<script type="text/javascript">
		jQuery.get('/group/admin/noncycliccustomerinsight',function(data){
			var mystyle="<style>#banner,#navbar,#lfr-tools,#footer,.portlet-borderless-bar ,.header-info {display:none}</style>";
			var doc = document.getElementById('tablue-iframe').contentWindow.document;
			doc.open();
			doc.write(mystyle+data);
			doc.close();
		});
	</script>
<%}else{%>
	<script type="text/javascript">	
		jQuery.get('/group/admin/cycliccustomerinsight',function(data){
			var mystyle="<style>#banner,#navbar,#lfr-tools,#footer,.portlet-borderless-bar,.header-info{display:none}</style>";
			var doc = document.getElementById('tablue-iframe').contentWindow.document;
			doc.open();
			doc.write(mystyle+data);
			doc.close();
		});	
	</script>
<%}%>

<br/>
<br/>
<br/>
<table width="100%">
	<td width="5%"> </td>
	<td width="95%"><iframe id="tablue-iframe" style="width:95%;height:1000px;border:none;" ></iframe> </td>
</table>




