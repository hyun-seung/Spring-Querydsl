# 실전! Querydsl

김영한 님의 인프런 [실전! Querydsl](https://www.inflearn.com/course/querydsl-실전) 강의를 따라 실습하는 개인 저장소입니다.

## 개발 환경

- Java 21, Spring Boot 4.2.0, Gradle 9.5.1
- Spring Web MVC, Spring Data JPA, Lombok, H2 Database
- 기본 패키지 `study.querydsl`

## 실행과 테스트

JDK 21을 설치한 후 프로젝트 루트에서 실행합니다.

```shell
./gradlew test
./gradlew bootRun
```

테스트는 JPA로 H2에 `select 1`을 실행해 연결을 확인합니다. 기본 데이터베이스는 메모리에서 동작하므로 별도 설치가 필요 없으며 애플리케이션 종료 시 데이터가 사라집니다.
