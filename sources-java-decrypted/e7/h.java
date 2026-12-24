package e7;

import j7.t;
import j7.u;

/* JADX INFO: loaded from: classes.dex */
public abstract class h extends g implements j7.f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f4216s;

    public h(c7.e eVar) {
        super(eVar);
        this.f4216s = 2;
    }

    @Override // j7.f
    public final int getArity() {
        return this.f4216s;
    }

    @Override // e7.a
    public final String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        t.f5716a.getClass();
        String strA = u.a(this);
        v4.d.l(strA, "renderLambdaToString(this)");
        return strA;
    }
}
