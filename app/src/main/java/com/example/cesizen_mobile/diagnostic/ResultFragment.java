package com.example.cesizen_mobile.diagnostic;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.List;

import fr.cesizen.mobile.R;
import fr.cesizen.mobile.data.api.AdviceApi;
import fr.cesizen.mobile.data.model.AdviceResponse;
import fr.cesizen.mobile.data.network.ApiClient;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ResultFragment extends Fragment {

    private static final String ARG_SCORE = "score";
    private static final String ARG_LEVEL = "level";
    private static final String ARG_SURVEY_ID = "surveyId";

    private int score;
    private String level;
    private String surveyId;

    public static ResultFragment newInstance(int score, String level, String surveyId) {
        ResultFragment fragment = new ResultFragment();
        Bundle args = new Bundle();
        args.putInt(ARG_SCORE, score);
        args.putString(ARG_LEVEL, level);
        args.putString(ARG_SURVEY_ID, surveyId);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_result, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {

        if (getArguments() != null) {
            score = getArguments().getInt(ARG_SCORE);
            level = getArguments().getString(ARG_LEVEL);
            surveyId = getArguments().getString(ARG_SURVEY_ID);
        }

        TextView scoreText = view.findViewById(R.id.result_score);
        TextView levelText = view.findViewById(R.id.result_level);
        LinearLayout adviceContainer = view.findViewById(R.id.advice_container);
        Button btnRetry = view.findViewById(R.id.btn_retry);

        scoreText.setText("Score : " + score);
        levelText.setText("Niveau : " + level);

        loadAdvice(level, adviceContainer);

        btnRetry.setOnClickListener(v -> {
            Fragment diagnostic = new DiagnosticFragment();
            requireActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.main_container, diagnostic)
                    .commit();
        });
    }

    private void loadAdvice(String level, LinearLayout container) {
        AdviceApi api = ApiClient.getInstance(getContext()).getAdviceApi();

        api.getAdviceByLevel(level).enqueue(new Callback<List<AdviceResponse>>() {
            @Override
            public void onResponse(@NonNull Call<List<AdviceResponse>> call,
                                   @NonNull Response<List<AdviceResponse>> response) {

                if (!response.isSuccessful() || response.body() == null) {
                    Toast.makeText(getContext(), "Impossible de charger les conseils", Toast.LENGTH_SHORT).show();
                    return;
                }

                for (AdviceResponse advice : response.body()) {
                    TextView tv = new TextView(getContext());
                    tv.setText("- " + advice.getMessage());
                    tv.setTextSize(16);
                    tv.setTextColor(getResources().getColor(R.color.text_dark));
                    tv.setPadding(0, 8, 0, 8);
                    container.addView(tv);
                }
            }

            @Override
            public void onFailure(@NonNull Call<List<AdviceResponse>> call,
                                  @NonNull Throwable t) {
                Toast.makeText(getContext(), "Erreur réseau", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
