package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class rb extends j {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final b1.s f3132u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final HashMap f3133v;

    public rb(b1.s sVar) {
        super("require");
        this.f3133v = new HashMap();
        this.f3132u = sVar;
    }

    @Override // com.google.android.gms.internal.measurement.j
    public final n c(h.h hVar, List list) {
        n nVar;
        z5.x("require", 1, list);
        String strF = hVar.u((n) list.get(0)).f();
        HashMap map = this.f3133v;
        if (map.containsKey(strF)) {
            return (n) map.get(strF);
        }
        b1.s sVar = this.f3132u;
        if (sVar.f2229a.containsKey(strF)) {
            try {
                nVar = (n) ((Callable) sVar.f2229a.get(strF)).call();
            } catch (Exception unused) {
                throw new IllegalStateException("Failed to create API implementation: " + strF);
            }
        } else {
            nVar = n.f3039c;
        }
        if (nVar instanceof j) {
            map.put(strF, (j) nVar);
        }
        return nVar;
    }
}
