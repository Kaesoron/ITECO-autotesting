package org.kaesoron;

public class Aspirant extends Student {
    private String scientificWork;

    public Aspirant(String firstName, String lastName, String group, double averageMark, String scientificWork) {
        super(firstName, lastName, group, averageMark);
        this.scientificWork = scientificWork;
    }

    @Override
    public double getScholarship() {
        return (averageMark == 5.0) ? 200 : 180;
    }

    @Override
    public String toString() {
        return super.toString() + ", научная работа: " + scientificWork;
    }
}
