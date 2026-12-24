package x1;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f10568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f10569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l f10570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f10571d;

    public final void finalize() {
        l lVar;
        k kVar = this.f10569b;
        if (kVar != null) {
            j jVar = kVar.f10573t;
            if (!jVar.isDone()) {
                jVar.j(new b(1, "The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f10568a));
            }
        }
        if (this.f10571d || (lVar = this.f10570c) == null) {
            return;
        }
        lVar.i(null);
    }
}
