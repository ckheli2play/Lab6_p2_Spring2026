import java.util.Scanner;
/**
 * The class models the information of a bank account.
 * It contains fields and methods that can be used to
 * keep track of the balance and accumulated interest
 * based on deposits, withdraws, and a monthly interest rate.
 *
 * @author Christian King, cking@student.sdccd.edu
 * @version V1.0, 03.23.2026
 * @since 03.23.2026
 */

//Checklist:
 //Instance variables:          
public class BankAccount
{
    //Instance variables:
    private double balance;
    private double deposit;
    private double withdraw;
    private double interest;
    private double monthlyIntRate;
    
    //Methods---------------
      //constructors:
        //public                  
    /**
     * The default constructor that sets the monthly interest rate without the users input.
     * All the other field values are accumulators and are set to zero.
     */    
         public BankAccount()
    {
        monthlyIntRate =  0.044/12;
        balance = deposit = withdraw = interest =0;//assigns 0 to all accumulators
    }
    
    /**
     * The constructor that has two variable parameters, one of int and the other of double type.
     * @param inBalance type integer that sets the initial balance to the bank account.
     * @param inRate type double that sets the monthly interest rate.
     */
    public BankAccount(int inBalance, double inRate)
    {
        monthlyIntRate = inRate / 100 / 12;;
        balance = inBalance;        
    }
    
    /**
     * The constructor that has two variable parameters, both of double type.
     * @param inBalance type double that sets the initial balance to the bank account.
     * @param inRate type double that sets the monthly interest rate.
     */
    public BankAccount(double inBalance, double inRate)
    {
        monthlyIntRate = inRate / 100 / 12;
        balance = inBalance;
    }
    
    //setters/Mutators:
       //public        
    /**
     * Mutator method that incrementally updates the deposit and balance fields 
     * @param add double type that is added to the deposit and the balance.
     */
    public void makeDeposit(double add)
    {
        deposit += add;
        balance += add;
    }
    
    /**
     * Mutator method that incrementally updates the deposit and balance fields. 
     * @param add int type that is added to the deposit and the balance.
     */
    public void makeDeposit(int add)
    {
        deposit += add;
        balance += add;
    }
    
    /**
     * Mutator method that incrementally updates the withdraw field and 
     * decrementally updates the balance field.
     * @param sub double type that is added to withdraw and subtracted from the balance.
     */
    public void makeWithdraw(double sub)
    {
        withdraw += sub;
        balance -= sub;
    }
    
    /**
     * Mutator method that incrementally updates the withdraw field and 
     * decrementally updates the balance field.
     * @param sub int type that is added to withdraw and subtracted from the balance.
     */
    public void makeWithdraw(int sub)
    {
        withdraw += sub;
        balance -= sub;
    }
    
    /**
     * Mutator method that calculates earned interest based on the monthly rate and balance.
     * It also adds the interest to the balance.
     */
    public void calcInterest()
    {
        if(balance > 0)
        {
            interest += monthlyIntRate * balance;
            balance += monthlyIntRate * balance;
        }              
    }
        
    //Getters/Accessors: 
        //public
    /**
     * Accessor method that returns the current balance.
     * @return current balance value of bankAccount object
     */
    public double getBalance()
    {
        return balance;      
    }
    
    /**
     * Accessor method that returns the total withdraws.
     * @return total withdraw value of bankAccount object
     */
    public double getWithdraw()
    {
        return withdraw;
    }
    
    /**
     * Accessor method that returns the total deposits.
     * @return total deposit value of bankAccount object
     */
    public double getDeposit()
    {
        return deposit;
    }
    
    /**
     * Accessor method that returns the total interest.
     * @return total interest value of bankAccount object
     */
    public double getInterest()
    {
        return interest;
    }
}