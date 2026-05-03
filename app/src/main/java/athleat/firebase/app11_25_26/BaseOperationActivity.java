package athleat.firebase.app11_25_26;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;

import java.math.BigDecimal;

public abstract class BaseOperationActivity extends AppCompatActivity {

    public static final String EXTRA_OPERATION_NAME = "extra_operation_name";

    private EditText firstNumberInput;
    private EditText secondNumberInput;
    private TextView resultView;
    private TextView styleHintView;
    private boolean alternateStyleEnabled;

    protected abstract String getDefaultOperationName();

    protected abstract double calculate(int firstNumber, int secondNumber);

    protected void validateSpecialRules(int secondNumber) {
        // Default: no extra validation.
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_operation);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        toolbar.setNavigationIcon(R.drawable.ic_launcher_foreground);
        toolbar.setNavigationContentDescription(R.string.toggle_style_hint);
        toolbar.setNavigationOnClickListener(v -> toggleStyle());

        firstNumberInput = findViewById(R.id.etFirstNumber);
        secondNumberInput = findViewById(R.id.etSecondNumber);
        resultView = findViewById(R.id.tvResult);
        styleHintView = findViewById(R.id.tvStyleHint);

        findViewById(R.id.btnCalculate).setOnClickListener(v -> calculateAndShow());
        findViewById(R.id.btnBackToMain).setOnClickListener(v -> goToMain());

        String operationName = getIntent().getStringExtra(EXTRA_OPERATION_NAME);
        if (TextUtils.isEmpty(operationName)) {
            operationName = getDefaultOperationName();
        }
        toolbar.setTitle(operationName);
        setTitle(operationName);
        resultView.setText(R.string.result_placeholder);
        applyStyle(false);
    }

    private void calculateAndShow() {
        Integer first = readNumber(firstNumberInput);
        if (first == null) {
            return;
        }

        Integer second = readNumber(secondNumberInput);
        if (second == null) {
            return;
        }

        try {
            validateSpecialRules(second);
            double result = calculate(first, second);
            if (!Double.isFinite(result)) {
                resultView.setText(R.string.error_result_too_large);
                return;
            }
            resultView.setText(getString(R.string.result_prefix, formatResult(result)));
        } catch (ArithmeticException ex) {
            resultView.setText(ex.getMessage() != null ? ex.getMessage() : getString(R.string.error_division_by_zero));
        }
    }

    private Integer readNumber(EditText input) {
        String value = input.getText().toString().trim();
        if (value.isEmpty()) {
            input.setError(getString(R.string.error_required));
            input.requestFocus();
            return null;
        }

        try {
            int number = Integer.parseInt(value);
            if (number < -99999 || number > 99999) {
                input.setError(getString(R.string.error_range));
                input.requestFocus();
                return null;
            }
            input.setError(null);
            return number;
        } catch (NumberFormatException ex) {
            input.setError(getString(R.string.error_invalid));
            input.requestFocus();
            return null;
        }
    }

    private String formatResult(double result) {
        BigDecimal value = BigDecimal.valueOf(result).stripTrailingZeros();
        return value.toPlainString();
    }

    private void toggleStyle() {
        alternateStyleEnabled = !alternateStyleEnabled;
        applyStyle(alternateStyleEnabled);
    }

    private void applyStyle(boolean alternate) {
        if (alternate) {
            resultView.setTextColor(Color.parseColor("#C62828"));
            resultView.setTypeface(Typeface.MONOSPACE, Typeface.BOLD_ITALIC);
            styleHintView.setTextColor(Color.parseColor("#6A1B9A"));
        } else {
            resultView.setTextColor(Color.parseColor("#1565C0"));
            resultView.setTypeface(Typeface.SANS_SERIF, Typeface.BOLD);
            styleHintView.setTextColor(Color.parseColor("#666666"));
        }
    }

    private void goToMain() {
        Intent intent = new Intent(this, MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        startActivity(intent);
        finish();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_operations, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int itemId = item.getItemId();
        if (itemId == R.id.menu_sum) {
            openOperation(SumaActivity.class, getString(R.string.operation_sum));
            return true;
        } else if (itemId == R.id.menu_subtract) {
            openOperation(RestaActivity.class, getString(R.string.operation_subtract));
            return true;
        } else if (itemId == R.id.menu_multiply) {
            openOperation(MultiplicacionActivity.class, getString(R.string.operation_multiply));
            return true;
        } else if (itemId == R.id.menu_divide) {
            openOperation(DivisionActivity.class, getString(R.string.operation_divide));
            return true;
        } else if (itemId == R.id.menu_exponent) {
            openOperation(ExponentActivity.class, getString(R.string.operation_exponent));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void openOperation(Class<? extends BaseOperationActivity> activityClass, String operationName) {
        Intent intent = new Intent(this, activityClass);
        intent.putExtra(EXTRA_OPERATION_NAME, operationName);
        startActivity(intent);
        finish();
    }
}

