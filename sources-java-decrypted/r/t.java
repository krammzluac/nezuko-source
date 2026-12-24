package r;

import c0.n2;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class t implements c0.v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0.j1 f7716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Map f7717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t.m f7718c;

    public t(c0.j1 j1Var, Map map, t.m mVar) {
        this.f7716a = j1Var;
        this.f7717b = map;
        this.f7718c = mVar;
    }

    @Override // c0.v0
    public final void a() {
        n2 n2Var = (n2) this.f7716a;
        t.o oVar = (t.o) n2Var.getValue();
        t.m mVar = this.f7718c;
        if (oVar != null) {
            mVar.f8701a.b(new t.n(oVar));
            n2Var.a(null);
        }
        Map map = this.f7717b;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            mVar.f8701a.b(new t.n((t.o) it.next()));
        }
        map.clear();
    }
}
