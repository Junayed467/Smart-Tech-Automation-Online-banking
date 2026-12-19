package com.test.run;

//cmd+shift+o = command for importing
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

//the plguin line is for report or where to generate the test report.
//the features line is where the feature file is located or which feature file i want to run
//For feature you must go to the properties section of the feature file and copy/paste the location into the feature for mac
//glue is the stepdef
@CucumberOptions(
plugin = { "json:target/cucumber.json" }, // for report
features = { "/Users/junayed/eclipse-workspace/Automation-Online-Banking-Second/src/main/resources/LoginScenarioOutline.feature" }, //file path location of runner file. For mac, use location and for windows use path
glue = { "com.cucumber.stepdef" } ,
//tags =  "@Smoke and Positive" , 
//dryRun = false, // check feature file good or not [true only before step def] if you have step def then remove or put false for dryrun
//strict = true, // only step def
monochrome = true //[easy to read feature in console when true - remove ? mark]
)
//By extending, it means relation so now cucumber makes relation with testNG
public class Runner extends AbstractTestNGCucumberTests {
//cucumber hook



}