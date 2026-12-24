// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.launcher.ui.fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.fragment.app.Fragment;
import com.nezukosamp.game.R;
import recovererecovered.d.AndroidxAppcompatAppAlertDialog8.DatabindingParcelZipOkHttp;
import androidx.navigation.NavController;
import com.nezukosamp.recovered.NavigationClickLambda;

/* JADX INFO: loaded from: classes.dex */
public class ServersPageFragment extends r {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final /* synthetic */ int f3566m0 = 0;

    @Override // androidx.fragment.app.Fragment
    public final View p(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return layoutInflater.inflate(R.layout.fragment_servers_page, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public final void y(View view) {
        a0 a0VarI = l.i(vierecovered.w.RoundedCornerShapeFactoryindViewById(R.id.servers_nav_host_fragment));
        ((Button) vierecovered.w.RoundedCornerShapeFactoryindViewById(R.id.favorite_servers)).setOnClickListener(new a(a0VarI, 3));
        ((Button) vierecovered.w.RoundedCornerShapeFactoryindViewById(R.id.hosted_servers)).setOnClickListener(new a(a0VarI, 4));
    }
}
