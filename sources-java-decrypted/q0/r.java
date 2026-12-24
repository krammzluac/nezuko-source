package q0;

import g1.c1;
import g1.i0;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class r implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f7373a = new r();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        q qVar = (q) obj;
        q qVar2 = (q) obj2;
        if (qVar == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        if (qVar2 == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        int i9 = 0;
        if (!androidx.compose.ui.focus.a.t(qVar) || !androidx.compose.ui.focus.a.t(qVar2)) {
            if (androidx.compose.ui.focus.a.t(qVar)) {
                return -1;
            }
            return androidx.compose.ui.focus.a.t(qVar2) ? 1 : 0;
        }
        c1 c1Var = qVar.f6645y;
        i0 i0VarK = c1Var != null ? c1Var.f4491y : null;
        if (i0VarK == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        c1 c1Var2 = qVar2.f6645y;
        i0 i0VarK2 = c1Var2 != null ? c1Var2.f4491y : null;
        if (i0VarK2 == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        if (v4.d.c(i0VarK, i0VarK2)) {
            return 0;
        }
        Object[] objArrCopyOf = new i0[16];
        int i10 = 0;
        while (i0VarK != null) {
            int i11 = i10 + 1;
            if (objArrCopyOf.length < i11) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i11, objArrCopyOf.length * 2));
                v4.d.l(objArrCopyOf, "copyOf(this, newSize)");
            }
            if (i10 != 0) {
                z6.k.D(0 + 1, 0, i10, objArrCopyOf, objArrCopyOf);
            }
            objArrCopyOf[0] = i0VarK;
            i10++;
            i0VarK = i0VarK.k();
        }
        Object[] objArrCopyOf2 = new i0[16];
        int i12 = 0;
        while (i0VarK2 != null) {
            int i13 = i12 + 1;
            if (objArrCopyOf2.length < i13) {
                objArrCopyOf2 = Arrays.copyOf(objArrCopyOf2, Math.max(i13, objArrCopyOf2.length * 2));
                v4.d.l(objArrCopyOf2, "copyOf(this, newSize)");
            }
            if (i12 != 0) {
                z6.k.D(0 + 1, 0, i12, objArrCopyOf2, objArrCopyOf2);
            }
            objArrCopyOf2[0] = i0VarK2;
            i12++;
            i0VarK2 = i0VarK2.k();
        }
        int iMin = Math.min(i10 - 1, i12 - 1);
        if (iMin >= 0) {
            while (v4.d.c(objArrCopyOf[i9], objArrCopyOf2[i9])) {
                if (i9 != iMin) {
                    i9++;
                }
            }
            return v4.d.v(((i0) objArrCopyOf[i9]).L, ((i0) objArrCopyOf2[i9]).L);
        }
        throw new IllegalStateException("Could not find a common ancestor between the two FocusModifiers.".toString());
    }
}
