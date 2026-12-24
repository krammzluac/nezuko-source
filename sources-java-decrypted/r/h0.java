package r;

import c0.n2;
import c0.s2;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public t.o f7586s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f7587t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ s2 f7588u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ long f7589v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ t.m f7590w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ c0.j1 f7591x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(s2 s2Var, long j5, t.m mVar, c0.j1 j1Var, c7.e eVar) {
        super(2, eVar);
        this.f7588u = s2Var;
        this.f7589v = j5;
        this.f7590w = mVar;
        this.f7591x = j1Var;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        return new h0(this.f7588u, this.f7589v, this.f7590w, this.f7591x, eVar);
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((h0) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        t.o oVar;
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f7587t;
        if (i9 != 0) {
            if (i9 == 1) {
                c6.w(obj);
            } else {
                if (i9 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                oVar = this.f7586s;
                c6.w(obj);
            }
            ((n2) this.f7591x).a(oVar);
            return y6.l.f10897a;
        }
        c6.w(obj);
        if (((Boolean) ((i7.a) this.f7588u.getValue()).invoke()).booleanValue()) {
            long j5 = k0.f7639a;
            this.f7587t = 1;
            if (s7.z.x(j5, this) == aVar) {
                return aVar;
            }
        }
        t.o oVar2 = new t.o(this.f7589v);
        this.f7586s = oVar2;
        this.f7587t = 2;
        if (this.f7590w.a(oVar2, this) == aVar) {
            return aVar;
        }
        oVar = oVar2;
        ((n2) this.f7591x).a(oVar);
        return y6.l.f10897a;
    }
}
