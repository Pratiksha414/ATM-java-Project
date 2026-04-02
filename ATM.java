import java.util.Scanner;
     abstract  class Account{
        
        private int balance;
        private int pin;
     
       public Account(int balance,int pin){
        this.balance=balance;
        this.pin=pin;

        }
        public boolean verifyPin(int enterPin){
            return this.pin==enterPin;
        }
        public int getBalance(){
            return balance;
        }

        public void deposit(int amount){
            if(amount>0){
                balance+=amount;
                System.out.println("Deposited: "+amount);
            }
            else{
                System.out.println("Nagetive amount not allowed");
            }
        }
        public abstract void withdraw(int amount);
     }

     class SavingAccount extends Account{
        public SavingAccount(int balance,int pin){
            super(balance,pin);
        }
        @Override
        public void withdraw(int amount){
            if(amount<=getBalance()){
                System.out.println("withdrawn: "+amount);
            }
            else{
                System.out.println("Insufficient Balance");
            }

        }
     }

     class ATMSystem{
        private Account account;
        public ATMSystem(Account account){
            this.account=account;
        }

        public void start(){
            Scanner sc=new Scanner(System.in);

            System.out.println("Enter Pin: ");
            int pin=sc.nextInt();

            if(account.verifyPin(pin)){
                int choice;

                do{
                    System.out.println("\n1. Check Balance");
                     System.out.println("2. Deposit");
                      System.out.println("3. Withdraw");
                       System.out.println("4. Exit");

                       choice=sc.nextInt();

                       switch(choice){
                        case 1:
                            System.out.println("Balance: "+account.getBalance());
                            break;

                        case 2:
                            System.out.println("Enter amount: ");
                            account.deposit(sc.nextInt());
                            break;

                        case 3:
                            System.out.println("Enter amount: ");
                            account.withdraw(sc.nextInt());
                            break;
                        
                        case 4:
                            System.out.println("Thank you! for using ATM");
                             break;
                        default:
                            System.out.println("Invalid choice");
                       }    
                }

                while(choice !=4);
            }
                else{
                
                System.out.println("Wrong Pin");
                   
                } 
                sc.close();          
                 }
           }
     
     class ATM{
        public static void main(String args[]){
            Account acc=new SavingAccount(1000, 1234);
            ATMSystem atm = new ATMSystem(acc);

            atm.start();
        }
     }
     


