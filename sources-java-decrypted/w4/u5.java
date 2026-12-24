package w4;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class u5 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f10211c;

    public /* synthetic */ u5(Object obj, int i9, Object obj2) {
        this.f10209a = i9;
        this.f10211c = obj2;
        this.f10210b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i9 = this.f10209a;
        Object obj = this.f10211c;
        Object obj2 = this.f10210b;
        switch (i9) {
            case 0:
                q5 q5Var = (q5) obj2;
                q5Var.f10110a.W();
                return new k(q5Var.f10110a.d(((u7) obj).f10216s));
            case 1:
                q5 q5Var2 = (q5) obj2;
                q5Var2.f10110a.W();
                l lVar = q5Var2.f10110a.f10383c;
                y7.w(lVar);
                return lVar.j0((String) obj);
            default:
                y7 y7Var = (y7) obj2;
                u7 u7Var = (u7) obj;
                String str = u7Var.f10216s;
                q4.a.v(str);
                a6 a6VarF = y7Var.F(str);
                z5 z5Var = z5.ANALYTICS_STORAGE;
                if (a6VarF.i(z5Var) && a6.f(100, u7Var.N).i(z5Var)) {
                    return y7Var.k(u7Var).e();
                }
                y7Var.e().f10090n.d("Analytics storage consent denied. Returning null app instance id");
                return null;
        }
    }
}
