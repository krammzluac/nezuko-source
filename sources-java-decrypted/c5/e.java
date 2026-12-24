package c5;

import android.view.View;
import android.view.WindowInsets;
import java.util.Iterator;
import java.util.List;
import r2.i2;
import r2.u1;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WindowInsets f2726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f2727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2729d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f2730e = new int[2];

    public e(View view) {
        this.f2727b = view;
    }

    public final void a(i2 i2Var, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            u1 u1Var = (u1) it.next();
            if ((u1Var.f7904a.c() & 8) != 0) {
                this.f2727b.setTranslationY(z4.a.c(u1Var.f7904a.b(), this.f2729d, 0));
                return;
            }
        }
    }
}
