package com.example.cesizen_mobile.information;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import fr.cesizen.mobile.R;
import fr.cesizen.mobile.data.api.InformationApi;
import fr.cesizen.mobile.data.model.InformationResponse;
import fr.cesizen.mobile.data.network.ApiClient;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class InformationDetailFragment extends Fragment {

    private static final String ARG_ID = "informationId";
    private String informationId;

    public static InformationDetailFragment newInstance(String id) {
        InformationDetailFragment fragment = new InformationDetailFragment();
        Bundle args = new Bundle();
        args.putString(ARG_ID, id);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_information_detail, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {

        if (getArguments() != null) {
            informationId = getArguments().getString(ARG_ID);
        }

        loadInformation(view);
    }

    private void loadInformation(View view) {
        TextView title = view.findViewById(R.id.info_detail_title);
        TextView category = view.findViewById(R.id.info_detail_category);
        TextView date = view.findViewById(R.id.info_detail_date);
        TextView content = view.findViewById(R.id.info_detail_content);
        TextView video = view.findViewById(R.id.info_detail_video);
        TextView pdf = view.findViewById(R.id.info_detail_pdf);

        InformationApi api = ApiClient.getInstance(getContext()).getInformationApi();

        api.getById(informationId).enqueue(new Callback<InformationResponse>() {
            @Override
            public void onResponse(@NonNull Call<InformationResponse> call,
                                   @NonNull Response<InformationResponse> response) {

                if (!response.isSuccessful() || response.body() == null) {
                    Toast.makeText(getContext(), "Erreur lors du chargement", Toast.LENGTH_SHORT).show();
                    return;
                }

                InformationResponse info = response.body();

                title.setText(info.getTitle());
                category.setText(info.getCategoryName());
                date.setText("Publié le : " + info.getCreatedAt());
                content.setText(info.getContent());

                if (info.getVideoUrl() != null && !info.getVideoUrl().isEmpty()) {
                    video.setVisibility(View.VISIBLE);
                    video.setOnClickListener(v -> openUrl(info.getVideoUrl()));
                }

                if (info.getPdfUrl() != null && !info.getPdfUrl().isEmpty()) {
                    pdf.setVisibility(View.VISIBLE);
                    pdf.setOnClickListener(v -> openUrl(info.getPdfUrl()));
                }
            }

            @Override
            public void onFailure(@NonNull Call<InformationResponse> call,
                                  @NonNull Throwable t) {
                Toast.makeText(getContext(), "Erreur réseau", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void openUrl(String url) {
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
        startActivity(intent);
    }
}
