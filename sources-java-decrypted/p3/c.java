package p3;

import android.net.Uri;
import e7.i;
import i7.e;
import s7.y;
import w4.c6;
import y6.l;

/* JADX INFO: loaded from: classes.dex */
public final class c extends i implements e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f7075s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ d f7076t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Uri f7077u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, Uri uri, c7.e eVar) {
        super(2, eVar);
        this.f7076t = dVar;
        this.f7077u = uri;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        return new c(this.f7076t, this.f7077u, eVar);
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((c) create((y) obj, (c7.e) obj2)).invokeSuspend(l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f7075s;
        if (i9 == 0) {
            c6.w(obj);
            v4.d dVar = this.f7076t.f7078a;
            this.f7075s = 1;
            if (dVar.e0(this.f7077u, this) == aVar) {
                return aVar;
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6.w(obj);
        }
        return l.f10897a;
    }
}
