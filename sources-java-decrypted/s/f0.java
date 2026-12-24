package s;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public j7.s f8063s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f8064t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public /* synthetic */ Object f8065u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ j7.s f8066v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ u7.g f8067w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ r0 f8068x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(j7.s sVar, u7.g gVar, r0 r0Var, c7.e eVar) {
        super(2, eVar);
        this.f8066v = sVar;
        this.f8067w = gVar;
        this.f8068x = r0Var;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        f0 f0Var = new f0(this.f8066v, this.f8067w, this.f8068x, eVar);
        f0Var.f8065u = obj;
        return f0Var;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((f0) create((a1) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x006f -> B:27:0x0075). Please report as a decompilation issue!!! */
    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        a1 a1Var;
        f0 f0Var;
        Object obj2;
        f0 f0Var2;
        a1 a1Var2;
        j7.s sVar;
        d7.a aVar;
        d7.a aVar2 = d7.a.f4017s;
        int i9 = this.f8064t;
        if (i9 == 0) {
            c6.w(obj);
            a1Var = (a1) this.f8065u;
            f0Var = this;
            j7.s sVar2 = f0Var.f8066v;
            obj2 = sVar2.f5715s;
            if (!(obj2 instanceof p) || (obj2 instanceof m)) {
                return y6.l.f10897a;
            }
            n nVar = obj2 instanceof n ? (n) obj2 : null;
            if (nVar != null) {
                r0 r0Var = r0.f8222s;
                r0 r0Var2 = f0Var.f8068x;
                long j5 = nVar.f8176c;
                float fD = r0Var2 == r0Var ? r0.c.d(j5) : r0.c.c(j5);
                x1 x1Var = (x1) a1Var.f8011a.getValue();
                x1Var.a(a1Var.f8012b, x1Var.f(fD), 1);
            }
            f0Var.f8065u = a1Var;
            f0Var.f8063s = sVar2;
            f0Var.f8064t = 1;
            Object objD = f0Var.f8067w.d(f0Var);
            if (objD == aVar2) {
                return aVar2;
            }
            d7.a aVar3 = aVar2;
            f0Var2 = f0Var;
            obj = objD;
            a1Var2 = a1Var;
            sVar = sVar2;
            aVar = aVar3;
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j7.s sVar3 = this.f8063s;
            a1 a1Var3 = (a1) this.f8065u;
            c6.w(obj);
            a1Var2 = a1Var3;
            sVar = sVar3;
            aVar = aVar2;
            f0Var2 = this;
        }
        sVar.f5715s = obj;
        f0Var = f0Var2;
        aVar2 = aVar;
        a1Var = a1Var2;
        j7.s sVar4 = f0Var.f8066v;
        obj2 = sVar4.f5715s;
        if (obj2 instanceof p) {
        }
        return y6.l.f10897a;
    }
}
