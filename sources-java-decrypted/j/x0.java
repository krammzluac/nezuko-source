package j;

import android.graphics.Typeface;
import android.os.Build;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class x0 extends i8.d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f5563f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f5564g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ WeakReference f5565h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ e1 f5566i;

    public x0(e1 e1Var, int i9, int i10, WeakReference weakReference) {
        this.f5566i = e1Var;
        this.f5563f = i9;
        this.f5564g = i10;
        this.f5565h = weakReference;
    }

    @Override // i8.d
    public final void P(int i9) {
    }

    @Override // i8.d
    public final void Q(Typeface typeface) {
        int i9;
        if (Build.VERSION.SDK_INT >= 28 && (i9 = this.f5563f) != -1) {
            typeface = d1.a(typeface, i9, (this.f5564g & 2) != 0);
        }
        e1 e1Var = this.f5566i;
        if (e1Var.f5345m) {
            e1Var.f5344l = typeface;
            TextView textView = (TextView) this.f5565h.get();
            if (textView != null) {
                WeakHashMap weakHashMap = r2.y0.f7923a;
                if (r2.k0.b(textView)) {
                    textView.post(new y0(e1Var, textView, typeface, e1Var.f5342j));
                } else {
                    textView.setTypeface(typeface, e1Var.f5342j);
                }
            }
        }
    }
}
