package athleat.firebase.app11_25_26;

public class RestaActivity extends BaseOperationActivity {

    @Override
    protected String getDefaultOperationName() {
        return getString(R.string.operation_subtract);
    }

    @Override
    protected double calculate(int firstNumber, int secondNumber) {
        return firstNumber - secondNumber;
    }
}

