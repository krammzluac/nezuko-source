package androidx.compose.ui.platform;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c2 implements g1.k1 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f935s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final List f936t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Float f937u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Float f938v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public i1.d f939w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public i1.d f940x;

    public c2(int i9, ArrayList arrayList) {
        v4.d.m(arrayList, "allScopes");
        this.f935s = i9;
        this.f936t = arrayList;
        this.f937u = null;
        this.f938v = null;
        this.f939w = null;
        this.f940x = null;
    }

    @Override // g1.k1
    public final boolean q() {
        return this.f936t.contains(this);
    }
}
