package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b extends j {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ int f2764u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b() {
        super("internal.platform");
        this.f2764u = 3;
        this.f2964t.put("getVersion", new b("getVersion", 0));
    }

    @Override // com.google.android.gms.internal.measurement.j
    public final n c(h.h hVar, List list) {
        switch (this.f2764u) {
            case 0:
                return new g(Double.valueOf(0.0d));
            case 1:
            case 2:
                return this;
            default:
                return n.f3039c;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(String str, int i9) {
        super(str);
        this.f2764u = i9;
    }
}
