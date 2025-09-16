import java.util.*;

// ------------------------ OBSERVER PATTERN ------------------------

interface Observer {
    void update(String message);
}

interface Subject {
    void addObserver(Observer o);
    void removeObserver(Observer o);
    void notifyObservers(String message);
}

class BankAccount implements Subject {
    private String accountHolder;
    private double balance;
    private List<Observer> observers = new ArrayList<>();
    private TransactionFeeStrategy feeStrategy;

    public BankAccount(String accountHolder, double balance, TransactionFeeStrategy feeStrategy) {
        this.accountHolder = accountHolder;
        this.balance = balance;
        this.feeStrategy = feeStrategy;
    }

    public double getBalance() {
        return balance;
    }

    public void setFeeStrategy(TransactionFeeStrategy strategy) {
        this.feeStrategy = strategy;
    }

    public void deposit(double amount) {
        balance += amount;
        notifyObservers(accountHolder + " deposited " + amount + ". Balance: " + balance);
    }

    public void withdraw(double amount) {
        double fee = feeStrategy.calculateFee(amount);
        if (balance >= amount + fee) {
            balance -= (amount + fee);
            notifyObservers(accountHolder + " withdrew " + amount + " (Fee: " + fee + "). Balance: " + balance);
        } else {
            notifyObservers(accountHolder + " tried to withdraw " + amount + " but insufficient funds!");
        }
    }

    public void addObserver(Observer o) {
        observers.add(o);
    }

    public void removeObserver(Observer o) {
        observers.remove(o);
    }

    public void notifyObservers(String message) {
        for (Observer o : observers) {
            o.update(message);
        }
    }
}

// ------------------------ OBSERVER IMPLEMENTATION ------------------------
class Customer implements Observer {
    private String name;

    public Customer(String name) {
        this.name = name;
    }

    public void update(String message) {
        System.out.println("Notification for " + name + ": " + message);
    }
}

// ------------------------ STRATEGY PATTERN ------------------------
interface TransactionFeeStrategy {
    double calculateFee(double amount);
}

class SavingsAccountFee implements TransactionFeeStrategy {
    public double calculateFee(double amount) {
        return amount * 0.01; // 1% fee
    }
}

class CurrentAccountFee implements TransactionFeeStrategy {
    public double calculateFee(double amount) {
        return amount * 0.02; // 2% fee
    }
}

// ------------------------ COMMAND PATTERN ------------------------
interface Command {
    void execute();
}

class DepositCommand implements Command {
    private BankAccount account;
    private double amount;

    public DepositCommand(BankAccount account, double amount) {
        this.account = account;
        this.amount = amount;
    }

    public void execute() {
        account.deposit(amount);
    }
}

class WithdrawCommand implements Command {
    private BankAccount account;
    private double amount;

    public WithdrawCommand(BankAccount account, double amount) {
        this.account = account;
        this.amount = amount;
    }

    public void execute() {
        account.withdraw(amount);
    }
}

class TransactionInvoker {
    private List<Command> transactionHistory = new ArrayList<>();

    public void executeCommand(Command command) {
        transactionHistory.add(command);
        command.execute();
    }
}

// ------------------------ MAIN ------------------------
public class BankingApplication {
    public static void main(String[] args) {
        BankAccount savingsAcc = new BankAccount("Rama", 5000, new SavingsAccountFee());
        BankAccount currentAcc = new BankAccount("Shiva", 10000, new CurrentAccountFee());

        Customer cust1 = new Customer("Rama");
        Customer cust2 = new Customer("Shiva");

        savingsAcc.addObserver(cust1);
        savingsAcc.addObserver(cust2);
        currentAcc.addObserver(cust1);

        TransactionInvoker invoker = new TransactionInvoker();

        invoker.executeCommand(new DepositCommand(savingsAcc, 2000));
        invoker.executeCommand(new WithdrawCommand(savingsAcc, 1000));
        invoker.executeCommand(new WithdrawCommand(currentAcc, 3000));
    }
}
