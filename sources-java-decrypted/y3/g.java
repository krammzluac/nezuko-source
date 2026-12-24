package y3;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class g extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f10761c;

    public /* synthetic */ g(Object obj, int i9, Object obj2) {
        this.f10759a = i9;
        this.f10761c = obj;
        this.f10760b = obj2;
    }

    @Override // y3.q
    public final void b(r rVar) {
        int i9 = this.f10759a;
        Object obj = this.f10760b;
        switch (i9) {
            case 0:
                c0 c0Var = a0.f10744a;
                c0Var.n((View) obj, 1.0f);
                c0Var.getClass();
                rVar.w(this);
                break;
            case 1:
                ((ArrayList) ((o.b) obj).getOrDefault(((t) this.f10761c).f10806t, null)).remove(rVar);
                rVar.w(this);
                break;
            default:
                ((r) obj).z();
                rVar.w(this);
                break;
        }
    }
}
