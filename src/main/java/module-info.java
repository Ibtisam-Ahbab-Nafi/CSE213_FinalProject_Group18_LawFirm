module com.example.cse213_finalproject_group18_lawfirm {

    requires javafx.controls;
    requires javafx.fxml;

    opens com.example.cse213_finalproject_group18_lawfirm.IbtisamAhbabNafi_2411815 to javafx.fxml;

    opens com.example.cse213_finalproject_group18_lawfirm.NabilaBashar_2310973 to javafx.fxml;

    exports com.example.cse213_finalproject_group18_lawfirm.IbtisamAhbabNafi_2411815;

    opens com.example.cse213_finalproject_group18_lawfirm.IbtisamAhbabNafi_2411815.Administrator to javafx.fxml;

    exports com.example.cse213_finalproject_group18_lawfirm.IbtisamAhbabNafi_2411815.Administrator to javafx.graphics;

}