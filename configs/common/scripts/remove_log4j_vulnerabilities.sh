#!/bin/bash

# Remove log4j-api-2.11.1.jar
file_path="$LIFERAY_HOME/elasticsearch7/lib/log4j-api-2.11.1.jar"
echo "Trying to remove $file_path"
if [ -f "$file_path" ]; then
    rm "$file_path" && echo "Successfully removed $file_path" || echo "Error: Failed to remove $file_path"
else
    echo "File $file_path does not exist"
fi

# Remove log4j-core-2.11.1.jar
file_path="$LIFERAY_HOME/elasticsearch7/lib/log4j-core-2.11.1.jar"
echo "Trying to remove $file_path"
if [ -f "$file_path" ]; then
    rm "$file_path" && echo "Successfully removed $file_path" || echo "Error: Failed to remove $file_path"
else
    echo "File $file_path does not exist"
fi

# Remove hsql.jar
file_path="$LIFERAY_HOME/tomcat-9.0.43/webapps/ROOT/WEB-INF/lib/hsql.jar"
echo "Trying to remove $file_path"
if [ -f "$file_path" ]; then
    rm "$file_path" && echo "Successfully removed $file_path" || echo "Error: Failed to remove $file_path"
else
    echo "File $file_path does not exist"
fi

# Remove postgresql.jar
file_path="$LIFERAY_HOME/tomcat-9.0.43/webapps/ROOT/WEB-INF/lib/postgresql.jar"
echo "Trying to remove $file_path"
if [ -f "$file_path" ]; then
    rm "$file_path" && echo "Successfully removed $file_path" || echo "Error: Failed to remove $file_path"
else
    echo "File $file_path does not exist"
fi

