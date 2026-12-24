package l0;

import c0.o2;
import c0.t0;
import c0.v2;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i7.c f6234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f6235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d0.a f6236c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6237d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d0.d f6238e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d0.b f6239f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d0.c f6240g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final x f6241h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final x f6242i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f6243j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final d0.d f6244k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashMap f6245l;

    public y(i7.c cVar) {
        v4.d.m(cVar, "onChanged");
        this.f6234a = cVar;
        this.f6237d = -1;
        this.f6238e = new d0.d();
        this.f6239f = new d0.b();
        this.f6240g = new d0.c();
        this.f6241h = new x(this, 0);
        this.f6242i = new x(this, 1);
        this.f6244k = new d0.d();
        this.f6245l = new HashMap();
    }

    public static final void a(y yVar, Object obj) {
        d0.a aVar = yVar.f6236c;
        if (aVar != null) {
            int i9 = aVar.f3789a;
            int i10 = 0;
            for (int i11 = 0; i11 < i9; i11++) {
                Object obj2 = aVar.f3790b[i11];
                v4.d.k(obj2, "null cannot be cast to non-null type kotlin.Any");
                int i12 = aVar.f3791c[i11];
                boolean z = i12 != yVar.f6237d;
                if (z) {
                    d0.d dVar = yVar.f6238e;
                    dVar.e(obj2, obj);
                    if ((obj2 instanceof t0) && !dVar.c(obj2)) {
                        yVar.f6244k.f(obj2);
                        yVar.f6245l.remove(obj2);
                    }
                }
                if (!z) {
                    if (i10 != i11) {
                        aVar.f3790b[i10] = obj2;
                        aVar.f3791c[i10] = i12;
                    }
                    i10++;
                }
            }
            int i13 = aVar.f3789a;
            for (int i14 = i10; i14 < i13; i14++) {
                aVar.f3790b[i14] = null;
            }
            aVar.f3789a = i10;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final boolean b(Set set) {
        int iD;
        int iD2;
        boolean z = false;
        for (Object obj : set) {
            d0.d dVar = this.f6244k;
            boolean zC = dVar.c(obj);
            d0.c cVar = this.f6240g;
            d0.d dVar2 = this.f6238e;
            if (zC && (iD = dVar.d(obj)) >= 0) {
                d0.c cVarG = dVar.g(iD);
                int i9 = cVarG.f3795s;
                for (int i10 = 0; i10 < i9; i10++) {
                    t0 t0Var = (t0) cVarG.get(i10);
                    Object obj2 = this.f6245l.get(t0Var);
                    o2 o2Var = t0Var.f2620t;
                    if (o2Var == null) {
                        o2Var = v2.f2645a;
                    }
                    if (!o2Var.a(t0Var.c(), obj2) && (iD2 = dVar2.d(t0Var)) >= 0) {
                        d0.c cVarG2 = dVar2.g(iD2);
                        int i11 = cVarG2.f3795s;
                        int i12 = 0;
                        while (i12 < i11) {
                            cVar.add(cVarG2.get(i12));
                            i12++;
                            z = true;
                        }
                    }
                }
            }
            int iD3 = dVar2.d(obj);
            if (iD3 >= 0) {
                d0.c cVarG3 = dVar2.g(iD3);
                int i13 = cVarG3.f3795s;
                int i14 = 0;
                while (i14 < i13) {
                    cVar.add(cVarG3.get(i14));
                    i14++;
                    z = true;
                }
            }
        }
        return z;
    }

    public final void c(Object obj) {
        v4.d.m(obj, "value");
        if (this.f6243j > 0) {
            return;
        }
        Object obj2 = this.f6235b;
        v4.d.j(obj2);
        d0.a aVar = this.f6236c;
        if (aVar == null) {
            aVar = new d0.a();
            this.f6236c = aVar;
            this.f6239f.f(obj2, aVar);
        }
        int iA = aVar.a(this.f6237d, obj);
        if ((obj instanceof t0) && iA != this.f6237d) {
            t0 t0Var = (t0) obj;
            for (Object obj3 : t0Var.e()) {
                if (obj3 == null) {
                    break;
                }
                this.f6244k.a(obj3, obj);
            }
            this.f6245l.put(obj, t0Var.c());
        }
        if (iA == -1) {
            this.f6238e.a(obj, obj2);
        }
    }

    public final void d() {
        g1.g gVar = g1.g.G;
        d0.b bVar = this.f6239f;
        int i9 = bVar.f3792a;
        int i10 = 0;
        for (int i11 = 0; i11 < i9; i11++) {
            Object obj = ((Object[]) bVar.f3793b)[i11];
            v4.d.k(obj, "null cannot be cast to non-null type Key of androidx.compose.runtime.collection.IdentityArrayMap");
            d0.a aVar = (d0.a) ((Object[]) bVar.f3794c)[i11];
            Boolean bool = (Boolean) gVar.invoke(obj);
            if (bool.booleanValue()) {
                int i12 = aVar.f3789a;
                for (int i13 = 0; i13 < i12; i13++) {
                    Object obj2 = aVar.f3790b[i13];
                    v4.d.k(obj2, "null cannot be cast to non-null type kotlin.Any");
                    int i14 = aVar.f3791c[i13];
                    d0.d dVar = this.f6238e;
                    dVar.e(obj2, obj);
                    if ((obj2 instanceof t0) && !dVar.c(obj2)) {
                        this.f6244k.f(obj2);
                        this.f6245l.remove(obj2);
                    }
                }
            }
            if (!bool.booleanValue()) {
                if (i10 != i11) {
                    ((Object[]) bVar.f3793b)[i10] = obj;
                    Object[] objArr = (Object[]) bVar.f3794c;
                    objArr[i10] = objArr[i11];
                }
                i10++;
            }
        }
        int i15 = bVar.f3792a;
        if (i15 > i10) {
            for (int i16 = i10; i16 < i15; i16++) {
                ((Object[]) bVar.f3793b)[i16] = null;
                ((Object[]) bVar.f3794c)[i16] = null;
            }
            bVar.f3792a = i10;
        }
    }
}
