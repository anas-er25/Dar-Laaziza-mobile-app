//package com.restaut.app.ui;
//
//import android.os.Bundle;
//import android.view.LayoutInflater;
//import android.view.View;
//import android.view.ViewGroup;
//import android.widget.GridView;
//
//import androidx.annotation.NonNull;
//import androidx.annotation.Nullable;
//import androidx.fragment.app.Fragment;
//
//import com.restaut.app.R;
//import com.restaut.app.adapters.PlatGridAdapter;
//import com.restaut.app.models.Plat;
//import com.restaut.app.data.SampleData;
//
//import java.util.List;
//
//public class MenuGridFragment extends Fragment {
//
//    GridView gridView;
//    List<Plat> plats;
//
//    @Nullable
//    @Override
//    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
//                             @Nullable Bundle savedInstanceState) {
//
//        View root = inflater.inflate(R.layout.fragment_menu_grid, container, false);
//
//        gridView = root.findViewById(R.id.gridViewPlats);
//        plats = SampleData.getPlats();
//
//        PlatGridAdapter adapter = new PlatGridAdapter(requireContext(), plats);
//        gridView.setAdapter(adapter);
//
//        return root;
//    }
//}
package com.restaut.app.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.restaut.app.R;
import com.restaut.app.adapters.PlatGridAdapter;
import com.restaut.app.db.PlatDAO;
import com.restaut.app.models.Plat;

import java.util.List;

public class MenuGridFragment extends Fragment {

    private GridView gridView;
    private PlatGridAdapter adapter;
    private PlatDAO platDAO;
    private List<Plat> plats;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View root = inflater.inflate(R.layout.fragment_menu_grid, container, false);

        gridView = root.findViewById(R.id.gridViewPlats);

        // Initialiser la base de données
        platDAO = new PlatDAO(getContext());
        platDAO.open();

        // Récupérer les plats depuis la BD
        plats = platDAO.getAllPlats();
        adapter = new PlatGridAdapter(requireContext(), plats);
        gridView.setAdapter(adapter);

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