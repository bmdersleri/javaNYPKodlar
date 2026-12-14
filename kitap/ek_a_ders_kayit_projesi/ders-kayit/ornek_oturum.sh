ornek_veri=$(mktemp -d ./veri-ornek.XXXXXX) || exit 1
printf 'Örnek veri dizini: %s\n' "$ornek_veri"
java -cp out tr.edu.universite.kayit.uygulama.Uygulama "$ornek_veri" < senaryo1.txt || exit 1
printf '%s\n' "BAHAR;BLM999;AA" >> "$ornek_veri/20240001.csv" || exit 1
java -cp out tr.edu.universite.kayit.uygulama.Uygulama "$ornek_veri" < senaryo2.txt
