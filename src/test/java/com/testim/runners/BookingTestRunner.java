package com.testim.runners;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.*;

@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features/booking.feature")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME,                              value = "com.testim.steps")
@ConfigurationParameter(key = FILTER_TAGS_PROPERTY_NAME,                       value = "@critical")
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME,                            value = "pretty")
@ConfigurationParameter(key = PARALLEL_EXECUTION_ENABLED_PROPERTY_NAME,        value = "true")
@ConfigurationParameter(key = PARALLEL_CONFIG_STRATEGY_PROPERTY_NAME,          value = "fixed")
@ConfigurationParameter(key = PARALLEL_CONFIG_FIXED_PARALLELISM_PROPERTY_NAME, value = "3")
public class BookingTestRunner {
}
