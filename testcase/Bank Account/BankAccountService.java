package com.example.MsLab_Demo.bankaccount;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class BankAccountService {

    private final BankAccountRepository repository;

    public BankAccountService(BankAccountRepository repository) {
        this.repository = repository;
    }

    public BankAccount create(BankAccount bankAccount) {
        return repository.save(bankAccount);
    }

    public List<BankAccount> getAll() {
        return repository.findAll();
    }

    public BankAccount getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("BankAccount not found with id " + id));
    }

    public BankAccount update(Long id, BankAccount updated) {
        BankAccount existing = getById(id);
        existing.setAccountNumber(updated.getAccountNumber());
        existing.setHolderName(updated.getHolderName());
        existing.setAccountType(updated.getAccountType());
        existing.setBalance(updated.getBalance());
        existing.setBranch(updated.getBranch());
        return repository.save(existing);
    }

    public void delete(Long id) {
        BankAccount existing = getById(id);
        repository.delete(existing);
    }
}
