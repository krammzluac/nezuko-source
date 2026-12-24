package k1;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f5770a = 0;

    static {
        int i9 = 6 & 2;
        z6.q qVar = z6.q.f11103s;
        z6.q qVar2 = i9 != 0 ? qVar : null;
        if ((6 & 4) == 0) {
            qVar = null;
        }
        v4.d.m(qVar2, "spanStyles");
        v4.d.m(qVar, "paragraphStyles");
    }

    public static final ArrayList a(int i9, int i10, List list) {
        if (i9 > i10) {
            throw new IllegalArgumentException(("start (" + i9 + ") should be less than or equal to end (" + i10 + ')').toString());
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = list.get(i11);
            b bVar = (b) obj;
            if (b(i9, i10, bVar.f5761b, bVar.f5762c)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i12 = 0; i12 < size2; i12++) {
            b bVar2 = (b) arrayList.get(i12);
            arrayList2.add(new b(bVar2.f5760a, Math.max(i9, bVar2.f5761b) - i9, Math.min(i10, bVar2.f5762c) - i9, bVar2.f5763d));
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        return arrayList2;
    }

    public static final boolean b(int i9, int i10, int i11, int i12) {
        if (Math.max(i9, i11) < Math.min(i10, i12)) {
            return true;
        }
        if (i9 <= i11 && i12 <= i10) {
            if (i10 != i12) {
                return true;
            }
            if ((i11 == i12) == (i9 == i10)) {
                return true;
            }
        }
        if (i11 <= i9 && i10 <= i12) {
            if (i12 != i10) {
                return true;
            }
            if ((i9 == i10) == (i11 == i12)) {
                return true;
            }
        }
        return false;
    }
}
