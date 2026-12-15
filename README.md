
## 개선할 부분 및 이유

개선점: **Education · Honors & Scholarships · Projects Academic · Activities의 콘텐츠 관리**<br>
(새로운 기능을 추가하는 대신, 기존의 페이지 생성 과정을 개선하는 방식을 택했습니다.)<br>

<br>

개선 이유
- 기존 방식은 섹션 구조를 `index.html`에 하드코딩<br>
 → 블록마다 같은 구조가 반복되어, 구조를 바꾸면 모든 블록을 수정해야 함<br>
 → 공통 구조는 부모 클래스에서 한 번만 정의

- 섹션마다 필요한 정보가 다르지만, 기존 방식은 이를 검사하지 못함<br>
 → 잘못되거나 섹션에 맞지 않는 정보가 들어가도 거부하지 못함<br>
 → 섹션별 클래스가 허용 항목을 정의하고, 객체 생성 시 검사



## 개선 대상 및 방식

**#1. 네 가지 섹션의 표현** <br>
1. 기존 방식<br>
`index.html`에서 블록 별 섹션 및 요소 생성<br>
`index.html`에 섹션을 직접 추가하는 hard coding 방식
2. 객체지향적 방식<br>
`src\Data.java`에 공통된 블록 요소 -> `src\...`에 각 섹션 별 블록 요소 추가<br>
`Main.java`에서 블록 요소를 호출하여 html 형식으로 string 작성 후 `index.html` 생성

**#2. 각 섹션의 미니 블록**<br>
1. 기존 방식<br>
`style.css`에 블록 디자인 저장 -> `index.html`에서 블록 생성<br>
`index.html`에 데이터를 직접 입력하는 hard coding 방식
2. 객체지향적 방식<br>
`style.cass`에 블록 디자인 저장 ->
`data\...`에 json 형식의 데이터 저장 -> `` 

<br><br>

### 개선 방안에 대한 상세 설명1 : 네 가지 섹션의 표현


```
                 ┌──────────────────┐
                 │ Data(superclass) │
                 └────────┬─────────┘
      ┌─────────────┬─────┴──────┬───────────────┐
┌─────┴─────┐  ┌────┴────┐  ┌────┴─────┐  ┌──────┴─────┐
│ Education │  │ Hornors │  │ Projects │  │ Activities │ <── subclass
└───────────┘  └─────────┘  └──────────┘  └────────────┘
```
<br>

네 가지 섹션이 공통적으로 공유하는 데이터는 `src\Data.java`에 정의<br>

|field 이름| 접근성 | 필수 여부 |
|---|---|---|
|`title`|해당 파일 및 pakage의 subclass|O|
|`strat_year`|해당 파일 및 pakage의 subclass|O|
|`end_year`|해당 파일 및 pakage의 subclass|O|


```java
//다른 package에서 접근해야 하므로 접근 범위는 protected로 설정
protected final String title;     // 생성된 블록의 명칭이 변경되지 않으므로 final
protected final int startYear;    // 시작 시기는 변경되지 않으므로 final
protected Integer endYear;        // 종료 시기는 변경 가능성이 있으므로 final을 붙이지 않음. 
                                  // 진행 중인 경우 null로 처리하기 위해 Integer 사용
```

```java
//다른 package에서 접근해야 하므로 접근 범위는 protected로 설정.
//단, require의 경우 class Data에서만 사용하므로 private으로 설정
protected Data(Map<String, String> json)
private static String require(Map<String, String> json, String key)
protected static String escape(String s)
private String period()

//섹션의 부제목과 상세 설명을 반환하는 함수
//각 섹션 별로 요구하는 정보가 다르기에 abstract 선언 후 subclass에서 initialization
protected abstract String subtitle();
protected abstract String summary();
```
<br>

네 가지 섹션마다 고유하게 가지는 데이터는 `\src\{해당블록}.java`에 정의<br>
|subclass|field 이름| 접근성 | 필수 여부 |subclass|field 이름| 접근성 | 필수 여부 |
|---|---|---|---|---|---|---|---|
|`Activities`|`role`|해당 class|O|`Hornors`|`organization`|해당 class|O|
||`summary`|해당 class|X||`awarded`|해당 class|X|
|`Education`|`organization`|해당 class|O||`cost`|해당 class|O|
||`major`|해당 class|O|`Projects`|`role`|해당 class|O|
||`gpa`|해당 class|X||`summary`|해당 class|X|
||||||`link`|해당 class|X|

(필수가 아닌 field는 key가 없는 것을 허용하나, 필수인 항목은 key와 value가 없으면 Error을 throw)

cf. 자료형을 `private final String`으로 선언한 이유
- 자료형: 모든 데이터는 json 파일에서 불러오기 때문에, 자료형을 `String`으로 선언
- `private final`: 모든 데이터는 해당 class 내에서만 접근 가능하도록 하며, json에서 불러온 후 수정하지 않으므로 `private final`선언
(json 파일 수정시 객체의 변수가 수정되는 것이 아닌, 새로운 객체가 생성됨)
<br>


<br><br>

### 개선 방안에 대한 상세 설명2 : 각 섹션의 미니 블록

모든 활동에 대한 정보는 `data\{section}\`에 json 형식으로 저장 <br>
각 section마다 json파일이 저장하는 key:value값이 세부적으로 다름<br>

**데이터를 불러오는 과정** (`Main.java`)
1. `Main()`호출
2. 한 섹션에 해당하는 json 파일을 read
3. read한 파일을 `Json.parse()`로 key:value를 형성하고 `Map`에 저장
4. 섹션에 맞는 클래스의 객체 `data` 생성<br>
이 때 공통 항목은 `Data`, 고유 항목은 각각의 subclass에서 로드
5. `data.toHtml()` 결과를 `blocks`에 저장
6. 3~5번 과정을 해당 섹션의 모든 json파일에 대해 수행
7. 2~6번 과정(`section()`)을 모든 섹션에 대해 수행
8. 정상 처리되면 `index.html` 생성


<br><br>

## 동작 확인

1\. **정상 동작**<br>
- 상황: `src\honors`에 다음과 같은 `01.json` 생성
>```json
>{
>  "title": "Academic Scholarship",
>  "start_year": 2026,
>  "end_year": 2026,
>  "organization": "Hankuk University of Foreign Studies",
>  "awarded": "Awarded for academic excellence",
>  "cost": 2400
>}
>```
- 정상 작동 후 출력 메세지
>```
>/* javac -encoding UTF-8 -d out src/*.java */
>/* java -cp out Main */
>index.html 생성 완료
>```

<br>

2\. **예외 사항**<br>
- 상황: `src\honors`에 다음과 같은 `02.json` 생성
>```json
>{
>  "title": "Missing Cost Test",
>  "start_year": 2026,
>  "end_year": 2026,
>  "organization": "Hankuk University of Foreign Studies"
>}
>```
- 예외 처리 이유: 필수 항목인 `cost`가 key:value로 존재하지 않음
- 발생한 컴파일 에러

>```
>/* javac -encoding UTF-8 -d out src/*.java */
>/* java -cp out Main */
>Exception in thread "main" java.lang.IllegalArgumentException: data\honors\02.json: cost에 해당하는 항목이 누락되었습니다.
>        at Main.section(Main.java:35)
>        at Main.main(Main.java:15)
>Caused by: java.lang.IllegalArgumentException: cost에 해당하는 항목이 누락되었습니다.
>        at Data.require(Data.java:25)
>        at Honors.<init>(Honors.java:10)
>        at Main.section(Main.java:32)
>```