package com.crm.generic.webdriverUtility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {

    public int getRandomNumber() {
        Random ranDom = new Random();
        return ranDom.nextInt(5000);
    }

    public String getSystemDateYYYYDDMM() {
        Date dateObj = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        return sdf.format(dateObj);
    }

    public String getRequiredDtaeYYYYDDMM(int days) {
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, days);

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        return sdf.format(cal.getTime());
    }
}