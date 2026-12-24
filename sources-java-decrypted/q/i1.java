package q;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i1 implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7206a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f7207b;

    public i1(float f9, float f10) {
        this.f7207b = new c0(f9, f10, 0.01f);
    }

    public final a0 a(int i9) {
        Object obj = this.f7207b;
        int i10 = this.f7206a;
        switch (i10) {
            case 0:
                switch (i10) {
                    case 0:
                        return (c0) ((List) obj).get(i9);
                    default:
                        return (c0) obj;
                }
            case 1:
                switch (i10) {
                    case 0:
                        return (c0) ((List) obj).get(i9);
                    default:
                        return (c0) obj;
                }
            default:
                return (a0) obj;
        }
    }

    public i1(float f9, float f10, q qVar) {
        o7.e eVarV0 = v4.d.v0(0, qVar.b());
        ArrayList arrayList = new ArrayList(r7.e.y0(eVarV0));
        Iterator it = eVarV0.iterator();
        while (((o7.d) it).f6874u) {
            arrayList.add(new c0(f9, f10, qVar.a(((o7.d) it).b())));
        }
        this.f7207b = arrayList;
    }

    public i1(a0 a0Var) {
        this.f7207b = a0Var;
    }
}
