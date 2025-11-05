package com.utilities;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.ExtentTest;
import java.util.Map;
import org.testng.asserts.SoftAssert;

public class VerificationUtils {

    private final ExtentTest test;
    private final SoftAssert softAssert;

    public VerificationUtils(ExtentTest test) {
        this.test = test;
        this.softAssert = new SoftAssert();
    }

    public void verifyEquals(String expected, String actual, String verificationPointName) {
        boolean isPass = actual.equals(expected);
        String resultIcon = isPass ? "✅" : "❌";
        String bgColor = isPass ? "#d4edda" : "#f8d7da"; // light green or light red
        String borderColor = isPass ? "#c3e6cb" : "#f5c6cb"; // border matching background
        String textColor = "#155724"; // dark green text

        String htmlLog = "<div style='border:1px solid " + borderColor + "; "
                + "background-color:" + bgColor + "; padding:12px; border-radius:8px; "
                + "font-family:Segoe UI, sans-serif; width: fit-content;'>"

                // Header line
                + "<div style='font-weight:bold; font-size:14px; margin-bottom:8px;'>"
                + "Verification Point: <span style='font-weight:normal;'>" + verificationPointName + "</span>"
                + "</div>"

                // Two-column layout for expected vs actual
                + "<div style='display:flex; gap:20px; align-items:center;'>"
                + "  <div><b>Expected:</b> <span style='color:" + textColor + ";'><b>" + expected + "</b></span></div>"
                + "  <div><b>Actual:</b> <span style='color:" + textColor + ";'><b> " + actual + " </b>" + resultIcon + "</span></div>"
                + "</div>"
                + "</div>";

        if (isPass) {
            test.log(Status.PASS, htmlLog);
            ExcelReportUtils.getReport().put("Result", "PASS");
        } else {
            test.log(Status.FAIL, htmlLog);
            ExcelReportUtils.getReport().put("Result", "FAIL");
            ExcelReportUtils.getReport().put("Failure", verificationPointName);
        }

        softAssert.assertEquals(actual, expected, verificationPointName);
    }


    public void verifyTrue(boolean condition, String verificationPointName) {
        String resultIcon = condition ? "✅" : "❌";
        String bgColor = condition ? "#d4edda" : "#f8d7da"; // Green or Red

        String htmlLog = "<div style='border:1px solid #ccc; padding:10px; border-radius:5px;'>"
                + "<b>Verification Point:</b> " + verificationPointName + "<br>"
                + "<span style='background-color:" + bgColor + "; padding:4px 8px; border-radius:4px;'>"
                + "Condition: " + (condition ? "True" : "False") + " " + resultIcon + "</span></div>";

        if (condition) {
            test.log(Status.PASS, htmlLog);
            ExcelReportUtils.getReport().put("Result", "PASS");
        } else {
            test.log(Status.FAIL, htmlLog);
            ExcelReportUtils.getReport().put("Result", "FAIL");
            ExcelReportUtils.getReport().put("Failure", verificationPointName);
        }

        softAssert.assertTrue(condition, verificationPointName);
    }

    public void verifyAll() {
        softAssert.assertAll(); // Should be called at the end of test method
    }
}
