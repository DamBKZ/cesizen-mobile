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

import fr.cesizen.mobile.MainActivity;
import fr.cesizen.mobile.R;
import fr.cesizen.mobile.data.api.AuthApi;
import fr.cesizen.mobile.data.model.LoginRequest;
import fr.cesizen.mobile.data.network.ApiClient;
import fr.cesizen.mobile.data.storage.SessionManager;
import fr.cesizen.mobile.diagnostic.DiagnosticFragment;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginFragment extends Fragment {

    private TextInputEditText inputEmail, inputPassword;
    private Button btnLogin;
    private TextView linkRegister;

    public LoginFragment() {}

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_login, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {

        inputEmail = view.findViewById(R.id.input_email);
        inputPassword = view.findViewById(R.id.input_password);
        btnLogin = view.findViewById(R.id.btn_login);
        linkRegister = view.findViewById(R.id.link_register);

        btnLogin.setOnClickListener(v -> loginUser());
        linkRegister.setOnClickListener(v -> openRegister());
    }

    private void loginUser() {
        String email = inputEmail.getText().toString().trim();
        String password = inputPassword.getText().toString().trim();

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(getContext(), "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
            return;
        }

        LoginRequest request = new LoginRequest(email, password);

        AuthApi api = ApiClient.getInstance(getContext()).getAuthApi();
        api.login(request).enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(@NonNull Call<ResponseBody> call,
                                   @NonNull Response<ResponseBody> response) {

                if (!response.isSuccessful()) {
                    Toast.makeText(getContext(), "Identifiants incorrects", Toast.LENGTH_SHORT).show();
                    return;
                }

                try {
                    String json = response.body().string();
                    String token = extractToken(json);

                    SessionManager session = new SessionManager(getContext());
                    session.saveAccessToken(token);

                    navigateToDiagnostic();

                } catch (Exception e) {
                    Toast.makeText(getContext(), "Erreur interne", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(@NonNull Call<ResponseBody> call,
                                  @NonNull Throwable t) {
                Toast.makeText(getContext(), "Impossible de se connecter", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private String extractToken(String json) {
        json = json.replace("{", "")
                .replace("}", "")
                .replace("\"", "")
                .replace("accesToken:", "")
                .trim();
        return json;
    }

    private void navigateToDiagnostic() {
        Fragment diagnostic = new DiagnosticFragment();
        requireActivity().getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.main_container, diagnostic)
                .commit();
    }

    private void openRegister() {
        Fragment register = new RegisterFragment();
        requireActivity().getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.main_container, register)
                .commit();
    }
}
