# Bölüm 14 — JUnit 5 testleri

Test sınıfları JUnit 5 (Jupiter) ile yazılmıştır ve `java DosyaAdi.java` ile çalışmaz.
Test ettikleri sınıflar, aynı bölümün [`OrtalamaDenetimleri.java`](OrtalamaDenetimleri.java), [`SatirDonusumu.java`](SatirDonusumu.java) örneklerinden değişmeden alınmıştır;
bu klasördeki bütün `.java` dosyaları birlikte derlenir.

JUnit bağımlılığı tek bir JAR dosyasıdır: [`junit-platform-console-standalone-1.13.4.jar`](https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/1.13.4/junit-platform-console-standalone-1.13.4.jar) dosyasını bu klasöre indirin. IDE ile kurulum
için ana kitabın Ek B'sine bakın.

Linux / macOS (Bash):

```bash
set -e
JAR=junit-platform-console-standalone-1.13.4.jar
rm -rf out
javac -encoding UTF-8 -cp "$JAR" -d out *.java
java -jar "$JAR" execute -cp out --scan-class-path --fail-if-no-tests
```

Windows (PowerShell):

```powershell
$JAR = "junit-platform-console-standalone-1.13.4.jar"
Remove-Item -Recurse -Force out -ErrorAction SilentlyContinue
javac -encoding UTF-8 -cp $JAR -d out (Get-ChildItem *.java).Name
if ($LASTEXITCODE -eq 0) { java -jar $JAR execute -cp out --scan-class-path --fail-if-no-tests }
```

| Dosya | Rol |
|---|---|
| [`NotHesabiTest.java`](NotHesabiTest.java) | kitaptaki örnek |
| [`TranskriptDeposuTest.java`](TranskriptDeposuTest.java) | kitaptaki örnek |
| [`OrtalamaDenetimleri.java`](OrtalamaDenetimleri.java) | test edilen sınıflar |
| [`SatirDonusumu.java`](SatirDonusumu.java) | test edilen sınıflar |
