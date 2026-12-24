package v7;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class t extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f9383s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public /* synthetic */ Object f9384t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ e f9385u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ v f9386v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ Object f9387w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(e eVar, v vVar, Object obj, c7.e eVar2) {
        super(2, eVar2);
        this.f9385u = eVar;
        this.f9386v = vVar;
        this.f9387w = obj;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        t tVar = new t(this.f9385u, this.f9386v, this.f9387w, eVar);
        tVar.f9384t = obj;
        return tVar;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((t) create((e0) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f9383s;
        if (i9 == 0) {
            c6.w(obj);
            int iOrdinal = ((e0) this.f9384t).ordinal();
            v vVar = this.f9386v;
            if (iOrdinal == 0) {
                this.f9383s = 1;
                if (this.f9385u.c(vVar, this) == aVar) {
                    return aVar;
                }
            } else if (iOrdinal == 2) {
                androidx.emoji2.text.r rVar = c0.f9307a;
                Object obj2 = this.f9387w;
                if (obj2 == rVar) {
                    vVar.a();
                } else {
                    vVar.b(obj2);
                }
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6.w(obj);
        }
        return y6.l.f10897a;
    }
}
