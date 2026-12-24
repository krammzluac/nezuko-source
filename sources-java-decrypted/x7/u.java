package x7;

/* JADX INFO: loaded from: classes.dex */
public class u extends s7.a implements e7.d {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final c7.e f10675v;

    public u(c7.e eVar, c7.j jVar) {
        super(jVar, true);
        this.f10675v = eVar;
    }

    @Override // s7.g1
    public final boolean R() {
        return true;
    }

    @Override // e7.d
    public final e7.d getCallerFrame() {
        c7.e eVar = this.f10675v;
        if (eVar instanceof e7.d) {
            return (e7.d) eVar;
        }
        return null;
    }

    @Override // s7.g1
    public void o(Object obj) {
        a.c(v4.d.N(this.f10675v), j7.v.q(obj), null);
    }

    @Override // s7.g1
    public void p(Object obj) {
        this.f10675v.resumeWith(j7.v.q(obj));
    }
}
