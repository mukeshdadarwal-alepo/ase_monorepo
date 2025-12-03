package com.alepo.se.administrator.utils;

import aQute.bnd.annotation.ProviderType;


@ProviderType
public interface StatusCodeResourceBundleService
{

    String getErrorKey(String errorKey);


    void reloadResource();
}
