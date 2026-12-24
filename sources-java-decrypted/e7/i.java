package e7;

import j7.t;
import j7.u;

/* JADX INFO: loaded from: classes.dex */
public abstract class i extends c implements j7.f {
    private final int arity;

    public i(int i9, c7.e eVar) {
        super(eVar);
        this.arity = i9;
    }

    @Override // j7.f
    public int getArity() {
        return this.arity;
    }

    @Override // e7.a
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        t.f5716a.getClass();
        String strA = u.a(this);
        v4.d.l(strA, "renderLambdaToString(this)");
        return strA;
    }
}
