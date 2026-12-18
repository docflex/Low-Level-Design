package com.scaler.LLD.Module_3.Class_7.repository;

import com.scaler.LLD.Module_3.Class_7.model.Token;

import java.util.Optional;

/** Issued tokens are stored, so the exit gate can find them again when the driver leaves. */
public class TokenRepository extends InMemoryRepository<Token> {

    public Optional<Token> findByTokenNumber(String tokenNumber) {
        return findAll().stream()
                .filter(token -> token.getTokenNumber().equals(tokenNumber))
                .findFirst();
    }
}
