package s;

/* JADX INFO: loaded from: classes.dex */
public final class l implements r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i7.c f8153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f8154b = new k(this);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r.u1 f8155c = new r.u1();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c0.m1 f8156d = c0.e0.z(Boolean.FALSE, c0.v2.f2645a);

    public l(p.d0 d0Var) {
        this.f8153a = d0Var;
    }

    @Override // s.r1
    public final /* synthetic */ boolean a() {
        return true;
    }

    @Override // s.r1
    public final float b(float f9) {
        return ((Number) this.f8153a.invoke(Float.valueOf(f9))).floatValue();
    }

    @Override // s.r1
    public final /* synthetic */ boolean c() {
        return true;
    }

    @Override // s.r1
    public final Object d(int i9, i7.e eVar, c7.e eVar2) {
        Object objH = j7.v.h(new j(this, i9, eVar, null), eVar2);
        return objH == d7.a.f4017s ? objH : y6.l.f10897a;
    }

    @Override // s.r1
    public final boolean e() {
        return ((Boolean) this.f8156d.getValue()).booleanValue();
    }
}
