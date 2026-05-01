@echo off
set MAVEN_WRAPPER_PARENTDIR=%~dp0
set MVNW_HOME=%MAVEN_WRAPPER_PARENTDIR%.mvn\wrapper
set MVNW_JAR=%MVNW_HOME%\maven-wrapper.jar
if not exist "%MVNW_JAR%" (
  echo Downloading the Maven Wrapper...
  set MVNW_URL=https://repo1.maven.org/maven2/org/apache/maven/wrapper/maven-wrapper/0.5.6/maven-wrapper-0.5.6.jar
  if exist "%MVNW_HOME%" ( ) else ( mkdir "%MVNW_HOME%" )
  powershell -Command "try { (New-Object System.Net.WebClient).DownloadFile('%MVNW_URL%', '%MVNW_JAR%') } catch { exit 1 }"
  if errorlevel 1 (
    echo Failed to download maven-wrapper.jar. Install Maven or add the jar at %MVNW_JAR%.
    exit /b 1
  )
)
java -jar "%MVNW_JAR%" %*
