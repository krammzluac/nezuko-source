package androidx.compose.ui.platform;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i1.k f928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i1.f f929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashSet f930c;

    public c0(i1.k kVar, Map map) {
        v4.d.m(kVar, "semanticsNode");
        v4.d.m(map, "currentSemanticsNodes");
        this.f928a = kVar;
        this.f929b = kVar.f5185f;
        this.f930c = new LinkedHashSet();
        List listF = kVar.f(false, true);
        int size = listF.size();
        for (int i9 = 0; i9 < size; i9++) {
            i1.k kVar2 = (i1.k) listF.get(i9);
            if (map.containsKey(Integer.valueOf(kVar2.f5186g))) {
                this.f930c.add(Integer.valueOf(kVar2.f5186g));
            }
        }
    }
}
