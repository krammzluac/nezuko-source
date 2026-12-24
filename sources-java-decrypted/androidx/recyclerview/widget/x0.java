package androidx.recyclerview.widget;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
public final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SparseArray f1946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1947b;

    public final w0 a(int i9) {
        SparseArray sparseArray = this.f1946a;
        w0 w0Var = (w0) sparseArray.get(i9);
        if (w0Var != null) {
            return w0Var;
        }
        w0 w0Var2 = new w0();
        sparseArray.put(i9, w0Var2);
        return w0Var2;
    }
}
