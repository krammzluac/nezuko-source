package i1;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i7.e f5222b;

    public q(String str, i7.e eVar) {
        v4.d.m(eVar, "mergePolicy");
        this.f5221a = str;
        this.f5222b = eVar;
    }

    public final void a(r rVar, p7.e eVar, Object obj) {
        v4.d.m(rVar, "thisRef");
        v4.d.m(eVar, "property");
        ((f) rVar).f(this, obj);
    }

    public final String toString() {
        return "SemanticsPropertyKey: " + this.f5221a;
    }
}
