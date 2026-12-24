package r2;

import android.graphics.Rect;
import android.util.Log;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public final class w1 extends z1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Field f7910e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f7911f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Constructor f7912g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f7913h = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WindowInsets f7914c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k2.c f7915d;

    public w1() {
        this.f7914c = i();
    }

    private static WindowInsets i() {
        if (!f7911f) {
            try {
                f7910e = WindowInsets.class.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException e9) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e9);
            }
            f7911f = true;
        }
        Field field = f7910e;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get(null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException e10) {
                Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e10);
            }
        }
        if (!f7913h) {
            try {
                f7912g = WindowInsets.class.getConstructor(Rect.class);
            } catch (ReflectiveOperationException e11) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e11);
            }
            f7913h = true;
        }
        Constructor constructor = f7912g;
        if (constructor != null) {
            try {
                return (WindowInsets) constructor.newInstance(new Rect());
            } catch (ReflectiveOperationException e12) {
                Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e12);
            }
        }
        return null;
    }

    @Override // r2.z1
    public i2 b() {
        a();
        i2 i2VarG = i2.g(null, this.f7914c);
        k2.c[] cVarArr = this.f7931b;
        f2 f2Var = i2VarG.f7859a;
        f2Var.o(cVarArr);
        f2Var.q(this.f7915d);
        return i2VarG;
    }

    @Override // r2.z1
    public void e(k2.c cVar) {
        this.f7915d = cVar;
    }

    @Override // r2.z1
    public void g(k2.c cVar) {
        WindowInsets windowInsets = this.f7914c;
        if (windowInsets != null) {
            this.f7914c = windowInsets.replaceSystemWindowInsets(cVar.f5898a, cVar.f5899b, cVar.f5900c, cVar.f5901d);
        }
    }

    public w1(i2 i2Var) {
        super(i2Var);
        this.f7914c = i2Var.f();
    }
}
