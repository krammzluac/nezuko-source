// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.button.MaterialButton;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.button.MaterialButtonToggleGroup;
import com.nezukosamp.game.R;
import recovererecovered.d.AndroidxAppcompatAppAlertDialog8.DatabindingParcelZipOkHttp;

/* JADX INFO: loaded from: classes.dex */
public final class FragmentServersPageBinding {
    public final MaterialButton favoriteServers;
    public final MaterialButton hostedServers;
    private final CoordinatorLayout rootView;
    public final MaterialButtonToggleGroup serversToggleGroup;

    private FragmentServersPageBinding(CoordinatorLayout coordinatorLayout, MaterialButton materialButton, MaterialButton materialButton2, MaterialButtonToggleGroup materialButtonToggleGroup) {
        this.rootView = coordinatorLayout;
        this.favoriteServers = materialButton;
        this.hostedServers = materialButton2;
        this.serversToggleGroup = materialButtonToggleGroup;
    }

    public static FragmentServersPageBinding bind(View view) {
        int i9 = R.id.favorite_servers;
        MaterialButton materialButton = (MaterialButton) l.h(view, i9);
        if (materialButton != null) {
            i9 = R.id.hosted_servers;
            MaterialButton materialButton2 = (MaterialButton) l.h(view, i9);
            if (materialButton2 != null) {
                i9 = R.id.servers_toggle_group;
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) l.h(view, i9);
                if (materialButtonToggleGroup != null) {
                    return new FragmentServersPageBinding((CoordinatorLayout) view, materialButton, materialButton2, materialButtonToggleGroup);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i9)));
    }

    public static FragmentServersPageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentServersPageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_servers_page, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public CoordinatorLayout getRoot() {
        return this.rootView;
    }
}
