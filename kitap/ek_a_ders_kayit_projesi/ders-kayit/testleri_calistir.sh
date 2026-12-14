set -e
JAR=junit-platform-console-standalone-1.13.4.jar
rm -rf out-test
javac -encoding UTF-8 -cp "out:$JAR" -d out-test $(find test -name "*.java")
java -jar "$JAR" execute -cp out:out-test --scan-class-path --fail-if-no-tests
