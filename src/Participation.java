class Participation {
    final ResearchAssociate researcher;
    final int hours;

    Participation(ResearchAssociate researcher, int hours) {
        if (hours <= 0) throw new IllegalArgumentException("Часы должны быть положительными");
        this.researcher = researcher;
        this.hours = hours;
    }
}
