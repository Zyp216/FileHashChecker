# FileHashChecker
A simple Java Swing GUI tool to calculate and verify MD5 / SHA-256 file hash.
MD5, SHA-256 해시값을 계산하고 검증하는 Java Swing GUI 프로그램입니다.

## Student Information / 학생 정보
- Name: 전일평 (Zhan Yiping)
- Student ID: 23217468
- Professor: Dongmahn Seo (서동만 교수님)
- Course: Java Programming, 2026 2nd semester

## Environment / 개발 환경
- JDK: Amazon Corretto 11
- OS: macOS
- Language: Java
- GUI Framework: Swing

## How to use / 사용 방법
1. Compile:
```bash
javac HashCheckerGUI.java
2. Run:

```
java HashCheckerGUI
```

3. Click `Select File` to choose a local file.
4. The program automatically computes MD5 and SHA-256 hash value.
5. Paste the reference hash string into the input box.
6. Press compare button to check whether two hashes match.
7. 컴파일:

```
javac HashCheckerGUI.java
```2. 실행:

```
java HashCheckerGUI
```

3. `Select File` 버튼을 눌러 로컬 파일을 선택합니다.
4. 프로그램이 자동으로 MD5, SHA-256 해시값을 계산하여 표시합니다.
5. 검증할 기준 해시 문자열을 입력창에 붙여넣습니다.
6. 비교 버튼을 눌러 해시 일치 여부를 확인합니다.# 1. Project Motivation / 주제 선택 이유

## English

In an era of frequent file transmission over the internet, it is critical to verify whether a downloaded or transferred file has been tampered with or corrupted. File hash values are widely used for integrity verification.
Common users often lack a simple, local graphical tool to calculate and compare MD5 and SHA-256 hashes. This project implements a lightweight Java Swing GUI hash checker, which runs without server connection and protects user privacy.
This topic is suitable for Java programming practice, combining file I/O, cryptographic API and GUI programming.

## 한국어

인터넷을 통한 파일 전송이 빈번한 환경에서 전송받은 파일이 변조되거나 손상되었는지 검증하는 것은 매우 중요합니다. 파일 해시값은 무결성 검증에 널리 활용됩니다.
일반 사용자는 MD5, SHA-256 해시를 계산하고 비교할 간단한 로컬 그래픽 도구가 부족한 경우가 많습니다. 본 프로젝트는 서버 연결 없이 동작하고 사용자 개인정보를 보호하는 가벼운 Java Swing GUI 해시 검사기를 구현합니다.
파일 입출력, 암호화 API, GUI 프로그래밍을 함께 다루기 때문에 Java 프로그래밍 실습에 적합한 주제입니다.

# 2. Related Research / 관련 연구

## English

MD5 is a 128-bit hash function designed by Ron Rivest. It can generate a fixed-length digest for arbitrary input data. However, MD5 is cryptographically broken, and collision attacks are feasible, so it is only recommended for simple integrity check, not for security scenarios.
SHA-256 belongs to the SHA-2 family published by NIST, generating a 256-bit digest. It has strong collision resistance and is widely adopted for file verification in official distribution, open-source software releases.
Java provides `java.security.MessageDigest` as the standard API to compute these hash algorithms. Swing is the built-in GUI toolkit for desktop application development.

## 한국어

MD5는 론 리베스트가 설계한 128비트 해시 함수로, 임의 길이 입력 데이터로부터 고정 길이 다이제스트를 생성합니다. 다만 MD5는 암호학적으로 깨진 알고리즘이며 충돌 공격이 가능하므로 단순 무결성 확인 용도로만 사용해야 하고 보안 목적에는 부적합합니다.
SHA-256은 NIST에서 발표한 SHA-2 계열 알고리즘으로 256비트 다이제스트를 생성합니다. 충돌 저항성이 강해 공식 배포판, 오픈소스 소프트웨어 배포 시 파일 검증 표준으로 사용됩니다.
Java는 `java.security.MessageDigest` 표준 API로 해당 해시 알고리즘을 계산할 수 있으며, Swing은 데스크톱 앱 개발에 사용되는 내장 GUI 툴킷입니다.

# 3. Program Design / 프로그램 설계

## English

The program is divided into 3 functional modules:

1. GUI Module: Swing main window, file chooser button, text area for showing hash results, comparison button.
2. Hash Calculation Module: Read file stream, initialize MessageDigest, compute digest, convert byte array to hex string.
3. Comparison Module: Take two hash strings and judge whether they match.
Program flow: User selects a local file → click calculate → display MD5 and SHA256 result → paste expected hash → click compare to get match result.
Design principle: Single responsibility, minimize external dependencies, pure offline operation.

## 한국어

프로그램은 3개의 기능 모듈로 분할하여 설계했습니다.

1. GUI 모듈: Swing 메인 창, 파일 선택 버튼, 해시 결과 표시 텍스트 영역, 비교 버튼으로 구성
2. 해시 계산 모듈: 파일 스트림 읽기, MessageDigest 초기화, 다이제스트 계산, 바이트 배열을 16진수 문자열로 변환
3. 비교 모듈: 두 개의 해시 문자열을 입력받아 일치 여부 판단
실행 흐름: 사용자가 로컬 파일 선택 → 계산 버튼 클릭 → MD5, SHA256 결과 표시 → 검증할 해시값 붙여넣기 → 비교 버튼으로 일치 확인
설계 원칙: 단일 책임 원칙, 외부 의존성 최소화, 완전 오프라인 동작

# 4. Program Implementation / 프로그램 구현

## English

- Development Environment: Amazon Corretto 11, macOS
- Core Class: `HashCheckerGUI.java`
- File reading: Use `FileInputStream` to read file byte by byte to support large files, avoid loading whole file into memory.
- Hash algorithm: Use `MessageDigest.getInstance("MD5")` and `MessageDigest.getInstance("SHA-256")`.
- Hex conversion: Custom helper method to convert digest byte array to lowercase hexadecimal string.
- All source code in this repository is written independently by the author. No complete third-party source code is copied. Standard JDK built-in APIs are used following Java official specification.
Code comments are added inside the source file to explain the logic of each part.

## 한국어

- 개발 환경: Amazon Corretto 11, macOS
- 핵심 클래스: `HashCheckerGUI.java`
- 파일 읽기: `FileInputStream`으로 바이트 단위 스트림을 읽어 대용량 파일도 지원하며 파일 전체를 메모리에 로드하지 않습니다.
- 해시 알고리즘: `MessageDigest.getInstance("MD5")`, `MessageDigest.getInstance("SHA-256")` 사용
- 16진수 변환: 직접 작성한 보조 메서드로 다이제스트 바이트 배열을 소문자 16진수 문자열로 변환
- 본 저장소의 모든 소스코드는 작성자가 직접 작성했습니다. 제3자 전체 소스코드를 복사하지 않았으며 JDK 표준 내장 API만 공식 규격에 맞춰 사용했습니다.
소스 파일 내부에 각 로직에 대한 주석을 포함했습니다.

# 5. Program Operation and Result / 프로그램 동작 및 실행 결과

## English

1. Run the Java program, the GUI window pops up.
2. Click "Select File" button and choose any local file (image, pdf, executable, etc).
3. The program automatically calculates MD5 and SHA-256 hash and shows them on screen.
4. Paste the official published checksum into the input box.
5. Click compare button. If equal, show "Hash matched"; otherwise show "Hash mismatch".
Test case: A sample text file, its MD5 and SHA256 value is successfully generated, comparison function works correctly. Large file test also passed without crash.

## 한국어

1. Java 프로그램 실행 시 GUI 창이 나타납니다.
2. Select File 버튼을 눌러 로컬 파일(이미지, PDF, 실행파일 등)을 선택합니다.
3. 프로그램이 자동으로 MD5, SHA-256 해시를 계산하여 화면에 표시합니다.
4. 공식으로 제공된 검증용 체크섬을 입력창에 붙여넣습니다.
5. 비교 버튼 클릭 시 값이 같으면 "Hash matched", 다르면 "Hash mismatch"가 출력됩니다.
테스트 케이스: 샘플 텍스트 파일로부터 정상적으로 MD5, SHA256 값이 생성되고 비교 기능이 정상 동작합니다. 대용량 파일 테스트도 크래시 없이 통과했습니다.

# 6. Result Analysis and Discussion / 결과 분석 및 토의

## English

The tool achieves the target function: offline file integrity verification.
Limitation 1: MD5 is not secure, only reserved for compatibility. Users should prefer SHA256 for important verification.
Limitation 2: The current version only supports two fixed hash algorithms. It can be extended to SHA-512, CRC32 in future version.
Limitation 3: No batch file checking function. It can be added to improve usability.
Advantage: No network request, no file upload, safer for confidential files. Compared with online hash websites, privacy risk is eliminated.

## 한국어

본 도구는 목표 기능인 오프라인 파일 무결성 검증을 정상적으로 구현했습니다.
한계점 1: MD5는 안전하지 않은 알고리즘이므로 호환성 목적으로만 남겨두고 중요한 검증에는 SHA256 사용을 권장합니다.
한계점 2: 현재 버전은 MD5, SHA256 두 알고리즘만 지원하며 추후 SHA-512, CRC32 등으로 확장 가능합니다.
한계점 3: 여러 파일을 한 번에 검사하는 배치 기능이 없으며, 추가하면 사용성이 개선될 수 있습니다.
장점: 네트워크 요청, 파일 업로드가 없어 기밀 파일 검증에 안전합니다. 온라인 해시 사이트와 달리 개인정보 유출 위험이 없습니다.

# 7. References / 참고 문헌

## English

1. Oracle Java 11 Official Document: java.security.MessageDigest
2. NIST FIPS 180-4: Secure Hash Standard (SHA-256)
3. RFC 1321: The MD5 Message-Digest Algorithm
4. Oracle Swing Tutorial: Java Swing GUI Programming

## 한국어

1. Oracle Java 11 공식 문서: java.security.MessageDigest
2. NIST FIPS 180-4: Secure Hash Standard (SHA-256)
3. RFC 1321: The MD5 Message-Digest Algorithm
4. Oracle Swing 튜토리얼: Java Swing GUI 프로그래밍
