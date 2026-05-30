package com.example.cesizen_mobile.diagnostic;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import fr.cesizen.mobile.R;
import fr.cesizen.mobile.data.api.DiagnosticApi;
import fr.cesizen.mobile.data.model.DiagnosticResponse;
import fr.cesizen.mobile.data.model.DiagnosticSubmitRequest;
import fr.cesizen.mobile.data.network.ApiClient;
import fr.cesizen.mobile.data.storage.SessionManager;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DiagnosticFragment extends Fragment {

    private DiagnosticAdapter adapter;

    public DiagnosticFragment() {}

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_diagnostic, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {

        RecyclerView recycler = view.findViewById(R.id.recycler_questions);
        Button btnSubmit = view.findViewById(R.id.btn_submit_diagnostic);

        // Questions en dur (tu peux les charger depuis ton backend si tu veux)
        List<String> questions = Arrays.asList(
                "Je me sens stressé(e) régulièrement",
                "J'ai du mal à me détendre",
                "Je dors mal",
                "Je me sens souvent fatigué(e)",
                "Je me sens tendu(e) physiquement"
        );

        adapter = new DiagnosticAdapter(questions);
        recycler.setLayoutManager(new LinearLayoutManager(getContext()));
        recycler.setAdapter(adapter);

        btnSubmit.setOnClickListener(v -> submitDiagnostic());
    }

    private void submitDiagnostic() {
        SessionManager session = new SessionManager(getContext());
        String userId = session.getUserId();

        if (userId == null) {
            Toast.makeText(getContext(), "Utilisateur non connecté", Toast.LENGTH_SHORT).show();
            return;
        }

        Map<String, Boolean> answers = adapter.getAnswers();
        DiagnosticSubmitRequest request = new DiagnosticSubmitRequest(userId, answers);

        DiagnosticApi api = ApiClient.getInstance(getContext()).getDiagnosticApi();
        api.submitDiagnostic(request).enqueue(new Callback<DiagnosticResponse>() {
            @Override
            public void onResponse(@NonNull Call<DiagnosticResponse> call,
                                   @NonNull Response<DiagnosticResponse> response) {

                if (!response.isSuccessful()) {
                    Toast.makeText(getContext(), "Erreur lors de l'envoi", Toast.LENGTH_SHORT).show();
                    return;
                }

                DiagnosticResponse result = response.body();
                openResult(result);
            }

            @Override
            public void onFailure(@NonNull Call<DiagnosticResponse> call,
                                  @NonNull Throwable t) {
                Toast.makeText(getContext(), "Impossible d'envoyer le diagnostic", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void openResult(DiagnosticResponse result) {
        Fragment fragment = ResultFragment.newInstance(
                result.getScore(),
                result.getRiskLevel(),
                result.getSurveyId()
        );

        requireActivity().getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.main_container, fragment)
                .commit();
    }
}
