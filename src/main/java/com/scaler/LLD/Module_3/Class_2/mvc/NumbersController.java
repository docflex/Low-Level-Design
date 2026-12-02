package com.scaler.LLD.Module_3.Class_2.mvc;

import java.util.List;

/** Controller layer: receives the request, checks the input, calls the service, builds the response. */
public class NumbersController {
    private final NumbersService service;

    public NumbersController(NumbersService service) {
        this.service = service;
    }

    public String saveNumbers(List<Integer> input) {
        CallTrace.enter("NumbersController.saveNumbers(" + input + ")   [request in]");
        if (input == null || input.isEmpty()) {
            return CallTrace.exit("400 Bad Request: send at least one number");
        }
        int id = service.sortAndSave(input);
        return CallTrace.exit("201 Created: saved as id " + id);
    }
}
