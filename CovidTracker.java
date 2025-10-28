public class CovidTracker {
    private int totalCases;
    private int recoveries;
    private int deaths;
    public CovidTracker() {
        this.totalCases = 0;
        this.recoveries = 0;
        this.deaths = 0;
    }
    public void addCases(int cases) {
        this.totalCases += cases;
    }
    public void addRecoveries(int recoveries) {
        this.recoveries += recoveries;
    }
    public void addDeaths(int deaths) {
        this.deaths += deaths;
    }
    public void displayStats() {
        System.out.println("COVID-19 Tracker Statistics:");
        System.out.println("Total Cases: " + totalCases);
        System.out.println("Recoveries: " + recoveries);
        System.out.println("Deaths: " + deaths);
        System.out.println("Active Cases: " + (totalCases - recoveries - deaths));
    }
    public static void main(String[] args) {
        CovidTracker tracker = new CovidTracker();
        tracker.addCases(1000);
        tracker.addRecoveries(800);
        tracker.addDeaths(50);
        tracker.displayStats();
    }
}
