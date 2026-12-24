package j7;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class i implements f, Serializable {
    private final int arity;

    public i(int i9) {
        this.arity = i9;
    }

    @Override // j7.f
    public int getArity() {
        return this.arity;
    }

    public String toString() {
        t.f5716a.getClass();
        String strA = u.a(this);
        v4.d.l(strA, "renderLambdaToString(this)");
        return strA;
    }
}
