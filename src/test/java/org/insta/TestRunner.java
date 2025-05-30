package org.insta;

import org.junit.runner.RunWith;

import cucumber.api.CucumberOptions;
import cucumber.api.SnippetType;
import cucumber.api.junit.Cucumber;

@RunWith(Cucumber.class)
@CucumberOptions(features = "src/main/resources", 
glue = "org.insta", 
monochrome = true, 
dryRun = false,
snippets = SnippetType.UNDERSCORE,
tags = "@Feature3",
plugin = {"html:Report1", "junit:Report1\\junitrport.xml", "json:Report1\\sample.json"})
public class TestRunner {

}
