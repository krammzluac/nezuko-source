package p3;

import e7.i;
import i7.e;
import s7.y;
import w4.c6;
import y6.l;

/* JADX INFO: loaded from: classes.dex */
public final class a extends i implements e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f7069s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ d f7070t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(d dVar, c7.e eVar) {
        super(2, eVar);
        this.f7070t = dVar;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        return new a(this.f7070t, eVar);
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((a) create((y) obj, (c7.e) obj2)).invokeSuspend(l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f7069s;
        if (i9 == 0) {
            c6.w(obj);
            v4.d dVar = this.f7070t.f7078a;
            this.f7069s = 1;
            obj = dVar.L(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6.w(obj);
        }
        return obj;
    }
}
