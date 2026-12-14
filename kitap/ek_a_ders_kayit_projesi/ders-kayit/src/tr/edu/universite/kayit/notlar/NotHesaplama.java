package tr.edu.universite.kayit.notlar;

import java.util.List;
import tr.edu.universite.kayit.model.TranskriptSatiri;

@FunctionalInterface
public interface NotHesaplama {
    double ortalama(List<TranskriptSatiri> satirlar);
}
