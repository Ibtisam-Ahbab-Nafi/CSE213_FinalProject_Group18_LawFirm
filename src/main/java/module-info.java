module com.example.cse213_finalproject_group18_lawfirm {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.cse213_finalproject_group18_lawfirm to javafx.fxml;
    exports com.example.cse213_finalproject_group18_lawfirm;
}