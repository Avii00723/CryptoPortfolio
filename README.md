📱 Crypto Portfolio & Exchange App (Jetpack Compose)
A modern crypto portfolio tracking and exchange application built with Kotlin and Jetpack Compose, following MVVM architecture.
It uses mock data only (no backend integration), so it runs instantly without any API setup.

✨ Features
Portfolio Dashboard

Portfolio value header with gains/losses

Timeframe selector (1H, 8H, 1D, 1W, 1M, 1Y)

Mock chart displaying portfolio trend

Asset list with live mock data for BTC, ETH, LTC, SHIB

Recent transactions list

Exchange Screen

Swap UI for selecting tokens/currencies

Amount entry with currency selector

Dynamic swap / reverse button

Summary of rate, spread, gas fee, and receivable amount

Exchange action button

Bottom Navigation

Glassmorphism style bottom nav with icons: Portfolio, Swap, Assets, Profile

Route-based highlighting

Design

Pixel-perfect dark mode styling

Rounded cards and clean typography

Component-based reusable UI elements

Architecture

MVVM (Model-View-ViewModel)

Jetpack Compose navigation

LiveData for reactive UI updates

All mock data for easy offline use

📂 Project Structure
text
com.example.cryptoportfolio/
│
├── data/
│   ├── CryptoAsset.kt
│   ├── PortfolioData.kt
│   ├── Transaction.kt
│
├── viewmodel/
│   └── CryptoViewModel.kt
│
├── ui/
│   ├── components/
│   │   └── BottomNavigation.kt
│   ├── screen/
│   │   ├── PortfolioDashboardScreen.kt
│   │   ├── ExchangeScreen.kt
│   └── theme/
│       ├── Theme.kt
│
└── MainActivity.kt
🛠 Tech Stack
Kotlin

Jetpack Compose

Material 3

Navigation Compose

ViewModel & LiveData

Mock data for assets, transactions, and charts


![Screenshot_2025_08_12_14_32_57_78_0078aaafb31f75aeeee4b8182c7d7355](https://github.com/user-attachments/assets/b2dec8af-4e30-4067-85b1-995152070c96)

![Screenshot_2025_08_12_14_32_53_02_0078aaafb31f75aeeee4b8182c7d7355](https://github.com/user-attachments/assets/ccbc5ab2-1f56-41e1-8713-5f154c81654d)

![Screenshot_2025_08_12_14_32_48_97_0078aaafb31f75aeeee4b8182c7d7355](https://github.com/user-attachments/assets/c627a195-1c59-41e9-8092-000c5c4f1e35)



