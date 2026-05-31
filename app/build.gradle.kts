plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.ute.pookotlin"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.ute.pookotlin"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}


tasks.register<JavaExec>("runEj1") {
    val compileKotlin = tasks.named("compileDebugKotlin")
    dependsOn(compileKotlin)
    mainClass.set("com.ute.pookotlin.Ejercicio1Kt")
    classpath = files(compileKotlin.map { it.outputs.files }) + configurations.getByName("debugRuntimeClasspath")
}

tasks.register<JavaExec>("runEj2") {
    val compileKotlin = tasks.named("compileDebugKotlin")
    dependsOn(compileKotlin)
    mainClass.set("com.ute.pookotlin.Ejercicio2Kt")
    classpath = files(compileKotlin.map { it.outputs.files }) + configurations.getByName("debugRuntimeClasspath")
}

tasks.register<JavaExec>("runEj3") {
    val compileKotlin = tasks.named("compileDebugKotlin")
    dependsOn(compileKotlin)
    mainClass.set("com.ute.pookotlin.Ejercicio3Kt")
    classpath = files(compileKotlin.map { it.outputs.files }) + configurations.getByName("debugRuntimeClasspath")
}

tasks.register<JavaExec>("runEj4") {
    val compileKotlin = tasks.named("compileDebugKotlin")
    dependsOn(compileKotlin)
    mainClass.set("com.ute.pookotlin.Ejercicio4Kt")
    classpath = files(compileKotlin.map { it.outputs.files }) + configurations.getByName("debugRuntimeClasspath")
}

tasks.register<JavaExec>("runEj5") {
    val compileKotlin = tasks.named("compileDebugKotlin")
    dependsOn(compileKotlin)
    mainClass.set("com.ute.pookotlin.Ejercicio5Kt")
    classpath = files(compileKotlin.map { it.outputs.files }) + configurations.getByName("debugRuntimeClasspath")
}