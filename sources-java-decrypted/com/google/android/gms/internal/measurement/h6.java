package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class h6 extends j {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ int f2919u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Object f2920v;

    public h6(d.e eVar) {
        super("internal.eventLogger");
        this.f2920v = eVar;
    }

    @Override // com.google.android.gms.internal.measurement.j
    public final n c(h.h hVar, List list) {
        Object obj;
        t tVar = n.f3039c;
        int i9 = this.f2919u;
        String str = this.f2963s;
        switch (i9) {
            case 0:
                z5.x(str, 3, list);
                String strF = hVar.u((n) list.get(0)).f();
                long jA = (long) z5.a(hVar.u((n) list.get(1)).i().doubleValue());
                n nVarU = hVar.u((n) list.get(2));
                HashMap mapU = nVarU instanceof m ? z5.u((m) nVarU) : new HashMap();
                d.e eVar = (d.e) this.f2920v;
                eVar.getClass();
                HashMap map = new HashMap();
                for (String str2 : mapU.keySet()) {
                    HashMap map2 = ((c) eVar.f3639t).f2772c;
                    map.put(str2, c.a(map2.containsKey(str2) ? map2.get(str2) : null, mapU.get(str2), str2));
                }
                ((List) eVar.f3641v).add(new c(strF, jA, map));
                return tVar;
            case 1:
                return tVar;
            case 2:
                z5.x(str, 3, list);
                hVar.u((n) list.get(0)).f();
                n nVarU2 = hVar.u((n) list.get(1));
                if (!(nVarU2 instanceof o)) {
                    throw new IllegalArgumentException("Invalid callback type");
                }
                n nVarU3 = hVar.u((n) list.get(2));
                if (!(nVarU3 instanceof m)) {
                    throw new IllegalArgumentException("Invalid callback params");
                }
                m mVar = (m) nVarU3;
                if (!mVar.f3022s.containsKey("type")) {
                    throw new IllegalArgumentException("Undefined rule type");
                }
                String strF2 = mVar.b("type").f();
                int iB = mVar.f3022s.containsKey("priority") ? z5.B(mVar.b("priority").i().doubleValue()) : 1000;
                g4.b bVar = (g4.b) this.f2920v;
                o oVar = (o) nVarU2;
                bVar.getClass();
                if ("create".equals(strF2)) {
                    obj = bVar.f4641u;
                } else {
                    if (!"edit".equals(strF2)) {
                        throw new IllegalStateException("Unknown callback type: " + strF2);
                    }
                    obj = bVar.f4640t;
                }
                TreeMap treeMap = (TreeMap) obj;
                if (treeMap.containsKey(Integer.valueOf(iB))) {
                    iB = ((Integer) treeMap.lastKey()).intValue() + 1;
                }
                treeMap.put(Integer.valueOf(iB), oVar);
                return tVar;
            default:
                try {
                    return z5.p(((Callable) this.f2920v).call());
                } catch (Exception unused) {
                    return tVar;
                }
        }
    }

    public h6(g4.b bVar) {
        super("internal.registerCallback");
        this.f2920v = bVar;
    }

    public h6(w4.f5 f5Var) {
        super("internal.appMetadata");
        this.f2920v = f5Var;
    }

    public h6(y3.z zVar) {
        super("internal.logger");
        this.f2920v = zVar;
        HashMap map = this.f2964t;
        map.put("log", new qb(this, false, true));
        map.put("silent", new b("silent", 1));
        ((j) map.get("silent")).n("log", new qb(this, true, true));
        map.put("unmonitored", new b("unmonitored", 2));
        ((j) map.get("unmonitored")).n("log", new qb(this, false, false));
    }
}
