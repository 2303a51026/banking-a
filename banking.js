// ------------------ OBSERVER PATTERN ------------------
class Subject {
  constructor() { this.observers = []; }
  addObserver(o) { this.observers.push(o); }
  notifyObservers(msg) { this.observers.forEach(o => o.update(msg)); }
}

class Customer {
  constructor(name) { this.name = name; }
  update(message) {
    logMessage(`Notification for ${this.name}: ${message}`);
  }
}

// ------------------ STRATEGY PATTERN ------------------
class SavingsFee {
  calculateFee(amount) { return amount * 0.01; }
}

class CurrentFee {
  calculateFee(amount) { return amount * 0.02; }
}

// ------------------ BANK ACCOUNT ------------------
class BankAccount extends Subject {
  constructor(holder, balance, feeStrategy) {
    super();
    this.holder = holder;
    this.balance = balance;
    this.feeStrategy = feeStrategy;
  }

  deposit(amount) {
    this.balance += amount;
    this.updateUI();
    this.notifyObservers(`${this.holder} deposited ${amount}. Balance: ${this.balance}`);
  }

  withdraw(amount) {
    const fee = this.feeStrategy.calculateFee(amount);
    if (this.balance >= amount + fee) {
      this.balance -= (amount + fee);
      this.updateUI();
      this.notifyObservers(`${this.holder} withdrew ${amount} (Fee: ${fee}). Balance: ${this.balance}`);
    } else {
      this.notifyObservers(`${this.holder} tried to withdraw ${amount} but insufficient funds!`);
    }
  }

  updateUI() {
    if (this.holder === "Rama") {
      document.getElementById("savingsBalance").textContent = this.balance.toFixed(2);
    } else if (this.holder === "Shiva") {
      document.getElementById("currentBalance").textContent = this.balance.toFixed(2);
    }
  }
}

// ------------------ COMMAND PATTERN ------------------
class DepositCommand {
  constructor(account, amount) {
    this.account = account;
    this.amount = amount;
  }
  execute() { this.account.deposit(this.amount); }
}

class WithdrawCommand {
  constructor(account, amount) {
    this.account = account;
    this.amount = amount;
  }
  execute() { this.account.withdraw(this.amount); }
}

class TransactionInvoker {
  constructor() { this.history = []; }
  executeCommand(command) {
    this.history.push(command);
    command.execute();
  }
}

// ------------------ UTILITY ------------------
function logMessage(msg) {
  const logDiv = document.getElementById("log");
  logDiv.innerHTML += msg + "<br>";
  logDiv.scrollTop = logDiv.scrollHeight;
}

// ------------------ INITIALIZATION ------------------
const savingsAcc = new BankAccount("Rama", 5000, new SavingsFee());
const currentAcc = new BankAccount("Shiva", 10000, new CurrentFee());

const cust1 = new Customer("Rama");
const cust2 = new Customer("Shiva");

savingsAcc.addObserver(cust1);
savingsAcc.addObserver(cust2);
currentAcc.addObserver(cust1);

const invoker = new TransactionInvoker();

function executeCommand(cmd) {
  invoker.executeCommand(cmd);
}
