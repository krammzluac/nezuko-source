package androidx.compose.ui.platform;

import android.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class z {
    public static final void a(s2.k kVar, i1.k kVar2) {
        v4.d.m(kVar, "info");
        v4.d.m(kVar2, "semanticsNode");
        if (j1.d(kVar2)) {
            i1.q qVar = i1.e.f5168p;
            i1.f fVar = kVar2.f5185f;
            i1.a aVar = (i1.a) a6.b.w(fVar, qVar);
            if (aVar != null) {
                kVar.b(new s2.i(R.id.accessibilityActionPageUp, aVar.f5143a));
            }
            i1.a aVar2 = (i1.a) a6.b.w(fVar, i1.e.f5170r);
            if (aVar2 != null) {
                kVar.b(new s2.i(R.id.accessibilityActionPageDown, aVar2.f5143a));
            }
            i1.a aVar3 = (i1.a) a6.b.w(fVar, i1.e.f5169q);
            if (aVar3 != null) {
                kVar.b(new s2.i(R.id.accessibilityActionPageLeft, aVar3.f5143a));
            }
            i1.a aVar4 = (i1.a) a6.b.w(fVar, i1.e.f5171s);
            if (aVar4 != null) {
                kVar.b(new s2.i(R.id.accessibilityActionPageRight, aVar4.f5143a));
            }
        }
    }
}
