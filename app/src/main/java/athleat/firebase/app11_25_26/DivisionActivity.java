package athleat.firebase.app11_25_26;

public class DivisionActivity extends BaseOperationActivity {

    @Override
    protected String getDefaultOperationName() {
        return getString(R.string.operation_divide);
    }

    @Override
    protected void validateSpecialRules(int secondNumber) {
        if (secondNumber == 0) {
            throw new ArithmeticException(getString(R.string.error_division_by_zero));
        }
    }

    @Override
    protected double calculate(int firstNumber, int secondNumber) {
        return firstNumber / (double) secondNumber;
    }
}

