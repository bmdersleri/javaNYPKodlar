# Ek A — Ek A: Uçtan Uca Proje — Üniversite Ders Kayıt Sistemi

*Java ile Nesneye Yönelik Programlama* kitabındaki kod örnekleri, kitaptaki sırayla.

Bu ekin uçtan uca projesi `ders-kayit/` klasöründedir. Ekteki komutlar bu klasörün
bir üst dizininden çalıştırılır:

```bash
bash ders-kayit/derle_calistir.sh
```

Birim testleri için önce projeyi derleyin, sonra
[`junit-platform-console-standalone-1.13.4.jar`](https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/1.13.4/junit-platform-console-standalone-1.13.4.jar) dosyasını `ders-kayit/` içine indirip
orada `bash testleri_calistir.sh` çalıştırın. Betik, test derlemesi başarısız olursa
veya hiç test bulunamazsa hata koduyla durur. Sınıf yolu ayırıcısı Linux ve macOS'ta
`:`, Windows'ta `;` karakteridir. Windows PowerShell'de `ders-kayit/` içinde:

```powershell
$JAR = "junit-platform-console-standalone-1.13.4.jar"
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse -Filter *.java src).FullName
Remove-Item -Recurse -Force out-test -ErrorAction SilentlyContinue
if ($LASTEXITCODE -eq 0) { javac -encoding UTF-8 -cp "out;$JAR" -d out-test (Get-ChildItem -Recurse -Filter *.java test).FullName }
if ($LASTEXITCODE -eq 0) { java -jar $JAR execute -cp "out;out-test" --scan-class-path --fail-if-no-tests }
```

`MenuIskeleti.java`, menü döngüsünün tek dosyalık iskeletidir:
`java MenuIskeleti.java` ile çalışır.

| Sıra | Dosya |
|---:|---|
| 1 | [`ders-kayit/paket_yapisi.txt`](ders-kayit/paket_yapisi.txt) |
| 2 | [`ders-kayit/src/tr/edu/universite/kayit/model/Kisi.java`](ders-kayit/src/tr/edu/universite/kayit/model/Kisi.java) |
| 3 | [`ders-kayit/src/tr/edu/universite/kayit/model/Ogrenci.java`](ders-kayit/src/tr/edu/universite/kayit/model/Ogrenci.java) |
| 4 | [`ders-kayit/src/tr/edu/universite/kayit/model/OgretimUyesi.java`](ders-kayit/src/tr/edu/universite/kayit/model/OgretimUyesi.java) |
| 5 | [`ders-kayit/src/tr/edu/universite/kayit/model/Ders.java`](ders-kayit/src/tr/edu/universite/kayit/model/Ders.java) |
| 6 | [`ders-kayit/src/tr/edu/universite/kayit/model/ZorunluDers.java`](ders-kayit/src/tr/edu/universite/kayit/model/ZorunluDers.java) |
| 7 | [`ders-kayit/src/tr/edu/universite/kayit/model/SecmeliDers.java`](ders-kayit/src/tr/edu/universite/kayit/model/SecmeliDers.java) |
| 8 | [`ders-kayit/src/tr/edu/universite/kayit/model/LaboratuvarliDers.java`](ders-kayit/src/tr/edu/universite/kayit/model/LaboratuvarliDers.java) |
| 9 | [`ders-kayit/src/tr/edu/universite/kayit/model/DersFabrikasi.java`](ders-kayit/src/tr/edu/universite/kayit/model/DersFabrikasi.java) |
| 10 | [`ders-kayit/src/tr/edu/universite/kayit/model/Donem.java`](ders-kayit/src/tr/edu/universite/kayit/model/Donem.java) |
| 11 | [`ders-kayit/src/tr/edu/universite/kayit/model/HarfNotu.java`](ders-kayit/src/tr/edu/universite/kayit/model/HarfNotu.java) |
| 12 | [`ders-kayit/src/tr/edu/universite/kayit/model/TranskriptSatiri.java`](ders-kayit/src/tr/edu/universite/kayit/model/TranskriptSatiri.java) |
| 13 | [`ders-kayit/src/tr/edu/universite/kayit/kurallar/DonemKaydi.java`](ders-kayit/src/tr/edu/universite/kayit/kurallar/DonemKaydi.java) |
| 14 | [`ders-kayit/src/tr/edu/universite/kayit/kurallar/KayitReddiException.java`](ders-kayit/src/tr/edu/universite/kayit/kurallar/KayitReddiException.java) |
| 15 | [`ders-kayit/src/tr/edu/universite/kayit/kurallar/KontenjanDoluException.java`](ders-kayit/src/tr/edu/universite/kayit/kurallar/KontenjanDoluException.java) |
| 16 | [`ders-kayit/src/tr/edu/universite/kayit/kurallar/YinelenenDersException.java`](ders-kayit/src/tr/edu/universite/kayit/kurallar/YinelenenDersException.java) |
| 17 | [`ders-kayit/src/tr/edu/universite/kayit/kurallar/KrediSiniriAsildiException.java`](ders-kayit/src/tr/edu/universite/kayit/kurallar/KrediSiniriAsildiException.java) |
| 18 | [`ders-kayit/src/tr/edu/universite/kayit/notlar/Notlandirilabilir.java`](ders-kayit/src/tr/edu/universite/kayit/notlar/Notlandirilabilir.java) |
| 19 | [`ders-kayit/src/tr/edu/universite/kayit/notlar/DersNotu.java`](ders-kayit/src/tr/edu/universite/kayit/notlar/DersNotu.java) |
| 20 | [`ders-kayit/src/tr/edu/universite/kayit/notlar/NotHesaplama.java`](ders-kayit/src/tr/edu/universite/kayit/notlar/NotHesaplama.java) |
| 21 | [`ders-kayit/src/tr/edu/universite/kayit/notlar/KrediAgirlikli.java`](ders-kayit/src/tr/edu/universite/kayit/notlar/KrediAgirlikli.java) |
| 22 | [`ders-kayit/src/tr/edu/universite/kayit/depo/GecersizNotSatiriException.java`](ders-kayit/src/tr/edu/universite/kayit/depo/GecersizNotSatiriException.java) |
| 23 | [`ders-kayit/src/tr/edu/universite/kayit/depo/TranskriptDeposu.java`](ders-kayit/src/tr/edu/universite/kayit/depo/TranskriptDeposu.java) |
| 24 | [`ders-kayit/src/tr/edu/universite/kayit/uygulama/KayitSistemi.java`](ders-kayit/src/tr/edu/universite/kayit/uygulama/KayitSistemi.java) |
| 25 | [`ders-kayit/src/tr/edu/universite/kayit/uygulama/KayitMenusu.java`](ders-kayit/src/tr/edu/universite/kayit/uygulama/KayitMenusu.java) |
| 26 | [`ders-kayit/src/tr/edu/universite/kayit/uygulama/Uygulama.java`](ders-kayit/src/tr/edu/universite/kayit/uygulama/Uygulama.java) |
| 27 | [`MenuIskeleti.java`](MenuIskeleti.java) |
| 28 | [`ders-kayit/derle_calistir.sh`](ders-kayit/derle_calistir.sh) |
| 29 | [`ders-kayit/senaryo1.txt`](ders-kayit/senaryo1.txt) |
| 30 | [`ders-kayit/senaryo2.txt`](ders-kayit/senaryo2.txt) |
| 31 | [`ders-kayit/ornek_oturum.sh`](ders-kayit/ornek_oturum.sh) |
| 32 | [`ders-kayit/oturum_1.txt`](ders-kayit/oturum_1.txt) |
| 33 | [`ders-kayit/oturum_2.txt`](ders-kayit/oturum_2.txt) |
| 34 | [`ders-kayit/test/tr/edu/universite/kayit/kurallar/DonemKaydiTest.java`](ders-kayit/test/tr/edu/universite/kayit/kurallar/DonemKaydiTest.java) |
| 35 | [`ders-kayit/test/tr/edu/universite/kayit/depo/TranskriptDeposuTest.java`](ders-kayit/test/tr/edu/universite/kayit/depo/TranskriptDeposuTest.java) |
| 36 | [`ders-kayit/test/tr/edu/universite/kayit/uygulama/KayitMenusuTest.java`](ders-kayit/test/tr/edu/universite/kayit/uygulama/KayitMenusuTest.java) |
| 37 | [`ders-kayit/testleri_calistir.sh`](ders-kayit/testleri_calistir.sh) |
