package androidx.emoji2.text;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class f extends a6.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f1224c;

    public f(g gVar) {
        this.f1224c = gVar;
    }

    @Override // a6.b
    public final void B(Throwable th) {
        ((l) this.f1224c.f3661t).e(th);
    }

    @Override // a6.b
    public final void C(h.h hVar) {
        g gVar = this.f1224c;
        gVar.f1226v = hVar;
        h.h hVar2 = gVar.f1226v;
        Object obj = gVar.f3661t;
        l lVar = (l) obj;
        v1.u uVar = lVar.f1238g;
        e eVar = lVar.f1240i;
        ((l) obj).getClass();
        gVar.f1225u = new a0.a0(hVar2, uVar, eVar, Build.VERSION.SDK_INT >= 34 ? o.a() : i8.d.D());
        ((l) gVar.f3661t).f();
    }
}
