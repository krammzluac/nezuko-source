package c5;

import android.view.View;
import androidx.activity.f;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import r2.h0;
import r2.y0;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2723c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Runnable f2724d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f2.a f2725e;

    public d(BottomSheetBehavior bottomSheetBehavior) {
        this.f2721a = 0;
        this.f2725e = bottomSheetBehavior;
        this.f2724d = new f(16, this);
    }

    public final void a(int i9) {
        int i10 = this.f2721a;
        Runnable runnable = this.f2724d;
        f2.a aVar = this.f2725e;
        switch (i10) {
            case 0:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) aVar;
                WeakReference weakReference = bottomSheetBehavior.U;
                if (weakReference != null && weakReference.get() != null) {
                    this.f2722b = i9;
                    if (!this.f2723c) {
                        View view = (View) bottomSheetBehavior.U.get();
                        WeakHashMap weakHashMap = y0.f7923a;
                        h0.m(view, runnable);
                        this.f2723c = true;
                    }
                    break;
                }
                break;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) aVar;
                WeakReference weakReference2 = sideSheetBehavior.f3430o;
                if (weakReference2 != null && weakReference2.get() != null) {
                    this.f2722b = i9;
                    if (!this.f2723c) {
                        View view2 = (View) sideSheetBehavior.f3430o.get();
                        WeakHashMap weakHashMap2 = y0.f7923a;
                        h0.m(view2, runnable);
                        this.f2723c = true;
                    }
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(BottomSheetBehavior bottomSheetBehavior, int i9) {
        this(bottomSheetBehavior);
        this.f2721a = 0;
    }

    public d(SideSheetBehavior sideSheetBehavior) {
        this.f2721a = 1;
        this.f2725e = sideSheetBehavior;
        this.f2724d = new androidx.activity.b(13, this);
    }
}
