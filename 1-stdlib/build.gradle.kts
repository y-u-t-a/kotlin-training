plugins {
    alias(libs.plugins.kotlin.jvm)
    application
}

repositories {
    mavenCentral()
}

dependencies {
    implementation(platform(libs.kotlin.bom))

    testImplementation(libs.kotlin.test)
}

application {
    mainClass.set("training.MainKt")
}

tasks.test {
    useJUnitPlatform()
}
