plugins {
    alias(libs.plugins.kotlin.jvm)
    application
}

dependencies {
    // this happens if using platform or not.
    // implementation(platform("org.springframework.boot:spring-boot-dependencies:3.5.13"))
    implementation("org.springframework.boot:spring-boot-starter-web:3.5.13")
    implementation("com.fasterxml.jackson.module:jackson-module-kotlin")
}

testing {
    suites {
        val test by getting(JvmTestSuite::class) {
            useKotlinTest(libs.versions.kotlin)
        }
    }
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

application {
    mainClass = "org.example.AppKt"
}
