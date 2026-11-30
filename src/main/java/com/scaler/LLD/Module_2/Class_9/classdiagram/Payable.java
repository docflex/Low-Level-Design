package com.scaler.LLD.Module_2.Class_9.classdiagram;

/**
 * UML:
 *   ┌────────────────────────────────┐
 *   │         <<interface>>          │
 *   │            Payable             │
 *   ├────────────────────────────────┤
 *   │ + pay(amount: double): boolean │
 *   └────────────────────────────────┘
 */
public interface Payable {
    boolean pay(double amount);
}
