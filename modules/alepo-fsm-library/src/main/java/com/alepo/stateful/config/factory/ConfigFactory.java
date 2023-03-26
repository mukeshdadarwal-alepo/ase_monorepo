package com.alepo.stateful.config.factory;

import java.util.HashMap;
import java.util.Map;

import com.alepo.stateful.config.StateConfigExecutor;

/**
 * 
 * Static flywight factory that holds the configuration for the class ? which class.
 * Can more details be added?
 * @author ManMohan Vyas
 * 
 */
public  class ConfigFactory {
  
  
  private static Map<Class<?>, StateConfigExecutor<?, ?, ?>> _config =
      new HashMap<Class<?>, StateConfigExecutor<?, ?, ?>>();

  static void register(Class<?> clas, StateConfigExecutor<?, ?, ?> configExecutor) {

    _config.put(clas, configExecutor);
  }

  public  static StateConfigExecutor<?, ?, ?> getConfig(Class<?> clas) {
    return _config.get(clas);
  }
}
