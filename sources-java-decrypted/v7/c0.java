package v7;

/* JADX INFO: loaded from: classes.dex */
public abstract class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.emoji2.text.r f9307a = new androidx.emoji2.text.r(1, "NO_VALUE");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final androidx.emoji2.text.r f9308b = new androidx.emoji2.text.r(1, "NONE");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final androidx.emoji2.text.r f9309c = new androidx.emoji2.text.r(1, "PENDING");

    public static b0 a(int i9, int i10, int i11) {
        u7.a aVar = u7.a.f9017t;
        if ((i11 & 1) != 0) {
            i9 = 0;
        }
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        int i12 = i11 & 4;
        u7.a aVar2 = u7.a.f9016s;
        if (i12 != 0) {
            aVar = aVar2;
        }
        if (i9 < 0) {
            throw new IllegalArgumentException(a2.a.k("replay cannot be negative, but was ", i9).toString());
        }
        if (i10 < 0) {
            throw new IllegalArgumentException(a2.a.k("extraBufferCapacity cannot be negative, but was ", i10).toString());
        }
        if (i9 <= 0 && i10 <= 0 && aVar != aVar2) {
            throw new IllegalArgumentException(("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy " + aVar).toString());
        }
        int i13 = i10 + i9;
        if (i13 < 0) {
            i13 = Integer.MAX_VALUE;
        }
        return new b0(i9, i13, aVar);
    }

    public static final p0 b(Object obj) {
        if (obj == null) {
            obj = w7.c.f10453b;
        }
        return new p0(obj);
    }

    public static final void c(Object[] objArr, long j5, Object obj) {
        objArr[(objArr.length - 1) & ((int) j5)] = obj;
    }

    public static final e d(y yVar, c7.j jVar, int i9, u7.a aVar) {
        return ((i9 == 0 || i9 == -3) && aVar == u7.a.f9016s) ? yVar : new w7.j(i9, jVar, aVar, yVar);
    }
}
