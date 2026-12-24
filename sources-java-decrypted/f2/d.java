package f2;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class d extends ViewGroup.MarginLayoutParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f4334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4336c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4337d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4338e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4339f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4340g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4341h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4342i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4343j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f4344k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f4345l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f4346m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4347n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f4348o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Rect f4349p;

    public d() {
        super(-2, -2);
        this.f4335b = false;
        this.f4336c = 0;
        this.f4337d = 0;
        this.f4338e = -1;
        this.f4339f = -1;
        this.f4340g = 0;
        this.f4341h = 0;
        this.f4349p = new Rect();
    }

    public final boolean a(int i9) {
        if (i9 == 0) {
            return this.f4347n;
        }
        if (i9 != 1) {
            return false;
        }
        return this.f4348o;
    }

    public d(Context context, AttributeSet attributeSet) {
        a aVar;
        super(context, attributeSet);
        this.f4335b = false;
        this.f4336c = 0;
        this.f4337d = 0;
        this.f4338e = -1;
        this.f4339f = -1;
        this.f4340g = 0;
        this.f4341h = 0;
        this.f4349p = new Rect();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e2.a.f4166b);
        this.f4336c = typedArrayObtainStyledAttributes.getInteger(0, 0);
        this.f4339f = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        this.f4337d = typedArrayObtainStyledAttributes.getInteger(2, 0);
        this.f4338e = typedArrayObtainStyledAttributes.getInteger(6, -1);
        this.f4340g = typedArrayObtainStyledAttributes.getInt(5, 0);
        this.f4341h = typedArrayObtainStyledAttributes.getInt(4, 0);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(3);
        this.f4335b = zHasValue;
        if (zHasValue) {
            String string = typedArrayObtainStyledAttributes.getString(3);
            String str = CoordinatorLayout.L;
            if (TextUtils.isEmpty(string)) {
                aVar = null;
            } else {
                if (string.startsWith(".")) {
                    string = context.getPackageName() + string;
                } else if (string.indexOf(46) < 0) {
                    String str2 = CoordinatorLayout.L;
                    if (!TextUtils.isEmpty(str2)) {
                        string = str2 + '.' + string;
                    }
                }
                try {
                    ThreadLocal threadLocal = CoordinatorLayout.N;
                    Map map = (Map) threadLocal.get();
                    if (map == null) {
                        map = new HashMap();
                        threadLocal.set(map);
                    }
                    Constructor<?> constructor = (Constructor) map.get(string);
                    if (constructor == null) {
                        constructor = Class.forName(string, false, context.getClassLoader()).getConstructor(CoordinatorLayout.M);
                        constructor.setAccessible(true);
                        map.put(string, constructor);
                    }
                    aVar = (a) constructor.newInstance(context, attributeSet);
                } catch (Exception e9) {
                    throw new RuntimeException("Could not inflate Behavior subclass " + string, e9);
                }
            }
            this.f4334a = aVar;
        }
        typedArrayObtainStyledAttributes.recycle();
        a aVar2 = this.f4334a;
        if (aVar2 != null) {
            aVar2.c(this);
        }
    }

    public d(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f4335b = false;
        this.f4336c = 0;
        this.f4337d = 0;
        this.f4338e = -1;
        this.f4339f = -1;
        this.f4340g = 0;
        this.f4341h = 0;
        this.f4349p = new Rect();
    }

    public d(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f4335b = false;
        this.f4336c = 0;
        this.f4337d = 0;
        this.f4338e = -1;
        this.f4339f = -1;
        this.f4340g = 0;
        this.f4341h = 0;
        this.f4349p = new Rect();
    }

    public d(d dVar) {
        super((ViewGroup.MarginLayoutParams) dVar);
        this.f4335b = false;
        this.f4336c = 0;
        this.f4337d = 0;
        this.f4338e = -1;
        this.f4339f = -1;
        this.f4340g = 0;
        this.f4341h = 0;
        this.f4349p = new Rect();
    }
}
