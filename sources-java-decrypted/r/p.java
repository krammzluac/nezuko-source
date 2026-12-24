package r;

import android.graphics.Typeface;
import c0.n2;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import s.y2;

/* JADX INFO: loaded from: classes.dex */
public final class p extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f7682s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f7683t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f7684u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(Object obj, int i9, Object obj2) {
        super(1);
        this.f7682s = i9;
        this.f7684u = obj;
        this.f7683t = obj2;
    }

    private final void e() {
        c0.g gVar = (c0.g) this.f7684u;
        Object obj = gVar.f2480t;
        j7.s sVar = (j7.s) this.f7683t;
        synchronized (obj) {
            List list = gVar.f2482v;
            Object obj2 = sVar.f5715s;
            if (obj2 == null) {
                v4.d.q0("awaiter");
                throw null;
            }
            list.remove((c0.f) obj2);
        }
    }

    private final void f() {
        c0.e1 e1Var = (c0.e1) this.f7684u;
        Object obj = e1Var.f2468c;
        s7.g gVar = (s7.g) this.f7683t;
        synchronized (obj) {
            ((List) e1Var.f2469d).remove(gVar);
        }
    }

    public final void a(e1.h0 h0Var) {
        int i9 = this.f7682s;
        Object obj = this.f7683t;
        Object obj2 = this.f7684u;
        switch (i9) {
            case 14:
                v4.d.m(h0Var, "$this$layout");
                e1.h0.e(h0Var, (e1.i0) obj2, 0, 0, ((s0.m) obj).C, 4);
                break;
            default:
                v4.d.m(h0Var, "$this$layout");
                e1.h0.e(h0Var, (e1.i0) obj2, 0, 0, ((s0.f0) obj).S, 4);
                break;
        }
    }

    public final void b(g1.k0 k0Var) {
        int i9 = this.f7682s;
        Object obj = this.f7684u;
        switch (i9) {
            case 0:
                v4.d.m(k0Var, "$this$onDrawWithContent");
                k0Var.b();
                a2.a.v(obj);
                throw null;
            default:
                v4.d.m(k0Var, "$this$onDrawWithContent");
                k0Var.b();
                u0.f.c(k0Var, (s0.x) obj, (s0.n) this.f7683t, 0.0f, null, 60);
                return;
        }
    }

    public final void c(i1.r rVar) {
        int i9 = this.f7682s;
        Object obj = this.f7683t;
        Object obj2 = this.f7684u;
        switch (i9) {
            case 2:
                v4.d.m(rVar, "$this$semantics");
                c0.j1 j1Var = (c0.j1) obj2;
                boolean zBooleanValue = ((Boolean) ((n2) j1Var).getValue()).booleanValue();
                p7.e[] eVarArr = i1.p.f5220a;
                i1.n.f5205k.a(rVar, i1.p.f5220a[4], Boolean.valueOf(zBooleanValue));
                i1.f fVar = (i1.f) rVar;
                fVar.f(i1.e.f5166n, new i1.a(null, new x((q0.l) obj, j1Var)));
                break;
            default:
                v4.d.m(rVar, "$this$semantics");
                k1.c cVar = (k1.c) obj2;
                p7.e[] eVarArr2 = i1.p.f5220a;
                v4.d.m(cVar, "value");
                i1.f fVar2 = (i1.f) rVar;
                fVar2.f(i1.n.f5212r, v4.d.T(cVar));
                fVar2.f(i1.e.f5153a, new i1.a(null, new x.h((x.i) obj, 1)));
                break;
        }
    }

    public final void d(Throwable th) {
        Throwable th2 = null;
        switch (this.f7682s) {
            case 4:
                ((s.b) this.f7684u).f8016a.l((s.c) this.f7683t);
                return;
            case 10:
                e();
                return;
            case 11:
                f();
                return;
            case 12:
                c0.b2 b2Var = (c0.b2) this.f7684u;
                Object obj = b2Var.f2404b;
                Throwable th3 = (Throwable) this.f7683t;
                synchronized (obj) {
                    if (th3 != null) {
                        if (th != null) {
                            try {
                                if (!(true ^ (th instanceof CancellationException))) {
                                    th = null;
                                }
                                if (th != null) {
                                    i8.d.b(th3, th);
                                }
                            } catch (Throwable th4) {
                                throw th4;
                            }
                        }
                        th2 = th3;
                    }
                    b2Var.f2406d = th2;
                    b2Var.f2417o.k(c0.v1.f2638s);
                }
                return;
            case 22:
                Object obj2 = this.f7684u;
                if (th == null) {
                    x1.i iVar = (x1.i) obj2;
                    Object objG = ((s7.c0) this.f7683t).g();
                    iVar.f10571d = true;
                    x1.k kVar = iVar.f10569b;
                    if (kVar == null || !kVar.f10573t.i(objG)) {
                        return;
                    }
                    iVar.f10568a = null;
                    iVar.f10569b = null;
                    iVar.f10570c = null;
                    return;
                }
                if (th instanceof CancellationException) {
                    x1.i iVar2 = (x1.i) obj2;
                    iVar2.f10571d = true;
                    x1.k kVar2 = iVar2.f10569b;
                    if (kVar2 == null || !kVar2.f10573t.cancel(true)) {
                        return;
                    }
                    iVar2.f10568a = null;
                    iVar2.f10569b = null;
                    iVar2.f10570c = null;
                    return;
                }
                x1.i iVar3 = (x1.i) obj2;
                iVar3.f10571d = true;
                x1.k kVar3 = iVar3.f10569b;
                if (kVar3 == null || !kVar3.f10573t.j(th)) {
                    return;
                }
                iVar3.f10568a = null;
                iVar3.f10569b = null;
                iVar3.f10570c = null;
                return;
            case 23:
                ((t7.c) this.f7684u).f8833u.removeCallbacks((Runnable) this.f7683t);
                return;
            default:
                ((z7.d) this.f7684u).e(this.f7683t);
                return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x020b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:103:0x020c  */
    /* JADX WARN: Code duplicated, block: B:91:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:93:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:97:0x01f5  */
    @Override // i7.c
    public final Object invoke(Object obj) {
        Object objJ;
        String strConcat;
        String str;
        Typeface typefaceK;
        Object next;
        Object rVar = null;
        switch (this.f7682s) {
            case 0:
                b((g1.k0) obj);
                return y6.l.f10897a;
            case 1:
                b((g1.k0) obj);
                return y6.l.f10897a;
            case 2:
                c((i1.r) obj);
                return y6.l.f10897a;
            case 3:
            case 9:
            case 16:
            case 17:
            case 18:
            default:
                d((Throwable) obj);
                return y6.l.f10897a;
            case 4:
                d((Throwable) obj);
                return y6.l.f10897a;
            case 5:
                long jG = ((r0.c) obj).f7787a;
                s.x1 x1Var = (s.x1) this.f7684u;
                s.d1 d1Var = (s.d1) this.f7683t;
                if (x1Var.f8311b) {
                    jG = r0.c.g(-1.0f, jG);
                }
                long jA = x1Var.a(d1Var, jG, 2);
                if (x1Var.f8311b) {
                    jA = r0.c.g(-1.0f, jA);
                }
                return new r0.c(jA);
            case 6:
                ((Number) obj).longValue();
                y2 y2Var = (y2) this.f7684u;
                float f9 = y2Var.f8341d;
                y2Var.f8341d = 0.0f;
                ((i7.c) this.f7683t).invoke(Float.valueOf(f9));
                return y6.l.f10897a;
            case 7:
                v4.d.m((c0.w0) obj, "$this$DisposableEffect");
                v.f fVar = (v.f) this.f7684u;
                d0.h hVar = ((v.h) fVar).f9071a;
                v.i iVar = (v.i) this.f7683t;
                hVar.b(iVar);
                return new q.d1(fVar, 3, iVar);
            case NezukoMenu.$stable /* 8 */:
                c((i1.r) obj);
                return y6.l.f10897a;
            case 10:
                d((Throwable) obj);
                return y6.l.f10897a;
            case 11:
                d((Throwable) obj);
                return y6.l.f10897a;
            case 12:
                d((Throwable) obj);
                return y6.l.f10897a;
            case 13:
                v4.d.m(obj, "value");
                ((c0.j0) ((c0.n0) this.f7684u)).w(obj);
                d0.c cVar = (d0.c) this.f7683t;
                if (cVar != null) {
                    cVar.add(obj);
                }
                return y6.l.f10897a;
            case 14:
                a((e1.h0) obj);
                return y6.l.f10897a;
            case 15:
                a((e1.h0) obj);
                return y6.l.f10897a;
            case 19:
                v4.d.m((i7.c) obj, "onAsyncCompletion");
                p1.f fVar2 = (p1.f) this.f7684u;
                p1.i iVar2 = fVar2.f7022d;
                p1.q qVar = (p1.q) this.f7683t;
                j6.d dVar = fVar2.f7019a;
                p.d0 d0Var = fVar2.f7024f;
                iVar2.getClass();
                v4.d.m(qVar, "typefaceRequest");
                v4.d.m(dVar, "platformFontLoader");
                v4.d.m(d0Var, "createDefaultTypeface");
                p1.f fVar3 = (p1.f) this.f7684u;
                d.g0 g0Var = fVar3.f7023e;
                p1.q qVar2 = (p1.q) this.f7683t;
                j6.d dVar2 = fVar3.f7019a;
                p.d0 d0Var2 = fVar3.f7024f;
                g0Var.getClass();
                v4.d.m(qVar2, "typefaceRequest");
                v4.d.m(dVar2, "platformFontLoader");
                v4.d.m(d0Var2, "createDefaultTypeface");
                int i9 = qVar2.f7040c;
                p1.l lVar = qVar2.f7039b;
                p1.e eVar = qVar2.f7038a;
                if (eVar != null && !(eVar instanceof p1.b)) {
                    if (eVar instanceof p1.m) {
                        p1.m mVar = (p1.m) eVar;
                        switch (((androidx.fragment.app.n0) ((p1.o) g0Var.f3661t)).f1419s) {
                            case 0:
                                v4.d.m(lVar, "fontWeight");
                                objJ = androidx.fragment.app.n0.j(mVar.f7036c, lVar, i9);
                                break;
                            default:
                                v4.d.m(lVar, "fontWeight");
                                String str2 = mVar.f7036c;
                                v4.d.m(str2, "name");
                                int i10 = lVar.f7035s / 100;
                                if (i10 >= 0 && i10 < 2) {
                                    str = "-thin";
                                } else if (2 > i10 || i10 >= 4) {
                                    if (i10 != 4) {
                                        if (i10 != 5) {
                                            if ((6 > i10 || i10 >= 8) && 8 <= i10 && i10 < 11) {
                                                str = "-black";
                                            }
                                            if (strConcat.length() != 0) {
                                                typefaceK = androidx.fragment.app.n0.k(strConcat, lVar, i9);
                                                if (!v4.d.c(typefaceK, Typeface.create(Typeface.DEFAULT, a6.b.t(lVar, i9))) && !v4.d.c(typefaceK, androidx.fragment.app.n0.k(null, lVar, i9))) {
                                                    rVar = typefaceK;
                                                }
                                            }
                                            if (rVar == null) {
                                                rVar = androidx.fragment.app.n0.k(str2, lVar, i9);
                                            }
                                            objJ = rVar;
                                        } else {
                                            str = "-medium";
                                        }
                                    }
                                    strConcat = str2;
                                    if (strConcat.length() != 0) {
                                        typefaceK = androidx.fragment.app.n0.k(strConcat, lVar, i9);
                                        if (!v4.d.c(typefaceK, Typeface.create(Typeface.DEFAULT, a6.b.t(lVar, i9)))) {
                                            rVar = typefaceK;
                                        }
                                    }
                                    if (rVar == null) {
                                        rVar = androidx.fragment.app.n0.k(str2, lVar, i9);
                                    }
                                    objJ = rVar;
                                } else {
                                    str = "-light";
                                }
                                strConcat = str2.concat(str);
                                if (strConcat.length() != 0) {
                                    typefaceK = androidx.fragment.app.n0.k(strConcat, lVar, i9);
                                    if (!v4.d.c(typefaceK, Typeface.create(Typeface.DEFAULT, a6.b.t(lVar, i9)))) {
                                        rVar = typefaceK;
                                    }
                                }
                                if (rVar == null) {
                                    rVar = androidx.fragment.app.n0.k(str2, lVar, i9);
                                }
                                objJ = rVar;
                                break;
                        }
                    }
                    if (rVar != null) {
                        return rVar;
                    }
                    throw new IllegalStateException("Could not load font");
                }
                switch (((androidx.fragment.app.n0) ((p1.o) g0Var.f3661t)).f1419s) {
                    case 0:
                        v4.d.m(lVar, "fontWeight");
                        objJ = androidx.fragment.app.n0.j(null, lVar, i9);
                        break;
                    default:
                        v4.d.m(lVar, "fontWeight");
                        objJ = androidx.fragment.app.n0.k(null, lVar, i9);
                        break;
                }
                rVar = new p1.r(objJ, true);
                if (rVar != null) {
                    return rVar;
                }
                throw new IllegalStateException("Could not load font");
            case 20:
                p1.s sVar = (p1.s) obj;
                v4.d.m(sVar, "finalResult");
                g4.b bVar = (g4.b) this.f7684u;
                j6.d dVar3 = (j6.d) bVar.f4640t;
                p1.q qVar3 = (p1.q) this.f7683t;
                synchronized (dVar3) {
                    try {
                        if (((p1.r) sVar).f7044t) {
                            ((o1.b) bVar.f4641u).b(qVar3, sVar);
                        } else {
                            ((o1.b) bVar.f4641u).c(qVar3);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return y6.l.f10897a;
            case 21:
                k3.d0 d0Var3 = (k3.d0) obj;
                v4.d.m(d0Var3, "$this$navOptions");
                k3.b bVar2 = k3.b.f5943v;
                k3.d dVar4 = new k3.d();
                dVar4.f5962a = -1;
                dVar4.f5963b = -1;
                bVar2.invoke(dVar4);
                int i11 = dVar4.f5962a;
                androidx.recyclerview.widget.l0 l0Var = d0Var3.f5964a;
                l0Var.f1802a = i11;
                l0Var.f1803b = dVar4.f5963b;
                l0Var.f1804c = -1;
                l0Var.f1805d = -1;
                k3.w wVar = (k3.w) this.f7684u;
                if (wVar instanceof k3.y) {
                    int i12 = k3.w.B;
                    v4.d.m(wVar, "<this>");
                    q7.g<k3.w> gVarY = q7.j.y(wVar, k3.b.z);
                    k3.a0 a0Var = (k3.a0) this.f7683t;
                    for (k3.w wVar2 : gVarY) {
                        k3.k kVar = (k3.k) a0Var.f5922g.p();
                        k3.w wVar3 = kVar != null ? kVar.f5985t : null;
                        if (v4.d.c(wVar2, wVar3 != null ? wVar3.f6062t : null)) {
                        }
                    }
                    int i13 = k3.y.G;
                    k3.y yVar = a0Var.f5918c;
                    if (yVar == null) {
                        throw new IllegalStateException("You must call setGraph() before calling getGraph()".toString());
                    }
                    Iterator it = q7.j.y(yVar.o(yVar.D, true), k3.b.A).iterator();
                    if (!it.hasNext()) {
                        throw new NoSuchElementException("Sequence is empty.");
                    }
                    do {
                        next = it.next();
                    } while (it.hasNext());
                    int i14 = ((k3.w) next).z;
                    k3.b bVar3 = k3.b.f5944w;
                    d0Var3.f5966c = i14;
                    k3.p0 p0Var = new k3.p0();
                    bVar3.invoke(p0Var);
                    d0Var3.f5967d = p0Var.f6028a;
                }
                return y6.l.f10897a;
            case 22:
                d((Throwable) obj);
                return y6.l.f10897a;
            case 23:
                d((Throwable) obj);
                return y6.l.f10897a;
        }
    }
}
