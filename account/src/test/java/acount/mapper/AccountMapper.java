package acount.mapper;

import acount.dto.AccountDTO;
import acount.entity.Account;
import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;

@Mapper(componentModel = "spring")
public  interface AccountMapper {
   Account toAccount(AccountDTO accountDTO);
}
