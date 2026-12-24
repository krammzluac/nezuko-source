package r2;

import android.view.View;
import com.nezukosamp.game.R;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class r0 {
    public static void a(View view, w0 w0Var) {
        o.k kVar = (o.k) view.getTag(R.id.tag_unhandled_key_listeners);
        if (kVar == null) {
            kVar = new o.k();
            view.setTag(R.id.tag_unhandled_key_listeners, kVar);
        }
        Objects.requireNonNull(w0Var);
        View.OnUnhandledKeyEventListener q0Var = new q0();
        kVar.put(w0Var, q0Var);
        view.addOnUnhandledKeyEventListener(q0Var);
    }

    public static CharSequence b(View view) {
        return view.getAccessibilityPaneTitle();
    }

    public static boolean c(View view) {
        return view.isAccessibilityHeading();
    }

    public static boolean d(View view) {
        return view.isScreenReaderFocusable();
    }

    public static void e(View view, w0 w0Var) {
        View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
        o.k kVar = (o.k) view.getTag(R.id.tag_unhandled_key_listeners);
        if (kVar == null || (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) kVar.getOrDefault(w0Var, null)) == null) {
            return;
        }
        view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
    }

    public static <T> T f(View view, int i9) {
        return (T) view.requireViewById(i9);
    }

    public static void g(View view, boolean z) {
        view.setAccessibilityHeading(z);
    }

    public static void h(View view, CharSequence charSequence) {
        view.setAccessibilityPaneTitle(charSequence);
    }

    public static void i(View view, boolean z) {
        view.setScreenReaderFocusable(z);
    }
}
