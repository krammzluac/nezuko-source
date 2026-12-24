package androidx.compose.ui.platform;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f917b = new int[2];

    public final int[] c(int i9, int i10) {
        if (i9 < 0 || i10 < 0 || i9 == i10) {
            return null;
        }
        int[] iArr = this.f917b;
        iArr[0] = i9;
        iArr[1] = i10;
        return iArr;
    }

    public final String d() {
        String str = this.f916a;
        if (str != null) {
            return str;
        }
        v4.d.q0("text");
        throw null;
    }
}
