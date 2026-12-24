package r2;

import android.os.Bundle;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeProvider;
import com.nezukosamp.game.R;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final View.AccessibilityDelegate f7829c = new View.AccessibilityDelegate();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View.AccessibilityDelegate f7830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f7831b;

    public c() {
        this(f7829c);
    }

    public boolean a(View view, AccessibilityEvent accessibilityEvent) {
        return this.f7830a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public androidx.recyclerview.widget.p0 b(View view) {
        AccessibilityNodeProvider accessibilityNodeProviderA = b.a(this.f7830a, view);
        if (accessibilityNodeProviderA != null) {
            return new androidx.recyclerview.widget.p0(3, accessibilityNodeProviderA);
        }
        return null;
    }

    public void c(View view, AccessibilityEvent accessibilityEvent) {
        this.f7830a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public void d(View view, s2.k kVar) {
        this.f7830a.onInitializeAccessibilityNodeInfo(view, kVar.f8467a);
    }

    public void e(View view, AccessibilityEvent accessibilityEvent) {
        this.f7830a.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public boolean f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f7830a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    public boolean g(View view, int i9, Bundle bundle) {
        boolean zB;
        WeakReference weakReference;
        ClickableSpan clickableSpan;
        List listEmptyList = (List) view.getTag(R.id.tag_accessibility_actions);
        if (listEmptyList == null) {
            listEmptyList = Collections.emptyList();
        }
        boolean z = false;
        int i10 = 0;
        while (true) {
            if (i10 < listEmptyList.size()) {
                s2.i iVar = (s2.i) listEmptyList.get(i10);
                if (iVar.a() == i9) {
                    s2.w wVar = iVar.f8464d;
                    if (wVar != null) {
                        Class cls = iVar.f8463c;
                        if (cls != null) {
                            try {
                                a2.a.v(cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
                                throw null;
                            } catch (Exception e9) {
                                Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: ".concat(cls.getName()), e9);
                            }
                        }
                        zB = wVar.b(view);
                        break;
                    }
                } else {
                    i10++;
                }
            }
            zB = false;
            break;
        }
        if (!zB) {
            zB = b.b(this.f7830a, view, i9, bundle);
        }
        if (zB || i9 != R.id.accessibility_action_clickable_span || bundle == null) {
            return zB;
        }
        int i11 = bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1);
        SparseArray sparseArray = (SparseArray) view.getTag(R.id.tag_accessibility_clickable_spans);
        if (sparseArray != null && (weakReference = (WeakReference) sparseArray.get(i11)) != null && (clickableSpan = (ClickableSpan) weakReference.get()) != null) {
            CharSequence text = view.createAccessibilityNodeInfo().getText();
            ClickableSpan[] clickableSpanArr = text instanceof Spanned ? (ClickableSpan[]) ((Spanned) text).getSpans(0, text.length(), ClickableSpan.class) : null;
            for (int i12 = 0; clickableSpanArr != null && i12 < clickableSpanArr.length; i12++) {
                if (clickableSpan.equals(clickableSpanArr[i12])) {
                    clickableSpan.onClick(view);
                    z = true;
                    break;
                }
            }
        }
        return z;
    }

    public void h(View view, int i9) {
        this.f7830a.sendAccessibilityEvent(view, i9);
    }

    public void i(View view, AccessibilityEvent accessibilityEvent) {
        this.f7830a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }

    public c(View.AccessibilityDelegate accessibilityDelegate) {
        this.f7830a = accessibilityDelegate;
        this.f7831b = new a(this);
    }
}
