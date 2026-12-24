package r;

import c0.p2;
import c0.v2;

/* JADX INFO: loaded from: classes.dex */
public final class j2 implements s.r1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final k0.k f7626i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c0.m1 f7627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c0.m1 f7628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t.m f7629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c0.m1 f7630d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f7631e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final s.l f7632f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c0.t0 f7633g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c0.t0 f7634h;

    static {
        i2 i2Var = i2.f7611s;
        o oVar = o.f7679v;
        int i9 = k0.l.f5753a;
        f7626i = new k0.k(i2Var, oVar);
    }

    public j2(int i9) {
        Integer numValueOf = Integer.valueOf(i9);
        v2 v2Var = v2.f2645a;
        this.f7627a = c0.e0.z(numValueOf, v2Var);
        this.f7628b = c0.e0.z(0, v2Var);
        this.f7629c = new t.m();
        this.f7630d = c0.e0.z(Integer.MAX_VALUE, v2Var);
        this.f7632f = new s.l(new p.d0(3, this));
        g2 g2Var = new g2(this, 3);
        g4.b bVar = p2.f2583a;
        this.f7633g = new c0.t0(g2Var);
        this.f7634h = new c0.t0(new g2(this, 2));
    }

    @Override // s.r1
    public final boolean a() {
        return ((Boolean) this.f7633g.getValue()).booleanValue();
    }

    @Override // s.r1
    public final float b(float f9) {
        return this.f7632f.b(f9);
    }

    @Override // s.r1
    public final boolean c() {
        return ((Boolean) this.f7634h.getValue()).booleanValue();
    }

    @Override // s.r1
    public final Object d(int i9, i7.e eVar, c7.e eVar2) {
        Object objD = this.f7632f.d(i9, eVar, eVar2);
        return objD == d7.a.f4017s ? objD : y6.l.f10897a;
    }

    @Override // s.r1
    public final boolean e() {
        return this.f7632f.e();
    }

    public final int f() {
        return ((Number) this.f7627a.getValue()).intValue();
    }
}
