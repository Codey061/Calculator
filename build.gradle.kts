plugins {
    java
    application
}

group = "com.calc"
version = "1.0-SNAPSHOT"

repositories {
    google()
    mavenCentral()
}

sourceSets {
    named("main") {
        java.srcDirs("src/java/main")
    }
}

application {
    mainClass.set("Basic")
}

tasks.withType<JavaCompile> {
    options.release.set(24)
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(24))
    }
}
dependencies {
    implementation("org.jetbrains:annotations:24.1.0")
    implementation("androidx.annotation:annotation:1.9.0")
}
