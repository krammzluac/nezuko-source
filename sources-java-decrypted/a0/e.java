package a0;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.ui.platform.o0;
import c0.e0;
import c0.j1;
import c0.s2;
import r.n1;
import r.o1;

/* JADX INFO: loaded from: classes.dex */
public final class e implements n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f44a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f45b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s2 f46c;

    public e(boolean z, float f9, j1 j1Var) {
        this.f44a = z;
        this.f45b = f9;
        this.f46c = j1Var;
    }

    @Override // r.n1
    public final o1 a(t.l lVar, c0.m mVar) {
        View rVar;
        t tVar;
        v4.d.m(lVar, "interactionSource");
        c0.d0 d0Var = (c0.d0) mVar;
        d0Var.U(988743187);
        v vVar = (v) d0Var.k(x.f102a);
        d0Var.U(-1524341038);
        s2 s2Var = this.f46c;
        long jB = ((s0.r) s2Var.getValue()).f8404a != s0.r.f8402g ? ((s0.r) s2Var.getValue()).f8404a : vVar.b(d0Var);
        d0Var.q(false);
        j1 j1VarC = e0.C(new s0.r(jB), d0Var);
        j1 j1VarC2 = e0.C(vVar.a(d0Var), d0Var);
        boolean z = this.f44a;
        float f9 = this.f45b;
        v4.d.m(j1VarC, "color");
        v4.d.m(j1VarC2, "rippleAlpha");
        d0Var.U(331259447);
        d0Var.U(-1737891121);
        Object objK = d0Var.k(o0.f1059f);
        while (!(objK instanceof ViewGroup)) {
            ViewParent parent = ((View) objK).getParent();
            if (!(parent instanceof View)) {
                throw new IllegalArgumentException(("Couldn't find a valid parent for " + objK + ". Are you overriding LocalView and providing a View that is not attached to the view hierarchy?").toString());
            }
            v4.d.l(parent, "parent");
            objK = parent;
        }
        ViewGroup viewGroup = (ViewGroup) objK;
        d0Var.q(false);
        d0Var.U(1643267286);
        boolean zIsInEditMode = viewGroup.isInEditMode();
        s5.e eVar = c0.l.f2533s;
        if (zIsInEditMode) {
            d0Var.U(511388516);
            boolean zE = d0Var.e(lVar) | d0Var.e(this);
            Object objA = d0Var.A();
            if (zE || objA == eVar) {
                objA = new c(z, f9, j1VarC, j1VarC2);
                d0Var.e0(objA);
            }
            d0Var.q(false);
            tVar = (c) objA;
            d0Var.q(false);
        } else {
            d0Var.q(false);
            int childCount = viewGroup.getChildCount();
            int i9 = 0;
            while (true) {
                if (i9 >= childCount) {
                    rVar = null;
                    break;
                }
                rVar = viewGroup.getChildAt(i9);
                if (rVar instanceof r) {
                    break;
                }
                i9++;
            }
            if (rVar == null) {
                Context context = viewGroup.getContext();
                v4.d.l(context, "view.context");
                rVar = new r(context);
                viewGroup.addView(rVar);
            }
            d0Var.U(1618982084);
            boolean zE2 = d0Var.e(lVar) | d0Var.e(this) | d0Var.e(rVar);
            Object objA2 = d0Var.A();
            if (zE2 || objA2 == eVar) {
                objA2 = new a(z, f9, j1VarC, j1VarC2, (r) rVar);
                d0Var.e0(objA2);
            }
            d0Var.q(false);
            tVar = (a) objA2;
        }
        d0Var.q(false);
        e0.d(tVar, lVar, new g(lVar, tVar, null), d0Var);
        d0Var.q(false);
        return tVar;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f44a == eVar.f44a && w1.d.a(this.f45b, eVar.f45b) && v4.d.c(this.f46c, eVar.f46c);
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int hashCode() {
        return this.f46c.hashCode() + a2.a.i(this.f45b, (this.f44a ? 1231 : 1237) * 31, 31);
    }
}
