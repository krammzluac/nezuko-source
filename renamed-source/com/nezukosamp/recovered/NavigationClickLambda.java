// [reconstructed] Original obfuscated name: u6.a
// [reconstructed] Recovered name: com.nezukosamp.recovered.NavigationClickLambda (confidence: Tinggi (synthetic))
// [reconstructed] Evidence: `onClick` switch; dipasang di MainActivity/ServersPageFragment untuk pindah fragment
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package com.nezukosamp.recovered;

import android.os.Bundle;
import android.view.View;
import com.nezukosamp.game.R;
import com.nezukosamp.launcher.MainActivity;
import com.nezukosamp.launcher.ui.fragment.ServersPageFragment;
import androidx.navigation.NavController;
import k3.c0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class NavigationClickLambda implements View.OnClickListener {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f8983s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ a0 f8984t;

    public /* synthetic */ NavigationClickLambda(a0 a0Var, int i9) {
        this.f8983s = i9;
        this.f8984t = a0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i9 = this.f8983s;
        a0 a0Var = this.f8984t;
        switch (i9) {
            case 0:
                int i10 = MainActivity.f3534t;
                a0Var.g(R.irecovered.d.AndroidxAppcompatAppAlertDialognformation_page_fragment, Bundle.EMPTY, new c0(true, false, -1, false, false, -1, -1, -1, -1));
                break;
            case 1:
                int i11 = MainActivity.f3534t;
                a0Var.g(R.id.servers_page_fragment, Bundle.EMPTY, new c0(true, false, -1, false, false, -1, -1, -1, -1));
                break;
            case 2:
                int i12 = MainActivity.f3534t;
                a0Var.g(R.id.settings_page_fragment, Bundle.EMPTY, new c0(true, false, -1, false, false, -1, -1, -1, -1));
                break;
            case 3:
                int i13 = ServersPageFragment.f3566m0;
                a0Var.g(R.id.favorite_servers_fragment, Bundle.EMPTY, new c0(true, false, -1, false, false, -1, -1, -1, -1));
                break;
            default:
                int i14 = ServersPageFragment.f3566m0;
                a0Var.g(R.id.hosted_servers_fragment, Bundle.EMPTY, new c0(true, false, -1, false, false, -1, -1, -1, -1));
                break;
        }
    }
}
