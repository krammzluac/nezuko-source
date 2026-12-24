package w7;

/* JADX INFO: loaded from: classes.dex */
public final class y implements c7.e, e7.d {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final c7.e f10498s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final c7.j f10499t;

    public y(c7.e eVar, c7.j jVar) {
        this.f10498s = eVar;
        this.f10499t = jVar;
    }

    @Override // e7.d
    public final e7.d getCallerFrame() {
        c7.e eVar = this.f10498s;
        if (eVar instanceof e7.d) {
            return (e7.d) eVar;
        }
        return null;
    }

    @Override // c7.e
    public final c7.j getContext() {
        return this.f10499t;
    }

    @Override // c7.e
    public final void resumeWith(Object obj) {
        this.f10498s.resumeWith(obj);
    }
}
