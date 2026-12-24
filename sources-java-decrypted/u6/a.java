package u6;

import android.os.Bundle;
import android.view.View;
import com.nezukosamp.game.R;
import com.nezukosamp.launcher.MainActivity;
import com.nezukosamp.launcher.ui.fragment.ServersPageFragment;
import k3.a0;
import k3.c0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f8983s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ a0 f8984t;

    public /* synthetic */ a(a0 a0Var, int i9) {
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
                a0Var.g(R.id.information_page_fragment, Bundle.EMPTY, new c0(true, false, -1, false, false, -1, -1, -1, -1));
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
