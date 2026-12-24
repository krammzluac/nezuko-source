package r;

import c0.n2;
import c0.s2;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class u0 implements c0.v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7732b;

    public /* synthetic */ u0(int i9, Object obj) {
        this.f7731a = i9;
        this.f7732b = obj;
    }

    @Override // c0.v0
    public final void a() {
        int i9 = this.f7731a;
        Object obj = this.f7732b;
        switch (i9) {
            case 0:
                n2 n2Var = (n2) ((c0.j1) obj);
                a2.a.v(n2Var.getValue());
                n2Var.a(null);
                break;
            case 1:
                ((c0.f0) obj).a();
                break;
            case 2:
                e1.s sVarA = ((e1.p0) ((s2) obj).getValue()).a();
                g1.i0 i0Var = sVarA.f4146a;
                i0Var.B = true;
                LinkedHashMap linkedHashMap = sVarA.f4150e;
                Iterator it = linkedHashMap.values().iterator();
                while (it.hasNext()) {
                    c0.f0 f0Var = ((e1.o) it.next()).f4127c;
                    if (f0Var != null) {
                        f0Var.a();
                    }
                }
                i0Var.D();
                i0Var.B = false;
                linkedHashMap.clear();
                sVarA.f4151f.clear();
                sVarA.f4156k = 0;
                sVarA.f4155j = 0;
                sVarA.f4153h.clear();
                sVarA.b();
                break;
            default:
                ((androidx.compose.ui.platform.h1) obj).f1015a.invoke();
                break;
        }
    }
}
