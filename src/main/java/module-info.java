module com.example.cse213_finalproject_group18_lawfirm {

    requires javafx.controls;
    requires javafx.fxml;

    // Original package
    opens com.example.cse213_finalproject_group18_lawfirm
            to javafx.fxml;

    exports com.example.cse213_finalproject_group18_lawfirm;

    // Your new package
    opens com.example.cse213_finalproject_group18_lawfirm.IbtisamAhbabNafi_2411815
            to javafx.fxml;

    exports com.example.cse213_finalproject_group18_lawfirm.IbtisamAhbabNafi_2411815;

}