package com.automation.runner;

import com.automation.hooks.Hooks;
import com.automation.steps.LoginSteps;
import org.jbehave.core.configuration.Configuration;
import org.jbehave.core.configuration.MostUsefulConfiguration;
import org.jbehave.core.embedder.StoryControls;
import org.jbehave.core.io.CodeLocations;
import org.jbehave.core.io.LoadFromClasspath;
import org.jbehave.core.io.StoryFinder;
import org.jbehave.core.junit.JupiterStories;
import org.jbehave.core.reporters.Format;
import org.jbehave.core.reporters.StoryReporterBuilder;
import org.jbehave.core.steps.InjectableStepsFactory;
import org.jbehave.core.steps.InstanceStepsFactory;

import java.util.List;

public class TestRunner extends JupiterStories {

    public TestRunner() {

        configuredEmbedder().embedderControls()
                .doGenerateViewAfterStories(true)      // Generate dashboard
                .doIgnoreFailureInStories(true)        // Don’t break on failures
                .doIgnoreFailureInView(true)           // Generate view even if failed
                .useThreads(1);
    }

    @Override
    public Configuration configuration() {

        return new MostUsefulConfiguration()

                .useStoryLoader(new LoadFromClasspath(this.getClass()))

                .useStoryReporterBuilder(
                        new StoryReporterBuilder()

                                // ✅ FIX: Force reports inside target folder correctly
                                .withCodeLocation(
                                        CodeLocations.codeLocationFromPath("target")
                                )

                                .withDefaultFormats()

                                .withFormats(
                                        Format.CONSOLE,
                                        Format.TXT,
                                        Format.HTML,
                                        Format.XML,
                                        Format.STATS
                                )

                                .withFailureTrace(true)
                                .withFailureTraceCompression(true)

                                // ✅ IMPORTANT: DO NOT prefix with target here
                                .withRelativeDirectory("jbehave-reports")
                )

                .useStoryControls(
                        new StoryControls()
                                .doResetStateBeforeScenario(true)
                );
    }

    @Override
    public InjectableStepsFactory stepsFactory() {

        return new InstanceStepsFactory(
                configuration(),
                new LoginSteps(),
                new Hooks()
        );
    }

    @Override
    public List<String> storyPaths() {
        return new StoryFinder().findPaths(
                "src/test/resources/stories",
                List.of("**/*.story"),
                null
        );
    }
}
