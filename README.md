# Bank Management System (Java)

A simple console-based **Bank Management System** written in core Java. It lets customers create and manage bank accounts (deposit, withdraw, transfer funds, check balance, view details, delete account) and gives an admin a separate menu to view all accounts, total bank balance, and accounts above a minimum balance. All data is persisted to plain text files instead of a database, making the project easy to run with no external dependencies.

## Features

**Customer**
- Create a new account (Savings or Salary)
- Login with User ID and PIN — account details are shown automatically on login
- Check account balance
- Deposit money
- Withdraw money (with insufficient-balance check)
- **Transfer funds to another account** by account number, with automatic rollback (redeposit) if the transfer fails
- View account details (ID, name, account number, type)
- Delete account
- Logout

**Admin**
- List all customer accounts
- View total bank balance (sum of all accounts)
- List accounts with a balance above a minimum threshold
- Look up a customer's details by User ID
- Logout

**Other**
- Every login/logout and fund transfer is logged to a transaction file
- New User IDs are auto-generated (starting at `1001`)
- Balance is displayed automatically after each deposit/withdrawal

## Project Structure

```
BankManagement-JAVA/
├── Data/
│   ├── Account/
│   │   └── Account.txt          # userId <space> balance
│   ├── Transaction/
│   │   └── Transaction.txt      # userId/Admin <space> login|logout|AmountTranaction
│   └── UserCredential.txt       # userId name accountNumber pin type
└── src/
    └── com/
        └── bank/
            ├── Main.java                    # Entry point, menus
            └── service/
                ├── CustomerService.java     # Account creation, login, deposit/withdraw/transfer, etc.
                └── AdminService.java        # Admin reporting features
```

> Note: `Main.java` has no package declaration and imports `service.CustomerService`, so the classpath root is `src/com/bank` (with `service` as a sub-package). File paths inside the service classes are relative (`../../../Data/...`), which resolves correctly to the top-level `Data/` folder **only when the program is run from the `src/com/bank` directory** — see [Running the Project](#running-the-project) below.

## Data Storage

The project uses flat text files instead of a database for practice purpose:

| File | Format | Purpose |
|---|---|---|
| `Data/UserCredential.txt` | `id name accountNumber pin type` | Customer login credentials and profile |
| `Data/Account/Account.txt` | `id balance` | Current balance per account |
| `Data/Transaction/Transaction.txt` | `id task` | Login/logout/transfer activity log |

Account numbers are generated as `2026 + id`, and new customer IDs start at `1001` and increment by 1 for each new account.

## Prerequisites

- Java Development Kit (JDK) 8 or later
- No external libraries or database required

## Running the Project

Because the source files use relative paths to reach the `Data/` folder, compile and run from **`src/com/bank`**:

```bash
git clone https://github.com/pazhani-vel/BankManagement-JAVA.git
cd BankManagement-JAVA/src/com/bank

# Compile
javac Main.java service/*.java

# Run
java Main
```

### Menu Flow

```
========== BANK ==========
1. Existing Customer
2. Create Account
3. Admin
4. Exit
```

- **Existing Customer** → enter User ID and PIN → account details are shown → customer menu
- **Create Account** → enter name, PIN, and account type (`1` = Savings, `0` = Salary) → new User ID is issued and you're logged straight into the customer menu
- **Admin** → no credentials required in the current version → admin menu (list accounts, bank balance, accounts above minimum balance, look up a user, logout)

**Customer menu:**
```
1. Check Balance
2. Deposit
3. Withdraw
4. Delete Account
5. Account Details
6. Amount Transaction   <-- transfer to another account by account number
7. Logout
```

To transfer funds, choose option 6, enter the amount and the **recipient's account number** (not user ID). The amount is withdrawn from your account first; if no account holder is found for that account number, the amount is automatically redeposited back into your account.

## Known Limitations

- Credentials and balances are stored in **plain text**, with no encryption or hashing — not suitable for real-world use.
- The **Admin** menu has no authentication; anyone can access it.
- File-based storage means concurrent access is not handled and there is minimal input validation (e.g., non-numeric input to `Scanner.nextInt()` will crash the program).
- The minimum-balance threshold for the admin report (`500`) is hardcoded in `Main.java`.
- Fund transfers aren't truly atomic — a crash between the withdrawal and the deposit step could leave balances inconsistent.

## Possible Improvements

- Add admin login credentials
- Replace flat-file storage with a proper database (e.g., SQLite/MySQL via JDBC)
- Hash/encrypt PINs and sensitive data
- Add input validation and custom exceptions
- Add interest calculation for Savings accounts
- Make fund transfers atomic (e.g., via a single transaction/lock)
