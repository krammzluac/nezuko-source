package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class z7 extends m {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final d.e f3238t;

    public z7(d.e eVar) {
        this.f3238t = eVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:4:0x001f  */
    @Override // com.google.android.gms.internal.measurement.m, com.google.android.gms.internal.measurement.n
    public final n o(String str, h.h hVar, ArrayList arrayList) {
        byte b9;
        switch (str) {
            case "getEventName":
                b9 = 0;
                break;
            case "getTimestamp":
                b9 = 1;
                break;
            case "getParamValue":
                b9 = 2;
                break;
            case "getParams":
                b9 = 3;
                break;
            case "setParamValue":
                b9 = 4;
                break;
            case "setEventName":
                b9 = 5;
                break;
            default:
                b9 = -1;
                break;
        }
        d.e eVar = this.f3238t;
        if (b9 == 0) {
            z5.x("getEventName", 0, arrayList);
            return new p(((c) eVar.f3640u).f2770a);
        }
        if (b9 == 1) {
            z5.x("getTimestamp", 0, arrayList);
            return new g(Double.valueOf(((c) eVar.f3640u).f2771b));
        }
        if (b9 == 2) {
            z5.x("getParamValue", 1, arrayList);
            String strF = hVar.u((n) arrayList.get(0)).f();
            HashMap map = ((c) eVar.f3640u).f2772c;
            return z5.p(map.containsKey(strF) ? map.get(strF) : null);
        }
        if (b9 == 3) {
            z5.x("getParams", 0, arrayList);
            HashMap map2 = ((c) eVar.f3640u).f2772c;
            m mVar = new m();
            for (String str2 : map2.keySet()) {
                mVar.n(str2, z5.p(map2.get(str2)));
            }
            return mVar;
        }
        if (b9 != 4) {
            if (b9 != 5) {
                return super.o(str, hVar, arrayList);
            }
            z5.x("setEventName", 1, arrayList);
            n nVarU = hVar.u((n) arrayList.get(0));
            if (n.f3039c.equals(nVarU) || n.f3040d.equals(nVarU)) {
                throw new IllegalArgumentException("Illegal event name");
            }
            ((c) eVar.f3640u).f2770a = nVarU.f();
            return new p(nVarU.f());
        }
        z5.x("setParamValue", 2, arrayList);
        String strF2 = hVar.u((n) arrayList.get(0)).f();
        n nVarU2 = hVar.u((n) arrayList.get(1));
        c cVar = (c) eVar.f3640u;
        Object objS = z5.s(nVarU2);
        HashMap map3 = cVar.f2772c;
        if (objS == null) {
            map3.remove(strF2);
        } else {
            map3.put(strF2, c.a(map3.get(strF2), objS, strF2));
        }
        return nVarU2;
    }
}
