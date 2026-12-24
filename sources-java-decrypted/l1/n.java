package l1;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public final class n implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f6276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Constructor f6277b;

    @Override // l1.o
    public final boolean a(StaticLayout staticLayout, boolean z) {
        return false;
    }

    @Override // l1.o
    public StaticLayout b(p pVar) {
        v4.d.m(pVar, "params");
        StaticLayout staticLayout = null;
        if (!f6276a) {
            f6276a = true;
            try {
                Class cls = Integer.TYPE;
                Class cls2 = Float.TYPE;
                f6277b = StaticLayout.class.getConstructor(CharSequence.class, cls, cls, TextPaint.class, cls, Layout.Alignment.class, TextDirectionHeuristic.class, cls2, cls2, Boolean.TYPE, TextUtils.TruncateAt.class, cls, cls);
            } catch (NoSuchMethodException unused) {
                f6277b = null;
                Log.e("StaticLayoutFactory", "unable to collect necessary constructor.");
            }
        }
        Constructor constructor = f6277b;
        if (constructor != null) {
            try {
                staticLayout = (StaticLayout) constructor.newInstance(pVar.f6278a, Integer.valueOf(pVar.f6279b), Integer.valueOf(pVar.f6280c), pVar.f6281d, Integer.valueOf(pVar.f6282e), pVar.f6284g, pVar.f6283f, Float.valueOf(pVar.f6288k), Float.valueOf(pVar.f6289l), Boolean.valueOf(pVar.f6291n), pVar.f6286i, Integer.valueOf(pVar.f6287j), Integer.valueOf(pVar.f6285h));
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused2) {
                f6277b = null;
                Log.e("StaticLayoutFactory", "unable to call constructor");
            }
        }
        return staticLayout != null ? staticLayout : new StaticLayout(pVar.f6278a, pVar.f6279b, pVar.f6280c, pVar.f6281d, pVar.f6282e, pVar.f6284g, pVar.f6288k, pVar.f6289l, pVar.f6291n, pVar.f6286i, pVar.f6287j);
    }
}
