create table PaymentGatewayConfig (
	companyId LONG,
	gatewayIndex LONG not null primary key,
	gatewayName VARCHAR(75) null,
	gatewayURL VARCHAR(75) null,
	isEnabled BOOLEAN,
	showCreditCardPanel BOOLEAN,
	skipReturedURLValidation BOOLEAN,
	gatewayIdentifier VARCHAR(75) null,
	gatewayType INTEGER,
	parametersBeanshell VARCHAR(75) null,
	hashEnabled BOOLEAN,
	hashRequestKey VARCHAR(75) null,
	hashCalculationType INTEGER,
	responseValidationType INTEGER,
	hashMethod VARCHAR(75) null,
	queryHashMethod VARCHAR(75) null,
	responseHashMethod VARCHAR(75) null,
	hashParamData VARCHAR(75) null,
	hashBeanShell VARCHAR(75) null,
	responseHashKey VARCHAR(75) null,
	responseHashParameters VARCHAR(75) null,
	responseBeanShell VARCHAR(75) null,
	responseStatusKey VARCHAR(75) null,
	responseCancelCodes VARCHAR(75) null,
	responsePendingCodes VARCHAR(75) null,
	responseSuccessCodes VARCHAR(75) null,
	hostedPostPaymentOperation VARCHAR(75) null,
	retryQueryURL VARCHAR(75) null,
	retryResponseType VARCHAR(75) null,
	retryRequestType VARCHAR(75) null,
	responseCodeStructure VARCHAR(75) null,
	responseMessageStructure VARCHAR(75) null,
	cronTextDescription VARCHAR(75) null,
	cronText VARCHAR(75) null,
	queryHashRequestKey VARCHAR(75) null,
	queryHashParamData VARCHAR(75) null,
	queryHashBeanShell VARCHAR(75) null,
	s2sBeanShell VARCHAR(75) null,
	s2sPostAmountOperation VARCHAR(75) null,
	queryHashCalculationType INTEGER,
	paymentFailedNotifications VARCHAR(75) null,
	paymentSuccessNotifications VARCHAR(75) null,
	numberOfRetries INTEGER,
	responseValidationEnabled BOOLEAN,
	retryProcessingEnabled BOOLEAN,
	postParameterValidationEnabled BOOLEAN,
	queryHashEnabled BOOLEAN,
	queryHashInHeader BOOLEAN,
	ResponseValidationURL VARCHAR(75) null,
	ResponseValidURLParameters VARCHAR(75) null,
	ResponseValidHashKey VARCHAR(75) null,
	ResponseValidHashParameters VARCHAR(75) null,
	ResponseValidHashMethod VARCHAR(75) null,
	ResponseValidOtherParameters VARCHAR(75) null,
	ClientId VARCHAR(75) null,
	Secretkey VARCHAR(75) null
);

create table PaymentGatewayParameters (
	companyId LONG,
	parameterIndex LONG not null primary key,
	gatewayIndex LONG,
	parameterName VARCHAR(75) null,
	parameterValue VARCHAR(75) null,
	requestParam BOOLEAN
);

create table WebPaymentLogs (
	companyId LONG,
	paymentLogIndex LONG not null primary key,
	version LONG,
	gatewayIndex LONG,
	userIndex LONG,
	amount DOUBLE,
	retryCount INTEGER,
	paymentStatus INTEGER,
	paymentDate DATE null,
	lastProcessingDate DATE null,
	txn_ref VARCHAR(75) null,
	paymentGatewayCode VARCHAR(75) null,
	paymentGatewayMessage VARCHAR(75) null,
	postAmountStatusCode VARCHAR(75) null,
	postAmountMessage VARCHAR(75) null,
	failureReason VARCHAR(75) null,
	userIpAddress VARCHAR(75) null,
	Transactionfee DOUBLE,
	InvoiceNumber VARCHAR(75) null
);

create table WebPaymentRequestParams (
	companyId LONG,
	paymentLogIndex LONG,
	parameterIndex LONG not null primary key,
	parameterName VARCHAR(75) null,
	parameterValue VARCHAR(75) null
);

create table WebPaymentResponseParams (
	companyId LONG,
	paymentLogIndex LONG,
	parameterIndex LONG not null primary key,
	parameterName VARCHAR(75) null,
	parameterValue VARCHAR(75) null
);

create table WebPaymentRetryResponse (
	companyId LONG,
	responseLogIndex LONG not null primary key,
	paymentLogIndex LONG,
	responseString VARCHAR(75) null,
	processingDate DATE null
);