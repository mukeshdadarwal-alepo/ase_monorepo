CATALINA_OPTS="$CATALINA_OPTS -Dfile.encoding=UTF-8 -Djava.locale.providers=JRE,COMPAT,CLDR -Djava.net.preferIPv4Stack=true -Duser.timezone=GMT"
JAVA_OPTS="$JAVA_OPTS -Xms2560m -Xmx8192m -XX:MaxNewSize=1536m -XX:MaxMetaspaceSize=768m -XX:MetaspaceSize=768m -XX:NewSize=1536m -XX:SurvivorRatio=7"
JAVA_OPTS="$JAVA_OPTS -Dlog4j2.formatMsgNoLookups=true"