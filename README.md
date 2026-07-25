<h1 align="center">🌤 ToWeather</h1>

<p align="center"><b>날씨를 알려주는 네이티브 안드로이드 앱</b><br>
<i>A native Android weather app powered by OpenWeatherMap</i></p>

<p align="center">
<img src="https://img.shields.io/badge/Kotlin-7F52FF?style=flat-square&logo=kotlin&logoColor=white">
<img src="https://img.shields.io/badge/Jetpack%20Compose-4285F4?style=flat-square&logo=jetpackcompose&logoColor=white">
<img src="https://img.shields.io/badge/Retrofit-48B983?style=flat-square&logo=square&logoColor=white">
<img src="https://img.shields.io/badge/OpenWeatherMap-EB6E4B?style=flat-square&logo=openweathermap&logoColor=white">
</p>

---

현재 위치와 검색한 지역의 날씨 정보를 조회할 수 있는 안드로이드 앱입니다.

<!-- TODO: 스크린샷 2~3장 추가 추천
<p align="center">
  <img src="docs/main.png" width="220">
  <img src="docs/search.png" width="220">
</p>
-->

## 주요 기능

- 지역별 날씨 조회 (OpenWeatherMap API 연동)
- 지역 검색 기능
<!-- TODO: 실제 구현한 기능이 더 있으면 추가 (예: 시간별/주간 예보, 온도·습도·바람 상세) -->

## 기술 스택

| 분류 | 기술 |
| --- | --- |
| 언어 | Kotlin |
| 플랫폼 | Android (native) |
| UI | Jetpack Compose |
| 네트워크 | Retrofit + OkHttp (인터셉터) |
| 날씨 API | OpenWeatherMap |
| 비동기 | Coroutines |

> OkHttp 인터셉터로 API 키 주입 / 로깅 등 공통 네트워크 처리를 분리하고, Retrofit으로 OpenWeatherMap 엔드포인트를 호출합니다.

## 시작하기

```bash
git clone https://github.com/jammd1/ToWeather.git
```

1. Android Studio로 프로젝트 열기
2. `local.properties`에 OpenWeatherMap API 키 추가
   ```properties
   WEATHER_API_KEY=your_openweathermap_key
   ```
3. 기기/에뮬레이터에서 실행

## 프로젝트 구조

```
app/src/main/java/.../
├── ui/        # Compose 화면 & 컴포넌트
├── data/      # Retrofit 서비스 · OkHttp 인터셉터 · Repository
└── model/     # 날씨 응답 데이터 모델
```
<!-- TODO: 실제 패키지 구조에 맞게 조정 -->
