import java.util.ArrayList;

public class SWSystem {

    private String name;
    private String category;
    private String version;

    private ArrayList<QualityDimension> dimensions;

    public SWSystem(String name, String category, String version){
        this.name = name;
        this.category = category;
        this.version = version;
        dimensions = new ArrayList<>();
    }

    public void addDimension(QualityDimension q){
        dimensions.add(q);
    }

    public ArrayList<QualityDimension> getDimensions(){
        return dimensions;
    }

    public double calculateOverallScore(){

        double total = 0;
        double weightSum = 0;

        for(QualityDimension d : dimensions){

            double score = d.calculateDimensionScore();

            total += score * d.getWeight();
            weightSum += d.getWeight();
        }

        return total / weightSum;
    }

    public QualityDimension findWeakestDimension(){

        QualityDimension weakest = null;
        double min = Double.MAX_VALUE;

        for(QualityDimension d : dimensions){

            double score = d.calculateDimensionScore();

            if(score < min){
                min = score;
                weakest = d;
            }
        }

        return weakest;
    }

    public void printReport(){

        System.out.println("========================================");
        System.out.println("SOFTWARE QUALITY EVALUATION REPORT (ISO/IEC 25010)");
        System.out.println("System: " + name + " v" + version + " (" + category + ")");
        System.out.println("========================================");

        for(QualityDimension d : dimensions){

            System.out.println();
            System.out.println("--- " + d.getName() + " [" + d.getIsoCode() + "] (Weight: " + d.getWeight() + ") ---");

            for(Criterion c : d.getCriteria()){

                double score = c.calculateScore();

                String directionText =
                        c.getDirection().equalsIgnoreCase("higher")
                                ? "Higher is better"
                                : "Lower is better";

                System.out.println(
                        c.getName() + ": "
                                + c.getMeasuredValue() + " " + c.getUnit()
                                + " -> Score: " + score
                                + " (" + directionText + ")"
                );
            }

            double dimensionScore = d.calculateDimensionScore();

            System.out.println(
                    ">> Dimension Score: "
                            + dimensionScore + "/5 ["
                            + d.getQualityLabel(dimensionScore) + "]"
            );
        }

        double overall = Math.round(calculateOverallScore()*10)/10.0;

        System.out.println();
        System.out.println("========================================");
        System.out.println("OVERALL QUALITY SCORE: " + overall + "/5 [" +
                new QualityDimension("","",0).getQualityLabel(overall) + "]");
        System.out.println("========================================");

        QualityDimension weakest = findWeakestDimension();

        double score = weakest.calculateDimensionScore();
        double gap = 5 - score;

        System.out.println();
        System.out.println("GAP ANALYSIS (ISO/IEC 25010)");
        System.out.println("========================================");

        System.out.println("Weakest Characteristic : "
                + weakest.getName() + " [" + weakest.getIsoCode() + "]");

        System.out.println("Score: " + score + "/5  |  Gap: " +
                Math.round(gap*10)/10.0);

        System.out.println("Level: " +
                weakest.getQualityLabel(score));

        System.out.println(">> This characteristic requires the most improvement.");

        System.out.println("========================================");
    }
}