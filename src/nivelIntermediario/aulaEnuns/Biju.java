package nivelIntermediario.aulaEnuns;

public enum Biju {

    SHUKAKU("Shukaku", 1),
    MATATABI("Matatabi", 2),
    ISOBU("Isobu", 3),
    SON_GOKU("SonGoku", 4),
    KOKU("Koku", 5);

    private String nomeBiju;
    private int numeroDeCaldas;
    private String jinchuriki;

    Biju() {
    }

    Biju(String nomeBiju, int numeroDeCaldas) {
        this.nomeBiju = nomeBiju;
        this.numeroDeCaldas = numeroDeCaldas;
        this.jinchuriki = nomeBiju;
    }


}
