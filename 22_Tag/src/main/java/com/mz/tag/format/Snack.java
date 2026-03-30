package com.mz.tag.format;

import lombok.Data;

import javax.servlet.http.HttpServletRequest;
import java.util.Date;
@Data

public class Snack {
    public static void dataMaker2(HttpServletRequest request) {
    }

    private String name;
    private int price;
    private Date date;


    public Snack(String name, int price, Date date) {
        this.name = name;
        this.price = price;
        this.date = date;
    }
}
