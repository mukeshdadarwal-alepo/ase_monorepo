. "$CATALINA_HOME"/bin/base_setenv.sh
CATALINA_OPTS="$CATALINA_OPTS -Djava.locale.providers=JRE,COMPAT,CLDR -Djava.net.preferIPv4Stack=true -Dlog4j2.formatMsgNoLookups=true"
CATALINA_OPTS="$CATALINA_OPTS -Xms1024m -XX:MaxNewSize=1024m -XX:MaxMetaspaceSize=768m -XX:MetaspaceSize=768m -XX:NewSize=256m"
###   User defined inputs for following variable ####
CATALINA_OPTS="$CATALINA_OPTS -Duser.timezone=${COMPANY_DEFAULT_TIME_ZONE} -Xmx${JAVA_MAX_MEMORY}m"
### Setting for promethes tomcat exporter ###
CATALINA_OPTS="$CATALINA_OPTS -javaagent:%CATALINA_BASE%\conf\monitor\jmx_prometheus_javaagent-0.17.0.jar=7071:%CATALINA_BASE%\conf\monitor\tomcat.yml"