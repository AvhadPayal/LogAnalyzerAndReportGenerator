package application;

import controller.LogAnalyzerController;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ApplicationMain {
    public static void main(String[] args) {
        List<String> allLog = Arrays.asList(
                "C:\\Users\\PayalAvhad\\Downloads\\LogAnalyzerAndReportGenerator\\LogAnalyzerAndReportGenerator\\logs",
                "C:\\Users\\PayalAvhad\\Downloads\\LogAnalyzerAndReportGenerator\\LogAnalyzerAndReportGenerator\\log1"
        );
        LogAnalyzerController logAnalyzerController = new LogAnalyzerController();
        logAnalyzerController.LogRunner(allLog);
        System.out.println("Data inserted");

    }
}