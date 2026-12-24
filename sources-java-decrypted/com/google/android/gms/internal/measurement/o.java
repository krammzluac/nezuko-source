package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class o extends j {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ArrayList f3063u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ArrayList f3064v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final h.h f3065w;

    public o(o oVar) {
        super(oVar.f2963s);
        ArrayList arrayList = new ArrayList(oVar.f3063u.size());
        this.f3063u = arrayList;
        arrayList.addAll(oVar.f3063u);
        ArrayList arrayList2 = new ArrayList(oVar.f3064v.size());
        this.f3064v = arrayList2;
        arrayList2.addAll(oVar.f3064v);
        this.f3065w = oVar.f3065w;
    }

    @Override // com.google.android.gms.internal.measurement.j
    public final n c(h.h hVar, List list) {
        t tVar;
        h.h hVarX = this.f3065w.x();
        int i9 = 0;
        while (true) {
            ArrayList arrayList = this.f3063u;
            int size = arrayList.size();
            tVar = n.f3039c;
            if (i9 >= size) {
                break;
            }
            int size2 = list.size();
            String str = (String) arrayList.get(i9);
            if (i9 < size2) {
                hVarX.z(str, hVar.u((n) list.get(i9)));
            } else {
                hVarX.z(str, tVar);
            }
            i9++;
        }
        for (n nVar : this.f3064v) {
            n nVarU = hVarX.u(nVar);
            if (nVarU instanceof q) {
                nVarU = hVarX.u(nVar);
            }
            if (nVarU instanceof h) {
                return ((h) nVarU).f2907s;
            }
        }
        return tVar;
    }

    @Override // com.google.android.gms.internal.measurement.j, com.google.android.gms.internal.measurement.n
    public final n h() {
        return new o(this);
    }

    public o(String str, ArrayList arrayList, List list, h.h hVar) {
        super(str);
        this.f3063u = new ArrayList();
        this.f3065w = hVar;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.f3063u.add(((n) it.next()).f());
            }
        }
        this.f3064v = new ArrayList(list);
    }
}
