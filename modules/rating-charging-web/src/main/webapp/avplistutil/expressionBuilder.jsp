<%@ include file="../init.jsp"%>
<%@page import="com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.kernel.dao.orm.OrderFactoryUtil"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.dao.orm.DynamicQuery"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.liferay.portlet.PortletURLImpl"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@page import="com.alepo.product.ase.service.BankTypesLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.common.utils.AseInfoLogger"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="com.alepo.product.ase.model.BankTypes"%>
<%@page import="com.alepo.se.crm.rc.utils.tools.ajax.AjaxHelper"%>
<%@page import="org.apache.commons.lang.StringEscapeUtils"%>
<%@page import="java.lang.reflect.Field"%>
<%@page import="java.util.Map"%>
<%@page import="java.util.HashMap"%>
<%@page import="org.apache.commons.lang.StringUtils"%>
<%@page import="java.lang.reflect.Method"%>
<%@page import="java.util.Date"%>

<%
List<RequestType> lstRequestType = RequestTypeLocalServiceUtil.getRequestTypes(0, (RequestTypeLocalServiceUtil.getRequestTypesCount()));

	com.liferay.portal.kernel.dao.orm.Order defaultOrder = OrderFactoryUtil.asc("bankTypeIndex");
	Object[] bankCategoryArray = {new Integer(2), new Integer(3)};
	DynamicQuery bankNameQuery = DynamicQueryFactoryUtil.forClass(BankTypes.class).add(PropertyFactoryUtil.forName("bankCategory").in(bankCategoryArray)).addOrder(defaultOrder);
	List<Object> bankTypesList1 = BankTypesLocalServiceUtil.dynamicQuery(bankNameQuery);
	
	Map<String,String> systemFunctionsObj = ConfUtil.getInstance().getKeyValues("SystemFunction", "admin.conf");
	
	Map<String, String> _configProperties = ConfUtil.getConfiguration("admin", "", "PCRFENTITYCOLUMNS");
	String[] colNames = StringUtils.split(_configProperties.get("Subscriptions"), ",");
	Map<String, String> dataArr = new HashMap<String, String>();
	Map<String,String> subscriptionFieldMap = new HashMap<String, String>();
	
	for(int i = 0; i < colNames.length; i++) {
		String[] columnArray = colNames[i].trim().split(":");
		String columnName = columnArray[0].trim();
		String dataType = columnArray[1].trim();
		if(columnArray.length > 2) {
			dataType = dataType + ":" +columnArray[2];
		} else {
			if(columnArray.length == 2) {
				dataType = dataType + ":0";
			}
		}
		subscriptionFieldMap.put(""+i,columnName+"@"+dataType);
		dataArr.put(""+i,columnName);
	}
	
	String policy_war = "avputil_WAR_rating-charging-5.2.3.1";
	long plidVal = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, policy_war); 
%>

    <style type="text/css">
        .head{
            /* for IE */
            filter: alpha(opacity=50);
            /* CSS 3 standard */
            opacity: 0.5;
        }
        select{
        	min-width: 10px;
        }
        .seperator
        {
            border-left: 2px solid brown;
            margin: 10px 5px 10px 5px;
            height: 100%;
        }
        .alert{
        	color: red;
        }
        div select, div input{
	    margin: 2px; 
	}
	.query{
		overflow-x: auto; 
		overflow-y: auto; 
		height:350px;
		white-space: nowrap; 
		width:900px
	}
	img{
		margin-top: 5px;
	}
	a:hover img {border: 1px solid #0000ff;}
	
    </style>
    
    <script src="/policyconfiguration-5.2.3.1/html/js/json2.js" type="text/javascript"></script>
    
	<script type="text/javascript">
	var addqueryroot = function (sel, isroot) {
	$(sel).append(rootcondition);
	
    var q = $(sel).find('table');
    var l = q.length;
    var elem = q;
    if (l > 1) {
        elem = $(q[l - 1]);
    }
    //If root element remove the close image
    if (isroot) {
		elem.find('td >.remove').remove();
    }
    else {
        elem.find('td >.remove').click(function () {
            // td>tr>tbody>table
			$(this).parent().parent().parent().parent().remove();
			
        });
    }
	<%	Set<String> sysKeySet1 = systemFunctionsObj.keySet();
		Iterator<String> setSysIterator1 = sysKeySet1.iterator();
		while(setSysIterator1.hasNext()) 
		{
		    String keySysFun1 = setSysIterator1.next();
		    String valueSysFun1 = systemFunctionsObj.get(keySysFun1);
	%>
			systemFunctionMap.set('<%=keySysFun1%>','<%=valueSysFun1%>');
	<% 	} %>
	
	 // Add the default staement segment to the root condition
    elem.find('td >.querystmts').append(statement);
    var ruleConditionMain = elem.find('td >.querystmts').find('div >.ruleCondition');
	ruleConditionMain.change(function(){
	               
		if($(this).val() == 'reqType'){
			($(this).siblings('.requestType').css('display', ''));
			($(this).siblings('.banks').hide());
			($(this).siblings('.subscription').hide());
			($(this).siblings('.subscriptionFileds').css('display', 'none' ));
			($(this).siblings('.value').css('display', 'none' ));
			($(this).siblings('.subscriptionFiledCondition').css('display', 'none' ));
			($(this).siblings('.subscriptionBalanceCondition').css('display', 'none' ));
			($(this).siblings('#dataUnit').hide());
			($(this).siblings('#timeUnit').hide());
			($(this).siblings('.systemFunction').hide());
			($(this).siblings('.requestCondition').show());
		}else if ($(this).val() == 'subField'){
			($(this).siblings('.requestType').hide());
			($(this).siblings('.banks').hide());
			($(this).siblings('.subscription').hide());
			($(this).siblings('.subscriptionFileds').css('display', ''));
			($(this).siblings('.value').css('display', '' ));
			($(this).siblings('.subscriptionFiledCondition').css('display', '' ));
			($(this).siblings('.subscriptionBalanceCondition').css('display', 'none' ));
			($(this).siblings('#dataUnit').hide());
			($(this).siblings('#timeUnit').hide());
			if($(this).siblings('.systemFunction').val()!=null){
				($(this).siblings('.systemFunction').show());
			}else{
				($(this).siblings('.systemFunction').hide());
			}
			($(this).siblings('.requestCondition').hide());
			onChangeSubscriptionField($(this).siblings('.subscriptionFileds'));
		}else if ($(this).val() == 'subBalance'){
			($(this).siblings('.requestType').hide());
			($(this).siblings('.banks').css('display', ''));
			($(this).siblings('.subscription').css('display', ''));
			($(this).siblings('.subscriptionFileds').hide());
			($(this).siblings('.value').css('display', '' ));
			($(this).siblings('.value').val('' ));
			($(this).siblings('.subscriptionFiledCondition').css('display', 'none' ));
			($(this).siblings('.subscriptionBalanceCondition').css('display', '' ));
			($(this).siblings('#dataUnit').hide());
			($(this).siblings('#timeUnit').hide());
			($(this).siblings('.systemFunction').hide());
			($(this).siblings('.requestCondition').hide());
			balanceOnchange($(this).siblings('.banks'));
		}
    });

    // Add the head class to the first statement
    elem.find('td >.querystmts div >.remove').click(function () {
	
            $(this).parent().remove();
        });
    // Handle click for adding new statement segment
    // When a new statement is added add a condition to handle remove click.
    elem.find('td div >.add').click(function () {
	         
        $(this).parent().siblings('.querystmts').append(statement);
        var stmts = $(this).parent().siblings('.querystmts').find('div >.remove').filter(':not(.head)');
        stmts.unbind('click');
        stmts.click(function () {
            $(this).parent().remove();
	});

	var ruleCondition = $(this).parent().siblings('.querystmts').find('div >.ruleCondition');
        ruleCondition.change(function(){
		 
		if($(this).val() == 'reqType'){
		
			($(this).siblings('.requestType').show());
			($(this).siblings('.banks').hide());
			($(this).siblings('.subscription').hide());
			($(this).siblings('.subscriptionFileds').hide());
			($(this).siblings('.value').hide());
			($(this).siblings('.subscriptionFiledCondition').hide());
			($(this).siblings('.subscriptionBalanceCondition').hide());
			($(this).siblings('#dataUnit').hide());
			($(this).siblings('#timeUnit').hide());
			($(this).siblings('.systemFunction').hide());
			($(this).siblings('.requestCondition').show());
			
		}
		else if ($(this).val() == 'subField'){
			($(this).siblings('.requestType').hide());
			($(this).siblings('.banks').hide());
			($(this).siblings('.subscription').hide());
			($(this).siblings('.subscriptionFileds').css('display', ''));
			($(this).siblings('.requestCondition').hide());
			($(this).siblings('.value').css('display', '' ));
			($(this).siblings('.subscriptionFiledCondition').css('display', '' ));
			($(this).siblings('.subscriptionBalanceCondition').css('display', 'none' ));
			($(this).siblings('#dataUnit').hide());
			($(this).siblings('#timeUnit').hide());
			if($(this).siblings('.systemFunction').val()!=null){
				($(this).siblings('.systemFunction').show());
			}else{
				($(this).siblings('.systemFunction').hide());
			}
			onChangeSubscriptionField($(this).siblings('.subscriptionFileds'));
		}
		else if ($(this).val() == 'subBalance'){
			($(this).siblings('.requestType').hide());
			($(this).siblings('.banks').css('display', ''));
			($(this).siblings('.subscription').css('display', ''));
			($(this).siblings('.subscriptionFileds').hide());
			($(this).siblings('.value').css('display', '' ));
			($(this).siblings('.subscriptionFiledCondition').css('display', 'none' ));
			($(this).siblings('.subscriptionBalanceCondition').css('display', '' ));
			balanceOnchange($(this).siblings('.banks'));
			
			
			($(this).siblings('.systemFunction').hide());
			($(this).siblings('.requestCondition').hide());
		}
	});
	
    });
	
	// Handle click to add new root condition
    elem.find('td div > .addroot').click(function () {
        addqueryroot($(this).parent(), false);		
    });
   return elem.find('td >.querystmts'); 
};

	var systemFunctionMap = new Map();
	var subscriptionMap = new Map();
	var dataArr = [];
	

	$(document).ready(function () {
			<%for(int i=0;i<subscriptionFieldMap.size();i++){
				String[] temp = subscriptionFieldMap.get(""+i).split("@");%>
				subscriptionMap.set('<%=temp[0]%>','<%=temp[1]%>');
			<%}%>
			<%for(int i=0;i<dataArr.size();i++){%>
				dataArr[i] = '<%=dataArr.get(i)%>';
			<%}%>
			
			$('.save-button').click(function(){
				if($('#policyRuleName').val()==''){
					alert('Please specify the Policy rule name.');
					return false;
				}
				var query = {};
                query = getConditions('.query > table');
                var l = JSON.stringify(query);
				$("#lua-scripts-generated").val(l);
				var footer = '\nthen\n \t \t PolicyConfig="'+$('#policyRuleName').val()+'"\n \t \t PolicyRules[#PolicyRules + 1]=PolicyConfig\nreturn PolicyRules\nend';
				var allScript = 'if'+$("#lua-script").val()+footer;
				$('#generatedScript').val(allScript);
				$('#rule').val($('#lua-script').val());
				ruleLastUpdatedOnFlag=1;
				$.blockUI({ message: '<h3>Saving rule. Please wait....!</h3>' });
				setTimeout($.unblockUI, 2000); 
				//Liferay.Popup.close(this);
			});
			
			//addqueryroot('.query', true);
			//$(".remove",$('.query')).click();
			
			$(document).bind("click keydown keyup", bigBro);
			
			
			<%	Set<String> sysKeySet = systemFunctionsObj.keySet();
			Iterator<String> setSysIterator = sysKeySet.iterator();
			while(setSysIterator.hasNext()) 
			{
				String keySysFun = setSysIterator.next();
				String valueSysFun = systemFunctionsObj.get(keySysFun);
			%>
					systemFunctionMap.set('<%=keySysFun%>','<%=valueSysFun%>');
			<% 	} %>
	    });
        function bigBro(e) {
			var con = getConditions('.query >table');
			test= '';
				var k = getQuery(con,0);
				$('#lua-script').val(k);
				//editorOnForm.setValue(k);
        }

	function populateRuleCondition(jsonObj,parent){
		var operator = jsonObj.operator;	
		var expressions = jsonObj.expressions;	
		
		var nestedexpressions = jsonObj.nestedexpressions;
		
		$("td:first select",$(parent)).val(operator);
		for(var i=0;i<expressions.length;i++){		
			var expressionsObj = expressions[i];
			$(".add",$(parent)).click();
			var stmObj = $(".querystmts div:last",$(parent));
			$(".ruleCondition",$(stmObj)).val(expressionsObj.rule);
			
			if(expressionsObj.rule=='reqType'){
				$(".requestType",$(stmObj)).val(expressionsObj.requestType);
			}else if(expressionsObj.rule=='subField'){
				$(".subscriptionFileds",$(stmObj)).val(expressionsObj.subscriptionFiled);
				$(".subscriptionFiledCondition",$(stmObj)).val(expressionsObj.subscriptionFiledCondition);
				if(expressionsObj.systemFunction!=null){
					$(".systemFunction",$(stmObj)).show();
					$(".systemFunction",$(stmObj)).val(expressionsObj.systemFunction);
				}else{
					$(".systemFunction",$(stmObj)).hide();
					$(".value",$(stmObj)).val(expressionsObj.val);
				}
			}else if(expressionsObj.rule=='subBalance'){
				$(".banks",$(stmObj)).val(expressionsObj.bank);
				$(".subscription",$(stmObj)).val(expressionsObj.subscription);
				$(".subscriptionBalanceCondition",$(stmObj)).val(expressionsObj.subscriptionBalanceCondition);
				balanceOnchange($(stmObj));
				if(expressionsObj.bankType=='2'){
					$(".timeUnit",$(stmObj)).show();
					$(".timeUnit",$(stmObj)).val(expressionsObj.timeUnit);
				}else if(expressionsObj.bankType=='3'){
					$(".dataUnit",$(stmObj)).show();
					$(".dataUnit",$(stmObj)).val(expressionsObj.dataUnit);
				}
				$(".value",$(stmObj)).val(expressionsObj.val);
			}
			$(".ruleCondition",$(stmObj)).change();			
		}
		
		for(var i=0;i<nestedexpressions.length;i++){		
			console.log(JSON.stringify(nestedexpressions[i]));
			var parentElem = addqueryroot($('td div > .addroot:first',$(parent)).parent(), false);		  
			$(".remove",$(parentElem)).click();	
			populateRuleCondition(nestedexpressions[i],$(parentElem).parent().parent());
		}
	}

	//Helps in creating a structure will help later.
	function makeStruct(names) {
		var names = names.split(' ');
		var count = names.length;
		function constructor() {
			for (var i = 0; i < count; i++) {
				this[names[i]] = arguments[i];
			}
		}
		return constructor;
	}

	var rootcondition = '<table style="margin:5px;" ><tr><td  ><a href="javascript:;;" class="remove" ><img align="top" src="/ocs-businessconfig-5.2.3.1/html/images/remove.png" alt="Remove" class="remove" /></a><select><option value="and">And</option><option value="or">Or</option></select></td>';
	rootcondition += '<td class="seperator"><div class="querystmts"></div><div><a href="javascript:;;" class="add" ><img class="add" style="cursor:pointer"  src="/ocs-businessconfig-5.2.3.1/html/images/add.png" alt="Add" /></a>&nbsp;&nbsp;<a href="javascript:;;" class="addroot" ><img src="/ocs-businessconfig-5.2.3.1/html/images/Nested.png" class="addroot" style="cursor:pointer" /></a></div>';	
	rootcondition += '</td></tr></table>';

	var statement = '<div>';

	statement += '<select class="ruleCondition">';
	statement += '<option value="reqType">Request Type</option>';
	statement += '<option value="subField">Subscription Field</option>';
	statement += '<option value="subBalance">Subscription Balance</option>';
	statement += '</select>';
	
	statement += '<select class="subscriptionFileds" id="subscriptionField" style="display: none" onchange="onChangeSubscriptionField(this)">';
	<%for(int j = 0; j < dataArr.size(); j++) {%>
	statement += '<option value="<%=dataArr.get(""+j)%>" ><%=dataArr.get(""+j)%></option>';
	<%}%>
	statement += '</select>';
	statement += '<select class="banks" style="display: none" id="subscriptionBalance" onchange="balanceOnchange(this)" >';
	<%
	for(Object obj : bankTypesList1) {
	BankTypes bankTypesObj = (BankTypes)obj;
	%>
	statement += '<option title="<%=bankTypesObj.getBankCategory()%>" value="<%=bankTypesObj.getBankTypeIndex() %>" ><%=bankTypesObj.getBankName() %></option>';
	<%}%>	
	statement += '</select>';
	statement += '<select class="subscription" style="display: none" >';
	statement += '<option value="usage">Usage</option>';
	statement += '<option value="balance">Balance</option>';
	statement += '</select>';
	

	statement += '<select class="subscriptionFiledCondition" style="display: none">';
	statement += '<option value="contains">Contains</option>';
	statement += '<option value="doesNotContains">Does Not Contains</option>';
	statement += '<option value="equals">Equals</option>';
	statement += '<option value="notEquals">Not Equals</option>';
	statement += '<option value="lessThan">Less Than</option>';
	statement += '<option value="lessThanEquals">Less Than Equals</option>';
	statement += '<option value="greaterThan">Greater Than</option>';
	statement += '<option value="greaterThanEquals">Greater Than Equals</option>';
	statement += '</select>';
	statement += '<select style="width : 3.5cm; display: none;" name="<portlet:namespace/>systemFunction" class="systemFunction" id="subscriptionFieldDesc"></select>';

	statement += '<select class="subscriptionBalanceCondition" style="display: none" id="subscriptionBalanceLogical" >';
	statement += '<option value="EQUALS">EQUALS</option>';
	statement += '<option value="LESSTHAN">LESS THAN</option>';
	statement += '<option value="LESSTHANEQUALS">LESS THAN OR EQUALS</option>';
	statement += '<option value="GREATERTHANEQUALS">GREATER THAN OR EQUALS</option>';
	statement += '<option value="GREATERTHAN">GREATER THAN</option>';
	statement += '</select>';

	statement += '<select  id="dataUnit" class="dataUnit" style="display: none">';
	statement += '<option value="KB">KB</option>';
	statement += '<option value="MB">MB</option>';
	statement += '<option value="GB">GB</option>';
	statement += '</select>';
	statement += '</select>';
	statement += '<select  id="timeUnit" class="timeUnit" style="display: none">';
	statement += '<option value="SEC">SECS</option>';
	statement += '<option value="MINS">MINS</option>';
	statement += '<option value="HR">HR</option>';
	statement += '</select>';

	statement += '<select class="requestCondition" >';
	statement += '<option value="Equals">Equals</option>';
	statement += '</select>';
	
	statement += '<select class="requestType" style="width: 20%">';
	statement += '<option value="Util.Any()">ANY</option>';
	<%for(RequestType requestType : lstRequestType) {%>
		statement += '<option value="<%=requestType.getRequestName()%>"><%=(requestType.getRequestName()) %></option>';
	<%}%>
	statement += '</select>';
	

	statement += '<input type="text" class="value" id="subscriptionFieldDesc" style="display: none"/><img align="top" src="/ocs-businessconfig-5.2.3.1/html/images/remove.png" alt="Remove" class="remove" /></div>';

	function balanceOnchange(obj){
		var selectedBankCategory = $("option:selected", obj).attr('title');
		if(selectedBankCategory=='2'){
			($(obj).siblings('#dataUnit').hide());
			($(obj).siblings('#timeUnit').show());
		}else if(selectedBankCategory=='3'){
			($(obj).siblings('#dataUnit').show());
			($(obj).siblings('#timeUnit').hide());
		}else{
			($(obj).siblings('#dataUnit').hide());
			($(obj).siblings('#timeUnit').hide());
		}
	}
function populateData(obj){
	balanceOnchange(obj);
}
function onChangeSubscriptionField(obj) {
           
		var subscriptionFieldVal = $(obj).val();
		 
		var selectedDataType = subscriptionMap.get(subscriptionFieldVal).split(":");
		
		            
		if(selectedDataType.length > 0) 
		{
			if(selectedDataType[1] == '0') 
			{
			    
				($(obj).siblings('#subscriptionFieldDesc').show());
				($(obj).siblings('.systemFunction').hide());
				($(obj).siblings('.systemFunction').val(''));
				
				//($(obj).siblings('#subscriptionFieldDesc').val('');
				($(obj).siblings('.value').val($(obj).siblings('.value').val()));
			}
			else if(selectedDataType[1] == '1') 
			{
				var dataType = "";
				var allFunction = [];
				($(".systemFunction option",obj).each(function () {
			        $(this).remove();
			    }));
				dataType = selectedDataType[0];
				dataType = dataType + "Function";
				allFunction = systemFunctionMap.get(dataType).split(',');
				$('.systemFunction option').remove();
				for(var i = 0; i < allFunction.length; i++) 
				{
					var funName = allFunction[i].split(":");
					($(obj).siblings('.systemFunction').append($('<option></option>').attr('value', funName[1]).text(funName[0])));
				}
				($(obj).siblings('#subscriptionFieldDesc').hide());
				($(obj).siblings('.systemFunction').show());
				($(obj).siblings('#subscriptionFieldDesc').val(($(obj).siblings('.systemFunction').val())));
			}
			else 
			{
				($(obj).siblings('#subscriptionFieldDesc').show());
				($(obj).siblings('.systemFunction').hide());
				($(obj).siblings('#subscriptionFieldDesc').val(''));
			}
		}
		else 
		{
			($(obj).siblings('#subscriptionFieldDesc').show());
			($(obj).siblings('.systemFunction').hide());
			($(obj).siblings('#subscriptionFieldDesc').val(''));
		}
	}

//Recursive method to parse the condition and generate the query. Takes the selector for the root condition
var getConditions = function (rootsel) {
    //Get the columns from table (to find a clean way to do it later) //tbody>tr>td
    var elem = $(rootsel).children().children().children();
    //elem 0 is for operator, elem 1 is for expressions

    var q = {};
    var expressions = [];
    var nestedexpressions = [];

    var operator = $(elem[0]).find(':selected').val();
    q.operator = operator;

    // Get all the expressions in a condition
    var expressionelem = $(elem[1]).find('> .querystmts div');
    
    for (var i = 0; i < expressionelem.length; i++) {
        expressions[i] = {};
        expressions[i].rule = $(expressionelem[i]).find('.ruleCondition').val();
		if(expressions[i].rule=='reqType'){
			expressions[i].requestType=$(expressionelem[i]).find('.requestType').val();
			
		}else if(expressions[i].rule=='subField'){
			expressions[i].subscriptionFiled = $(expressionelem[i]).find('.subscriptionFileds').val();
			expressions[i].subscriptionFiledCondition = $(expressionelem[i]).find('.subscriptionFiledCondition').val();
			
			if($(expressionelem[i]).find('.systemFunction').val()!=null){
				expressions[i].systemFunction = $(expressionelem[i]).find('.systemFunction').val();
				expressions[i].val = $(expressionelem[i]).find(':text').val();
			}else{
				expressions[i].val = $(expressionelem[i]).find('.value').val();
			}
			
		}else if(expressions[i].rule=='subBalance'){
			expressions[i].bank = $(expressionelem[i]).find('.banks').val();
			expressions[i].bankHtml = $($(expressionelem[i]).find('.banks')).find(':selected').text();
			expressions[i].subscription = $(expressionelem[i]).find('.subscription').val();
			expressions[i].subscriptionBalanceCondition = $(expressionelem[i]).find('.subscriptionBalanceCondition').val();
			expressions[i].val = $(expressionelem[i]).find(':text').val();
			expressions[i].bankType=$(".banks :selected", expressionelem[i]).attr("title")
			if(expressions[i].bankType=='2'){
				expressions[i].timeUnit=$(".timeUnit :selected", expressionelem[i]).val();
			}else if(expressions[i].bankType=='3'){
				expressions[i].dataUnit=$(".dataUnit :selected", expressionelem[i]).val();
			}
		}
        
    }
    q.expressions = expressions;
    // Get all the nested expressions
    if ($($(elem[1]).find('.querystmts')[0]).siblings('div').find('> table').length != 0) {
        var len = $($(elem[1]).find('.querystmts')[0]).siblings('div').find('> table').length;

        for (var k = 0; k < len; k++) {
            nestedexpressions[k] = getConditions($($(elem[1]).find('.querystmts')[0]).siblings('div').find('> table')[k]);
            
        }
    }
    q.nestedexpressions = nestedexpressions;
    //alert("Expression size = " + q.expressions.length + ", Nested Length=" + q.nestedexpressions.length);
    if(q.expressions.length == 0 && q.nestedexpressions.length == 0){
		//alert(expressionelem.length + " Equals 0");
		$(elem[1]).find('> .querystmts').html('<label class="alert">At least one condition needs to be specified</label>');
	}
	else{
		//alert(expressionelem.length + " not Equals 0");
		$(elem[1]).find('> .querystmts > .alert').remove();
    }
	
    return q;
};

//Recursive method to iterate over the condition tree and generate the query
var test = '';
var getQuery = function (condition, tabCount) {
   // console.log("Input Condition - " + JSON.stringify(condition));
    var op = [' ', condition.operator, ' '].join('');
	
    var e = [];
    var elen = condition.expressions.length;
    for (var i = 0; i < elen; i++) {
      var expr = condition.expressions[i];
	  if(expr.rule == 'subField'){
      	e.push(getCondition(expr.subscriptionFiledCondition,expr.subscriptionFiled,expr.val));
		test = test + 'Subscription Field '+expr.subscriptionFiled+' '+expr.subscriptionFiledCondition+' '+expr.val+'';
		
      }
      else if(expr.rule == 'subBalance'){
			var unitValue ='';
			var testUnit = '';
			if(expr.bankType=='2'){
				unitValue = convertToSeconds(expr.val,expr.timeUnit);
				testUnit = 'SEC';
			}else if(expr.bankType=='3'){
				unitValue = convertToBytes(expr.val,expr.dataUnit);
				testUnit = 'KB';
			}else{
				unitValue = 0;
				testUnit = 'NA';
			}
		e.push(getBalanceCondition(expr.subscriptionBalanceCondition,expr.bank,expr.subscription,unitValue));
		test = test + '(Subscription Balance '+expr.bankHtml+' '+expr.subscriptionBalanceCondition+' '+expr.subscription+' '+unitValue+' '+testUnit+')';
      }
      else{
      	e.push(getPolicyRequestCondition(expr.requestType));
		var reqValue = '';
		if(expr.requestType.indexOf('Any()')>0)reqValue = 'ANY';else reqValue = expr.requestType;
		test = test + '(Request Type '+'equals '+reqValue+')';
      }
    }
    var n = [];
    var nlen = condition.nestedexpressions.length;
	for (var k = 0; k < nlen; k++) {
        var nestexpr = condition.nestedexpressions[k];
        var result = getQuery(nestexpr, tabCount + 1);
        n.push(result);	
    }

    var q = [];
    var qArray = [];
    if (e.length > 0){
        q.push(e.join(op));
	}
	if (n.length > 0){
        q.push(n.join(op));
	}
	var tabSpace = '\n';
    for(var i = 0 ; i<tabCount ; i++){
    	tabSpace += '\t';
    }
    var queryCondition = [tabSpace + '(', tabSpace + '\t' + q.join(op), tabSpace + ')'].join(' ');
    test = ['' + '(', '\t' + q.join(op), ')'].join('');
    return queryCondition;
};

function convertToBytes(bytees,type)
	{
		var value = bytees;
		var res;
		if(!isNaN(value))
		{
			if(type == "KB")
			  value = value*1024;
			else if(type == "MB")
			  value = value*[Math.pow(1024,2)];
			else if(type == "GB")
			  value = value*[Math.pow(1024,3)];
			else
			 return "error";
			 
			res = value;
			return res;
		}
		else
		{
			return "Error";
		}
	}
	function convertToSeconds(time,unit)
	{
		var value = time;
		var res;
		if(!isNaN(value))
		{
			if(unit == "HR")
				value = value * 60 * 60;
			else if(unit == "MINS")
				value = value * 60;
			else if(unit == "SEC")
				value = value;
			else
				return "error";
			res = value;
			return res;
		}
		else
		{
			return "Error";
		}
	}
		
</script>
<div style="background:white">
<fieldset>
	<legend><span ><liferay-ui:message key="Rule expression builder"/></span></legend>
	<div class="query"></div>
</fieldset>
</div>
<fieldset>
	<legend><span ><liferay-ui:message key="Rule script"/></span></legend>
	<textarea id="lua-script" style="background:gray;height:230px;"></textarea>
</fieldset>

</div>

<input type="button" class="save-button" value="Save"/>
<input id="reset-button" type="button" value="<liferay-ui:message key="RESET" />" onclick="clearRules()"/>
<input id="cancel-button" type="button" value="<liferay-ui:message key="CANCEL" />"  onclick="Liferay.Popup.close(this);"/>	

</fieldset>
<script type="javascript">

$(document).ready(function (){
	addqueryroot('.query', true);
	$(".remove",$('.query')).click();	
var jsonString = $("#lua-scripts-generated").val();

			if(jsonString!=null && jsonString!=''){
				
				var jsonObj = $.parseJSON(jsonString);	
				populateRuleCondition(jsonObj,$('.query'));
			}	
});
</script>