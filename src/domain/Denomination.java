package domain;

public enum Denomination {

    FIVE(5),TEN(10),FIFTY(50),HUNDRED(100);
    final int val;
    Denomination(int val) {
        this.val = val;
    }
}
