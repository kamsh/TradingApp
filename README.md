# Trading App - Clean Architecture

A clean architecture Android trading app that displays portfolio information with a modern UI.

## Features

### Home Screen
- **Portfolio Summary**: Shows total portfolio value and daily change with color-coded indicators
- **Portfolio Chart**: Interactive line chart displaying portfolio performance over time
- **Stock List**: RecyclerView showing individual stocks with:
  - Stock symbol and company name
  - Current price and daily change
  - Number of shares owned
  - Total position value

## Architecture

The app follows Clean Architecture principles with three main layers:

### Domain Layer
- **Entities**: `Stock`, `Portfolio` - Core business objects
- **Use Cases**: `GetPortfolioUseCase` - Business logic operations
- **Repository Interface**: `PortfolioRepository` - Data access abstraction

### Data Layer
- **Repository Implementation**: `PortfolioRepositoryImpl` - Concrete data access with mock data

### Presentation Layer
- **ViewModel**: `HomeViewModel` - UI state management with LiveData
- **Fragment**: `FirstFragment` - UI components and user interactions
- **Adapter**: `StockAdapter` - RecyclerView adapter for stock list

## Dependencies

- **AndroidX**: Core Android libraries
- **Material Design**: Modern UI components
- **Navigation Component**: Fragment navigation
- **Lifecycle**: ViewModel and LiveData
- **MPAndroidChart**: Chart visualization library

## Mock Data

The app currently uses mock data with sample stocks:
- Apple Inc. (AAPL)
- Alphabet Inc. (GOOGL)
- Microsoft Corp. (MSFT)
- Tesla Inc. (TSLA)
- Amazon.com Inc. (AMZN)

## Build

```bash
./gradlew build
```

## Run

Open the project in Android Studio and run on an emulator or device.