package r;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n0.o f7585a;

    static {
        int i9 = Build.VERSION.SDK_INT;
        n0.o oVarF = n0.l.f6638s;
        if (i9 >= 31) {
            oVarF = androidx.compose.ui.layout.a.f(androidx.compose.ui.layout.a.f(oVarF, g.f7573t), g.f7574u);
        }
        f7585a = oVarF;
    }
}
