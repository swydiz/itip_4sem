import java.text.SimpleDateFormat
import java.util.Date
import java.io.File

plugins {
    id("java")
    id("application")
    id("com.github.johnrengelman.shadow") version "8.1.1"
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

application {
    mainClass.set("org.example.Main")
}

dependencies {
    // Apache Commons Lang3 для работы со строками
    implementation("org.apache.commons:commons-lang3:3.18.0")

    // Логирование
    implementation("ch.qos.logback:logback-classic:1.5.25")
    implementation("org.slf4j:slf4j-api:2.0.16")

    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
}

tasks.shadowJar {
    manifest {
        attributes(Pair("Main-Class", "org.example.Main"))
    }
}

abstract class PrintInfoTask : DefaultTask() {
    @TaskAction
    fun print() {
        println("======================================")
        println("Это моя первая пользовательская задача!")
        println("Проект: ${project.name}")
        println("Версия Gradle: ${project.gradle.gradleVersion}")
        println("======================================")
    }
}

tasks.register<PrintInfoTask>("printInfo") {
    group = "Custom"
    description = "Выводит информацию о проекте"
}

tasks.register("generateBuildPassport") {
    group = "Build Passport"
    description = "Генерирует файл build-passport.properties"

    doLast {
        // Создаем папку resources, если её нет
        val resourcesDir = file("src/main/resources")
        if (!resourcesDir.exists()) {
            resourcesDir.mkdirs()
        }

        // Получаем информацию для паспорта
        val userName = System.getenv("USERNAME") ?: "Unknown"
        val osName = System.getProperty("os.name")
        val javaVersion = System.getProperty("java.version")
        val dateFormat = SimpleDateFormat("yyyy-MM-dd HH:mm:ss")
        val date = dateFormat.format(Date())
        val message = "Hello from ${project.name}!"

        // Создаем содержимое файла
        val content = """
            build.user=$userName
            build.os=$osName
            build.java.version=$javaVersion
            build.timestamp=$date
            build.message=$message
        """

        // Записываем файл
        val file = File(resourcesDir, "build-passport.properties")
        file.writeText(content)

        println("Файл создан: ${file.absolutePath}")
    }
}

tasks.named("processResources") {
    dependsOn("generateBuildPassport")
}