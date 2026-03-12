package hu.szamalk.model;

import java.util.Objects;

public class Auto {
    private String marka, tipus, rendszam;

    public Auto(String marka, String tipus, String rendszam) {
        this.marka = marka;
        this.tipus = tipus;
        this.rendszam = rendszam;
    }

    public String getMarka() {
        return marka;
    }

    public String getTipus() {
        return tipus;
    }

    public String getRendszam() {
        return rendszam;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Auto auto = (Auto) o;
        return Objects.equals(marka, auto.marka) && Objects.equals(tipus, auto.tipus) && Objects.equals(rendszam, auto.rendszam);
    }

    @Override
    public int hashCode() {
        return Objects.hash(marka, tipus, rendszam);
    }
}
