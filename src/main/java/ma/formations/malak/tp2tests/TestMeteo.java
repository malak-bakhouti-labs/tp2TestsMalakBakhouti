package ma.formations.malak.tp2tests;

import ma.formations.malak.tp2tests.outil.meteo.MeteoTool;

public class TestMeteo {
    public static void main(String[] args) {
        MeteoTool meteoTool = new MeteoTool();
        boolean pluie = meteoTool.isPluiePrevue(34.02, -6.83, 0, 3);
        System.out.println("Pluie prévue à Rabat dans les 3 prochains jours : " + pluie);
    }
}
