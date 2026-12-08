plugins {
    `java-library`
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}

repositories {
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/")
    maven("https://maven.canvasmc.io/releases")
    maven("https://libraries.minecraft.net/") // com.mojang transitives of canvas-api (brigadier)
}

dependencies {
    implementation(project(":common"))
    implementation(project(":api-bukkit"))
    compileOnly("io.canvasmc.canvas:canvas-api:26.1.2.build.+")
    compileOnly("net.kyori:adventure-platform-bukkit:4.4.1")
    testImplementation(platform("org.junit:junit-bom:6.0.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
}