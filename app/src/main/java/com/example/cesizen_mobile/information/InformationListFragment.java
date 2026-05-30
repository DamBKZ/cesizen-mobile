package com.example.cesizen_mobile.information;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.List;

import fr.cesizen.mobile.R;
import fr.cesizen.mobile.data.api.InformationApi;
import fr.cesizen.mobile.data.model.InformationResponse;
import fr.cesizen.mobile.data.network.ApiClient;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class InformationListFragment extends Fragment {

    private RecyclerView recycler;
    private TextInputEditText inputSearch;

    private List<InformationResponse> fullList = new ArrayList<>();
    private InformationAdapter adapter;

    public InformationListFragment() {}

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_information_list, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {

        recycler = view.findViewById(R.id.recycler_information);
        inputSearch = view.findViewById(R.id.input_search);

        recycler.setLayoutManager(new LinearLayoutManager(getContext()));

        loadInformation();

        inputSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void afterTextChanged(Editable s) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterList(s.toString());
            }
        });
    }

    private void loadInformation() {
        InformationApi api = ApiClient.getInstance(getContext()).getInformationApi();

        api.getAll().enqueue(new Callback<List<InformationResponse>>() {
            @Override
            public void onResponse(@NonNull Call<List<InformationResponse>> call,
                                   @NonNull Response<List<InformationResponse>> response) {

                if (!response.isSuccessful() || response.body() == null) {
                    Toast.makeText(getContext(), "Erreur lors du chargement", Toast.LENGTH_SHORT).show();
                    return;
                }

                fullList = response.body();
                adapter = new InformationAdapter(fullList, info -> openDetail(info));
                recycler.setAdapter(adapter);
            }

            @Override
            public void onFailure(@NonNull Call<List<InformationResponse>> call,
                                  @NonNull Throwable t) {
                Toast.makeText(getContext(), "Erreur réseau", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void filterList(String query) {
        if (adapter == null) return;

        List<InformationResponse> filtered = new ArrayList<>();

        for (InformationResponse info : fullList) {
            if (info.getTitle().toLowerCase().contains(query.toLowerCase())) {
                filtered.add(info);
            }
        }

        adapter = new InformationAdapter(filtered, info -> openDetail(info));
        recycler.setAdapter(adapter);
    }

    private void openDetail(InformationResponse info) {
        Fragment detail = InformationDetailFragment.newInstance(info.getInformationId().toString());

        requireActivity().getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.main_container, detail)
                .commit();
    }
}
