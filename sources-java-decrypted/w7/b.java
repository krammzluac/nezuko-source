package w7;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public d[] f10448s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f10449t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f10450u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public z f10451v;

    public final d f() {
        d dVarG;
        z zVar;
        synchronized (this) {
            try {
                d[] dVarArrH = this.f10448s;
                if (dVarArrH == null) {
                    dVarArrH = h();
                    this.f10448s = dVarArrH;
                } else if (this.f10449t >= dVarArrH.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(dVarArrH, dVarArrH.length * 2);
                    v4.d.l(objArrCopyOf, "copyOf(this, newSize)");
                    this.f10448s = (d[]) objArrCopyOf;
                    dVarArrH = (d[]) objArrCopyOf;
                }
                int i9 = this.f10450u;
                do {
                    dVarG = dVarArrH[i9];
                    if (dVarG == null) {
                        dVarG = g();
                        dVarArrH[i9] = dVarG;
                    }
                    i9++;
                    if (i9 >= dVarArrH.length) {
                        i9 = 0;
                    }
                    v4.d.k(dVarG, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                } while (!dVarG.a(this));
                this.f10450u = i9;
                this.f10449t++;
                zVar = this.f10451v;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zVar != null) {
            zVar.x(1);
        }
        return dVarG;
    }

    public abstract d g();

    public abstract d[] h();

    public final void i(d dVar) {
        z zVar;
        int i9;
        c7.e[] eVarArrB;
        synchronized (this) {
            try {
                int i10 = this.f10449t - 1;
                this.f10449t = i10;
                zVar = this.f10451v;
                if (i10 == 0) {
                    this.f10450u = 0;
                }
                v4.d.k(dVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                eVarArrB = dVar.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (c7.e eVar : eVarArrB) {
            if (eVar != null) {
                eVar.resumeWith(y6.l.f10897a);
            }
        }
        if (zVar != null) {
            zVar.x(-1);
        }
    }

    public final z j() {
        z zVar;
        synchronized (this) {
            zVar = this.f10451v;
            if (zVar == null) {
                int i9 = this.f10449t;
                zVar = new z(1, Integer.MAX_VALUE, u7.a.f9017t);
                zVar.b(Integer.valueOf(i9));
                this.f10451v = zVar;
            }
        }
        return zVar;
    }
}
