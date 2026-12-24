package c0;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Comparator;
import java.util.WeakHashMap;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class v implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2637a;

    public /* synthetic */ v(int i9) {
        this.f2637a = i9;
    }

    public final int a(View view, View view2) {
        switch (this.f2637a) {
            case 3:
                WeakHashMap weakHashMap = r2.y0.f7923a;
                float fM = r2.n0.m(view);
                float fM2 = r2.n0.m(view2);
                if (fM > fM2) {
                    return -1;
                }
                return fM < fM2 ? 1 : 0;
            default:
                return view.getTop() - view2.getTop();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0035 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:11:0x0037 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0069 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x006b A[RETURN, SYNTHETIC] */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f2637a) {
            case 0:
                return c6.d(Integer.valueOf(((b1) obj).f2399b), Integer.valueOf(((b1) obj2).f2399b));
            case 1:
                g1.i0 i0Var = (g1.i0) obj;
                g1.i0 i0Var2 = (g1.i0) obj2;
                v4.d.m(i0Var, "l1");
                v4.d.m(i0Var2, "l2");
                int iV = v4.d.v(i0Var.A, i0Var2.A);
                return iV != 0 ? iV : v4.d.v(i0Var.hashCode(), i0Var2.hashCode());
            case 2:
                return c6.d(Integer.valueOf(((k1.b) obj).f5761b), Integer.valueOf(((k1.b) obj2).f5761b));
            case 3:
                return a((View) obj, (View) obj2);
            case 4:
                androidx.recyclerview.widget.s sVar = (androidx.recyclerview.widget.s) obj;
                androidx.recyclerview.widget.s sVar2 = (androidx.recyclerview.widget.s) obj2;
                RecyclerView recyclerView = sVar.f1903d;
                if ((recyclerView == null) != (sVar2.f1903d == null)) {
                    if (recyclerView == null) {
                        return 1;
                    }
                    return -1;
                }
                boolean z = sVar.f1900a;
                if (z != sVar2.f1900a) {
                    if (z) {
                        return -1;
                    }
                    return 1;
                }
                int i9 = sVar2.f1901b - sVar.f1901b;
                if (i9 != 0) {
                    return i9;
                }
                int i10 = sVar.f1902c - sVar2.f1902c;
                if (i10 != 0) {
                    return i10;
                }
                return 0;
            case 5:
                return a((View) obj, (View) obj2);
            default:
                String str = (String) obj;
                String str2 = (String) obj2;
                v4.d.m(str, "a");
                v4.d.m(str2, "b");
                int iMin = Math.min(str.length(), str2.length());
                for (int i11 = 4; i11 < iMin; i11++) {
                    char cCharAt = str.charAt(i11);
                    char cCharAt2 = str2.charAt(i11);
                    if (cCharAt != cCharAt2) {
                        if (v4.d.v(cCharAt, cCharAt2) < 0) {
                            return -1;
                        }
                        return 1;
                    }
                }
                int length = str.length();
                int length2 = str2.length();
                if (length == length2) {
                    return 0;
                }
                if (length < length2) {
                    return -1;
                }
                return 1;
        }
    }
}
