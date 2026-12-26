/*
 * SPDX-License-Identifier: Apache-2.0
 * Copyright 2011-2026 Hazendaz
 */
package com.github.dantwining.whitespace;

import java.io.File;

import org.apache.maven.plugin.AbstractMojo;
import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugin.MojoFailureException;
import org.apache.maven.plugin.logging.Log;
import org.apache.maven.plugins.annotations.LifecyclePhase;
import org.apache.maven.plugins.annotations.Mojo;
import org.apache.maven.plugins.annotations.Parameter;

/**
 * Goal which trims whitespace from all requested extension files.
 */
@Mojo(name = "trim", defaultPhase = LifecyclePhase.PROCESS_SOURCES, threadSafe = true)
public class TrimMojo extends AbstractMojo {

    /**
     * Location of the file.
     */
    @Parameter(defaultValue = "${project.basedir}/src", required = true)
    private File projectBasedir;

    /**
     * The character encoding scheme to be applied when filtering resources.
     *
     * @since 1.3.0
     */
    @Parameter(property = "encoding", defaultValue = "${project.build.sourceEncoding}")
    private String encoding;

    /**
     * File extensions to process.
     *
     * @since 1.1.0
     */
    @Parameter(defaultValue = Defaults.WHITESPACE_DEFAULT_EXTENSIONS)
    private String extensions;

    /** Ant-style paths relative to projectBasedir to include among files matching the extensions. */
    @Parameter
    private String[] includes;

    /** Ant-style paths relative to projectBasedir to exclude, overriding includes. */
    @Parameter
    private String[] excludes;

    /** Skip generated-sources and generated-test-sources under the Maven build directory. */
    @Parameter(property = "excludeGeneratedSources", defaultValue = "false")
    private boolean excludeGeneratedSources;

    /** Maven build output directory. */
    @Parameter(defaultValue = "${project.build.directory}", readonly = true)
    private File buildDirectory;

    /**
     * The fail on read error.
     *
     * @since 1.6.0
     */
    @Parameter(property = "failOnReadError", defaultValue = "false")
    private boolean failOnReadError;

    /**
     * Skip run of plugin.
     *
     * @since 1.2.0
     */
    @Parameter(defaultValue = "false", property = "whitespace.skip")
    private boolean skip;

    /**
     * Instantiates a new trim mojo.
     */
    public TrimMojo() {
    }

    @Override
    public void execute() throws MojoExecutionException, MojoFailureException {
        // Check if plugin run should be skipped
        if (this.skip) {
            getLog().info("Whitespace is skipped");
            return;
        }

        boolean verify = false;
        Log mavenLog = getLog();
        WhitespaceUtils.detectWhitespace(verify, projectBasedir, extensions, mavenLog, encoding, failOnReadError,
                includes, excludes, excludeGeneratedSources ? buildDirectory : null);
    }

}
