package d;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import j.f1;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: classes.dex */
public class f0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class[] f3650b = {Context.class, AttributeSet.class};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f3651c = {R.attr.onClick};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f3652d = {R.attr.accessibilityHeading};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f3653e = {R.attr.accessibilityPaneTitle};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f3654f = {R.attr.screenReaderFocusable};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String[] f3655g = {"android.widget.", "android.view.", "android.webkit."};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final o.k f3656h = new o.k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f3657a = new Object[2];

    public j.q a(Context context, AttributeSet attributeSet) {
        return new j.q(context, attributeSet);
    }

    public j.s b(Context context, AttributeSet attributeSet) {
        return new j.s(context, attributeSet, com.nezukosamp.game.R.attr.buttonStyle);
    }

    public j.t c(Context context, AttributeSet attributeSet) {
        return new j.t(context, attributeSet, com.nezukosamp.game.R.attr.checkboxStyle);
    }

    public j.h0 d(Context context, AttributeSet attributeSet) {
        return new j.h0(context, attributeSet);
    }

    public f1 e(Context context, AttributeSet attributeSet) {
        return new f1(context, attributeSet);
    }

    public final View f(Context context, String str, String str2) {
        String strConcat;
        o.k kVar = f3656h;
        Constructor constructor = (Constructor) kVar.getOrDefault(str, null);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    strConcat = str2.concat(str);
                } catch (Exception unused) {
                    return null;
                }
            } else {
                strConcat = str;
            }
            constructor = Class.forName(strConcat, false, context.getClassLoader()).asSubclass(View.class).getConstructor(f3650b);
            kVar.put(str, constructor);
        }
        constructor.setAccessible(true);
        return (View) constructor.newInstance(this.f3657a);
    }

    public final void g(TextView textView, String str) {
        if (textView != null) {
            return;
        }
        throw new IllegalStateException(getClass().getName() + " asked to inflate view for <" + str + ">, but returned null");
    }
}
