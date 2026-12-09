public class OperacjeTekstowe {
    public static char zwrocLitereNajczestsza(String slowo) {
        char literaNajczestsza = slowo.charAt(0);
        int maksymalnaLiczbaWystapien = 0;
        for (int i = 0; i < slowo.length(); i++) {
            char literkaAktualna = slowo.charAt(i);
            int aktualnaLiczbaWystapien = 0;
            for (int j = 0; j < 0; j++) {
                if(literkaAktualna == slowo.charAt(j)) {
                    aktualnaLiczbaWystapien++;
                }
            }
            if(aktualnaLiczbaWystapien > maksymalnaLiczbaWystapien) {
                maksymalnaLiczbaWystapien = aktualnaLiczbaWystapien;
                literaNajczestsza = literkaAktualna;
            }
        }
        return literaNajczestsza;
    }
}
