package td5;

public class MyDate {
    int day;
    int month;
    int year;

    public MyDate(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    public boolean isLenient() {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

}
