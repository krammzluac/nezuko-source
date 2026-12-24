package c0;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class y1 extends j7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f2667s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f2668t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y1(int i9, Object obj) {
        super(2);
        this.f2667s = i9;
        this.f2668t = obj;
    }

    public final void a(Set set, l0.i iVar) {
        s7.g gVarV;
        switch (this.f2667s) {
            case 0:
                v4.d.m(set, "changed");
                v4.d.m(iVar, "<anonymous parameter 1>");
                b2 b2Var = (b2) this.f2668t;
                synchronized (b2Var.f2404b) {
                    if (((v1) b2Var.f2417o.getValue()).compareTo(v1.f2642w) >= 0) {
                        b2Var.f2408f.addAll(set);
                        gVarV = b2Var.v();
                    } else {
                        gVarV = null;
                    }
                    break;
                }
                if (gVarV != null) {
                    gVarV.resumeWith(y6.l.f10897a);
                    return;
                }
                return;
            default:
                v4.d.m(set, "changed");
                v4.d.m(iVar, "<anonymous parameter 1>");
                ((u7.g) this.f2668t).k(set);
                return;
        }
    }

    @Override // i7.e
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        y6.l lVar = y6.l.f10897a;
        switch (this.f2667s) {
            case 0:
                a((Set) obj, (l0.i) obj2);
                break;
            default:
                a((Set) obj, (l0.i) obj2);
                break;
        }
        return lVar;
    }
}
