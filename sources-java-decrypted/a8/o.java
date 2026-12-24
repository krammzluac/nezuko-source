package a8;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f458a = new ArrayList(20);

    public final void a(String str, String str2) {
        v4.d.m(str, "name");
        v4.d.m(str2, "value");
        ArrayList arrayList = this.f458a;
        arrayList.add(str);
        arrayList.add(r7.i.Z0(str2).toString());
    }

    public final p b() {
        Object[] array = this.f458a.toArray(new String[0]);
        if (array != null) {
            return new p((String[]) array);
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    public final void c(String str) {
        int i9 = 0;
        while (true) {
            ArrayList arrayList = this.f458a;
            if (i9 >= arrayList.size()) {
                return;
            }
            if (r7.i.C0(str, (String) arrayList.get(i9))) {
                arrayList.remove(i9);
                arrayList.remove(i9);
                i9 -= 2;
            }
            i9 += 2;
        }
    }
}
