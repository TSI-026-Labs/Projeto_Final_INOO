package br.edu.ifsp.logitech.model.transporte;

public class Posicao {
    public static final double LATITUDE_MINIMA = -90;
    public static final double LATITUDE_MAXIMA = 90;
    public static final double LONGITUDE_MINIMA = -180;
    public static final double LONGITUDE_MAXIMA = 180;

    private double latitude;
    private double longitude;

    public Posicao(double latitude, double longitude) {
        this.latitude = latitude;
        this.longitude = longitude;
    }

    // RN 7: o par só vale com os dois valores no intervalo, limites inclusivos.
    // NaN falha em toda comparação, e Infinity fica fora do intervalo: os dois são rejeitados sem teste à parte.
    public static boolean posicaoValida(double lat, double lon) {
        boolean latitudeValida = lat >= LATITUDE_MINIMA && lat <= LATITUDE_MAXIMA;
        boolean longitudeValida = lon >= LONGITUDE_MINIMA && lon <= LONGITUDE_MAXIMA;
        return latitudeValida && longitudeValida;
    }

    public boolean mesmaPosicao(Posicao outra) {
        if (outra == null) {
            return false;
        }
        return this.latitude == outra.getLatitude() && this.longitude == outra.getLongitude();
    }

    public double getLatitude() {
        return this.latitude;
    }

    public double getLongitude() {
        return this.longitude;
    }
}
