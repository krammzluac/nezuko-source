package q;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f7200a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29};

    public static boolean a(h hVar, long j5) {
        return j5 >= hVar.c();
    }

    public static /* synthetic */ int b(int i9, int i10) {
        if (i9 == 0 || i10 == 0) {
            throw null;
        }
        return i9 - i10;
    }

    public static /* synthetic */ boolean c(int i9, int i10) {
        if (i9 != 0) {
            return i9 == i10;
        }
        throw null;
    }

    public static /* synthetic */ void d(c7.h hVar) {
        if (hVar != null) {
            throw new ClassCastException();
        }
    }

    public static /* synthetic */ int e(int i9) {
        if (i9 != 0) {
            return i9 - 1;
        }
        throw null;
    }

    public static /* synthetic */ String f(int i9) {
        if (i9 != 1) {
            return i9 != 2 ? "null" : "Finished";
        }
        return "BoundReached";
    }

    public static /* synthetic */ int[] g(int i9) {
        int[] iArr = new int[i9];
        System.arraycopy(f7200a, 0, iArr, 0, i9);
        return iArr;
    }
}
