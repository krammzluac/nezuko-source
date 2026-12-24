package c0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class r2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f2608a = new ArrayList();

    public final Object a() {
        ArrayList arrayList = this.f2608a;
        return arrayList.remove(arrayList.size() - 1);
    }

    public final void b(Object obj) {
        this.f2608a.add(obj);
    }
}
