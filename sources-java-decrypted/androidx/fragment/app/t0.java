package androidx.fragment.app;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y0 f1482a = new y0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a1 f1483b;

    static {
        a1 a1Var;
        try {
            a1Var = (a1) y3.m.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            a1Var = null;
        }
        f1483b = a1Var;
    }

    public static void a(ArrayList arrayList, int i9) {
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((View) arrayList.get(size)).setVisibility(i9);
        }
    }
}
