package com.alepo.se.rest.api.mapper;

import com.alepo.se.rest.api.pojo.RestResponse;
import com.alepo.se.rest.api.util.RestConverter;
import com.alepo.se.rest.api.util.RestUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.Produces;
import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;


public class CustomExceptionMapper implements ExceptionMapper<WebApplicationException>
{

    private final Log logger_ = LogFactoryUtil.getLog(CustomExceptionMapper.class);
    @Context
    private HttpServletRequest httpServletRequest;


    @Override
    @Produces(MediaType.APPLICATION_JSON)
    public Response toResponse(WebApplicationException arg0)
    {
        logger_.error(" Error occurred while calling rest api " + arg0.getMessage());
        DelegateResponse delegateResponse = DelegateResponse.createResponse();
        delegateResponse.setStatusKey(StringPool.BLANK, BasicErrorCodes.KEY_RESOURCE_NOT_FOUND);
        RestResponse restResponse = RestConverter.createRestResponse(delegateResponse);
        RestUtil.clearAndInvalidateSession(httpServletRequest);
        return restResponse.createResponse(true);
    }
}
