package b5;

import android.view.View;
import com.google.android.material.behavior.SwipeDismissBehavior;
import java.util.WeakHashMap;
import r2.h0;
import r2.y0;
import z2.e;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final View f2337s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ SwipeDismissBehavior f2338t;

    public b(SwipeDismissBehavior swipeDismissBehavior, View view, boolean z) {
        this.f2338t = swipeDismissBehavior;
        this.f2337s = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e eVar = this.f2338t.f3269a;
        if (eVar == null || !eVar.f()) {
            return;
        }
        WeakHashMap weakHashMap = y0.f7923a;
        h0.m(this.f2337s, this);
    }
}
