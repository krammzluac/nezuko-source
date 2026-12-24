package q;

import c0.v2;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g1 f7125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f7126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f7127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c0.m1 f7128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c0.m1 f7129e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h0 f7130f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q f7131g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final q f7132h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q f7133i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final q f7134j;

    public /* synthetic */ c(Comparable comparable, g1 g1Var, Float f9, int i9) {
        this(comparable, g1Var, (i9 & 4) != 0 ? null : f9, (i9 & 8) != 0 ? "Animatable" : null);
    }

    public static final Object a(c cVar, Object obj) {
        q qVar = cVar.f7131g;
        q qVar2 = cVar.f7133i;
        boolean zC = v4.d.c(qVar2, qVar);
        q qVar3 = cVar.f7134j;
        if (zC && v4.d.c(qVar3, cVar.f7132h)) {
            return obj;
        }
        g1 g1Var = cVar.f7125a;
        q qVar4 = (q) g1Var.f7187a.invoke(obj);
        int iB = qVar4.b();
        boolean z = false;
        for (int i9 = 0; i9 < iB; i9++) {
            if (qVar4.a(i9) < qVar2.a(i9) || qVar4.a(i9) > qVar3.a(i9)) {
                qVar4.e(i9, v4.d.t(qVar4.a(i9), qVar2.a(i9), qVar3.a(i9)));
                z = true;
            }
        }
        return z ? g1Var.f7188b.invoke(qVar4) : obj;
    }

    public static Object b(c cVar, Object obj, l lVar, c7.e eVar) {
        Object objInvoke = cVar.f7125a.f7188b.invoke(cVar.f7127c.f7244u);
        Object objC = cVar.c();
        v4.d.m(lVar, "animationSpec");
        g1 g1Var = cVar.f7125a;
        v4.d.m(g1Var, "typeConverter");
        b bVar = new b(cVar, objInvoke, new u0(lVar, g1Var, objC, obj, (q) g1Var.f7187a.invoke(objInvoke)), cVar.f7127c.f7245v, null, null);
        h0 h0Var = cVar.f7130f;
        h0Var.getClass();
        return j7.v.h(new g0(1, h0Var, bVar, null), eVar);
    }

    public final Object c() {
        return this.f7127c.f7243t.getValue();
    }

    public c(Comparable comparable, g1 g1Var, Object obj, String str) {
        v4.d.m(g1Var, "typeConverter");
        v4.d.m(str, "label");
        this.f7125a = g1Var;
        this.f7126b = obj;
        this.f7127c = new m(g1Var, comparable, null, 60);
        Boolean bool = Boolean.FALSE;
        v2 v2Var = v2.f2645a;
        this.f7128d = c0.e0.z(bool, v2Var);
        this.f7129e = c0.e0.z(comparable, v2Var);
        this.f7130f = new h0();
        q qVar = (q) g1Var.f7187a.invoke(comparable);
        int iB = qVar.b();
        for (int i9 = 0; i9 < iB; i9++) {
            qVar.e(i9, Float.NEGATIVE_INFINITY);
        }
        this.f7131g = qVar;
        q qVar2 = (q) this.f7125a.f7187a.invoke(comparable);
        int iB2 = qVar2.b();
        for (int i10 = 0; i10 < iB2; i10++) {
            qVar2.e(i10, Float.POSITIVE_INFINITY);
        }
        this.f7132h = qVar2;
        this.f7133i = qVar;
        this.f7134j = qVar2;
    }
}
