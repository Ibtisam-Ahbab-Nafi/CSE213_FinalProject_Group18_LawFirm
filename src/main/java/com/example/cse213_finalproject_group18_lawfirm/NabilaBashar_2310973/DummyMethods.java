package com.example.cse213_finalproject_group18_lawfirm.NabilaBashar_2310973;

import com.example.cse213_finalproject_group18_lawfirm.NabilaBashar_2310973.RecordManager.RecordManager;

public class DummyMethods {

    public static RecordManager createRecordManager() {

        RecordManager manager = new RecordManager(
                100,
                "Records Department",
                "Administrator"
        );

        return manager;
    }

}