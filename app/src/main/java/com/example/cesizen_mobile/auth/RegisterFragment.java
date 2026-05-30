package com.example.cesizen_mobile.auth;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.textfield.TextInputEditText;

import fr.cesizen.mobile.R;
import fr.cesizen.mobile.data.api.AuthApi;
import fr.cesizen.mobile.data.model.RegisterRequest;
import fr.cesizen.mobile.data.network.ApiClient;
import fr.cesizen.mobile.data.storage.SessionManager;
import fr.cesizen.mobile.diagnostic.DiagnosticFragment;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RegisterFragment extends Fragment {

    private TextInputEditText inputEmail, inputPseudo, inputPassword;
    private Button btnRegister;
    private TextView linkLogin;

    public RegisterFragment() {}

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_register, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {

        inputEmail = view.findViewById(R.id.input_email);
        inputPseudo = view.findViewById(R.id.input_pseudo);
        inputPassword = view.findViewById(R.id.input_password);
        btnRegister = view.findViewById(R.id.btn_register);
        linkLogin = view.findViewById(R.id.link_login);

        btnRegister.setOnClickListener(v -> registerUser());
        linkLogin.setOnClickListener(v -> openLogin());
    }

    private void registerUser() {
        String email = inputEmail.getText().toString().trim();
        String pseudo = inputPseudo.getText().toString().trim();
        String password = inputPassword.getText().toString().trim();

        if (email.isEmpty() || pseudo.isEmpty() || password.isEmpty()) {
            Toast.makeText(getContext(), "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
            return;
        }

        RegisterRequest request = new RegisterRequest(email, password, pseudo);

        AuthApi api = ApiClient.getInstance(getContext()).getAuthApi();
        api.register(request).enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(@NonNull Call<ResponseBody> call,
                                   @NonNull Response<ResponseBody> response) {

                if (!response.isSuccessful()) {
                    Toast.makeText(getContext(), "Erreur lors de l'inscription", Toast.LENGTH_SHORT).show();
                    return;
                }

                Toast.makeText(getContext(), "Compte créé avec succès", Toast.LENGTH_SHORT).show();
                openLogin();
            }

            @Override
            public void onFailure(@NonNull Call<ResponseBody> call,
                                  @NonNull Throwable t) {
                Toast.makeText(getContext(), "Impossible de s'inscrire", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void openLogin() {
        Fragment login = new LoginFragment();
        requireActivity().getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.main_container, login)
                .commit();
    }
}
