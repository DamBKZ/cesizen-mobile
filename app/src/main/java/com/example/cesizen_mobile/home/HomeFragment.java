package com.example.cesizen_mobile.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import fr.cesizen.mobile.R;
import fr.cesizen.mobile.data.storage.SessionManager;
import fr.cesizen.mobile.diagnostic.DiagnosticFragment;
import fr.cesizen.mobile.information.InformationListFragment;
import fr.cesizen.mobile.profile.ProfileFragment;

public class HomeFragment extends Fragment {

    public HomeFragment() {}

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {

        TextView title = view.findViewById(R.id.home_title);
        LinearLayout cardDiagnostic = view.findViewById(R.id.card_diagnostic);
        LinearLayout cardInformation = view.findViewById(R.id.card_information);
        LinearLayout cardProfile = view.findViewById(R.id.card_profile);

        // Récupération du pseudo
        SessionManager session = new SessionManager(getContext());
        String pseudo = session.getPseudo();

        if (pseudo != null) {
            title.setText("Bienvenue, " + pseudo);
        }

        // Navigation
        cardDiagnostic.setOnClickListener(v -> openFragment(new DiagnosticFragment()));
        cardInformation.setOnClickListener(v -> openFragment(new InformationListFragment()));
        cardProfile.setOnClickListener(v -> openFragment(new ProfileFragment()));
    }

    private void openFragment(Fragment fragment) {
        requireActivity().getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.main_container, fragment)
                .commit();
    }
}
