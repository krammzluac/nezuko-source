package p3;

import android.net.Uri;
import android.view.InputEvent;
import e7.i;
import i7.e;
import s7.y;
import w4.c6;
import y6.l;

/* JADX INFO: loaded from: classes.dex */
public final class b extends i implements e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f7071s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ d f7072t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Uri f7073u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ InputEvent f7074v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar, Uri uri, InputEvent inputEvent, c7.e eVar) {
        super(2, eVar);
        this.f7072t = dVar;
        this.f7073u = uri;
        this.f7074v = inputEvent;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        return new b(this.f7072t, this.f7073u, this.f7074v, eVar);
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((b) create((y) obj, (c7.e) obj2)).invokeSuspend(l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f7071s;
        if (i9 == 0) {
            c6.w(obj);
            v4.d dVar = this.f7072t.f7078a;
            this.f7071s = 1;
            if (dVar.d0(this.f7073u, this.f7074v, this) == aVar) {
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
