package l0;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f6184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f6186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6187d;

    public i(int i9, m mVar) {
        int iF;
        this.f6184a = mVar;
        this.f6185b = i9;
        if (i9 != 0) {
            m mVarE = e();
            g4.b bVar = o.f6210a;
            v4.d.m(mVarE, "invalid");
            int[] iArr = mVarE.f6206v;
            if (iArr != null) {
                i9 = iArr[0];
            } else {
                int i10 = mVarE.f6205u;
                long j5 = mVarE.f6204t;
                if (j5 != 0) {
                    i9 = s7.z.k(j5) + i10;
                } else {
                    j5 = mVarE.f6203s;
                    if (j5 != 0) {
                        i10 += 64;
                        i9 = s7.z.k(j5) + i10;
                    }
                }
            }
            synchronized (o.f6211b) {
                iF = o.f6214e.f(i9);
            }
        } else {
            iF = -1;
        }
        this.f6187d = iF;
    }

    public static void o(i iVar) {
        o.f6210a.B(iVar);
    }

    public final void a() {
        synchronized (o.f6211b) {
            b();
            n();
        }
    }

    public void b() {
        o.f6212c = o.f6212c.d(d());
    }

    public abstract void c();

    public int d() {
        return this.f6185b;
    }

    public m e() {
        return this.f6184a;
    }

    public abstract i7.c f();

    public abstract boolean g();

    public abstract i7.c h();

    public final i i() {
        g4.b bVar = o.f6210a;
        i iVar = (i) bVar.s();
        bVar.B(this);
        return iVar;
    }

    public abstract void j(i iVar);

    public abstract void k(i iVar);

    public abstract void l();

    public abstract void m(e0 e0Var);

    public void n() {
        int i9 = this.f6187d;
        if (i9 >= 0) {
            o.s(i9);
            this.f6187d = -1;
        }
    }

    public void p(int i9) {
        this.f6185b = i9;
    }

    public void q(m mVar) {
        v4.d.m(mVar, "<set-?>");
        this.f6184a = mVar;
    }

    public abstract i r(i7.c cVar);
}
