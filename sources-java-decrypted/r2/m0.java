package r2;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class m0 implements View.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i2 f7862a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f7863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y f7864c;

    public m0(View view, y yVar) {
        this.f7863b = view;
        this.f7864c = yVar;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        i2 i2VarG = i2.g(view, windowInsets);
        int i9 = Build.VERSION.SDK_INT;
        y yVar = this.f7864c;
        if (i9 < 30) {
            n0.a(windowInsets, this.f7863b);
            if (i2VarG.equals(this.f7862a)) {
                return yVar.f(view, i2VarG).f();
            }
        }
        this.f7862a = i2VarG;
        i2 i2VarF = yVar.f(view, i2VarG);
        if (i9 >= 30) {
            return i2VarF.f();
        }
        WeakHashMap weakHashMap = y0.f7923a;
        l0.c(view);
        return i2VarF.f();
    }
}
