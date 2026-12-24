package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class m5 extends n5 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f3027s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f3028t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ p5 f3029u;

    public m5(p5 p5Var) {
        this.f3029u = p5Var;
        this.f3028t = p5Var.o();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f3027s < this.f3028t;
    }
}
