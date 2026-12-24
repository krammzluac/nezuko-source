package androidx.compose.ui.platform;

import android.view.View;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class g3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g3 f990a = new g3();

    public final Map<Integer, Integer> a(View view) {
        v4.d.m(view, "view");
        Map<Integer, Integer> attributeSourceResourceMap = view.getAttributeSourceResourceMap();
        v4.d.l(attributeSourceResourceMap, "view.attributeSourceResourceMap");
        return attributeSourceResourceMap;
    }
}
