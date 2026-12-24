package androidx.emoji2.text;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray f1269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a0 f1270b;

    public x(int i9) {
        this.f1269a = new SparseArray(i9);
    }

    public final void a(a0 a0Var, int i9, int i10) {
        int iA = a0Var.a(i9);
        SparseArray sparseArray = this.f1269a;
        x xVar = sparseArray == null ? null : (x) sparseArray.get(iA);
        if (xVar == null) {
            xVar = new x(1);
            sparseArray.put(a0Var.a(i9), xVar);
        }
        if (i10 > i9) {
            xVar.a(a0Var, i9 + 1, i10);
        } else {
            xVar.f1270b = a0Var;
        }
    }
}
