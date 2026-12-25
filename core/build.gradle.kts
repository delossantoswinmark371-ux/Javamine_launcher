plugins {
    java
}

tasks.test {
    dependsOn("testClasses")
    doLast {
        javaexec {
            classpath = sourceSets["test"].runtimeClasspath
            mainClass.set("com.javamine.core.CoreTestSuite")
        }
    }
}
