package com.UtilLayer;

import java.text.SimpleDateFormat;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {
	private static ExtentReports extent;
	
	public static ExtentReports getInstance() {
		if(extent == null) {
			String timeStamp=new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
			String reportPath= System.getProperty("user.dir")+"/test-output/Execution_ExtentReport_"+timeStamp+".html";
			ExtentSparkReporter sparkReporter= new ExtentSparkReporter(reportPath);
			extent= new ExtentReports();
			extent.attachReporter(sparkReporter);
		}
		return extent;
	}

}
