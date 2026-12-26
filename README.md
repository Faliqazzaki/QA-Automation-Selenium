# Selenium Java + TestNG OOP Automation Framework

Starter project automation testing berbasis **Java 21**, **Selenium 4**, **TestNG**, dan **Maven** dengan pola **Page Object Model (POM)**.

## Struktur Project

```text
.
├── pom.xml
└── src
    ├── main
    │   ├── java/com/qa/automation
    │   │   ├── config/ConfigReader.java     # Membaca config.properties & override -D
    │   │   ├── driver/DriverFactory.java    # Factory WebDriver + ThreadLocal
    │   │   └── pages
    │   │       ├── BasePage.java            # Abstraction & helper explicit wait
    │   │       └── WebFormPage.java         # Contoh Page Object
    │   └── resources/config.properties      # Konfigurasi default (browser, url, timeout)
    └── test
        ├── java/com/qa/automation
        │   ├── base/BaseTest.java           # @BeforeMethod & @AfterMethod lifecycle
        │   └── tests/WebFormTest.java       # Contoh skenario test TestNG
        └── resources/testng.xml             # Konfigurasi suite TestNG
```

## Cara Menjalankan

1. **Unduh dependency Maven & compile pertama kali**:
   ```bash
   mvn test-compile
   ```

2. **Jalankan test default (Firefox sesuai `config.properties`)**:
   ```bash
   mvn test
   ```

3. **Jalankan dalam mode headless (tanpa membuka jendela browser)**:
   ```bash
   mvn test -Dheadless=true
   ```

4. **Ganti browser lewat CLI (jika Chrome sudah terpasang)**:
   ```bash
   mvn test -Dbrowser=chrome
   ```
