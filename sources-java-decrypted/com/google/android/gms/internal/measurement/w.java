package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h.h f3190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h.h f3191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d.e f3192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g4.b f3193d;

    public w() {
        h.h hVar = new h.h(6);
        this.f3190a = hVar;
        this.f3191b = ((h.h) hVar.f4734b).x();
        this.f3192c = new d.e(12);
        this.f3193d = new g4.b(9);
        ((b1.s) hVar.f4736d).f2229a.put("internal.registerCallback", new a(0, this));
        ((b1.s) hVar.f4736d).f2229a.put("internal.eventLogger", new a(1, this));
    }

    public final void a(c4 c4Var) throws j0 {
        j jVar;
        h.h hVar = this.f3190a;
        try {
            this.f3191b = ((h.h) hVar.f4734b).x();
            if (hVar.v(this.f3191b, (d4[]) c4Var.t().toArray(new d4[0])) instanceof h) {
                throw new IllegalStateException("Program loading failed");
            }
            for (b4 b4Var : c4Var.r().u()) {
                k6 k6VarT = b4Var.t();
                String strS = b4Var.s();
                Iterator it = k6VarT.iterator();
                while (it.hasNext()) {
                    n nVarV = hVar.v(this.f3191b, (d4) it.next());
                    if (!(nVarV instanceof m)) {
                        throw new IllegalArgumentException("Invalid rule definition");
                    }
                    h.h hVar2 = this.f3191b;
                    if (hVar2.A(strS)) {
                        n nVarW = hVar2.w(strS);
                        if (!(nVarW instanceof j)) {
                            throw new IllegalStateException("Invalid function name: " + strS);
                        }
                        jVar = (j) nVarW;
                    } else {
                        jVar = null;
                    }
                    if (jVar == null) {
                        throw new IllegalStateException("Rule function is undefined: " + strS);
                    }
                    jVar.c(this.f3191b, Collections.singletonList(nVarV));
                }
            }
        } catch (Throwable th) {
            throw new j0(th);
        }
    }

    public final boolean b(c cVar) throws j0 {
        d.e eVar = this.f3192c;
        try {
            eVar.f3639t = cVar;
            eVar.f3640u = (c) cVar.clone();
            ((List) eVar.f3641v).clear();
            ((h.h) this.f3190a.f4735c).B("runtime.counter", new g(Double.valueOf(0.0d)));
            this.f3193d.D(this.f3191b.x(), eVar);
            d.e eVar2 = this.f3192c;
            return (((c) eVar2.f3640u).equals((c) eVar2.f3639t) ^ true) || (((List) this.f3192c.f3641v).isEmpty() ^ true);
        } catch (Throwable th) {
            throw new j0(th);
        }
    }
}
