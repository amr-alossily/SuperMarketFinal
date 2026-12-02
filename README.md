# SuperMarket App

A small supermarket Android app built with **Java and XML layouts**, with sign up and login using **Firebase Authentication**.
After logging in, the user can browse the products, see the list of transactions, and open any transaction to see its lines and totals.

I built this project while learning Android with Java and XML (RecyclerView, Adapter, ViewHolder, Intents, Firebase Auth).

## App Flow

SignUp → Login → Products → Transactions → Transaction Details

## Screens

| Screen | What it does |
|---|---|
| `SignUpActivity` | Creates a new account with email and password, with input validation (empty email, valid email format, password of at least 6 characters) |
| `LoginActivity` | Signs the user in with Firebase and opens the products screen |
| `MainActivity` | Shows the products in a `RecyclerView`, with a button to the transactions |
| `TransactionsActivity` | Lists all transactions. Tapping one opens its details |
| `TransactionDetailsActivity` | Shows only the lines of the selected transaction, with its total tax, total discount and net total |

## Design Decisions

### 1. One data source
All products, transactions and transaction lines live in one class, `DataSource`, instead of being written inside each screen.
- **Why:** The screens share the same data (the transactions screen needs product prices and transaction lines to calculate totals).
- **Benefit:** If I move the data to Firebase or a local database later, I only change `DataSource`, not the screens.

### 2. Totals are calculated, not hardcoded
- `calculateLineTotal(detail)` = price × quantity + tax − discount
- `calculateNetTotal(transId)`, `calculateTax(transId)` and `calculateDiscount(transId)` add up the lines of one transaction.
- **Why:** A hardcoded total can be wrong and doesn't match the lines. If a quantity changes, every total updates automatically.

### 3. Lines are linked to transactions by `transId`
Every `TransactionDetail` stores the `transId` of the transaction it belongs to (like a foreign key).
- When a transaction is tapped, its `transId` is sent with `putExtra`, and `TransactionDetailsActivity` shows only the lines with the same `transId`.

## Problems I Faced & How I Fixed Them

**1. App crashed on launch.** Option+Enter added a Google Mobile Ads library by mistake. I found it from the crash in Logcat, removed it from `build.gradle.kts` and `libs.versions.toml`, and synced. Lesson: check what an auto-fix adds before accepting it.

**2. NullPointerException on a button click.** `findViewById` returned `null` because the id was missing in the XML. I made sure every id used in Java exists in the layout.

**3. Wrong transaction total.** A transaction showed `25.50`, but its lines added up to `26.26`, because the total was hardcoded. I replaced it with a calculated total.

## Small Improvements

- Email format is checked with `Patterns.EMAIL_ADDRESS` before calling Firebase, on both sign up and login.
- If the details screen opens without a valid `transId`, it shows a message and closes instead of showing an empty screen.

## Tech

Java · XML layouts · RecyclerView · Adapter & ViewHolder · Intents & `putExtra` · Firebase Authentication · Material components

## Run it

1. Clone the project and open it in Android Studio.
2. Create a Firebase project, enable **Email/Password** sign-in, and put your own `google-services.json` in the `app/` folder (it is not included in this repository).
3. Run the app on an emulator or a device (min SDK 24).
