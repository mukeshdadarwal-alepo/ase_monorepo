package com.alepo.se.rest.api.service;

public class RestResource
{

    private RestService _restLocalService;


    protected RestResource(RestService _restLocalService)
    {
        this._restLocalService = _restLocalService;
    }


    public RestService getRestLocalService()
    {
        return this._restLocalService;
    }
}
