package x;

import e1.h0;
import e1.i0;

/* JADX INFO: loaded from: classes.dex */
public final class e extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f10511s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ int f10512t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f10513u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(int i9, int i10, i0 i0Var) {
        super(1);
        this.f10511s = i9;
        this.f10513u = i0Var;
        this.f10512t = i10;
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        h0 h0Var = (h0) obj;
        v4.d.m(h0Var, "$this$layout");
        i0 i0Var = (i0) this.f10513u;
        h0.a(h0Var, i0Var, i8.d.X((this.f10511s - i0Var.f4108s) / 2.0f), i8.d.X((this.f10512t - i0Var.f4109t) / 2.0f));
        return y6.l.f10897a;
    }
}
