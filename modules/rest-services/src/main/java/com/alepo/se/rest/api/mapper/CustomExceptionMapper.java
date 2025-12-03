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
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;


/**
 * A custom exception mapper that converts thrown exceptions into JAX-RS Responses. This
 * mapper logs the error, creates a RestResponse with an error status, clears the session,
 * and returns the response as a JSON object.
 */
public class CustomExceptionMapper implements ExceptionMapper<Throwable>
{

    private final Log logger_ = LogFactoryUtil.getLog(CustomExceptionMapper.class);
    @Context
    private HttpServletRequest httpServletRequest;


    /**
     * Converts a thrown exception into a JAX-RS Response.
     *
     * @param arg0 the thrown exception
     * @return a Response object representing the exception
     */
    @Override
    @Produces(MediaType.APPLICATION_JSON)
    public Response toResponse(Throwable arg0)
    {
        logger_.error(" Error occurred while calling rest api " + arg0.getMessage());
        DelegateResponse delegateResponse = DelegateResponse.createResponse();
        delegateResponse.setStatusKey(StringPool.BLANK, BasicErrorCodes.KEY_INTERNAL_ERROR_IN_PROCESSING_REQUEST);
        RestResponse restResponse = RestConverter.createRestResponse(delegateResponse);
        RestUtil.clearAndInvalidateSession(httpServletRequest);
        return restResponse.createResponse(true);
    }
}
