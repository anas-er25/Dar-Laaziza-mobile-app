//package com.restaut.app.ui;
//
//import android.os.Bundle;
//import android.view.LayoutInflater;
//import android.view.View;
//import android.view.ViewGroup;
//import android.widget.ListView;
//
//import androidx.annotation.NonNull;
//import androidx.annotation.Nullable;
//import androidx.fragment.app.Fragment;
//
//import com.restaut.app.R;
//import com.restaut.app.adapters.PlatListAdapter;
//import com.restaut.app.models.Plat;
//import com.restaut.app.data.SampleData;
//
//import java.util.List;
//
//public class MenuListFragment extends Fragment {
//
//    ListView listView;
//    List<Plat> plats;
//
//    @Nullable
//    @Override
//    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
//                             @Nullable Bundle savedInstanceState) {
//
//        View root = inflater.inflate(R.layout.fragment_menu_list, container, false);
//
//        listView = root.findViewById(R.id.listViewPlats);
//
//        plats = SampleData.getPlats(); // données temporaires
//        PlatListAdapter adapter = new PlatListAdapter(requireContext(), plats);
//        listView.setAdapter(adapter);
//
//        return root;
//    }
//}

package com.restaut.app.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.restaut.app.R;
import com.restaut.app.adapters.PlatListAdapter;
import com.restaut.app.db.PlatDAO;
import com.restaut.app.models.Plat;
import java.util.List;

public class MenuListFragment extends Fragment {

    private ListView listView;
    private PlatListAdapter adapter;
    private PlatDAO platDAO;
    private List<Plat> plats;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View root = inflater.inflate(R.layout.fragment_menu_list, container, false);

        listView = root.findViewById(R.id.listViewPlats);

        // Initialiser la base de données
        platDAO = new PlatDAO(getContext());
        platDAO.open();

        // Récupérer les plats depuis la BD
        plats = platDAO.getAllPlats();
        adapter = new PlatListAdapter(requireContext(), plats);
        listView.setAdapter(adapter);

        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (platDAO != null) {
            platDAO.close();
        }
    }
}