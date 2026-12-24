package j;

import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.ActionBarContextView;

/* JADX INFO: loaded from: classes.dex */
public final class c implements View.OnClickListener {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f5293s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Object f5294t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f5295u;

    public c(ActionBarContextView actionBarContextView, h.c cVar) {
        this.f5295u = actionBarContextView;
        this.f5294t = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i9 = this.f5293s;
        Object obj = this.f5294t;
        switch (i9) {
            case 0:
                ((h.c) obj).a();
                break;
            default:
                z3 z3Var = (z3) this.f5295u;
                Window.Callback callback = z3Var.f5604k;
                if (callback != null && z3Var.f5605l) {
                    callback.onMenuItemSelected(0, (i.a) obj);
                    break;
                }
                break;
        }
    }

    public c(z3 z3Var) {
        this.f5295u = z3Var;
        this.f5294t = new i.a(z3Var.f5594a.getContext(), z3Var.f5601h);
    }
}
