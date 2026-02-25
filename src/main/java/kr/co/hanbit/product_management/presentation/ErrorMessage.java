package kr.co.hanbit.product_management.presentation;

import java.util.List;

public class ErrorMessage {

    private List<String> errors;

    public ErrorMessage(List<String> errors) {
        this.errors = errors;
    }

    public List<String> getErorrs() {
        return errors;
    }
}
