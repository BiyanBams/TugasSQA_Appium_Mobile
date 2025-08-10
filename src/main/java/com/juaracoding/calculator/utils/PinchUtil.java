package com.juaracoding.calculator.utils;

public class PinchUtil {
    private int centerX;
    private int centerY;
    private int offset;
    private double scale;
    private long duration;

    // Konstruktor
    public PinchUtil(int centerX, int centerY, int offset, double scale, long duration) {
        this.centerX = centerX;
        this.centerY = centerY;
        this.offset = offset;
        this.scale = scale;
        this.duration = duration;
    }

    // Posisi start untuk finger 1 (kiri atas)
    public int[] getFinger1StartPos() {
        int x = (int) (centerX - offset / scale);
        int y = (int) (centerY - offset / scale);
        return new int[] {x, y};
    }

    // Posisi start untuk finger 2 (kanan bawah)
    public int[] getFinger2StartPos() {
        int x = (int) (centerX + offset / scale);
        int y = (int) (centerY + offset / scale);
        return new int[] {x, y};
    }

    // Posisi end untuk finger 1 (lebih jauh ke kiri atas)
    public int[] getFinger1EndPos() {
        int x = centerX - offset;
        int y = centerY - offset;
        return new int[] {x, y};
    }

    // Posisi end untuk finger 2 (lebih jauh ke kanan bawah)
    public int[] getFinger2EndPos() {
        int x = centerX + offset;
        int y = centerY + offset;
        return new int[] {x, y};
    }

    public long getDuration() {
        return duration;
    }
}
