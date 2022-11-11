###################################################################################
###                       DONT CHANGE THIS FILE                                ####
###              PARAMTERES SHOUD BE OVERRIDDEN IN setenv.sh file              ####
###################################################################################
export CATALINA_PID=$CATALINA_HOME/tomcat.pid
CATALINA_OPTS="$CATALINA_OPTS -Duser.country=US -Duser.language=en"
CATALINA_OPTS="$CATALINA_OPTS -server -XX:+UseCodeCacheFlushing"
CATALINA_OPTS="$CATALINA_OPTS -XX:SurvivorRatio=20 -XX:TargetSurvivorRatio=80"
CATALINA_OPTS="$CATALINA_OPTS -XX:NewRatio=3"
CATALINA_OPTS="$CATALINA_OPTS -XX:+UseParallelGC"
CATALINA_OPTS="$CATALINA_OPTS -XX:ThreadStackSize=4096"
CATALINA_OPTS="$CATALINA_OPTS -XX:MaxTenuringThreshold=10"
CATALINA_OPTS="$CATALINA_OPTS -XX:ParallelGCThreads=4"
CATALINA_OPTS="$CATALINA_OPTS -XX:-UseGCOverheadLimit"
CATALINA_OPTS="$CATALINA_OPTS -XX:+OptimizeStringConcat"
CATALINA_OPTS="$CATALINA_OPTS -XX:+UseCMSInitiatingOccupancyOnly -XX:CMSInitiatingOccupancyFraction=20"
CATALINA_OPTS="$CATALINA_OPTS -XX:+ScavengeBeforeFullGC -XX:+CMSScavengeBeforeRemark"
CATALINA_OPTS="$CATALINA_OPTS -XX:+HeapDumpOnOutOfMemoryError -XX:HeapDumpPath=/tmp/dumps"
CATALINA_OPTS="$CATALINA_OPTS -Dfile.encoding=UTF8"
CATALINA_OPTS="$CATALINA_OPTS -Djava.security.auth.login.config=$CATALINA_HOME/conf/jaas.config"
CATALINA_OPTS="$CATALINA_OPTS -Dorg.apache.catalina.loader.WebappClassLoader.ENABLE_CLEAR_REFERENCES=false"
CATALINA_OPTS="$CATALINA_OPTS -Dcom.sun.management.jmxremote"
CATALINA_OPTS="$CATALINA_OPTS -Dcom.sun.management.jmxremote.local.only=false"
CATALINA_OPTS="$CATALINA_OPTS -Dcom.sun.management.jmxremote.authenticate=false"
CATALINA_OPTS="$CATALINA_OPTS -Dcom.sun.management.jmxremote.ssl=false"
[ -z "$COMPANY_DEFAULT_TIME_ZONE" ] && COMPANY_DEFAULT_TIME_ZONE=Asia/Kolkata
[ -z "$JAVA_MAX_MEMORY" ] && JAVA_MAX_MEMORY=4096
[ -z "$COMPANY_DEFAULT_TIME_ZONE" ] && COMPANY_DEFAULT_TIME_ZONE=Asia/Kolkata
[ -z "$JGROUPS_BIND_ADDRESS" ] && JGROUPS_BIND_ADDRESS=127.0.0.1
[ -z "$TCP_PING_INITIAL_HOST" ] && TCP_PING_INITIAL_HOST=127.0.0.1[7800]