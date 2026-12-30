package com.scaler.Splitwise.service;

import com.scaler.Splitwise.model.Expense;
import com.scaler.Splitwise.model.Group;
import com.scaler.Splitwise.model.UserExpense;
import com.scaler.Splitwise.repository.GroupRepository;
import com.scaler.Splitwise.repository.UserExpenseRepository;
import com.scaler.Splitwise.repository.UserRepository;
import com.scaler.Splitwise.strategy.SettleUpStrategyFactory;
import com.scaler.Splitwise.strategy.SettleUpStrategyType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SettleUpService {

    private final GroupRepository groupRepository;
    private final UserRepository userRepository;
    private final UserExpenseRepository userExpenseRepository;
    private final SettleUpStrategyFactory strategyFactory;

    /** Payments that bring every member to 0, from the group's expenses. */
    @Transactional(readOnly = true)
    public List<Expense> getGroupSettlementTransactions(
            int groupId, SettleUpStrategyType type) {
        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Group Id: " + groupId + " is Invalid"));

        List<Expense> settlements = strategyFactory.getStrategy(type)
                .settleUp(group.getExpenses());
        settlements.forEach(settlement -> settlement.setGroup(group));
        return settlements;
    }

    /**
     * Payments that bring this user to 0: settle everyone in the user's
     * expenses, then keep only the payments the user takes part in.
     */
    @Transactional(readOnly = true)
    public List<Expense> getUserSettlementTransactions(
            int userId, SettleUpStrategyType type) {
        if (!userRepository.existsById(userId)) {
            throw new IllegalArgumentException(
                    "User Id: " + userId + " is Invalid");
        }
        List<Expense> userExpenses =
                userExpenseRepository.findAllByUserId(userId).stream()
                        .map(UserExpense::getExpense)
                        .distinct()
                        .toList();

        return strategyFactory.getStrategy(type).settleUp(userExpenses).stream()
                .filter(settlement -> settlement.getExpenses().stream()
                        .anyMatch(ue -> ue.getUser().getId() == userId))
                .toList();
    }
}
