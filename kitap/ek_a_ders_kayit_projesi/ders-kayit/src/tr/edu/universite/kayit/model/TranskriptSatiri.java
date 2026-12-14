package tr.edu.universite.kayit.model;

import java.util.Objects;

public record TranskriptSatiri(Donem donem, Ders ders, HarfNotu harf) {
    public TranskriptSatiri {
        Objects.requireNonNull(donem);
        Objects.requireNonNull(ders);
        Objects.requireNonNull(harf);
    }
}
