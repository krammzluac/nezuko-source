package s;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class u1 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public x1 f8257s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public j7.r f8258t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f8259u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f8260v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public /* synthetic */ Object f8261w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ x1 f8262x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ j7.r f8263y;
    public final /* synthetic */ long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(x1 x1Var, j7.r rVar, long j5, c7.e eVar) {
        super(2, eVar);
        this.f8262x = x1Var;
        this.f8263y = rVar;
        this.z = j5;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        u1 u1Var = new u1(this.f8262x, this.f8263y, this.z, eVar);
        u1Var.f8261w = obj;
        return u1Var;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((u1) create((d1) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        x1 x1Var;
        j7.r rVar;
        long j5;
        x1 x1Var2;
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f8260v;
        r0 r0Var = r0.f8223t;
        if (i9 == 0) {
            c6.w(obj);
            d1 d1Var = (d1) this.f8261w;
            x1Var = this.f8262x;
            t1 t1Var = new t1(x1Var, new r.p(x1Var, 5, d1Var));
            h hVar = x1Var.f8314e;
            rVar = this.f8263y;
            long j9 = rVar.f5714s;
            r0 r0Var2 = x1Var.f8310a;
            long j10 = this.z;
            float fD = x1Var.d(r0Var2 == r0Var ? w1.l.b(j10) : w1.l.c(j10));
            this.f8261w = x1Var;
            this.f8257s = x1Var;
            this.f8258t = rVar;
            this.f8259u = j9;
            this.f8260v = 1;
            hVar.getClass();
            obj = j7.v.w(hVar.f8095b, new g(fD, hVar, t1Var, null), this);
            if (obj == aVar) {
                return aVar;
            }
            j5 = j9;
            x1Var2 = x1Var;
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j5 = this.f8259u;
            rVar = this.f8258t;
            x1Var = this.f8257s;
            x1Var2 = (x1) this.f8261w;
            c6.w(obj);
        }
        float fD2 = x1Var2.d(((Number) obj).floatValue());
        rVar.f5714s = x1Var.f8310a == r0Var ? w1.l.a(j5, fD2, 0.0f, 2) : w1.l.a(j5, 0.0f, fD2, 1);
        return y6.l.f10897a;
    }
}
