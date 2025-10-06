# 🔍 API Automation Testing Final Project

Project ini dibuat untuk melaksanakan final project **otomatisasi pengujian API** menggunakan Java.  
Tujuan utama dari project ini adalah untuk memastikan API berjalan sesuai dengan requirement yang sudah ditentukan.
---

## 📖 Daftar Isi

- [Tech Stack](#-tech-stack)
- [Struktur Project](#-struktur-project)
- [API Endpoint](#-api-endpoint)
- [Instalasi](#-instalasi)
- [Menjalankan Test](#-menjalankan-test)
- [Demo Jenkins Pipeline](#demo-jenkins-pipeline)
- [Dependencies](#dependencies)
- [Support Me](#-support-me)
- [Author](#-author)

---

## 🛠 Tech Stack

- **Bahasa**: Java 21
- **Build Tool**: Maven
- **Testing Framework**: TestNG
- **Library API Testing**: RestAssured

---

## 📂 Struktur Project

```bash
finalproject_api_automation/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── setianjay/
│   │               ├── annotations/
│   │               │   ├── RequireToken
│   │               │   └── TestInformation
│   │               ├── base/
│   │               │   └── BaseService
│   │               ├── config/
│   │               │   ├── manager/
│   │               │   │   ├── DotEnvManager
│   │               │   │   └── RestAssuredManager
│   │               │   └── AppConfig
│   │               ├── enums/
│   │               │   ├── HttpMethod
│   │               │   └── HttpStatus
│   │               ├── model/
│   │               │   ├── data/
│   │               │   │   └── auth/
│   │               │   │       └── AuthTestData
│   │               │   ├── booking/
│   │               │   │   └── BookingTestData
│   │               │   ├── AllTestData
│   │               │   ├── ExpectedData
│   │               │   └── TestData
│   │               ├── request/
│   │               │   ├── auth/
│   │               │   │   └── AuthRequest
│   │               │   └── booking/
│   │               │       ├── BookingRequest
│   │               │       ├── DetailBookingDateRequest
│   │               │       └── DetailBookingRequest
│   │               ├── response/
│   │               │   ├── auth/
│   │               │   │   └── AuthResponse
│   │               │   └── booking/
│   │               │       ├── BookingResponse
│   │               │       ├── DetailBookingDateResponse
│   │               │       └── DetailBookingResponse
│   │               ├── service/
│   │               │   ├── AuthService
│   │               │   └── BookingService
│   │               └── util/
│   │                   ├── AnnotationUtil
│   │                   ├── DateUtil
│   │                   ├── JsonUtils
│   │                   └── LoggerUtils
│   └── resources/
│       └── data/
│           └── test-data.json
│
└── test/
    └── java/
        └── com/
            └── setianjay/
                ├── base/
                │   ├── BaseDataProvider
                │   └── BaseTest
                ├── data/
                │   ├── AuthDataProvider
                │   ├── BookingDataProvider
                │   └── IntegrationBookingDataProvider
                └── scenario/
                    ├── auth/
                    │   └── AuthTest
                    ├── booking/
                    │   ├── CreateBookingTest
                    │   ├── DeleteBookingTest
                    │   ├── GetBookingTest
                    │   ├── UpdateBookingTest
                    │   └── UpdatePartialBookingTest
                    └── integration/
                        └── booking/
                            └── IntegrationBookingTest
```

---

## 🌐 API Endpoint

Project ini menggunakan beberapa endpoint publik untuk keperluan testing:

1. [Restful Booker](https://restful-booker.herokuapp.com)  
   Digunakan untuk menguji fitur **Booking API** (create, update, delete, get booking, dll).
   ### Restful Booker
    - `POST /auth` → Membuat token
    - `POST /booking` → Membuat booking baru
    - `GET /booking/{id}` → Mengambil data booking berdasarkan ID
    - `PUT /booking/{id}` → Update booking
    - `PATCH /booking/{id}` → Update partial booking
    - `DELETE /booking/{id}` → Hapus booking

---

## ⚙️ Instalasi

1. Clone repository
   ```bash
   git clone https://github.com/username/api-automation.git
   cd api-automation
   ```

2. Install dependencies
   ```bash
   mvn clean install
   ```

---

## ▶️ Menjalankan Test

### Jalankan semua test

```bash
mvn test
```

### Jalankan test berdasarkan suite `master_test.xml`

```bash
mvn clean test -DsuiteXmlFile=master_test.xml
```

---

## Demo Jenkins Pipeline

[![Watch the video](https://img.shields.io/badge/▶️-Watch%20Demo-red)](https://drive.google.com/file/d/1hAk97SnaUCBFiB4iDFV4L45ACc-P0vTg/view?usp=sharing)

---

## 🧹Dependencies

- [Rest Assured](https://rest-assured.io/)
- [TestNg](https://testng.org)
- [Jackson](https://github.com/FasterXML/jackson)
- [Lombok](https://projectlombok.org/)
- [Slf4j](https://www.slf4j.org/)
- [Logback](https://logback.qos.ch/)
- [DotEnv](https://github.com/cdimascio/java-dotenv)

---

## 🤝 Support Me

Just **Give Star** for this repository or **Follow** my Github, you have **Supported Me**.

---

## 🧔 Author

Hari Setiaji - [setianjay](https://github.com/setianjay) on
Github, [Hari Setiaji](https://www.linkedin.com/in/hari-setiaji-3412ba189/) on Linkedin.
