# Spring Boot Demo Project

Spring Boot를 사용한 기본 데모 프로젝트입니다. 웹 애플리케이션 개발을 위한 기본 구조와 설정이 포함되어 있습니다.

## 📋 프로젝트 정보

- **프레임워크**: Spring Boot 3.5.5
- **Java 버전**: Java 21
- **빌드 도구**: Gradle
- **패키징**: JAR
- **그룹 ID**: com.example
- **아티팩트 ID**: demo
- **버전**: 0.0.1-SNAPSHOT

## 🏗️ 프로젝트 구조

```
demo/
├── .gitattributes                      # Git 속성 설정 파일
├── .gitignore                          # Git 무시 파일 목록 (빌드 파일, IDE 설정 등)
├── README.md                           # 프로젝트 설명서 (현재 파일)
├── build.gradle                        # Gradle 빌드 스크립트 (의존성, 플러그인 설정)
├── settings.gradle                     # Gradle 프로젝트 설정 (프로젝트 이름)
├── gradlew                            # Gradle Wrapper 실행 스크립트 (Unix/Linux/Mac)
├── gradlew.bat                        # Gradle Wrapper 실행 스크립트 (Windows)
├── gradle/
│   └── wrapper/
│       ├── gradle-wrapper.jar         # Gradle Wrapper JAR 파일
│       └── gradle-wrapper.properties  # Gradle Wrapper 설정
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── example/
│   │   │           └── demo/
│   │   │               ├── DemoApplication.java    # Spring Boot 메인 애플리케이션 클래스
│   │   │               ├── Contorller.java         # 웹 컨트롤러 클래스 (빈 템플릿)
│   │   │               ├── Repository.java         # 데이터 접근 계층 클래스 (빈 템플릿)
│   │   │               └── Service.java            # 비즈니스 로직 계층 클래스 (빈 템플릿)
│   │   └── resources/
│   │       ├── application.properties              # Spring Boot 애플리케이션 설정
│   │       ├── static/                            # 정적 웹 리소스 디렉토리 (CSS, JS, 이미지 등)
│   │       └── templates/                         # 템플릿 파일 디렉토리 (Thymeleaf 등)
│   └── test/
│       └── java/
│           └── com/
│               └── example/
│                   └── demo/
│                       └── DemoApplicationTests.java   # Spring Boot 애플리케이션 테스트 클래스
└── build/                                          # 빌드 결과물 디렉토리 (Git에서 제외됨)
    ├── classes/                                    # 컴파일된 클래스 파일들
    ├── generated/                                  # 생성된 소스 코드
    ├── reports/                                    # 빌드 리포트
    ├── resources/                                  # 처리된 리소스 파일들
    └── tmp/                                        # 임시 빌드 파일들
```

## 📦 주요 의존성

- **Spring Boot Starter Web**: 웹 애플리케이션 개발을 위한 기본 설정
- **Spring Boot Starter Test**: 테스트를 위한 JUnit, Mockito 등 포함
- **JUnit Platform Launcher**: JUnit 5 테스트 실행을 위한 런처

## 🚀 실행 방법

### 1. Gradle Wrapper를 사용한 실행
```bash
# Windows
./gradlew.bat bootRun

# Unix/Linux/Mac
./gradlew bootRun
```

### 2. JAR 파일 빌드 후 실행
```bash
# 빌드
./gradlew build

# 실행
java -jar build/libs/demo-0.0.1-SNAPSHOT.jar
```

## 🧪 테스트 실행

```bash
./gradlew test
```

## 📁 파일 설명

### 핵심 Java 클래스

- **DemoApplication.java**: Spring Boot 애플리케이션의 진입점. `@SpringBootApplication` 어노테이션으로 자동 설정 활성화
- **Contorller.java**: HTTP 요청을 처리하는 컨트롤러 계층 (현재 빈 클래스, 향후 REST API 엔드포인트 구현 예정)
- **Service.java**: 비즈니스 로직을 처리하는 서비스 계층 (현재 빈 클래스, 향후 비즈니스 로직 구현 예정)  
- **Repository.java**: 데이터 접근을 담당하는 리포지토리 계층 (현재 빈 클래스, 향후 데이터베이스 연동 구현 예정)

### 설정 파일

- **build.gradle**: 프로젝트 빌드 설정, 의존성 관리, 플러그인 설정
- **application.properties**: Spring Boot 애플리케이션 설정 (현재 애플리케이션 이름만 설정)
- **settings.gradle**: Gradle 멀티 프로젝트 설정 (현재 단일 프로젝트)

### 빌드 도구

- **gradlew/gradlew.bat**: Gradle Wrapper 스크립트로 Gradle 설치 없이 프로젝트 빌드 가능
- **gradle-wrapper.jar**: Gradle Wrapper 실행에 필요한 JAR 파일

## 🔧 개발 환경 설정

1. **Java 21** 이상 설치 필요
2. IDE에서 프로젝트를 Import (IntelliJ IDEA, Eclipse, VS Code 등)
3. Gradle 동기화 후 개발 시작

## 📝 향후 개발 계획

- Controller에 REST API 엔드포인트 구현
- Service에 비즈니스 로직 구현  
- Repository에 데이터 접근 로직 구현
- 데이터베이스 연동 (JPA, H2/MySQL 등)
- 보안 설정 (Spring Security)
- API 문서화 (Swagger/OpenAPI)

## 🤝 기여하기

1. Fork the Project
2. Create your Feature Branch (`git checkout -b feature/AmazingFeature`)
3. Commit your Changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the Branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📄 라이선스

이 프로젝트는 학습 목적의 데모 프로젝트입니다.

