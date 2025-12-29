public class ExamP4 {
    public static void main(String[] args)
    {
        //Tableau villes
        String[] tab_ville=
        {
            "Le Claire",
            "New York",
            "Paris",
            "Calcutta",
            "Barcelone",
            "Manille",
            "Montréal",
            "Hong Kong"
        };

        //Tableau superficie
        double [] tab_superficie=
        {
            210.0,
            1214.0,
            105.4,
            185.0,
            10.4,
            38.55,
            363.52,
            1104.0
        };

        //Tableau population
        int [] tab_population=
        {
            8452409,
            8391881,
            2211297,
            4580544,
            1621537,
            1660714,
            1667700,
            7018636
        };
        double [] tab_densite= new double[tab_ville.length];
        calculerDensite(tab_ville, tab_superficie, tab_population, tab_densite);
        résultat(tab_ville, tab_superficie, tab_population, tab_densite);
    }

    public static void calculerDensite(String [] tab_ville, double[] tabSuperficie, int [] tab_population, double[] tab_densite)
    {
        for(int i=0; i<tabSuperficie.length; i++)
        {
            tab_densite[i]=tab_population[i] / tabSuperficie[i];
        }
    }

    public static void résultat(String [] tab_ville, double[] tabSuperficie, int [] tab_population, double[] tab_densite)
    {
        System.out.println("Ville\t\tSuperficie\tPopulation\tDensité");
        System.out.println("========================================================");

        for(int i=0; i<tab_ville.length; i++)
        {
            System.out.println(tab_ville[i] +"\t"+ tabSuperficie[i] +"\t"+ tab_population[i] +"\t"+ tab_densite[i]);
        }
    }
}
