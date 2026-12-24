package s;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class j0 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f8127s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public /* synthetic */ Object f8128t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ boolean f8129u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ c0.s2 f8130v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ c0.s2 f8131w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ r0 f8132x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ u7.g f8133y;
    public final /* synthetic */ boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(boolean z, c0.s2 s2Var, c0.s2 s2Var2, r0 r0Var, u7.g gVar, boolean z8, c7.e eVar) {
        super(2, eVar);
        this.f8129u = z;
        this.f8130v = s2Var;
        this.f8131w = s2Var2;
        this.f8132x = r0Var;
        this.f8133y = gVar;
        this.z = z8;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        j0 j0Var = new j0(this.f8129u, this.f8130v, this.f8131w, this.f8132x, this.f8133y, this.z, eVar);
        j0Var.f8128t = obj;
        return j0Var;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((j0) create((b1.w) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f8127s;
        y6.l lVar = y6.l.f10897a;
        if (i9 == 0) {
            c6.w(obj);
            b1.w wVar = (b1.w) this.f8128t;
            if (!this.f8129u) {
                return lVar;
            }
            i0 i0Var = new i0(wVar, this.f8130v, this.f8131w, this.f8132x, this.f8133y, this.z, null);
            this.f8127s = 1;
            if (j7.v.h(i0Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6.w(obj);
        }
        return lVar;
    }
}
