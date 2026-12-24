package a0;

import c0.s2;
import java.util.List;
import q.f1;
import v7.e0;
import v7.i0;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class f implements v7.f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f47s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f48t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f49u;

    public /* synthetic */ f(Object obj, int i9, Object obj2) {
        this.f47s = i9;
        this.f48t = obj;
        this.f49u = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(int i9, c7.e eVar) {
        i0 i0Var;
        if (eVar instanceof i0) {
            i0Var = (i0) eVar;
            int i10 = i0Var.f9333u;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                i0Var.f9333u = i10 - Integer.MIN_VALUE;
            } else {
                i0Var = new i0(this, eVar);
            }
        } else {
            i0Var = new i0(this, eVar);
        }
        Object obj = i0Var.f9331s;
        d7.a aVar = d7.a.f4017s;
        int i11 = i0Var.f9333u;
        y6.l lVar = y6.l.f10897a;
        if (i11 == 0) {
            c6.w(obj);
            if (i9 > 0) {
                Object obj2 = this.f48t;
                if (!((j7.o) obj2).f5711s) {
                    ((j7.o) obj2).f5711s = true;
                    v7.f fVar = (v7.f) this.f49u;
                    e0 e0Var = e0.f9315s;
                    i0Var.f9333u = 1;
                    if (fVar.e(e0Var, i0Var) == aVar) {
                        return aVar;
                    }
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6.w(obj);
        }
        return lVar;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00db  */
    /* JADX WARN: Code duplicated, block: B:50:0x00df  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:62:0x0116  */
    /* JADX WARN: Code duplicated, block: B:65:0x0123  */
    @Override // v7.f
    public final Object e(Object obj, c7.e eVar) {
        t tVar;
        List list;
        Object obj2;
        t.k kVar;
        boolean z;
        f1 f1Var;
        Object obj3;
        float f9;
        boolean z8;
        f1 f1Var2;
        t.o oVar;
        switch (this.f47s) {
            case 0:
                t.k kVar2 = (t.k) obj;
                boolean z9 = kVar2 instanceof t.o;
                Object obj4 = this.f49u;
                Object obj5 = this.f48t;
                if (z9) {
                    ((t) obj5).e((t.o) kVar2, (s7.y) obj4);
                } else {
                    if (kVar2 instanceof t.p) {
                        tVar = (t) obj5;
                        oVar = ((t.p) kVar2).f8704a;
                    } else {
                        tVar = (t) obj5;
                        if (kVar2 instanceof t.n) {
                            oVar = ((t.n) kVar2).f8702a;
                        } else {
                            s7.y yVar = (s7.y) obj4;
                            tVar.getClass();
                            v4.d.m(kVar2, "interaction");
                            v4.d.m(yVar, "scope");
                            a0 a0Var = tVar.f99a;
                            a0Var.getClass();
                            boolean z10 = kVar2 instanceof t.h;
                            if (z10) {
                                ((List) a0Var.f25d).add(kVar2);
                                kVar = (t.k) z6.o.K0((List) a0Var.f25d);
                                if (!v4.d.c((t.k) a0Var.f26e, kVar)) {
                                    if (kVar != null) {
                                        obj3 = a0Var.f23b;
                                        if (z10) {
                                            f9 = ((h) ((s2) obj3).getValue()).f56c;
                                        } else if (kVar2 instanceof t.d) {
                                            f9 = ((h) ((s2) obj3).getValue()).f55b;
                                        } else if (kVar2 instanceof t.b) {
                                            f9 = ((h) ((s2) obj3).getValue()).f54a;
                                        } else {
                                            f9 = 0.0f;
                                        }
                                        f1 f1Var3 = u.f100a;
                                        z8 = kVar instanceof t.h;
                                        f1Var2 = u.f100a;
                                        if (!z8) {
                                            f1Var2 = new f1(45, 0, q.y.f7328b);
                                        }
                                        j7.v.o(yVar, null, 0, new y(a0Var, f9, f1Var2, null), 3);
                                    } else {
                                        t.k kVar3 = (t.k) a0Var.f26e;
                                        f1 f1Var4 = u.f100a;
                                        z = kVar3 instanceof t.h;
                                        f1Var = u.f100a;
                                        if (!z) {
                                            f1Var = new f1(150, 0, q.y.f7328b);
                                        }
                                        j7.v.o(yVar, null, 0, new z(a0Var, f1Var, null), 3);
                                    }
                                    a0Var.f26e = kVar;
                                }
                            } else {
                                if (kVar2 instanceof t.i) {
                                    list = (List) a0Var.f25d;
                                    obj2 = ((t.i) kVar2).f8697a;
                                } else {
                                    if (!(kVar2 instanceof t.d)) {
                                        if (kVar2 instanceof t.e) {
                                            list = (List) a0Var.f25d;
                                            obj2 = ((t.e) kVar2).f8690a;
                                        } else if (!(kVar2 instanceof t.b)) {
                                            if (kVar2 instanceof t.c) {
                                                list = (List) a0Var.f25d;
                                                obj2 = ((t.c) kVar2).f8689a;
                                            } else if (kVar2 instanceof t.a) {
                                                list = (List) a0Var.f25d;
                                                obj2 = ((t.a) kVar2).f8688a;
                                            }
                                        }
                                    }
                                    ((List) a0Var.f25d).add(kVar2);
                                    kVar = (t.k) z6.o.K0((List) a0Var.f25d);
                                    if (!v4.d.c((t.k) a0Var.f26e, kVar)) {
                                        if (kVar != null) {
                                            obj3 = a0Var.f23b;
                                            if (z10) {
                                                f9 = ((h) ((s2) obj3).getValue()).f56c;
                                            } else if (kVar2 instanceof t.d) {
                                                f9 = ((h) ((s2) obj3).getValue()).f55b;
                                            } else if (kVar2 instanceof t.b) {
                                                f9 = ((h) ((s2) obj3).getValue()).f54a;
                                            } else {
                                                f9 = 0.0f;
                                            }
                                            f1 f1Var5 = u.f100a;
                                            z8 = kVar instanceof t.h;
                                            f1Var2 = u.f100a;
                                            if (!z8 && ((kVar instanceof t.d) || (kVar instanceof t.b))) {
                                                f1Var2 = new f1(45, 0, q.y.f7328b);
                                            }
                                            j7.v.o(yVar, null, 0, new y(a0Var, f9, f1Var2, null), 3);
                                        } else {
                                            t.k kVar4 = (t.k) a0Var.f26e;
                                            f1 f1Var6 = u.f100a;
                                            z = kVar4 instanceof t.h;
                                            f1Var = u.f100a;
                                            if (!z && !(kVar4 instanceof t.d) && (kVar4 instanceof t.b)) {
                                                f1Var = new f1(150, 0, q.y.f7328b);
                                            }
                                            j7.v.o(yVar, null, 0, new z(a0Var, f1Var, null), 3);
                                        }
                                        a0Var.f26e = kVar;
                                    }
                                }
                                list.remove(obj2);
                                kVar = (t.k) z6.o.K0((List) a0Var.f25d);
                                if (!v4.d.c((t.k) a0Var.f26e, kVar)) {
                                    if (kVar != null) {
                                        obj3 = a0Var.f23b;
                                        if (z10) {
                                            f9 = ((h) ((s2) obj3).getValue()).f56c;
                                        } else if (kVar2 instanceof t.d) {
                                            f9 = ((h) ((s2) obj3).getValue()).f55b;
                                        } else if (kVar2 instanceof t.b) {
                                            f9 = ((h) ((s2) obj3).getValue()).f54a;
                                        } else {
                                            f9 = 0.0f;
                                        }
                                        f1 f1Var7 = u.f100a;
                                        z8 = kVar instanceof t.h;
                                        f1Var2 = u.f100a;
                                        if (!z8) {
                                            f1Var2 = new f1(45, 0, q.y.f7328b);
                                        }
                                        j7.v.o(yVar, null, 0, new y(a0Var, f9, f1Var2, null), 3);
                                    } else {
                                        t.k kVar5 = (t.k) a0Var.f26e;
                                        f1 f1Var8 = u.f100a;
                                        z = kVar5 instanceof t.h;
                                        f1Var = u.f100a;
                                        if (!z) {
                                            f1Var = new f1(150, 0, q.y.f7328b);
                                        }
                                        j7.v.o(yVar, null, 0, new z(a0Var, f1Var, null), 3);
                                    }
                                    a0Var.f26e = kVar;
                                }
                            }
                        }
                    }
                    tVar.g(oVar);
                }
                return y6.l.f10897a;
            default:
                return c(((Number) obj).intValue(), eVar);
        }
    }
}
