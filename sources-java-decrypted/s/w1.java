package s;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class w1 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f8296s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f8297t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public /* synthetic */ long f8298u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ x1 f8299v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(x1 x1Var, c7.e eVar) {
        super(2, eVar);
        this.f8299v = x1Var;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        w1 w1Var = new w1(this.f8299v, eVar);
        w1Var.f8298u = ((w1.l) obj).f9622a;
        return w1Var;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((w1) create(new w1.l(((w1.l) obj).f9622a), (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0080 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0081  */
    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        long j5;
        Object objB;
        Object objB2;
        long j9;
        long j10;
        Object objA;
        long j11;
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f8297t;
        x1 x1Var = this.f8299v;
        if (i9 != 0) {
            if (i9 == 1) {
                j5 = this.f8298u;
                c6.w(obj);
                objB = obj;
            } else if (i9 == 2) {
                j9 = this.f8296s;
                j5 = this.f8298u;
                c6.w(obj);
                objB2 = obj;
                j10 = ((w1.l) objB2).f9622a;
                a1.d dVar = (a1.d) x1Var.f8312c.getValue();
                long jD = w1.l.d(j9, j10);
                this.f8298u = j5;
                this.f8296s = j10;
                this.f8297t = 3;
                objA = dVar.a(jD, j10, this);
                if (objA == aVar) {
                    return aVar;
                }
                j11 = j5;
            } else {
                if (i9 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j12 = this.f8296s;
                j11 = this.f8298u;
                c6.w(obj);
                j10 = j12;
                objA = obj;
            }
            return new w1.l(w1.l.d(j11, w1.l.d(j10, ((w1.l) objA).f9622a)));
        }
        c6.w(obj);
        j5 = this.f8298u;
        a1.d dVar2 = (a1.d) x1Var.f8312c.getValue();
        this.f8298u = j5;
        this.f8297t = 1;
        objB = dVar2.b(j5, this);
        if (objB == aVar) {
            return aVar;
        }
        long jD2 = w1.l.d(j5, ((w1.l) objB).f9622a);
        this.f8298u = j5;
        this.f8296s = jD2;
        this.f8297t = 2;
        objB2 = x1Var.b(jD2, this);
        if (objB2 == aVar) {
            return aVar;
        }
        j9 = jD2;
        j10 = ((w1.l) objB2).f9622a;
        a1.d dVar3 = (a1.d) x1Var.f8312c.getValue();
        long jD3 = w1.l.d(j9, j10);
        this.f8298u = j5;
        this.f8296s = j10;
        this.f8297t = 3;
        objA = dVar3.a(jD3, j10, this);
        if (objA == aVar) {
            return aVar;
        }
        j11 = j5;
        return new w1.l(w1.l.d(j11, w1.l.d(j10, ((w1.l) objA).f9622a)));
    }
}
