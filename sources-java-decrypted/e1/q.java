package e1;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class q implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f4140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f4141b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f4142c;

    public q(w wVar, s sVar, int i9) {
        this.f4140a = wVar;
        this.f4141b = sVar;
        this.f4142c = i9;
    }

    @Override // e1.w
    public final int a() {
        return this.f4140a.a();
    }

    @Override // e1.w
    public final int b() {
        return this.f4140a.b();
    }

    @Override // e1.w
    public final Map c() {
        return this.f4140a.c();
    }

    @Override // e1.w
    public final void d() {
        s sVar = this.f4141b;
        sVar.f4149d = this.f4142c;
        this.f4140a.d();
        sVar.a(sVar.f4149d);
    }
}
