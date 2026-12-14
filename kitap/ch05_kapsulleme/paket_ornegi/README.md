# Bölüm 5 — Paketler ve import örneği

Kitaptaki *Paketler ve import* örneği üç kaynak dosyasından oluşur ve paket klasör
yapısını korur. Dosyalar tek başına çalıştırılamaz; bu klasörde birlikte derleyip
giriş sınıfını tam nitelikli adıyla çalıştırın (Bash ve PowerShell'de aynıdır):

```bash
javac -encoding UTF-8 -d out tr/edu/universite/kayit/model/Ogrenci.java tr/edu/universite/kayit/rapor/Ogrenci.java tr/edu/universite/kayit/uygulama/KayitEkrani.java
java -cp out tr.edu.universite.kayit.uygulama.KayitEkrani
```

| Dosya | Rol |
|---|---|
| [`tr/edu/universite/kayit/model/Ogrenci.java`](tr/edu/universite/kayit/model/Ogrenci.java) | kitaptaki örnek |
| [`tr/edu/universite/kayit/rapor/Ogrenci.java`](tr/edu/universite/kayit/rapor/Ogrenci.java) | kitaptaki örnek |
| [`tr/edu/universite/kayit/uygulama/KayitEkrani.java`](tr/edu/universite/kayit/uygulama/KayitEkrani.java) | kitaptaki örnek |
