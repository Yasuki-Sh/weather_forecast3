# weather_forecast3

気象庁が公開している予報データ（JSON）を使って、都府県ごとの週間予報と地域別の天気を表示するAndroidアプリです。
前作の [weather_forecast2](https://github.com/yasuki-sh/weather_forecast2) で作ったMVVMの形を引き継ぎ、天気アプリとして実際に使える情報量にすることを目標に作りました。

## 機能

- 都府県をプルダウン（Spinner）で選んで切り替え
- 選んだ都府県の **週間予報**（天気アイコン・降水確率・最低/最高気温）を横スクロールで表示
- 週間予報の下に、県内の **地域別の予報** を2地域分表示
- 天気アイコンは気象庁が公開しているSVG画像を読み込んで表示

## 使用技術

| 分類 | 内容 |
| --- | --- |
| 言語 | Kotlin |
| UI | XMLレイアウト + ViewBinding / Fragment / RecyclerView / Spinner |
| 通信 | Retrofit / OkHttp（Gsonで変換） |
| 画像読み込み | Coil（SVG対応） |
| 非同期処理 | Kotlin Coroutines / StateFlow |
| アーキテクチャ | MVVM（ViewModel + Repository） |
| データ | 気象庁の予報データ（JSON、APIキー不要） |

## 設計

```
MainActivity（Spinner・見出し・Fragmentの配置）
   │
   ├─ WeatherFragment × 3（週間予報 / 地域1 / 地域2）
   │     └─ RecyclerView + WeatherViewAdapter（1日分ずつ表示）
   │
   ↓ 呼び出し / ↑ 状態を受け取る
WeatherViewModel（JSONを画面用のデータに変換し、状態を管理）
   ↓
WeatherRepository（データ取得の窓口）
   ↓
WeatherApiService / RetrofitInstance（API通信）
```

### ポイント

- **同じ表示部品を使い回す Fragment**
  「1日ごとの天気を横に並べる」表示を `WeatherFragment` として1つにまとめ、県の週間予報と地域別の予報の3か所で使い回しています。
  どのデータを出すかは、作成時に渡す表示種別で切り替えています。
  ViewModel は `activityViewModels()` で Activity と共有しているので、3つの Fragment は同じ状態を見て表示を更新します。

- **APIの形と画面の形を分ける**
  気象庁のJSONは「日付の配列」「天気コードの配列」「降水確率の配列」…と項目ごとに分かれた形になっています。
  そのままでは画面で扱いにくいため、ViewModel で **1日分の情報をまとめた `DailyForecast`** に組み替えてから画面に渡しています。

- **表示用の変換処理を Mapper に分離**
  日付の整形（例: `7/1`）や天気コードからアイコンURLへの変換は `WeatherMapper` にまとめました。
  画面やViewModelから切り離したことで、この部分だけを単体でテストできるようにしています。

- **データの「くせ」への対応**
  気象庁側で一部の天気アイコンが統合されたらしく、JSONには古い天気コードが残っていました。
  そのままだと画像が表示されないため、Mapper で新しいコードに読み替えています。

- **画面の状態を sealed class で表現**
  前作と同じく `Loading` / `Success` / `Error` を `WeatherUiState` で表し、StateFlow で画面に伝えています。

### 対象地域について

北海道と沖縄は、ほかの都府県とJSONの構成が異なる（地域の分かれ方が細かい）ため、今回は対象から外しています。

## テスト

- 気象庁のデータを実際に取得できるかの確認
- 日付の整形と、天気コードの読み替えが正しく行われるかの確認

## 動かし方

APIキーは不要です。Android Studio でプロジェクトを開いて実行するとそのまま動きます。

## 今後の課題

- `WeatherRepository` を `domain` パッケージに置いていますが、役割としてはデータ取得なので `data` 層に移すのが自然だと考えています。
- ViewModel 内の JSON → `DailyForecast` への変換が3か所でほぼ同じ形になっているため、共通化したいです。
- 地域別の予報は2地域分に固定しているので、県によって地域数が違っても対応できるようにしたいです。
- 北海道・沖縄への対応。
- 一部の天気コードはまだ読み替えきれておらず、アイコンが正しく表示されない場合があります。

## データの出典

天気予報データ・天気アイコン：[気象庁](https://www.jma.go.jp/)
