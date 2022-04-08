package com.alepo.se.notification.messagebus.destination.config;

import com.alepo.se.notification.constants.NotificationAPIKeys;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.messaging.Destination;
import com.liferay.portal.kernel.messaging.DestinationConfiguration;
import com.liferay.portal.kernel.messaging.DestinationFactory;
import com.liferay.portal.kernel.util.HashMapDictionaryBuilder;

import java.util.Dictionary;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;

import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceRegistration;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, service = ParellelDestinationConfig.class)
public class ParellelDestinationConfig
{

    @Activate
    protected void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        DestinationConfiguration destinationConfiguration = new DestinationConfiguration(DestinationConfiguration.DESTINATION_TYPE_PARALLEL,
                NotificationAPIKeys.DESTINATION_PARALLEL);
        destinationConfiguration.setMaximumQueueSize(_MAXIMUM_QUEUE_SIZE);
        destinationConfiguration.setWorkersCoreSize(_CORE_SIZE);
        destinationConfiguration.setWorkersMaxSize(_MAX_SIZE);
        RejectedExecutionHandler rejectedExecutionHandler = new ThreadPoolExecutor.CallerRunsPolicy()
        {

            @Override
            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor)
            {
                if (_log.isWarnEnabled())
                {
                    _log.warn(
                            "The current thread will handle the request " + "because the rules engine's task queue is at " + "its maximum capacity");
                }
                super.rejectedExecution(runnable, threadPoolExecutor);
            }
        };
        destinationConfiguration.setRejectedExecutionHandler(rejectedExecutionHandler);
        Destination destination = _destinationFactory.createDestination(destinationConfiguration);
        _log.info("Destination is creared .." + destination.getName());
        Dictionary<String, Object> destinationProperties = HashMapDictionaryBuilder.<String, Object> put("destination.name", destination.getName())
                .build();
        _destinationServiceRegistration = _bundleContext.registerService(Destination.class, destination, destinationProperties);
        _log.info("Destination is registred with Service Regisration .." + destination.getName());
    }


    @Deactivate
    protected void deactivate()
    {
        if (_destinationServiceRegistration != null)
        {
            Destination destination = _bundleContext.getService(_destinationServiceRegistration.getReference());
            _destinationServiceRegistration.unregister();
            destination.destroy();
        }
        _bundleContext = null;
    }

    private static final int _MAXIMUM_QUEUE_SIZE = 20;
    private static final int _CORE_SIZE = 10;
    private static final int _MAX_SIZE = 30;
    private static final Log _log = LogFactoryUtil.getLog(ParellelDestinationConfig.class);
    private BundleContext _bundleContext;
    @Reference
    private DestinationFactory _destinationFactory;
    private volatile ServiceRegistration<Destination> _destinationServiceRegistration;
}