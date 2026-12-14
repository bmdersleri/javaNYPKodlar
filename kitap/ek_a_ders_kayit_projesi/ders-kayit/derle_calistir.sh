cd ders-kayit
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out tr.edu.universite.kayit.uygulama.Uygulama veri
