package com.lab.phone;
@SuppressWarnings({"squid:S106", "java:S1104"})

public class SmartPhone implements Chargeable, Playable {
    private String brand;
    private int batteryLevel;
    private boolean isPlaying;

    public SmartPhone(String brand) {
        this.brand = brand;
        this.batteryLevel = 100;
        this.isPlaying = false;
    }

    @Override
    public void charge() {
        if (batteryLevel < 100) {
            batteryLevel = 100;
            System.out.println("【充电完成】" + brand + " 已充满电");
        } else {
            System.out.println(brand + " 电量已满，无需充电");
        }
    }

    @Override
    public int getBatteryLevel() {
        return batteryLevel;
    }

    @Override
    public void play() {
        if (batteryLevel <= 0) {
            System.out.println("电量耗尽，无法播放，请先充电！");
            return;
        }
        if (batteryLevel < 15) {
            System.out.println("【警告】" + brand + " 电量不足，无法完成本次播放");
            return;
        }
        isPlaying = true;
        batteryLevel -= 15;
        System.out.println("【播放中】" + brand + " 正在播放... 剩余电量:" + batteryLevel + "%");
        if (batteryLevel < 20) {
            System.out.println("【低电量提醒】电量不足 20%，建议充电");
        }
    }

    @Override
    public void pause() {
        if (isPlaying) {
            isPlaying = false;
            System.out.println(brand + " 已暂停播放");
        } else {
            System.out.println(brand + " 当前未在播放");
        }
    }
}