package k0;

import c0.s2;

/* JADX INFO: loaded from: classes.dex */
public final class c extends j7.i implements i7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ s2 f5739s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ s2 f5740t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(s2 s2Var, s2 s2Var2, d dVar) {
        super(0);
        this.f5739s = s2Var;
        this.f5740t = s2Var2;
    }

    @Override // i7.a
    public final Object invoke() {
        k kVar = (k) this.f5739s.getValue();
        b bVar = new b();
        Object value = this.f5740t.getValue();
        kVar.getClass();
        return kVar.f5751a.invoke(bVar, value);
    }
}
