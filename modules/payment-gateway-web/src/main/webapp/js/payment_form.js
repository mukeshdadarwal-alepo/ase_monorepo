var editor1, editor2, editor3, editor4, editor5, portletNamespace;


if (typeof String.prototype.startsWith != 'function') {
    // see below for better implementation!
    String.prototype.startsWith = function (str) {
        return this.indexOf(str) == 0;
    };
}


function makeGatewayForm(namespace, sysconfigURL) {
    portletNamespace = namespace;
    $('#dynamicRuleTable').dynoTable({
        removeClass: '.row-remover', //class for the clickable row remover
        cloneClass: '.row-cloner', //class for the clickable row cloner
        addRowButtonId: '#add-row', //id for the clickable add row button, link, etc
        lastRowRemovable: false, //If true, ALL rows in the table can be removed, otherwise there will always be at least one row											    
        onRowClone: function (clonedRow, tbod, btn) {

            $("[name=" + namespace + "parameterCounter]").val(parseInt($("[name=" + namespace + "parameterCounter]").val()) + 1);
            $("input", $(clonedRow)).each(function () {
                var name = $(this).attr("name");
                if (name.startsWith(namespace + 'parameterName_')) {
                    //var currentVal =name.replace('"+namespace+"parameterName_','');
                    var replaceName = "" + namespace + "parameterName_" + $("[name=" + namespace + "parameterCounter]").val();
                    $(this).attr('name', replaceName);
                } else if (name.startsWith(namespace + 'parameterValue_')) {
                    //var currentVal =name.replace('"+namespace+"parameterValue_','');
                    var replaceName = "" + namespace + "parameterValue_" + $("[name=" + namespace + "parameterCounter]").val();
                    $(this).attr('name', replaceName);
                } else if (name.startsWith(namespace + 'requestParam_')) {
                    //var currentVal =name.replace('"+namespace+"parameterValue_','');
                    var replaceName = "" + namespace + "requestParam_" + $("[name=" + namespace + "parameterCounter]").val();
                    $(this).attr('name', replaceName);
                    $(this).attr("checked", "checked");
                }
            });
            $("input:not(:checkbox)", $(clonedRow)).each(function () {
                $(this).val("");
            });
            $("label.error", $(clonedRow)).each(function () {
                $(this).remove();
            });
            $("input.error", $(clonedRow)).each(function () {
                $(this).removeClass("error");
            });
            addAutoComplete(sysconfigURL, clonedRow);
        },
        onRowRemove: function (btn) {
            var clickedRow = $(btn).parents('tr:first');
        }
    });
    addAutoComplete(sysconfigURL, document);

    editor1 = CodeMirror.fromTextArea(document.getElementById("hashBeanshellField"), {
        lineNumbers: true,
        matchBrackets: true,
        mode: "text/x-java"
    });
    editor2 = CodeMirror.fromTextArea(document.getElementById("validationBeanshellField"), {
        lineNumbers: true,
        matchBrackets: true,
        mode: "text/x-java"
    });
    editor3 = CodeMirror.fromTextArea(document.getElementById("s2sBeanshell"), {
        lineNumbers: true,
        matchBrackets: true,
        mode: "text/x-java"
    });

    editor4 = CodeMirror.fromTextArea(document.getElementById("queryHashBeanshellField"), {
        lineNumbers: true,
        matchBrackets: true,
        mode: "text/x-java"
    });
    editor5 = CodeMirror.fromTextArea(document.getElementById("parametersBeanshell"), {
        lineNumbers: true,
        matchBrackets: true,
        mode: "text/x-java"
    });

    //	setTimeout(function(){ editor1.refresh(); }, 1000);  		
    $("[name=" + namespace + "gatewayType]").change(function () {
        if ($(this).val() == 1) {
            $("#server2serverPanel").hide();
            $("#hostedPanel").show();

            // Show credit card panel for hosted type
            $("#" + namespace + "showCreditCardPanel").closest(".row").show();
            $("#" + namespace + "showCreditCardPanel").removeAttr("disabled");
            $("#" + namespace + "showCreditCardPanel").removeAttr("checked");
            $("[name=" + namespace + "showCreditCardPanel]").val("false");
            $("[name=" + namespace + "paymentFailedNotifications]", $("#server2serverPanel")).attr("disabled", "disabled");
            $("[name=" + namespace + "paymentSuccessNotifications]", $("#server2serverPanel")).attr("disabled", "disabled");

            $("[name=" + namespace + "paymentFailedNotifications]", $("#hostedPanel")).removeAttr("disabled");
            $("[name=" + namespace + "paymentSuccessNotifications]", $("#hostedPanel")).removeAttr("disabled");
        } else if ($(this).val() == 2) {
            $("#server2serverPanel").show();
            $("#hostedPanel").hide();
            editor3.refresh();

            $("#" + namespace + "showCreditCardPanel").attr("checked", "checked");
            $("#" + namespace + "showCreditCardPanel").attr("disabled", "disabled");

            $("[name=" + namespace + "paymentFailedNotifications]", $("#hostedPanel")).attr("disabled", "disabled");
            $("[name=" + namespace + "paymentSuccessNotifications]", $("#hostedPanel")).attr("disabled", "disabled");

            $("[name=" + namespace + "paymentFailedNotifications]", $("#server2serverPanel")).removeAttr("disabled");
            $("[name=" + namespace + "paymentSuccessNotifications]", $("#server2serverPanel")).removeAttr("disabled");

            $("[name=" + namespace + "showCreditCardPanel]").val("true");
        } else if ($(this).val() == 3) {
            // Wallet type - same interface as hosted but hide credit card option
            $("#server2serverPanel").hide();
            $("#hostedPanel").show();

            // Hide credit card panel for wallet type
            $("#" + namespace + "showCreditCardPanel").closest(".row").hide();
            $("#" + namespace + "showCreditCardPanel").removeAttr("checked");
            $("[name=" + namespace + "showCreditCardPanel]").val("false");
            
            $("[name=" + namespace + "paymentFailedNotifications]", $("#server2serverPanel")).attr("disabled", "disabled");
            $("[name=" + namespace + "paymentSuccessNotifications]", $("#server2serverPanel")).attr("disabled", "disabled");

            $("[name=" + namespace + "paymentFailedNotifications]", $("#hostedPanel")).removeAttr("disabled");
            $("[name=" + namespace + "paymentSuccessNotifications]", $("#hostedPanel")).removeAttr("disabled");
        }
    });

    if ($("[name=" + namespace + "gatewayType]").val() == 1) {

        $("#server2serverPanel").hide();
        $("#hostedPanel").show();
        
        // Show credit card panel for hosted type
        $("#" + namespace + "showCreditCardPanel").closest(".row").show();
        $("#" + namespace + "showCreditCardPanel").removeAttr("disabled");
        //$("#"+namespace+"showCreditCardPanel").removeAttr("checked");			
        //$("[name="+namespace+"showCreditCardPanel]").val("false");

        $("[name=" + namespace + "paymentFailedNotifications]", $("#server2serverPanel")).attr("disabled", "disabled");
        $("[name=" + namespace + "paymentSuccessNotifications]", $("#server2serverPanel")).attr("disabled", "disabled");

        $("[name=" + namespace + "paymentFailedNotifications]", $("#hostedPanel")).removeAttr("disabled");
        $("[name=" + namespace + "paymentSuccessNotifications]", $("#hostedPanel")).removeAttr("disabled");
    } else if ($("[name=" + namespace + "gatewayType]").val() == 2) {
        $("#server2serverPanel").show();
        $("#hostedPanel").hide();

        editor3.refresh();
        $("[name=" + namespace + "paymentFailedNotifications]", $("#hostedPanel")).attr("disabled", "disabled");
        $("[name=" + namespace + "paymentSuccessNotifications]", $("#hostedPanel")).attr("disabled", "disabled");

        $("[name=" + namespace + "paymentFailedNotifications]", $("#server2serverPanel")).removeAttr("disabled");
        $("[name=" + namespace + "paymentSuccessNotifications]", $("#server2serverPanel")).removeAttr("disabled");
        $("#" + namespace + "showCreditCardPanel").attr("checked", "checked");
        $("#" + namespace + "showCreditCardPanel").attr("disabled", "disabled");
        $("[name=" + namespace + "showCreditCardPanel]").val("true");
    } else if ($("[name=" + namespace + "gatewayType]").val() == 3) {
        // Wallet type initialization - same interface as hosted but hide credit card option
        $("#server2serverPanel").hide();
        $("#hostedPanel").show();
        
        // Hide credit card panel for wallet type
        $("#" + namespace + "showCreditCardPanel").closest(".row").hide();
        $("#" + namespace + "showCreditCardPanel").removeAttr("checked");
        $("[name=" + namespace + "showCreditCardPanel]").val("false");

        $("[name=" + namespace + "paymentFailedNotifications]", $("#server2serverPanel")).attr("disabled", "disabled");
        $("[name=" + namespace + "paymentSuccessNotifications]", $("#server2serverPanel")).attr("disabled", "disabled");

        $("[name=" + namespace + "paymentFailedNotifications]", $("#hostedPanel")).removeAttr("disabled");
        $("[name=" + namespace + "paymentSuccessNotifications]", $("#hostedPanel")).removeAttr("disabled");
    }

    $("[name=" + namespace + "gatewayName]").blur(function () {
        var str = generateIdentifier($(this).val());
        $("[name=" + namespace + "gatewayIdentifier]").val(str);
        $("." + namespace + "gatewayIdentifier").html(str);
        if (str != "" && !$(".gatewayIdentifierPanel").is(":visible")) {
            $(".gatewayIdentifierPanel").show();
        }
    });

    $(".hashMethodPanel").hide();
    if ($("#" + namespace + "hashEnabled").is(":checked")) {
        $("#hashCalculationPanel").show();
        $("#" + ($(".hashMethod:checked").attr('id') + "Panel")).show();
    } else {
        $("#hashCalculationPanel").hide();
    }
    $("#" + namespace + "hashEnabled").click(function () {
        if ($("#" + namespace + "hashEnabled").is(":checked")) {
            $("#hashCalculationPanel").show();
            $("#" + ($(".hashMethod:checked").attr('id') + "Panel")).show();

        } else {
            $("#hashCalculationPanel").hide();
        }
    });


    if ($("#" + namespace + "responseValidationEnabled").is(":checked")) {
        $(".responseValidationPanel").show();
        $("#" + ($(".respValidateMethod:checked").attr('id') + "Panel")).show();
    } else {
        $(".responseValidationPanel").hide();
    }

    $("#" + namespace + "responseValidationEnabled").click(function () {
        if ($("#" + namespace + "responseValidationEnabled").is(":checked")) {
            $(".responseValidationPanel").show();
            $("#" + ($(".respValidateMethod:checked").attr('id') + "Panel")).show();
        } else {
            $(".responseValidationPanel").hide();
        }
    });


    if ($("#" + namespace + "queryHashEnabled").is(":checked")) {
        $("#queryHashPanel").show();
        $("#" + ($(".queryHashCalculationType:checked").attr('id') + "Panel")).show();
    } else {
        $("#queryHashPanel").hide();
    }


    $("#" + namespace + "queryHashEnabled").click(function () {
        if ($("#" + namespace + "queryHashEnabled").is(":checked")) {
            $("#queryHashPanel").show();
            $(".queryHashCalculationPanel").hide();
            $("#" + ($(".queryHashCalculationType:checked").attr('id') + "Panel")).show();
        } else {
            $("#queryHashPanel").hide();
        }
    });

    $(".queryHashCalculationPanel").hide();
    $("#" + ($(".queryHashCalculationType:checked").attr('id') + "Panel")).show();

    $(".queryHashCalculationType").click(function () {
        $(".queryHashCalculationPanel").hide();
        $("#" + ($(".queryHashCalculationType:checked").attr('id') + "Panel")).show();
        if ($(".queryHashCalculationType:checked").attr('id') == 'queryHashCalculationTypeBeanShell') {
            editor4.refresh();
        } else {

        }
    });

    if ($("#" + namespace + "retryProcessingEnabled").is(":checked")) {
        $("#pendingTransactionPanel").show();
    } else {
        $("#pendingTransactionPanel").hide();
    }


    $("#" + namespace + "retryProcessingEnabled").click(function () {
        if ($("#" + namespace + "retryProcessingEnabled").is(":checked")) {
            $("#pendingTransactionPanel").show();
        } else {
            $("#pendingTransactionPanel").hide();
        }
    });

    $(".responseValidationDataPanel").hide();
    $("#" + ($(".respValidateMethod:checked").attr('id') + "Panel")).show();

    $(".respValidateMethod").click(function () {
        $(".responseValidationDataPanel").hide();
        $("#" + ($(".respValidateMethod:checked").attr('id') + "Panel")).show();
        if ($(".respValidateMethod:checked").attr('id') == 'respValBeanshellMethod') {
            editor2.refresh();
        } else {

        }
    });

    $(".hashMethod").click(function () {
        $(".hashMethodPanel").hide();
        $("#" + ($(".hashMethod:checked").attr('id') + "Panel")).show();
        if ($(".hashMethod:checked").attr('id') == 'hashBeanshellMethod') {
            editor1.refresh();
        }
    });

    //check box for generic action...
    $(".checkbox").each(function () {
        $("[name=" + $(this).attr("id") + "]").val($(this).is(":checked"));
    });
    $(".checkbox").click(function () {
        $("[name=" + $(this).attr("id") + "]").val($(this).is(":checked"));
    });
    addGatewayValidations(namespace);


}

function commitData() {
    $("#hashBeanshellField").val(editor1.getValue());
    $("#validationBeanshellField").val(editor2.getValue());
    $("#s2sBeanshell").val(editor3.getValue());
    $("#queryHashBeanshellField").val(editor4.getValue());
    $("#parametersBeanshell").val(editor5.getValue());
}


function onSuccessExecute(data) {
    $("[name=" + portletNamespace + "hashBeanShell]").val("");
    $("[name=" + portletNamespace + "responseBeanShell]").val("");
    $("[name=" + portletNamespace + "queryHashBeanShell]").val("");
    $("[name=" + portletNamespace + "s2sBeanShell]").val("");
    editor1.setValue("");
    editor1.clearHistory();
    editor2.setValue("");
    editor2.clearHistory();
    editor3.setValue("");
    editor3.clearHistory();
    editor4.setValue("");
    editor4.clearHistory();
    editor5.setValue("");
    editor5.clearHistory();

    $("#hashParameterMethod,#" + portletNamespace + "isEnabled,#respValParameterMethod,#queryHashCalculationTypeParam,#" + portletNamespace + "postParameterValidationEnabled").attr("checked", "checked");
    $("#" + portletNamespace + "showCreditCardPanel").removeAttr("disabled");
    $("#" + portletNamespace + "showCreditCardPanel").removeAttr("checked");
    $("[name=" + portletNamespace + "showCreditCardPanel]").val("false");

    $("#" + portletNamespace + "hashEnabled,#" + portletNamespace + "responseValidationEnabled,#" + portletNamespace + "retryProcessingEnabled,#" + portletNamespace + "queryHashEnabled").removeAttr("checked");
    $("#hashCalculationPanel,.responseValidationPanel,#pendingTransactionPanel,#queryHashPanel").hide();


    $(".checkbox").each(function () {
        $("[name=" + $(this).attr("id") + "]").val($(this).is(":checked"));
    });

    $("#server2serverPanel").hide();
    $("#hostedPanel").show();

    resetTableToDefault();
    addGatewayValidations(portletNamespace);

    //reset parameters 	
}

function resetTableToDefault() {
    var length = $("#dynamicRuleTable tr").length;
    $("#dynamicRuleTable tr").each(function () {
        if (length > 1) {
            $(".row-remover", $(this)).click();
        }
        length = length - 1;
    });
    $("tr", $("#dynamicRuleTable")).each(function () {
        $("input,select", $(this)).each(function () {
            $(this).val("");
        });
    })
}

function generateIdentifier(str) {
    var result = str.replace(/[^A-Za-z_0-9]/g, "");
    return result;
}

function viewBuildPopup(url) {
	modalPopup('Build Cron Expression', url,800,700);
    return false;
}

function addGatewayValidations(namespace) {
    $("[name=" + namespace + "gatewayType]").change(function () {
        setGatewayTypeValidations(namespace);
    });
    setGatewayTypeValidations(namespace);

    $("#" + namespace + "hashEnabled").click(function () {
        setHashEnabledValidations(namespace);
    });

    $(".hashMethod").click(function () {
        setHashMethodValidations(namespace);
    });

    $("#" + namespace + "responseValidationEnabled").click(function () {
        setResponseValidationEnableValidation(namespace);
    });

    $(".respValidateMethod").click(function () {
        setResponseValidationMethodValidation(namespace);
    });

    $(".queryHashCalculationType").click(function () {
        setQueryHashCalculationTypeValidation(namespace);
    });

    $("#" + namespace + "retryProcessingEnabled").click(function () {
        setRetryProcessingEnabledValidation(namespace);
    });

    $("#" + namespace + "queryHashEnabled").click(function () {
        setQueryHashEnabledValidation(namespace);
    });

}

function setGatewayTypeValidations(namespace) {
    if ($("[name=" + namespace + "gatewayType]").val() == 1) {
        removeRequiredFromPanel("#server2serverPanel");
        addRequiredToPanel("#hostedPanel");
        setHashEnabledValidations(namespace);
        setResponseValidationEnableValidation(namespace);
        setRetryProcessingEnabledValidation(namespace);
    } else if ($("[name=" + namespace + "gatewayType]").val() == 2) {
        removeRequiredFromPanel("#hostedPanel");
        addRequiredToPanel("#server2serverPanel");
    } else if ($("[name=" + namespace + "gatewayType]").val() == 3) {
        // Wallet type validation - similar to hosted but with wallet-specific requirements
        removeRequiredFromPanel("#server2serverPanel");
        addRequiredToPanel("#hostedPanel");
        setHashEnabledValidations(namespace);
        setResponseValidationEnableValidation(namespace);
        setRetryProcessingEnabledValidation(namespace);
    }
}

function setHashEnabledValidations(namespace) {
    if ($("#" + namespace + "hashEnabled").is(":checked")) {
        addRequiredToPanel("#hashCalculationPanel");
        setHashMethodValidations(namespace);
    } else {
        removeRequiredFromPanel("#hashCalculationPanel");
    }
}

function setHashMethodValidations(namespace) {
    if ($(".hashMethod:checked").val() == 1) {
        addRequiredToPanel("#hashParameterMethodPanel");
        removeRequiredFromPanel("#hashBeanshellMethodPanel");
    } else {
        addRequiredToPanel("#hashBeanshellMethodPanel");
        removeRequiredFromPanel("#hashParameterMethodPanel");
    }
}

function setResponseValidationEnableValidation(namespace) {
    if ($("#" + namespace + "responseValidationEnabled").is(":checked")) {
        addRequiredToPanel(".responseValidationPanel");
        setResponseValidationMethodValidation(namespace);
    } else {
        removeRequiredFromPanel(".responseValidationPanel");
    }
}

function setResponseValidationMethodValidation(namespace) {
    if ($(".respValidateMethod:checked").val() == 1) {
        addRequiredToPanel("#respValParameterMethodPanel");
        removeRequiredFromPanel("#respValBeanshellMethodPanel");
        removeRequiredFromPanel("#respValGetURLMethodPanel");
    } else if ($(".respValidateMethod:checked").val() == 2) {
        addRequiredToPanel("#respValBeanshellMethodPanel");
        removeRequiredFromPanel("#respValParameterMethodPanel");
        removeRequiredFromPanel("#respValGetURLMethodPanel");
    } else {
        addRequiredToPanel("#respValGetURLMethodPanel");
        removeRequiredFromPanel("#respValParameterMethodPanel");
        removeRequiredFromPanel("#respValBeanshellMethodPanel");
    }
}

function setRetryProcessingEnabledValidation(namespace) {
    if ($("#" + namespace + "retryProcessingEnabled").is(":checked")) {
        addRequiredToPanel("#pendingTransactionPanel");
        setQueryHashEnabledValidation(namespace);
    } else {
        removeRequiredFromPanel("#pendingTransactionPanel");
    }
}

function setQueryHashEnabledValidation(namespace) {
    if ($("#" + namespace + "queryHashEnabled").is(":checked")) {
        addRequiredToPanel("#queryHashPanel");
        setQueryHashCalculationTypeValidation(namespace);
    } else {
        removeRequiredFromPanel("#queryHashPanel");
    }
}

function setQueryHashCalculationTypeValidation(namespace) {
    if ($(".queryHashCalculationType:checked").val() == 1) {
        addRequiredToPanel("#queryHashCalculationTypeParamPanel");
        removeRequiredFromPanel("#queryHashCalculationTypeBeanShellPanel");
    } else {
        addRequiredToPanel("#queryHashCalculationTypeBeanShellPanel");
        removeRequiredFromPanel("#queryHashCalculationTypeParamPanel");
    }
}

function addRequiredToPanel(panelName) {
    $(".required_removed", $(panelName)).each(function () {
        $(this).addClass("required");
        $(this).removeClass("required_removed");
    });
}

function removeRequiredFromPanel(panelName) {
    $(".required", $(panelName)).each(function () {
        $(this).removeClass("required");
        $(this).addClass("required_removed");
    });

}

function addAutoComplete(sysconfigURL, parenetElement) {
    $.ajax({
        url: sysconfigURL,
        dataType: 'json',
        success: function(data) {
            $(".parameterValues", $(parenetElement)).autocomplete({
                source: function(request, response) {
                    var results = $.ui.autocomplete.filter(data.aaData, request.term);
                    response(results.map(function(item) {
                        return {
                            label: "[" + item[0],
                            value: "[" + item[0],
                            data: item
                        };
                    }));
                },
                multiple: true,
                mustMatch: false,
                autoFill: true,
                searchValues: 'PaymentGatewayPlaceHolders,',
                multipleSeparator: '] ',
            });
        }
    });
}

function toggleParamBeanshell() {
    $("#additionParamBeanshell").toggle();
    editor5.refresh();
}