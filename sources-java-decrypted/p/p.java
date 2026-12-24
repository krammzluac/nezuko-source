package p;

import c0.w0;
import q.c1;
import q.e1;

/* JADX INFO: loaded from: classes.dex */
public final class p extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f6961s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ c1 f6962t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(c1 c1Var, int i9) {
        super(1);
        this.f6961s = i9;
        this.f6962t = c1Var;
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        c1 c1Var = this.f6962t;
        int i9 = this.f6961s;
        switch (i9) {
            case 0:
                return Boolean.valueOf(!v4.d.c(obj, c1Var.f7139c.getValue()));
            case 1:
                w0 w0Var = (w0) obj;
                switch (i9) {
                    case 1:
                        v4.d.m(w0Var, "$this$DisposableEffect");
                        return new e1(c1Var, 0);
                    default:
                        v4.d.m(w0Var, "$this$DisposableEffect");
                        return new e1(c1Var, 1);
                }
            default:
                w0 w0Var2 = (w0) obj;
                switch (i9) {
                    case 1:
                        v4.d.m(w0Var2, "$this$DisposableEffect");
                        return new e1(c1Var, 0);
                    default:
                        v4.d.m(w0Var2, "$this$DisposableEffect");
                        return new e1(c1Var, 1);
                }
        }
    }
}
