package s;

import java.util.concurrent.CancellationException;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class i0 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f8110s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public /* synthetic */ Object f8111t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ b1.w f8112u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ c0.s2 f8113v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ c0.s2 f8114w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ r0 f8115x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ u7.g f8116y;
    public final /* synthetic */ boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(b1.w wVar, c0.s2 s2Var, c0.s2 s2Var2, r0 r0Var, u7.g gVar, boolean z, c7.e eVar) {
        super(2, eVar);
        this.f8112u = wVar;
        this.f8113v = s2Var;
        this.f8114w = s2Var2;
        this.f8115x = r0Var;
        this.f8116y = gVar;
        this.z = z;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        i0 i0Var = new i0(this.f8112u, this.f8113v, this.f8114w, this.f8115x, this.f8116y, this.z, eVar);
        i0Var.f8111t = obj;
        return i0Var;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((i0) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0052  */
    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        s7.y yVar;
        CancellationException e9;
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f8110s;
        if (i9 == 0) {
            c6.w(obj);
            s7.y yVar2 = (s7.y) this.f8111t;
            try {
                b1.w wVar = this.f8112u;
                h0 h0Var = new h0(yVar2, this.f8113v, this.f8114w, this.f8115x, this.f8116y, this.z, null);
                this.f8111t = yVar2;
                this.f8110s = 1;
                if (((b1.d0) wVar).i(h0Var, this) == aVar) {
                    return aVar;
                }
            } catch (CancellationException e10) {
                yVar = yVar2;
                e9 = e10;
                if (!j7.v.k(yVar)) {
                    throw e9;
                }
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            yVar = (s7.y) this.f8111t;
            try {
                c6.w(obj);
            } catch (CancellationException e11) {
                e9 = e11;
                if (!j7.v.k(yVar)) {
                    throw e9;
                }
            }
        }
        return y6.l.f10897a;
    }
}
