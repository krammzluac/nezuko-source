package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class o7 extends j {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ int f3078u = 1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final g4.b f3079v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o7(g4.b bVar) {
        super("getValue");
        this.f3079v = bVar;
    }

    @Override // com.google.android.gms.internal.measurement.j
    public final n c(h.h hVar, List list) {
        switch (this.f3078u) {
            case 0:
                return n.f3039c;
            default:
                z5.x("getValue", 2, list);
                n nVarU = hVar.u((n) list.get(0));
                n nVarU2 = hVar.u((n) list.get(1));
                String strF = nVarU.f();
                g4.b bVar = this.f3079v;
                String str = null;
                Map map = (Map) ((w4.e5) bVar.f4641u).f9783d.getOrDefault((String) bVar.f4640t, null);
                if (map != null && map.containsKey(strF)) {
                    str = (String) map.get(strF);
                }
                return str != null ? new p(str) : nVarU2;
        }
    }

    public o7(g4.b bVar, int i9) {
        super("internal.remoteConfig");
        this.f3079v = bVar;
        this.f2964t.put("getValue", new o7(bVar));
    }
}
