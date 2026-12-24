package p;

import android.os.Bundle;
import c0.j1;
import c0.n2;
import c0.s2;
import c0.v0;
import c0.w0;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import java.util.Map;
import java.util.concurrent.CancellationException;
import r.u0;
import s.d1;
import s7.x0;

/* JADX INFO: loaded from: classes.dex */
public final class v extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f6983s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f6984t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f6985u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ Object f6986v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v(Object obj, Object obj2, Object obj3, int i9) {
        super(1);
        this.f6983s = i9;
        this.f6984t = obj;
        this.f6985u = obj2;
        this.f6986v = obj3;
    }

    public final v0 a(w0 w0Var) {
        int i9 = this.f6983s;
        Object obj = this.f6984t;
        Object obj2 = this.f6986v;
        Object obj3 = this.f6985u;
        switch (i9) {
            case 1:
                v4.d.m(w0Var, "$this$DisposableEffect");
                return new r.t((j1) obj, (Map) obj3, (t.m) obj2);
            default:
                v4.d.m(w0Var, "$this$DisposableEffect");
                if (((Boolean) ((n2) ((j1) obj3)).getValue()).booleanValue()) {
                    a2.a.v(obj);
                    ((n2) ((j1) obj2)).a(null);
                }
                return new u0(0, (j1) obj2);
        }
    }

    public final void b(e1.h0 h0Var) {
        q4.a aVar;
        int i9 = this.f6983s;
        Object obj = this.f6986v;
        Object obj2 = this.f6985u;
        Object obj3 = this.f6984t;
        switch (i9) {
            case 4:
                v4.d.m(h0Var, "$this$layout");
                u.c0 c0Var = (u.c0) obj3;
                boolean z = c0Var.f8846v;
                float f9 = c0Var.f8845u;
                float f10 = c0Var.f8844t;
                e1.i0 i0Var = (e1.i0) obj2;
                e1.y yVar = (e1.y) obj;
                if (z) {
                    e1.h0.c(h0Var, i0Var, yVar.g(f10), yVar.g(f9));
                } else {
                    e1.h0.a(h0Var, i0Var, yVar.g(f10), yVar.g(f9));
                }
                break;
            case 5:
                v4.d.m(h0Var, "$this$layout");
                u.e0 e0Var = (u.e0) obj3;
                boolean z8 = e0Var.f8854x;
                float f11 = e0Var.f8851u;
                float f12 = e0Var.f8850t;
                e1.i0 i0Var2 = (e1.i0) obj2;
                e1.y yVar2 = (e1.y) obj;
                if (z8) {
                    e1.h0.c(h0Var, i0Var2, yVar2.g(f12), yVar2.g(f11));
                } else {
                    e1.h0.a(h0Var, i0Var2, yVar2.g(f12), yVar2.g(f11));
                }
                break;
            default:
                v4.d.m(h0Var, "$this$layout");
                u.h0 h0Var2 = (u.h0) obj3;
                androidx.recyclerview.widget.r rVar = (androidx.recyclerview.widget.r) obj2;
                w1.i layoutDirection = ((e1.y) obj).getLayoutDirection();
                h0Var2.getClass();
                v4.d.m(rVar, "measureResult");
                v4.d.m(layoutDirection, "layoutDirection");
                int i10 = rVar.f1882b;
                for (int i11 = i10; i11 < rVar.f1883c; i11++) {
                    e1.i0 i0Var3 = h0Var2.f8873f[i11];
                    v4.d.j(i0Var3);
                    Object objN = ((e1.u) h0Var2.f8872e.get(i11)).n();
                    u.i0 i0Var4 = objN instanceof u.i0 ? (u.i0) objN : null;
                    if (i0Var4 == null || (aVar = i0Var4.f8880c) == null) {
                        aVar = h0Var2.f8871d;
                    }
                    int iA = rVar.f1881a - h0Var2.a(i0Var3);
                    int i12 = h0Var2.f8868a;
                    int iK = aVar.k(iA, i12 == 1 ? w1.i.f9613s : layoutDirection, i0Var3);
                    int[] iArr = rVar.f1884d;
                    if (i12 == 1) {
                        e1.h0.a(h0Var, i0Var3, iArr[i11 - i10], iK);
                    } else {
                        e1.h0.a(h0Var, i0Var3, iK, iArr[i11 - i10]);
                    }
                }
                break;
        }
    }

    public final void c(Throwable th) {
        int i9 = this.f6983s;
        Object obj = this.f6985u;
        Object obj2 = this.f6986v;
        Object obj3 = this.f6984t;
        switch (i9) {
            case 9:
                if (obj3 == u7.e.f9041l) {
                    return;
                }
                i7.c cVar = ((u7.c) obj).f9029t;
                a2.a.v(obj2);
                throw null;
            default:
                c7.j jVar = (c7.j) obj2;
                androidx.fragment.app.q qVarR = s7.z.r((i7.c) obj3, obj, null);
                if (qVarR != null) {
                    s7.z.D(jVar, qVarR);
                    return;
                }
                return;
        }
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        y6.l lVar = y6.l.f10897a;
        int i9 = this.f6983s;
        Object obj2 = this.f6986v;
        Object obj3 = this.f6985u;
        Object obj4 = this.f6984t;
        switch (i9) {
            case 0:
                s0.b0 b0Var = (s0.b0) obj;
                v4.d.m(b0Var, "$this$graphicsLayer");
                b0Var.f8361u = ((Number) ((s2) obj4).getValue()).floatValue();
                s2 s2Var = (s2) obj3;
                b0Var.f8359s = ((Number) s2Var.getValue()).floatValue();
                b0Var.f8360t = ((Number) s2Var.getValue()).floatValue();
                b0Var.E = ((s0.j0) ((s2) obj2).getValue()).f8388a;
                return lVar;
            case 1:
                return a((w0) obj);
            case 2:
                return a((w0) obj);
            case 3:
                float fFloatValue = ((Number) obj).floatValue();
                float f9 = ((s.f) obj4).f8059v ? 1.0f : -1.0f;
                float fA = ((d1) obj3).a(f9 * fFloatValue) * f9;
                if (fA < fFloatValue) {
                    CancellationException cancellationException = new CancellationException("Scroll animation cancelled because scroll was not consumed (" + fA + " < " + fFloatValue + ')');
                    cancellationException.initCause(null);
                    ((x0) obj2).a(cancellationException);
                }
                return lVar;
            case 4:
                b((e1.h0) obj);
                return lVar;
            case 5:
                b((e1.h0) obj);
                return lVar;
            case 6:
                b((e1.h0) obj);
                return lVar;
            case 7:
            default:
                c((Throwable) obj);
                return lVar;
            case NezukoMenu.$stable /* 8 */:
                k3.k kVar = (k3.k) obj;
                v4.d.m(kVar, "backStackEntry");
                k3.w wVar = kVar.f5985t;
                if (!(wVar instanceof k3.w)) {
                    wVar = null;
                }
                if (wVar == null) {
                    return null;
                }
                k3.n0 n0Var = (k3.n0) obj4;
                a2.a.v(obj2);
                Bundle bundle = kVar.f5986u;
                k3.w wVarC = n0Var.c(wVar, bundle, (k3.c0) obj3);
                if (wVarC == null) {
                    return null;
                }
                if (v4.d.c(wVarC, wVar)) {
                    return kVar;
                }
                k3.n nVarB = n0Var.b();
                Bundle bundleD = wVarC.d(bundle);
                k3.a0 a0Var = nVarB.f6016h;
                return v1.s.i(a0Var.f5916a, wVarC, bundleD, a0Var.e(), a0Var.f5930o);
            case 9:
                c((Throwable) obj);
                return lVar;
        }
    }
}
