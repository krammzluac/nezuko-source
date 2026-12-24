package androidx.compose.ui.platform;

import android.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class x {
    public static final void a(s2.k kVar, i1.k kVar2) {
        v4.d.m(kVar, "info");
        v4.d.m(kVar2, "semanticsNode");
        if (j1.d(kVar2)) {
            i1.a aVar = (i1.a) a6.b.w(kVar2.f5185f, i1.e.f5157e);
            if (aVar != null) {
                kVar.b(new s2.i(R.id.accessibilityActionSetProgress, aVar.f5143a));
            }
        }
    }
}
