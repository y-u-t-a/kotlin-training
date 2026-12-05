plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.kotlin.serialization)
    application
}

repositories {
    mavenCentral()
}

dependencies {
    implementation(platform(libs.kotlin.bom))
    implementation(libs.kotlinx.serialization.json)
    implementation(libs.bundles.jackson)

    testImplementation(libs.kotlin.test)
}

application {
    mainClass.set("training.MainKt")
}

tasks.test {
    useJUnitPlatform()
}