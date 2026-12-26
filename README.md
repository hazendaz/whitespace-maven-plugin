whitespace-maven-plugin
=======================

[![Java CI](https://github.com/hazendaz/whitespace-maven-plugin/workflows/Java%20CI/badge.svg)](https://github.com/hazendaz/whitespace-maven-plugin/actions?query=workflow%3A%22Java+CI%22)
[![Coverage Status](https://coveralls.io/repos/github/hazendaz/whitespace-maven-plugin/badge.svg?branch=master)](https://coveralls.io/github/hazendaz/whitespace-maven-plugin?branch=master)
[![Maven Central](https://img.shields.io/maven-central/v/com.github.hazendaz.maven/whitespace-maven-plugin.svg)](https://central.sonatype.com/artifact/com.github.hazendaz.maven/whitespace-maven-plugin)
[![Apache 2](http://img.shields.io/badge/license-Apache%202-blue.svg)](http://www.apache.org/licenses/LICENSE-2.0)

![hazendaz](src/site/resources/images/hazendaz-banner.jpg)

The whitespace plugin will remove any trailing whitespace from files in your project.

Default file extensions:

| Extensions | Extensions | Extensions | Extensions |
|----------|----------|----------|----------|
| 4gl | 42m | c | cb |
| cfg | cpp | css | groovy |
| dat | h | html | ini |
| java | js | json | jsonp |
| jsp | jspx | jsx | ksh |
| kt | kts | md | mk |
| msg | pl | pm | properties |
| scala | scss | sh | sql |
| toml | ts | tsx | wadl |
| wsdl | xhtml | xml | xsd |
| yaml | yml |  |  |

## Usage

The plugin works best if it is run every time during Maven compilation. However, if you wish to perform a simple test of what the plugin does, then run the following within your Maven project:

`mvn com.github.dantwining.whitespace-maven-plugin:whitespace-maven-plugin:trim`

To enable the plugin for every Maven compilation, add the following to your pom and run any maven phase that would include the `process-sources` phase:

    <plugin>
        <groupId>com.github.hazendaz.maven</groupId>
        <artifactId>whitespace-maven-plugin</artifactId>
        <version>1.7.0</version>
        <executions>
            <execution>
                <phase>process-sources</phase>
                <goals>
                    <goal>trim</goal>
                </goals>
            </execution>
        </executions>
    </plugin>

To run a verification only, the setup is the same with ```verify``` mojo instead.

## Options

- ```projectBasedir``` is defaulted to ${project.basedir}/src and can be overridden.  If 'src' is dropped and simply using basedir, do note that multi module build will effective run more than once against module files.
- ```extensions``` A comma delimited list of files to format with default of "4gl,42m,c,cb,cfg,cpp,css,dat,groovy,h,html,ini,java,js,json,jsonp,jsp,jspx,jsx,ksh,kt,kts,md,mk,msg,pl,pm,properties,scala,scss,sh,sql,toml,ts,tsx,wadl,wsdl,xhtml,xml,xsd,yaml,yml".
- ```encoding``` The encoding to use for the project with default set as ```project.build.sourceEncoding```

### Filtering paths

Both goals process generated files in the scan directory by default. Set
`<excludeGeneratedSources>true</excludeGeneratedSources>` in the plugin configuration or pass
`-DexcludeGeneratedSources=true` to skip `generated-sources` and `generated-test-sources` under
`${project.build.directory}`. This is useful when scanning the whole project. The default scan
directory (`src`) usually excludes Maven's build output already.

Both `trim` and `verify` accept case-sensitive Ant-style patterns relative to `projectBasedir` (by default, `src`).
Use `/` on all platforms. Files must match a configured extension and at least one include pattern.
Omitting `includes` selects all paths. Any matching exclusion takes precedence.

For example, to process only Java and XML files under `src/main` outside generated directories, use this plugin configuration.

```xml
<configuration>
    <extensions>java,xml</extensions>
    <includes>
        <include>main/**</include>
    </includes>
    <excludes>
        <exclude>**/generated/**</exclude>
    </excludes>
</configuration>
```

## Requirements ##

- Requires java 11 or better to run
- Requires maven 3.9.0 or better to run

- Requires java 21 to build
- Requires maven 3.9.16 to build

## Forked usage ##

This plugin was originally released [dantwining](https://github.com/dantwining/whitespace-maven-plugin/) and later forked and released [yusiwen](https://github.com/yusiwen/whitespace-maven-plugin).  In order to modernize it with newer maven usage, its now released against [hazendaz](https://github.com/hazendaz/whitespace-maven-plugin) and will be properly maintained going forwards.

All items from [dantwining](https://github.com/dantwining/whitespace-maven-plugin/) have been linked.  Many have been addressed with a few outstanding as of 5/23/2023.

No outstanding items were on [yusiwen](https://github.com/yusiwen/whitespace-maven-plugin) as issues never opened.  However, this was ahead and everything outside of the following was applied.

- Fork locked down ability to override the basedir breaking from original and was not accepted into my fork.
 
See https://github.com/hazendaz/whitespace-maven-plugin/pull/2 for more details of what was accepted and why this was not between both forks.
