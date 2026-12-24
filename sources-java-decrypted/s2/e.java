package s2;

import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import java.util.WeakHashMap;
import r2.h0;
import r2.y0;

/* JADX INFO: loaded from: classes.dex */
public final class e implements AccessibilityManager.TouchExplorationStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f8448a;

    public e(d dVar) {
        this.f8448a = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            return this.f8448a.equals(((e) obj).f8448a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f8448a.hashCode();
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z) {
        v5.l lVar = (v5.l) ((f6.a) this.f8448a).f4363t;
        AutoCompleteTextView autoCompleteTextView = lVar.f9185h;
        if (autoCompleteTextView == null || autoCompleteTextView.getInputType() != 0) {
            return;
        }
        int i9 = z ? 2 : 1;
        WeakHashMap weakHashMap = y0.f7923a;
        h0.s(lVar.f9208d, i9);
    }
}
