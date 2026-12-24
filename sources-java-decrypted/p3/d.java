package p3;

import android.net.Uri;
import android.view.InputEvent;
import j7.v;
import s4.h;
import s7.h0;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v4.d f7078a;

    public d(q3.b bVar) {
        this.f7078a = bVar;
    }

    public z5.a a(q3.a aVar) {
        v4.d.m(aVar, "deletionRequest");
        throw null;
    }

    public z5.a b() {
        return h.g(v.d(v.a(h0.f8626a), new a(this, null)));
    }

    public z5.a c(Uri uri, InputEvent inputEvent) {
        v4.d.m(uri, "attributionSource");
        return h.g(v.d(v.a(h0.f8626a), new b(this, uri, inputEvent, null)));
    }

    public z5.a d(Uri uri) {
        v4.d.m(uri, "trigger");
        return h.g(v.d(v.a(h0.f8626a), new c(this, uri, null)));
    }

    public z5.a e(q3.c cVar) {
        v4.d.m(cVar, "request");
        throw null;
    }

    public z5.a f(q3.d dVar) {
        v4.d.m(dVar, "request");
        throw null;
    }
}
