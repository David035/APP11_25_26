package athleat.firebase.app11_25_26;

public class ExponentActivity extends BaseOperationActivity {

    @Override
    protected String getDefaultOperationName() {
        return getString(R.string.operation_exponent);
    }

    @Override
    protected double calculate(int firstNumber, int secondNumber) {
        return Math.pow(firstNumber, secondNumber);
    }
}

