// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.button.MaterialButton;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.textfield.TextInputEditText;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.textfield.TextInputLayout;
import com.nezukosamp.game.R;
import recovererecovered.d.AndroidxAppcompatAppAlertDialog8.DatabindingParcelZipOkHttp;

/* JADX INFO: loaded from: classes.dex */
public final class FragmentFavoriteServersBinding {
    public final MaterialButton addServer;
    public final SwipeRefreshLayout refresh;
    private final ConstraintLayout rootView;
    public final TextInputEditText searchEditText;
    public final TextInputLayout searchInputLayout;
    public final RecyclerView serversList;

    private FragmentFavoriteServersBinding(ConstraintLayout constraintLayout, MaterialButton materialButton, SwipeRefreshLayout swipeRefreshLayout, TextInputEditText textInputEditText, TextInputLayout textInputLayout, RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.addServer = materialButton;
        this.refresh = swipeRefreshLayout;
        this.searchEditText = textInputEditText;
        this.searchInputLayout = textInputLayout;
        this.serversList = recyclerView;
    }

    public static FragmentFavoriteServersBinding bind(View view) {
        int i9 = R.id.add_server;
        MaterialButton materialButton = (MaterialButton) l.h(view, i9);
        if (materialButton != null) {
            i9 = R.id.refresh;
            SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) l.h(view, i9);
            if (swipeRefreshLayout != null) {
                i9 = R.id.search_edit_text;
                TextInputEditText textInputEditText = (TextInputEditText) l.h(view, i9);
                if (textInputEditText != null) {
                    i9 = R.id.search_input_layout;
                    TextInputLayout textInputLayout = (TextInputLayout) l.h(view, i9);
                    if (textInputLayout != null) {
                        i9 = R.id.servers_list;
                        RecyclerView recyclerView = (RecyclerView) l.h(view, i9);
                        if (recyclerView != null) {
                            return new FragmentFavoriteServersBinding((ConstraintLayout) view, materialButton, swipeRefreshLayout, textInputEditText, textInputLayout, recyclerView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i9)));
    }

    public static FragmentFavoriteServersBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentFavoriteServersBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_favorite_servers, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
