package com.example.proyectoclinica;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AddProductActivity extends AppCompatActivity {

    private Toolbar toolbar;
    private TextInputEditText etProductTitle, etProductPrice, etProductDescription, etProductCategory;
    private MaterialButton btnSaveProduct;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_product);

        initViews();
        configurarToolbar();

        btnSaveProduct.setOnClickListener(v -> saveProduct());
    }

    private void initViews() {
        toolbar = findViewById(R.id.toolbar);
        etProductTitle = findViewById(R.id.etProductTitle);
        etProductPrice = findViewById(R.id.etProductPrice);
        etProductDescription = findViewById(R.id.etProductDescription);
        etProductCategory = findViewById(R.id.etProductCategory);
        btnSaveProduct = findViewById(R.id.btnSaveProduct);
    }

    private void configurarToolbar() {
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());
    }

    private void saveProduct() {
        String title = etProductTitle.getText().toString().trim();
        String priceStr = etProductPrice.getText().toString().trim();
        String description = etProductDescription.getText().toString().trim();
        String category = etProductCategory.getText().toString().trim();

        if (TextUtils.isEmpty(title) || TextUtils.isEmpty(priceStr) || TextUtils.isEmpty(description) || TextUtils.isEmpty(category)) {
            Toast.makeText(this, "Por favor, complete todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        double price = Double.parseDouble(priceStr);

        Product newProduct = new Product(title, price, description, category, "https://i.pravatar.cc"); // API requiere una URL de imagen

        FakeStoreApiService apiService = ApiClient.getApiService();
        Call<Product> call = apiService.createProduct(newProduct);

        call.enqueue(new Callback<Product>() {
            @Override
            public void onResponse(Call<Product> call, Response<Product> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Toast.makeText(AddProductActivity.this, "Producto añadido con ID: " + response.body().getId(), Toast.LENGTH_LONG).show();
                    finish();
                } else {
                    Toast.makeText(AddProductActivity.this, "Error al añadir el producto", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Product> call, Throwable t) {
                Toast.makeText(AddProductActivity.this, "Fallo en la conexión: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
