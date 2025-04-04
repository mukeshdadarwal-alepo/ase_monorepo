. "$CATALINA_HOME"/bin/base_setenv.sh
CATALINA_OPTS="$CATALINA_OPTS -Djava.locale.providers=JRE,COMPAT,CLDR -Djava.net.preferIPv4Stack=true -Dlog4j2.formatMsgNoLookups=true"
#### There is no need to change following properties. The Max memory can be set with environment variable JAVA_MAX_MEMORY
CATALINA_OPTS="$CATALINA_OPTS -Xms2048m -XX:MaxNewSize=1024m -XX:MaxMetaspaceSize=1024m -XX:MetaspaceSize=768m -XX:NewSize=700m"
###   User defined inputs for following variable ####
CATALINA_OPTS="$CATALINA_OPTS -Duser.timezone=${LIFERAY_COMPANY_PERIOD_DEFAULT_PERIOD_TIME_PERIOD_ZONE} -Xmx${JAVA_MAX_MEMORY}m"
#### Cluster link related configuration 
CATALINA_OPTS="$CATALINA_OPTS -Djgroups.bind_addr=${JGROUPS_BIND_ADDRESS} -Djgroups.tcpping.initial_hosts=${TCP_PING_INITIAL_HOST}"
#### Sample Cluster link configuration for two node 
## Node1 : CATALINA_OPTS="$CATALINA_OPTS -Djgroups.bind_addr=172.16.110.38 -Djgroups.tcpping.initial_hosts=172.16.110.38[7800],172.16.110.39[7800]"
## Node2 : CATALINA_OPTS="$CATALINA_OPTS -Djgroups.bind_addr=172.16.110.39 -Djgroups.tcpping.initial_hosts=172.16.110.38[7800],172.16.110.39[7800]"
JACOCO_AGENT="$LIFERAY_HOME/tomcat-9.0.43/lib/ext/jacocoagent.jar"
JACOCO_OPTS="-javaagent:$JACOCO_AGENT=destfile=$LIFERAY_HOME/tomcat-9.0.43/test.exec,append=true,includes=com.alepo.se.*"
CATALINA_OPTS="$CATALINA_OPTS $JACOCO_OPTS"
