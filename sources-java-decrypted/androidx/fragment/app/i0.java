package androidx.fragment.app;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class i0 implements h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1364c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f1365d;

    public i0(k0 k0Var, String str, int i9) {
        this.f1365d = k0Var;
        this.f1362a = str;
        this.f1363b = i9;
    }

    @Override // androidx.fragment.app.h0
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        r rVar = this.f1365d.f1393w;
        if (rVar == null || this.f1363b >= 0 || this.f1362a != null || !rVar.d().N()) {
            return this.f1365d.P(arrayList, arrayList2, this.f1362a, this.f1363b, this.f1364c);
        }
        return false;
    }
}
