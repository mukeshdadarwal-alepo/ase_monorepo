<%@ include file="../init.jsp"%>



<%
	String customerType;
	String recId1 = (String) request.getParameter("recId");
	Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(recId1));
%>



<%if(subscriber.isPrepaid()){%>
	<script type="text/javascript">
		jQuery.get('/group/admin/noncycliccustomerinsight?p_p_state=pop_up',function(data){
			var mystyle="<style>#banner,#navbar,#lfr-tools,#footer,.portlet-borderless-bar{display:none}.moon .layout-bg{background-color: var(--alepo-dark700) !important;}</style>";
			var doc = document.getElementById('tablue-iframe').contentWindow.document;
			doc.open();
			doc.write(mystyle+data);
			doc.close();
		});
	</script>
<%}else{%>
	<script type="text/javascript">	
		jQuery.get('/group/admin/cycliccustomerinsight?p_p_state=pop_up',function(data){
			var mystyle="<style>#banner,#navbar,#lfr-tools,#footer,.portlet-borderless-bar{display:none}.moon .layout-bg{background-color: var(--alepo-dark700) !important;}</style>";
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
	<td width="5%"></td>
	<td width="95%"><iframe id="tablue-iframe" style="width:95%;height:600px;border:none;" ></iframe> </td>
</table>


