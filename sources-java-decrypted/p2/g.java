package p2;

import android.content.Context;
import com.google.android.gms.internal.measurement.q0;
import w4.g8;
import w4.j5;
import w4.m4;
import w4.o5;
import w4.p4;
import w4.x4;
import w4.x5;

/* JADX INFO: loaded from: classes.dex */
public abstract class g implements x5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f7062a;

    public /* synthetic */ g(Object obj) {
        this.f7062a = obj;
    }

    @Override // w4.x5
    public final q0 a() {
        return ((o5) this.f7062a).f10046f;
    }

    @Override // w4.x5
    public final Context b() {
        return ((o5) this.f7062a).f10041a;
    }

    public abstract boolean d();

    @Override // w4.x5
    public final p4 e() {
        p4 p4Var = ((o5) this.f7062a).f10049i;
        o5.i(p4Var);
        return p4Var;
    }

    @Override // w4.x5
    public final j5 f() {
        j5 j5Var = ((o5) this.f7062a).f10050j;
        o5.i(j5Var);
        return j5Var;
    }

    @Override // w4.x5
    public final p4.a g() {
        return ((o5) this.f7062a).f10054n;
    }

    public abstract float h(Object obj);

    public final boolean i(CharSequence charSequence, int i9) {
        if (charSequence == null || i9 < 0 || charSequence.length() - i9 < 0) {
            throw new IllegalArgumentException();
        }
        f fVar = (f) this.f7062a;
        if (fVar == null) {
            return d();
        }
        int iA = fVar.a(charSequence, i9);
        if (iA == 0) {
            return true;
        }
        if (iA != 1) {
            return d();
        }
        return false;
    }

    public abstract void j(float f9, Object obj);

    public final w4.f k() {
        return ((o5) this.f7062a).f10047g;
    }

    public final m4 l() {
        return ((o5) this.f7062a).f10053m;
    }

    public final x4 m() {
        x4 x4Var = ((o5) this.f7062a).f10048h;
        o5.h(x4Var);
        return x4Var;
    }

    public final g8 n() {
        g8 g8Var = ((o5) this.f7062a).f10052l;
        o5.h(g8Var);
        return g8Var;
    }

    public void o() {
        j5 j5Var = ((o5) this.f7062a).f10050j;
        o5.i(j5Var);
        j5Var.o();
    }

    public g(o5 o5Var) {
        q4.a.v(o5Var);
        this.f7062a = o5Var;
    }
}
