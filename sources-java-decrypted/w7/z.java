package w7;

import v7.b0;
import v7.n0;

/* JADX INFO: loaded from: classes.dex */
public final class z extends b0 implements n0 {
    @Override // v7.n0
    public final Object getValue() {
        Integer numValueOf;
        synchronized (this) {
            Object[] objArr = this.z;
            v4.d.j(objArr);
            numValueOf = Integer.valueOf(((Number) objArr[(objArr.length - 1) & ((int) ((this.A + ((long) ((int) ((q() + ((long) this.C)) - this.A)))) - 1))]).intValue());
        }
        return numValueOf;
    }

    public final void x(int i9) {
        synchronized (this) {
            Object[] objArr = this.z;
            v4.d.j(objArr);
            b(Integer.valueOf(((Number) objArr[(objArr.length - 1) & ((int) ((this.A + ((long) ((int) ((q() + ((long) this.C)) - this.A)))) - 1))]).intValue() + i9));
        }
    }
}
