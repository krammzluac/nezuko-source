package c0;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class p1 extends j7.i implements i7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f2581s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f2582t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p1(int i9, Object obj) {
        super(0);
        this.f2581s = i9;
        this.f2582t = obj;
    }

    @Override // i7.a
    public final Object invoke() {
        s7.g gVarV;
        switch (this.f2581s) {
            case 0:
                HashMap map = new HashMap();
                q1 q1Var = (q1) this.f2582t;
                int size = q1Var.f2590a.size();
                for (int i9 = 0; i9 < size; i9++) {
                    d1 d1Var = (d1) q1Var.f2590a.get(i9);
                    Object obj = d1Var.f2455b;
                    int i10 = d1Var.f2454a;
                    Object c1Var = obj != null ? new c1(Integer.valueOf(i10), d1Var.f2455b) : Integer.valueOf(i10);
                    Object linkedHashSet = map.get(c1Var);
                    if (linkedHashSet == null) {
                        linkedHashSet = new LinkedHashSet();
                        map.put(c1Var, linkedHashSet);
                    }
                    ((LinkedHashSet) linkedHashSet).add(d1Var);
                }
                return map;
            default:
                b2 b2Var = (b2) this.f2582t;
                synchronized (b2Var.f2404b) {
                    gVarV = b2Var.v();
                    if (((v1) b2Var.f2417o.getValue()).compareTo(v1.f2639t) <= 0) {
                        Throwable th = b2Var.f2406d;
                        CancellationException cancellationException = new CancellationException("Recomposer shutdown; frame clock awaiter will never resume");
                        cancellationException.initCause(th);
                        throw cancellationException;
                    }
                }
                if (gVarV != null) {
                    gVarV.resumeWith(y6.l.f10897a);
                }
                return y6.l.f10897a;
        }
    }
}
