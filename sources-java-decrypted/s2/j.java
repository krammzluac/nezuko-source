package s2;

import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8465a;

    public j(AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo) {
        this.f8465a = collectionItemInfo;
    }

    public static j a(int i9, int i10, int i11, int i12, boolean z) {
        return new j(AccessibilityNodeInfo.CollectionItemInfo.obtain(i9, i10, i11, i12, false, z));
    }
}
