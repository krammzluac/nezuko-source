package t5;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.sidesheet.SideSheetBehavior;
import i8.l;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import y3.z;

/* JADX INFO: loaded from: classes.dex */
public final class b extends l {
    public final /* synthetic */ SideSheetBehavior z;

    public b(SideSheetBehavior sideSheetBehavior) {
        this.z = sideSheetBehavior;
    }

    @Override // i8.l
    public final boolean I(View view, int i9) {
        WeakReference weakReference;
        SideSheetBehavior sideSheetBehavior = this.z;
        return (sideSheetBehavior.f3423h == 1 || (weakReference = sideSheetBehavior.f3430o) == null || weakReference.get() != view) ? false : true;
    }

    @Override // i8.l
    public final int c(View view, int i9) {
        SideSheetBehavior sideSheetBehavior = this.z;
        return a6.b.g(i9, sideSheetBehavior.f3416a.e(), sideSheetBehavior.f3428m);
    }

    @Override // i8.l
    public final int d(View view, int i9) {
        return view.getTop();
    }

    @Override // i8.l
    public final int n(View view) {
        return this.z.f3428m;
    }

    @Override // i8.l
    public final void w(int i9) {
        if (i9 == 1) {
            SideSheetBehavior sideSheetBehavior = this.z;
            if (sideSheetBehavior.f3422g) {
                sideSheetBehavior.r(1);
            }
        }
    }

    @Override // i8.l
    public final void x(View view, int i9, int i10) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        SideSheetBehavior sideSheetBehavior = this.z;
        WeakReference weakReference = sideSheetBehavior.f3431p;
        View view2 = weakReference != null ? (View) weakReference.get() : null;
        if (view2 != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams()) != null) {
            z zVar = sideSheetBehavior.f3416a;
            int left = view.getLeft();
            view.getRight();
            int i11 = ((SideSheetBehavior) zVar.f10818t).f3428m;
            if (left <= i11) {
                marginLayoutParams.rightMargin = i11 - left;
            }
            view2.setLayoutParams(marginLayoutParams);
        }
        LinkedHashSet linkedHashSet = sideSheetBehavior.f3435t;
        if (linkedHashSet.isEmpty()) {
            return;
        }
        z zVar2 = sideSheetBehavior.f3416a;
        zVar2.h();
        zVar2.e();
        Iterator it = linkedHashSet.iterator();
        if (it.hasNext()) {
            a2.a.v(it.next());
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x004a  */
    /* JADX WARN: Code duplicated, block: B:14:0x005b  */
    @Override // i8.l
    public final void y(View view, float f9, float f10) {
        SideSheetBehavior sideSheetBehavior = this.z;
        z zVar = sideSheetBehavior.f3416a;
        zVar.getClass();
        int i9 = 3;
        if (f9 >= 0.0f) {
            float fAbs = Math.abs((((SideSheetBehavior) zVar.f10818t).f3426k * f9) + view.getRight());
            ((SideSheetBehavior) zVar.f10818t).getClass();
            if (fAbs > 0.5f) {
                if (Math.abs(f9) > Math.abs(f10)) {
                    ((SideSheetBehavior) zVar.f10818t).getClass();
                    if (f10 > 500) {
                        i9 = 5;
                    } else if (view.getLeft() > (zVar.h() - zVar.e()) / 2) {
                        i9 = 5;
                    }
                } else if (view.getLeft() > (zVar.h() - zVar.e()) / 2) {
                    i9 = 5;
                }
            } else if (f9 == 0.0f || Math.abs(f9) <= Math.abs(f10)) {
                int left = view.getLeft();
                if (Math.abs(left - zVar.e()) >= Math.abs(left - zVar.h())) {
                    i9 = 5;
                }
            } else {
                i9 = 5;
            }
        }
        sideSheetBehavior.t(view, i9, true);
    }
}
