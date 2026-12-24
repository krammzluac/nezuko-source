package e0;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a extends z6.d implements b {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final b f4088s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f4089t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f4090u;

    public a(b bVar, int i9, int i10) {
        v4.d.m(bVar, "source");
        this.f4088s = bVar;
        this.f4089t = i9;
        v4.d.r(i9, i10, bVar.size());
        this.f4090u = i10 - i9;
    }

    @Override // z6.a
    public final int b() {
        return this.f4090u;
    }

    @Override // java.util.List
    public final Object get(int i9) {
        v4.d.i(i9, this.f4090u);
        return this.f4088s.get(this.f4089t + i9);
    }

    @Override // z6.d, java.util.List
    public final List subList(int i9, int i10) {
        v4.d.r(i9, i10, this.f4090u);
        int i11 = this.f4089t;
        return new a(this.f4088s, i9 + i11, i11 + i10);
    }
}
