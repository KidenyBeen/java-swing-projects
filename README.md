# Java Swing 프로젝트

2020년 2학기 **컴퓨터언어및실습4** 수업에서 만든 데스크톱 프로그램 세 개입니다. 중간고사에서는 버튼 입력에 따라 그림과 게임 상태를 갱신하는 방법을 익혔고, 기말고사에서는 과대표로서 학우들에게 과제를 나누던 경험을 바탕으로 모둠 배정 프로그램을 만들었습니다.

**[YouTube에서 프로젝트 시연 영상 보기](https://youtu.be/cMmiquvQaFs)**

| 구분 | 프로그램 | 주요 구현 | 소스 |
| --- | --- | --- | --- |
| 기말고사 | 무작위 모둠 배정 | 명단 섞기, 모둠별 분할, 결과 화면 재구성 | [메인 화면](src/Main/Main_pro.java), [설정과 도움말](src/Main/make_select.java) |
| 중간고사 | 사각형 그리기 | 무작위 좌표 생성, 그래픽 출력과 초기화 | [mind](<Partice_Code/창작 코드(주석 있습니다.).txt>) |
| 중간고사 | 2인용 틱택토 | 차례 전환, 승리 조건 판정, 게임 횟수 표시 | [Tictectto](<Partice_Code/틱택톡 코드.txt>) |

## 무작위 모둠 배정

과제를 배분할 때 사용하던 사다리타기가 어떤 방식으로 결과를 정하는지 궁금했습니다. 참가자 명단을 섞는 과정과 모둠별로 나누는 과정을 직접 구현해 과제 배분이나 자리 배치에 활용할 수 있도록 했습니다.

### 16명을 2명씩 배정하는 예시

**File → make**에서 아래 값을 입력하고 **Start**를 누릅니다.

| 항목 | 입력값 |
| --- | --- |
| 모둠열 | 3열 |
| 모둠인원 | 2 |
| 총원 | 16 |
| 모둠명 | `1조,2조,3조,4조,5조,6조,7조,8조` |
| 이름 | `P01,P02,P03,P04,P05,P06,P07,P08,P09,P10,P11,P12,P13,P14,P15,P16` |

총 8개 모둠이 생기고 각 모둠에 두 명씩 표시됩니다. **모둠열**은 한 줄에 표시할 모둠 수를 정합니다. 1~3열에서 서로 다른 배치를 지원합니다.

- **입력 처리** — `Main_Dialog`가 빈칸과 모둠 수를 검사하고 쉼표를 기준으로 모둠명과 이름을 분리합니다.
- **배정** — `Random_array`가 임의의 두 위치에 있는 이름을 맞바꾸는 작업을 10회 반복합니다. `array_cut`은 섞은 명단을 앞에서부터 모둠 인원수만큼 읽습니다.
- **화면 갱신** — `reset`이 이전 결과를 지우고 모둠별로 `Table_panel`을 추가합니다. 화면을 벗어난 결과는 스크롤로 확인할 수 있습니다.

## 중간고사 프로그램

### 사각형 그리기

개수를 입력하면 무작위로 만든 좌표를 `Vector<star>`에 저장합니다. `paintComponent`는 그 좌표에 빨간색 5×5픽셀 사각형을 그립니다. 좌표 생성과 그리기를 분리해 화면을 다시 그려도 사각형 위치가 유지됩니다. **RESET**을 누르면 좌표와 개수를 초기화합니다.

### 2인용 틱택토

`GridLayout`으로 버튼 9개를 배치하고 하나의 `ActionListener`에 연결했습니다. 두 사람이 빈칸을 번갈아 클릭하면 O와 X가 표시됩니다. 이미 표시한 칸을 클릭해도 차례는 바뀌지 않습니다. 한 줄이 완성되면 게임판을 비우고 직전 승자와 누적 게임 횟수를 표시합니다.

## 실행 방법

Windows PowerShell에서 저장소 최상위 폴더를 열고 실행합니다. JDK 11로 컴파일을 확인했습니다. `java`와 `javac`는 같은 JDK 버전을 사용하세요. 별도 라이브러리는 필요하지 않습니다.

### 1. 컴파일

기말고사 Java 파일은 MS949, 중간고사 TXT 파일과 [도움말](help.txt)은 UTF-8입니다. 중간고사 코드는 원본을 보존하기 위해 임시 폴더에 클래스명과 같은 이름으로 복사합니다.

```powershell
$build = Join-Path $env:TEMP "java-swing-projects-$([guid]::NewGuid())"
New-Item -ItemType Directory -Path $build | Out-Null
javac -encoding MS949 -d "$build" src/Main/Main_pro.java src/Main/make_select.java
Copy-Item -LiteralPath 'Partice_Code/창작 코드(주석 있습니다.).txt' -Destination "$build/mind.java"
Copy-Item -LiteralPath 'Partice_Code/틱택톡 코드.txt' -Destination "$build/Tictectto.java"
javac -encoding UTF-8 -d "$build" "$build/mind.java" "$build/Tictectto.java"
```

### 2. 프로그램 실행

같은 PowerShell 창에서 원하는 명령을 한 줄씩 실행합니다. 모둠 배정 프로그램은 현재 폴더에서 `help.txt`를 읽으므로 저장소 최상위 폴더에서 실행하세요.

```powershell
# 무작위 모둠 배정
java -cp "$build" Main.Main_pro

# 사각형 그리기
java -cp "$build" mind

# 2인용 틱택토
java -cp "$build" Tictectto
```

## 알려진 한계와 개선 방향

- **모둠 배정** — 실제 이름 개수와 총원이 일치하는지 확인하고, 모둠당 인원에는 0보다 큰 정수를 입력해야 합니다. 명단 길이 검사를 추가하고 고정 횟수 교환을 `Collections.shuffle`로 교체하는 것이 개선 과제입니다.
- **저장과 불러오기** — 현재 Open과 Save 메뉴는 콘솔에만 기록을 남깁니다. 배정 결과를 파일로 저장하거나 불러오는 기능은 구현하지 않았습니다.
- **틱택토** — 가운데 가로줄에서 승자를 반대로 표시하는 오류가 있습니다. 승리 조건 8개를 공통 로직으로 처리하고 O와 X 각각의 승리 사례를 검증할 수 있습니다.
