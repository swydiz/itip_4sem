package org.example;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.Scanner;


public class Main {
    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        readBuildPassport();

        Scanner scanner = new Scanner(System.in);

        System.out.print("String: ");
        String userInput = scanner.nextLine();

        logger.info("Пользователь ввел: '{}'", userInput);

        processString(userInput);

        scanner.close();
        logger.info("Программа завершена");
    }

    private static void readBuildPassport() {
        try (InputStream input = Main.class.getClassLoader().getResourceAsStream("build-passport.properties")) {
            if (input == null) {
                logger.warn("Файл build-passport.properties не найден");
                return;
            }

            Properties prop = new Properties();
            prop.load(input);

            logger.info("Пользователь: {}", prop.getProperty("build.user", "не указан"));
            logger.info("Операционная система: {}", prop.getProperty("build.os", "не указана"));
            logger.info("Версия Java: {}", prop.getProperty("build.java.version", "не указана"));
            logger.info("Дата и время сборки: {}", prop.getProperty("build.timestamp", "не указаны"));
            logger.info("Приветствие: {}", prop.getProperty("build.message", "не указано"));
        } catch (IOException e) {
            logger.error("Ошибка при чтении файла build-passport.properties", e);
        }
    }

    private static void processString(String input) {
        if (StringUtils.isEmpty(input)) {
            logger.warn("Введена пустая строка!");
            return;
        }

        String upperCase = StringUtils.upperCase(input);
        String lowerCase = StringUtils.lowerCase(input);
        logger.info("Верхний регистр: {}", upperCase);
        logger.info("Нижний регистр: {}", lowerCase);

    }
}