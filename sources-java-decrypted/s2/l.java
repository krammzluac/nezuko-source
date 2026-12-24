package s2;

import android.view.accessibility.AccessibilityNodeInfo;
import androidx.compose.ui.platform.a0;
import androidx.recyclerview.widget.p0;

/* JADX INFO: loaded from: classes.dex */
public class l extends a0 {
    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo findFocus(int i9) {
        k kVarD = ((p0) this.f910b).d(i9);
        if (kVarD == null) {
            return null;
        }
        return kVarD.f8467a;
    }
}
