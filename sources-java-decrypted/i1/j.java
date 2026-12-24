package i1;

import g1.i0;
import g1.q1;

/* JADX INFO: loaded from: classes.dex */
public final class j extends j7.i implements i7.c {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final j f5177t = new j(0);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final j f5178u = new j(1);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f5179s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(int i9) {
        super(1);
        this.f5179s = i9;
    }

    public final Boolean a(i0 i0Var) {
        f fVarI;
        boolean z = false;
        switch (this.f5179s) {
            case 0:
                v4.d.m(i0Var, "it");
                q1 q1VarJ = s4.h.J(i0Var);
                if (q1VarJ != null && (fVarI = g1.h.i(q1VarJ)) != null && fVarI.f5173t) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                v4.d.m(i0Var, "it");
                return Boolean.valueOf(s4.h.J(i0Var) != null);
        }
    }

    @Override // i7.c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.f5179s) {
            case 0:
                break;
        }
        return a((i0) obj);
    }
}
