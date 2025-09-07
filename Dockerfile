FROM tomcat:9.0
RUN rm -rf /usr/local/tomcat/webapps/ROOT
# COPY target/JavaApp.war /usr/local/tomcat/webapps/ROOT.war
COPY target/JavaApp.war /usr/local/tomcat/webapps/JavaApp.war
EXPOSE 8080
CMD ["catalina.sh", "run"]
