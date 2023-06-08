package de.fh_zwickau.mobileanwendungproject.ui;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Toast;



import java.util.ArrayList;

import de.fh_zwickau.mobileanwendungproject.R;

public class CountryFilterFragment extends Fragment {

    FragmentCountryFilterBinding binding;
    String jsonText, location;
    ArrayList<Story> story, country;
    StoryAdapter adapter;


}