package androidx.compose.material3;

import c0.t2;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import r.y1;

/* JADX INFO: loaded from: classes.dex */
public abstract class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t2 f826a = new t2(d.f754w);

    public static final s0.d0 a(int i9, c0.m mVar) {
        y1.m(i9, "<this>");
        u uVar = (u) ((c0.d0) mVar).k(f826a);
        v4.d.m(uVar, "<this>");
        if (i9 == 0) {
            throw null;
        }
        int i10 = i9 - 1;
        w.a aVar = uVar.f825e;
        w.a aVar2 = uVar.f821a;
        w.a aVar3 = uVar.f824d;
        switch (i10) {
            case 0:
                return aVar;
            case 1:
                return b(aVar);
            case 2:
                return aVar2;
            case 3:
                return b(aVar2);
            case 4:
                return w.f.f9404a;
            case 5:
                return aVar3;
            case 6:
                v4.d.m(aVar3, "<this>");
                float f9 = (float) 0.0d;
                return w.a.b(aVar3, new w.c(f9), null, new w.c(f9), 6);
            case 7:
                return b(aVar3);
            case NezukoMenu.$stable /* 8 */:
                return uVar.f823c;
            case 9:
                return s0.z.f8414a;
            case 10:
                return uVar.f822b;
            default:
                throw new androidx.fragment.app.q();
        }
    }

    public static final w.e b(w.a aVar) {
        v4.d.m(aVar, "<this>");
        float f9 = (float) 0.0d;
        return w.a.b(aVar, null, new w.c(f9), new w.c(f9), 3);
    }
}
