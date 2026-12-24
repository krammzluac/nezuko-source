package p;

import java.util.ListIterator;
import q.c1;
import q.y0;

/* JADX INFO: loaded from: classes.dex */
public final class e extends j7.i implements i7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f6901s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ c1 f6902t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(c1 c1Var, int i9) {
        super(0);
        this.f6901s = i9;
        this.f6902t = c1Var;
    }

    @Override // i7.a
    public final Object invoke() {
        int i9 = this.f6901s;
        c1 c1Var = this.f6902t;
        switch (i9) {
            case 0:
                Object objB = c1Var.b();
                t tVar = t.f6974t;
                return Boolean.valueOf(objB == tVar || c1Var.f7139c.getValue() == tVar);
            default:
                ListIterator listIterator = c1Var.f7144h.listIterator();
                long jMax = 0;
                while (true) {
                    l0.a0 a0Var = (l0.a0) listIterator;
                    if (a0Var.hasNext()) {
                        jMax = Math.max(jMax, ((y0) a0Var.next()).a().f7313h);
                    } else {
                        ListIterator listIterator2 = c1Var.f7145i.listIterator();
                        while (true) {
                            l0.a0 a0Var2 = (l0.a0) listIterator2;
                            if (!a0Var2.hasNext()) {
                                return Long.valueOf(jMax);
                            }
                            jMax = Math.max(jMax, ((Number) ((c1) a0Var2.next()).f7148l.getValue()).longValue());
                        }
                    }
                }
                break;
        }
    }
}
