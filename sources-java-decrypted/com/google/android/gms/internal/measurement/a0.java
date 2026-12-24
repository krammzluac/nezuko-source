package com.google.android.gms.internal.measurement;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class a0 implements c0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f2753s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final h.h f2754t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final String f2755u;

    public /* synthetic */ a0(h.h hVar, String str, int i9) {
        this.f2753s = i9;
        this.f2754t = hVar;
        this.f2755u = str;
    }

    @Override // com.google.android.gms.internal.measurement.c0
    public final h.h a(n nVar) {
        int i9 = this.f2753s;
        h.h hVar = this.f2754t;
        String str = this.f2755u;
        switch (i9) {
            case 0:
                h.h hVarX = hVar.x();
                hVarX.z(str, nVar);
                ((Map) hVarX.f4736d).put(str, Boolean.TRUE);
                return hVarX;
            default:
                hVar.z(str, nVar);
                return hVar;
        }
    }
}
