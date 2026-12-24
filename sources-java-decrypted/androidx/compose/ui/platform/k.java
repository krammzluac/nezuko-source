package androidx.compose.ui.platform;

import android.view.accessibility.AccessibilityNodeInfo;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f1024a = new k();

    public final void a(AccessibilityNodeInfo accessibilityNodeInfo, List<String> list) {
        v4.d.m(accessibilityNodeInfo, "node");
        v4.d.m(list, "data");
        accessibilityNodeInfo.setAvailableExtraData(list);
    }
}
