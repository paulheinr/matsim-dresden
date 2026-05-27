package org.matsim.run.scenarios;

import org.matsim.api.core.v01.Scenario;
import org.matsim.application.MATSimApplication;
import org.matsim.core.config.Config;

public class DresdenSlowSpeedPolicy extends DresdenScenario {
	public static void main(String[] args) {
		MATSimApplication.execute(DresdenSlowSpeedPolicy.class, args);
	}

	protected Config prepareConfig(Config config) {
		super.prepareConfig(config);

		// no simwrapper output is created. this saves us runtime.
		simwrapper = false;

		config.controller().setLastIteration(0);
		config.controller().setOutputDirectory("output-slow-speed");

		return config;
	}

	protected void prepareScenario(Scenario scenario) {
		super.prepareScenario(scenario);

		// your changes here.
	}
}
