package com.example.cesizen_mobile.profile;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import fr.cesizen.mobile.R;
import fr.cesizen.mobile.auth.LoginFragment;
import fr.cesizen.mobile.data.api.UserApi;
import fr.cesizen.mobile.data.model.ChangePasswordRequest;
import fr.cesizen.mobile.data.model.UpdateUserRequest;
import fr.cesizen.mobile.data.model.UserResponse;
import fr.cesizen.mobile.data.network.ApiClient;
import fr.cesizen.mobile.data.storage.SessionManager;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProfileFragment extends Fragment {

    private TextView emailText, pseudoText, roleText;
    private Button btnEdit, btnChangePassword, btnLogout;

    public ProfileFragment() {}

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_profile, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {

        emailText = view.findViewById(R.id.profile_email);
        pseudoText = view.findViewById(R.id.profile_pseudo);
        roleText = view.findViewById(R.id.profile_role);

        btnEdit = view.findViewById(R.id.btn_edit_profile);
        btnChangePassword = view.findViewById(R.id.btn_change_password);
        btnLogout = view.findViewById(R.id.btn_logout);

        loadProfile();

        btnEdit.setOnClickListener(v -> openEditDialog());
        btnChangePassword.setOnClickListener(v -> openPasswordDialog());
        btnLogout.setOnClickListener(v -> logout());
    }

    private void loadProfile() {
        UserApi api = ApiClient.getInstance(getContext()).getUserApi();

        api.getMe().enqueue(new Callback<UserResponse>() {
            @Override
            public void onResponse(@NonNull Call<UserResponse> call,
                                   @NonNull Response<UserResponse> response) {

                if (!response.isSuccessful() || response.body() == null) {
                    Toast.makeText(getContext(), "Erreur lors du chargement", Toast.LENGTH_SHORT).show();
                    return;
                }

                UserResponse user = response.body();

                emailText.setText("Email : " + user.getEmail());
                pseudoText.setText("Pseudo : " + user.getPseudo());
                roleText.setText("Rôle : " + user.getRole().getRoleName());

                // Sauvegarde locale
                SessionManager session = new SessionManager(getContext());
                session.saveUser(user.getUserId(), user.getEmail(), user.getPseudo(), user.getRole().getRoleName());
            }

            @Override
            public void onFailure(@NonNull Call<UserResponse> call,
                                  @NonNull Throwable t) {
                Toast.makeText(getContext(), "Erreur réseau", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void openEditDialog() {
        View dialogView = LayoutInflater.from(getContext()).inflate(R.layout.dialog_edit_profile, null);

        EditText inputEmail = dialogView.findViewById(R.id.dialog_email);
        EditText inputPseudo = dialogView.findViewById(R.id.dialog_pseudo);

        inputEmail.setText(emailText.getText().toString().replace("Email : ", ""));
        inputPseudo.setText(pseudoText.getText().toString().replace("Pseudo : ", ""));

        new AlertDialog.Builder(getContext())
                .setTitle("Modifier mes informations")
                .setView(dialogView)
                .setPositiveButton("Enregistrer", (dialog, which) -> {
                    updateProfile(inputEmail.getText().toString(), inputPseudo.getText().toString());
                })
                .setNegativeButton("Annuler", null)
                .show();
    }

    private void updateProfile(String email, String pseudo) {
        UserApi api = ApiClient.getInstance(getContext()).getUserApi();
        UpdateUserRequest request = new UpdateUserRequest(email, pseudo);

        api.updateMe(request).enqueue(new Callback<UserResponse>() {
            @Override
            public void onResponse(@NonNull Call<UserResponse> call,
                                   @NonNull Response<UserResponse> response) {

                if (!response.isSuccessful() || response.body() == null) {
                    Toast.makeText(getContext(), "Erreur lors de la mise à jour", Toast.LENGTH_SHORT).show();
                    return;
                }

                Toast.makeText(getContext(), "Profil mis à jour", Toast.LENGTH_SHORT).show();
                loadProfile();
            }

            @Override
            public void onFailure(@NonNull Call<UserResponse> call,
                                  @NonNull Throwable t) {
                Toast.makeText(getContext(), "Erreur réseau", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void openPasswordDialog() {
        View dialogView = LayoutInflater.from(getContext()).inflate(R.layout.dialog_change_password, null);

        EditText inputCurrent = dialogView.findViewById(R.id.dialog_current_password);
        EditText inputNew = dialogView.findViewById(R.id.dialog_new_password);

        new AlertDialog.Builder(getContext())
                .setTitle("Changer mon mot de passe")
                .setView(dialogView)
                .setPositiveButton("Changer", (dialog, which) -> {
                    changePassword(inputCurrent.getText().toString(), inputNew.getText().toString());
                })
                .setNegativeButton("Annuler", null)
                .show();
    }

    private void changePassword(String current, String newPass) {
        UserApi api = ApiClient.getInstance(getContext()).getUserApi();
        ChangePasswordRequest request = new ChangePasswordRequest(current, newPass);

        api.changePassword(request).enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call call, @NonNull Response response) {
                if (!response.isSuccessful()) {
                    Toast.makeText(getContext(), "Mot de passe incorrect", Toast.LENGTH_SHORT).show();
                    return;
                }
                Toast.makeText(getContext(), "Mot de passe changé", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onFailure(@NonNull Call call, @NonNull Throwable t) {
                Toast.makeText(getContext(), "Erreur réseau", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void logout() {
        SessionManager session = new SessionManager(getContext());
        session.clear();

        Fragment login = new LoginFragment();
        requireActivity().getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.main_container, login)
                .commit();
    }
}
