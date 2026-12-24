package q;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class d1 implements c0.v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7155b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7156c;

    public /* synthetic */ d1(Object obj, int i9, Object obj2) {
        this.f7154a = i9;
        this.f7155b = obj;
        this.f7156c = obj2;
    }

    @Override // c0.v0
    public final void a() {
        y0 y0Var;
        int i9 = this.f7154a;
        Object obj = this.f7156c;
        Object obj2 = this.f7155b;
        switch (i9) {
            case 0:
                c1 c1Var = (c1) obj2;
                c1 c1Var2 = (c1) obj;
                c1Var.getClass();
                v4.d.m(c1Var2, "transition");
                c1Var.f7145i.remove(c1Var2);
                break;
            case 1:
                c1 c1Var3 = (c1) obj2;
                w0 w0Var = (w0) obj;
                c1Var3.getClass();
                v4.d.m(w0Var, "deferredAnimation");
                v0 v0Var = (v0) w0Var.f7322c.getValue();
                if (v0Var != null && (y0Var = v0Var.f7316s) != null) {
                    c1Var3.f7144h.remove(y0Var);
                    break;
                }
                break;
            case 2:
                c1 c1Var4 = (c1) obj2;
                y0 y0Var2 = (y0) obj;
                c1Var4.getClass();
                v4.d.m(y0Var2, "animation");
                c1Var4.f7144h.remove(y0Var2);
                break;
            case 3:
                ((v.h) ((v.f) obj2)).f9071a.l((v.i) obj);
                break;
            default:
                ((Context) obj2).getApplicationContext().unregisterComponentCallbacks((androidx.compose.ui.platform.n0) obj);
                break;
        }
    }
}
