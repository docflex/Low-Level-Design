package com.scaler.Splitwise.model.command;

import com.scaler.Splitwise.controller.SettleUpController;
import com.scaler.Splitwise.dto.request.GroupSettleUpRequestDTO;
import com.scaler.Splitwise.dto.request.UserSettleUpRequestDTO;
import com.scaler.Splitwise.model.Expense;
import com.scaler.Splitwise.model.UserExpense;
import com.scaler.Splitwise.model.enums.UserExpenseType;
import com.scaler.Splitwise.strategy.SettleUpStrategyType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

/** Input: settleUp group 1  or  settleUp user 4  (optionally: heap or chain) */
@Component
@RequiredArgsConstructor
public class SettleUpCommand implements BaseCommand {
    private final SettleUpController settleUpController;

    @Override
    public boolean matches(String command) {
        return command.split(" ")[0]
                .equalsIgnoreCase("settleUp");
    }

    @Override
    public void execute(String command) {
        String[] tokens = command.split(" ");
        if (tokens.length < 3 || tokens.length > 4) {
            throw new IllegalArgumentException(
                    "usage: settleUp group|user <id> [heap|chain]");
        }
        int id = Integer.parseInt(tokens[2]);
        SettleUpStrategyType strategy = tokens.length == 4
                ? SettleUpStrategyType.valueOf(tokens[3].toUpperCase())
                : SettleUpStrategyType.HEAP;

        List<Expense> settlements;
        if (tokens[1].equalsIgnoreCase("group")) {
            GroupSettleUpRequestDTO request = new GroupSettleUpRequestDTO();
            request.setGroupId(id);
            request.setStrategy(strategy);
            settlements = settleUpController.groupSettleUp(request)
                    .getSettlements();
        } else if (tokens[1].equalsIgnoreCase("user")) {
            UserSettleUpRequestDTO request = new UserSettleUpRequestDTO();
            request.setUserId(id);
            request.setStrategy(strategy);
            settlements = settleUpController.userSettleUp(request)
                    .getSettlements();
        } else {
            throw new IllegalArgumentException(
                    "settleUp group or settleUp user");
        }
        print(settlements);
    }

    private static void print(List<Expense> settlements) {
        if (settlements.isEmpty()) {
            System.out.println("  nothing to settle");
        }
        for (Expense settlement : settlements) {
            System.out.println("  " + name(settlement, UserExpenseType.PAID)
                    + " pays " + name(settlement, UserExpenseType.SETTLED)
                    + " Rs " + settlement.getTotalAmount());
        }
    }

    private static String name(Expense settlement, UserExpenseType type) {
        return settlement.getExpenses().stream()
                .filter(ue -> ue.getType() == type)
                .map(UserExpense::getUser)
                .findFirst().orElseThrow().getName();
    }
}
