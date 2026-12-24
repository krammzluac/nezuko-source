package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class qb extends j {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f3112u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f3113v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ h6 f3114w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qb(h6 h6Var, boolean z, boolean z8) {
        super("log");
        this.f3114w = h6Var;
        this.f3112u = z;
        this.f3113v = z8;
    }

    @Override // com.google.android.gms.internal.measurement.j
    public final n c(h.h hVar, List list) {
        int i9;
        z5.E("log", 1, list);
        int size = list.size();
        t tVar = n.f3039c;
        h6 h6Var = this.f3114w;
        if (size == 1) {
            ((y3.z) h6Var.f2920v).r(3, hVar.u((n) list.get(0)).f(), Collections.emptyList(), this.f3112u, this.f3113v);
            return tVar;
        }
        int iB = z5.B(hVar.u((n) list.get(0)).i().doubleValue());
        if (iB == 2) {
            i9 = 4;
        } else if (iB == 3) {
            i9 = 1;
        } else if (iB != 5) {
            i9 = iB != 6 ? 3 : 2;
        } else {
            i9 = 5;
        }
        String strF = hVar.u((n) list.get(1)).f();
        if (list.size() == 2) {
            ((y3.z) h6Var.f2920v).r(i9, strF, Collections.emptyList(), this.f3112u, this.f3113v);
            return tVar;
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 2; i10 < Math.min(list.size(), 5); i10++) {
            arrayList.add(hVar.u((n) list.get(i10)).f());
        }
        ((y3.z) h6Var.f2920v).r(i9, strF, arrayList, this.f3112u, this.f3113v);
        return tVar;
    }
}
