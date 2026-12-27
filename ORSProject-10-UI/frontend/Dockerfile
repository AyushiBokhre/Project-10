FROM tomcat:9.0-jdk11

COPY dist/frontend/ \
     /usr/local/tomcat/webapps/frontend/

EXPOSE 8080

CMD ["catalina.sh", "run"]