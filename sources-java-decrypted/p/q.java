package p;

import c0.s2;
import c0.w0;
import q.g1;
import r.u0;

/* JADX INFO: loaded from: classes.dex */
public final class q extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f6963s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ s2 f6964t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(s2 s2Var, int i9) {
        super(1);
        this.f6963s = i9;
        this.f6964t = s2Var;
    }

    public final void a(s0.b0 b0Var) {
        int i9 = this.f6963s;
        s2 s2Var = this.f6964t;
        switch (i9) {
            case 0:
                v4.d.m(b0Var, "$this$graphicsLayer");
                b0Var.f8361u = ((Number) s2Var.getValue()).floatValue();
                break;
            default:
                v4.d.m(b0Var, "$this$graphicsLayer");
                g1 g1Var = y.f6995a;
                b0Var.f8361u = ((Number) s2Var.getValue()).floatValue();
                break;
        }
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        y6.l lVar = y6.l.f10897a;
        switch (this.f6963s) {
            case 0:
                a((s0.b0) obj);
                return lVar;
            case 1:
                a((s0.b0) obj);
                return lVar;
            default:
                v4.d.m((w0) obj, "$this$DisposableEffect");
                return new u0(2, this.f6964t);
        }
    }
}
