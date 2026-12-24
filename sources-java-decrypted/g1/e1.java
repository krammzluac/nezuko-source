package g1;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class e1 implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e1 f4494a = new e1();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        i0 i0Var = (i0) obj;
        i0 i0Var2 = (i0) obj2;
        v4.d.m(i0Var, "a");
        v4.d.m(i0Var2, "b");
        int iV = v4.d.v(i0Var2.A, i0Var.A);
        return iV != 0 ? iV : v4.d.v(i0Var.hashCode(), i0Var2.hashCode());
    }
}
