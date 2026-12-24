package androidx.compose.ui.platform;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class h1 implements k0.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i7.a f1015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k0.d f1016b;

    public h1(k0.f fVar, i1 i1Var) {
        this.f1015a = i1Var;
        this.f1016b = fVar;
    }

    @Override // k0.d
    public final boolean a(Object obj) {
        return this.f1016b.a(obj);
    }

    @Override // k0.d
    public final Map b() {
        return this.f1016b.b();
    }

    @Override // k0.d
    public final Object c(String str) {
        v4.d.m(str, "key");
        return this.f1016b.c(str);
    }

    @Override // k0.d
    public final k0.e d(String str, k0.c cVar) {
        v4.d.m(str, "key");
        return this.f1016b.d(str, cVar);
    }
}
