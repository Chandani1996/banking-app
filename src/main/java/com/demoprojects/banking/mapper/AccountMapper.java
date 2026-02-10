package com.demoprojects.banking.mapper;

import com.demoprojects.banking.dto.AccountDto;
import com.demoprojects.banking.entity.Account;

public class AccountMapper {

   public static Account mapToAccount(AccountDto accountDto){
       Account account = new Account(
               accountDto.getId(),
               accountDto.getAccountHolderName(),
               accountDto.getBalance()
       );
       return account;
   }

   public static AccountDto mapToAccountDTO(Account account){
       AccountDto accountDto = new AccountDto(
               account.getId(),
               account.getAccountHolderName(),
               account.getBalance()
       );
       return accountDto;
   }
}
