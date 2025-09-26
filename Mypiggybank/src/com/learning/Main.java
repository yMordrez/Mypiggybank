package com.learning;

public class Main {
    public static void main(String[] args) {
        // สรางกระปุกใบแรก
        Piggybank nongPorjaiPiggy = new Piggybank("น้องพอใจ");

        // ดูเงินครั้งแรก
        nongPorjaiPiggy.showMoney();

        // หยอดเงิน
        nongPorjaiPiggy.addMoney(20);
        nongPorjaiPiggy.addMoney(50);

        // ดูเงินอีกครั้ง
        nongPorjaiPiggy.showMoney();
    }
}
