package m8;

import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class m extends z6.d implements RandomAccess {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final h[] f6578s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int[] f6579t;

    public m(h[] hVarArr, int[] iArr) {
        this.f6578s = hVarArr;
        this.f6579t = iArr;
    }

    @Override // z6.a
    public final int b() {
        return this.f6578s.length;
    }

    @Override // z6.a, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof h) {
            return super.contains((h) obj);
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i9) {
        return this.f6578s[i9];
    }

    @Override // z6.d, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof h) {
            return super.indexOf((h) obj);
        }
        return -1;
    }

    @Override // z6.d, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof h) {
            return super.lastIndexOf((h) obj);
        }
        return -1;
    }
}
