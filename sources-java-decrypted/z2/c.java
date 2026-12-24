package z2;

import android.graphics.Rect;
import java.util.Comparator;
import s2.k;
import v1.s;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f10964a = new Rect();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f10965b = new Rect();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f10966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s f10967d;

    public c(boolean z, s sVar) {
        this.f10966c = z;
        this.f10967d = sVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        this.f10967d.getClass();
        Rect rect = this.f10964a;
        ((k) obj).d(rect);
        Rect rect2 = this.f10965b;
        ((k) obj2).d(rect2);
        int i9 = rect.top;
        int i10 = rect2.top;
        if (i9 < i10) {
            return -1;
        }
        if (i9 > i10) {
            return 1;
        }
        int i11 = rect.left;
        int i12 = rect2.left;
        boolean z = this.f10966c;
        if (i11 < i12) {
            return z ? 1 : -1;
        }
        if (i11 > i12) {
            return z ? -1 : 1;
        }
        int i13 = rect.bottom;
        int i14 = rect2.bottom;
        if (i13 < i14) {
            return -1;
        }
        if (i13 > i14) {
            return 1;
        }
        int i15 = rect.right;
        int i16 = rect2.right;
        if (i15 < i16) {
            return z ? 1 : -1;
        }
        if (i15 > i16) {
            return z ? -1 : 1;
        }
        return 0;
    }
}
