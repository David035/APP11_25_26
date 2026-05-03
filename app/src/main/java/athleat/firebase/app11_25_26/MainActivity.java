package athleat.firebase.app11_25_26;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Button sumaButton = findViewById(R.id.btnSuma);
        Button restaButton = findViewById(R.id.btnResta);
        Button multiplicacioButton = findViewById(R.id.btnMultiplicacio);
        Button divisioButton = findViewById(R.id.btnDivisio);
        Button exponentButton = findViewById(R.id.btnExponent);

        sumaButton.setOnClickListener(v -> openOperation(SumaActivity.class, getString(R.string.operation_sum)));
        restaButton.setOnClickListener(v -> openOperation(RestaActivity.class, getString(R.string.operation_subtract)));
        multiplicacioButton.setOnClickListener(v -> openOperation(MultiplicacionActivity.class, getString(R.string.operation_multiply)));
        divisioButton.setOnClickListener(v -> openOperation(DivisionActivity.class, getString(R.string.operation_divide)));
        exponentButton.setOnClickListener(v -> openOperation(ExponentActivity.class, getString(R.string.operation_exponent)));

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void openOperation(Class<? extends BaseOperationActivity> activityClass, String operationName) {
        Intent intent = new Intent(this, activityClass);
        intent.putExtra(BaseOperationActivity.EXTRA_OPERATION_NAME, operationName);
        startActivity(intent);
    }
}