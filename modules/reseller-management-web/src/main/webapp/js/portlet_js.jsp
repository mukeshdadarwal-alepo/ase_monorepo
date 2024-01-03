<%@page import="com.alepo.ase.utils.CommonUtils"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="javax.portlet.WindowState"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%
	WindowState state = renderRequest.getWindowState();
	if (state != null && state.toString().equals(LiferayWindowState.POP_UP.toString())){%>
    	<script type="text/javascript" language="javascript" src="/wintersky-theme/javascript/ase/common.js?t=<%=request.getSession().getCreationTime()%>"></script>
    	<style type="text/css">
            @import "/wintersky-theme/css/ase/common.css";
    	</style>
<%	}%>

<script type="text/javascript">

	function <portlet:namespace/>checkAll(obj) {
		var items = document.getElementsByName("<portlet:namespace/>deleteItem");
		for (var i=0; i<items.length; i++) {
			items[i].checked = obj.checked;
		}
		<portlet:namespace/>checkDeleteAll();
	}
	
	function <portlet:namespace/>confirmDel(param, url) {
		msg = "Are you sure you want to delete record(s)?";
		if(param == "delmultiple") {
			if(<portlet:namespace/>getCheckedCount()==0){
				alert("No Items are selected !");
			} else {
				msg = "Are you sure you want to delete record(s)?";
				if(confirm(msg)) {
					document.<portlet:namespace/>fm.submit();
				}
			}
		} else if (param == "del") {
			if(confirm(msg)) {
				document.<portlet:namespace/>fm.submit();
			}
		} else {
			if(confirm(msg)) {
				document.<portlet:namespace/>fm.action = document.<portlet:namespace/>fm.action + "&deleteItem=" + param;
				document.<portlet:namespace/>fm.submit();
			}
		}
	}
	
	function <portlet:namespace/>confirmDelRecords(param, url, oTable, resultId, message, type) {
		if (typeof message != "undefined" && message.length > 0){
			msg = message;
		}
		else{
			msg = "Are you sure you want to delete records?";
		}
		var responseType = 'html'
		if (typeof type != "undefined" && type.length > 0){
			responseType = type;
		}
		if(param == "delmultiple") {
			if(<portlet:namespace/>getCheckedCount()==0){
				alert("No Items are selected !");
			} else {
				if (typeof message != "undefined" && message.length > 0){
					msg = message;
				}
				else{
					msg = "Are you sure you want to delete records?";
				}
				if(confirm(msg)) {
					document.getElementsByName("<portlet:namespace/>check")[0].checked = false;
					if (responseType=='json'){
						var items = document.getElementsByName("<portlet:namespace/>deleteItem");
						var data = { 'deleteItem' : []};
						for (i=0; i< items.length; i++)
						{
					        if(items[i].checked)
					        {
					        	//url = url + "&deleteItem=" + items[i].value;
							data['deleteItem'].push(items[i].value);
					        }
						}
						var actionHTML;
						actionHTML = $('.actions').html();								
						$('.actions').html('<span class="processing">&nbsp;</span>');
						 $.ajax({
							url:  url,
							type: 'POST',
							dataType: 'json',
							data : data,
							beforeSubmit: function(){								
								$('.response').remove();
								return true;
							},
							success:    function(data) {
							
							   $('.actions').html(actionHTML);
								if(data.statusCode == 0)
								{
									$(oTable).parent('<legend>').parent('<fieldset>').before('<span class="response portlet-msg-success"> '+ data.statusText +' </span>');
									oTable.fnDraw(true);
									$('#delete-button').css('display', 'none');
								}
								else
								{
									$(oTable).parent('<legend>').parent('<fieldset>').before('<span class="response portlet-msg-error"> '+ data.statusText +' </span>');
								}
								$(".response").fadeOut(60000);
							},
							error: function(data)
							{
							}
						});
					}
					else{
						var items = document.getElementsByName("<portlet:namespace/>deleteItem");
						for (i=0; i< items.length; i++)
						{
					        if(items[i].checked)
					        {
					        	url = url + "&deleteItem=" + items[i].value;
					        }
						}
						$.ajax({
							url:  url,
							type: 'POST',
							dataType: 'html',
							beforeSend: function(){
								$('.response').remove();
								$.blockUI({ message: '<h3><img src="<%=ctxPath%>/html/images/wait30trans.gif" /> Processing...</h3>' });
								return true;
							},
							success: function(result) {
								$(resultId).before(result);
								oTable.fnDraw(false);
								$.unblockUI();
							}
						});
					}
				}
			}
		} else if (param == "del") {
			if(confirm(msg)) {
				submitForm(document.hrefFm, url);
			}
		} else {
			if(confirm(msg)) {
				url = url + "&deleteItem=" + param;
				submitForm(document.hrefFm, url);
			}
		}
	}
	
	function <portlet:namespace/>checkAllRev() {

		var items = document.getElementsByName("<portlet:namespace/>deleteItem");
		size = items.length;
		if(size == <portlet:namespace/>getCheckedCount()) {
			document.getElementsByName("<portlet:namespace/>check")[0].checked = true;

		} else {
			document.getElementsByName("<portlet:namespace/>check")[0].checked = false;
		}
		<portlet:namespace/>checkDeleteAll();
	}
	
	function <portlet:namespace/>getCheckedCount() {
		var items = document.getElementsByName("<portlet:namespace/>deleteItem");
		checkedCount=0;
		for (i=0; i< items.length; i++)
		{
	        if(items[i].checked)
	        {
	        	checkedCount += 1;
	        }
		}
		return checkedCount;
	}

	function <portlet:namespace/>checkDeleteAll() {
		var items = document.getElementsByName("<portlet:namespace/>deleteItem");
		checkedCount=0;
		for (i=0; i< items.length; i++)
		{
	        if(items[i].checked)
	        {
	            checkedCount += 1;
	        }
		}
       	if(checkedCount >= 1){
			$('#delete-button').css("display","");
			$('.delete-button').css("display","");
       	}else{
       		$('#delete-button').css("display","none");
       		$('.delete-button').css("display","none");
       	}

		return false;
	}

</script>