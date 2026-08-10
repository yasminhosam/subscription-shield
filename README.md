# Subscription Shield 🛡️

An Android app for tracking recurring subscriptions and seeing your total monthly spend at a glance. Built as a learning project focused on **Clean Architecture + MVVM** and, most importantly, **testing at every layer** (unit, ViewModel/coroutine, database, and UI).

## Features

- Add subscriptions with a name, price, and billing cycle (Monthly / Yearly)
- Automatic calculation of total *monthly* cost (yearly plans are normalized ÷ 12)
- Swipe-to-delete
- Persistent local storage with Room
- Empty state, loading state, and populated state, driven by a single `StateFlow`

## Tech Stack

| Layer | Tools |
|---|---|
| UI | Jetpack Compose, Material 3 |
| Architecture | MVVM, Clean Architecture (domain / data / ui) |
| DI | Hilt |
| Async | Kotlin Coroutines, Flow, StateFlow |
| Persistence | Room |
| Testing | JUnit4, kotlinx-coroutines-test, Truth, Compose UI Test, Room in-memory DB |

## Architecture

```
domain/          → framework-agnostic business rules
  model/          Subscription, BillingCycle
  repository/     SubscriptionRepository (interface)
  usecase/        CalculateTotalExpensesUseCase

data/            → implementation details
  local/          Room database, DAO, Entity
  mapper/         Entity ⇄ Domain model mapping
  repo/           SubscriptionRepositoryImpl

ui/              → Compose screens + ViewModel
  viewmodel/      SubscriptionsViewModel (exposes SubscriptionsUiState)
  screen/         SubscriptionsScreen, AddSubscriptionDialog, SwipeToDeleteContainer
```

The `SubscriptionRepository` interface lives in `domain`, and `SubscriptionRepositoryImpl` in `data` depends on it — the dependency points inward, which is what lets the ViewModel be unit-tested against a `FakeSubscriptionRepository` with no Android framework or database involved.

## Testing

This project deliberately exercises the full Android testing pyramid:

**Unit tests** (`app/src/test`, run on the JVM)
- `CalculateTotalExpensesUseCaseTest` — pure logic, no mocks needed
- `SubscriptionsViewModelTest` — ViewModel behavior against a `FakeSubscriptionRepository`, using `MainDispatcherRule` + `StandardTestDispatcher` to control coroutine execution deterministically
- Tests assert on `SubscriptionsUiState` transitions (Empty → Success → Empty) rather than implementation details

**Instrumented tests** (`app/src/androidTest`, run on a device/emulator)
- `SubscriptionDaoTest` — Room DAO against a real in-memory database
- `SubscriptionsContentTest` — Compose UI tests verifying empty state text, rendered subscription data, and the swipe-to-delete gesture

### Run the tests

```bash
# Unit tests
./gradlew test

# Instrumented tests (needs a connected device or emulator)
./gradlew connectedAndroidTest
```

## Getting Started

1. Clone the repo
2. Open in Android Studio (Koala or newer recommended)
3. Let Gradle sync (Kotlin 2.0, AGP 8.7.3, min SDK 26)
4. Run on an emulator or device


## License

This project was built for learning purposes.
