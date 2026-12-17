
FROM tomcat:10.1-jdk25-temurin-resolute

ENV PORT=8080

COPY target/*.war /usr/local/tomcat/webapps/ROOT.war

EXPOSE 8080
EXPOSE 465

CMD ["sh", "-c", "sed -i 's/port=\"8080\"/port=\"'\"${PORT}\"'\"/' \"$CATALINA_HOME/conf/server.xml\" && exec catalina.sh run"]
