package androidx.emoji2.text;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ThreadLocal f1211d = new ThreadLocal();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h.h f1213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f1214c = 0;

    public a0(h.h hVar, int i9) {
        this.f1213b = hVar;
        this.f1212a = i9;
    }

    public final int a(int i9) {
        b3.a aVarC = c();
        int iA = aVarC.a(16);
        if (iA == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = aVarC.f2311b;
        int i10 = iA + aVarC.f2310a;
        return byteBuffer.getInt((i9 * 4) + byteBuffer.getInt(i10) + i10 + 4);
    }

    public final int b() {
        b3.a aVarC = c();
        int iA = aVarC.a(16);
        if (iA == 0) {
            return 0;
        }
        int i9 = iA + aVarC.f2310a;
        return aVarC.f2311b.getInt(aVarC.f2311b.getInt(i9) + i9);
    }

    public final b3.a c() {
        short s6;
        ThreadLocal threadLocal = f1211d;
        b3.a aVar = (b3.a) threadLocal.get();
        if (aVar == null) {
            aVar = new b3.a();
            threadLocal.set(aVar);
        }
        b3.b bVar = (b3.b) this.f1213b.f4733a;
        int iA = bVar.a(6);
        if (iA != 0) {
            int i9 = iA + bVar.f2310a;
            int i10 = (this.f1212a * 4) + bVar.f2311b.getInt(i9) + i9 + 4;
            int i11 = bVar.f2311b.getInt(i10) + i10;
            ByteBuffer byteBuffer = bVar.f2311b;
            aVar.f2311b = byteBuffer;
            if (byteBuffer != null) {
                aVar.f2310a = i11;
                int i12 = i11 - byteBuffer.getInt(i11);
                aVar.f2312c = i12;
                s6 = aVar.f2311b.getShort(i12);
            } else {
                s6 = 0;
                aVar.f2310a = 0;
                aVar.f2312c = 0;
            }
            aVar.f2313d = s6;
        }
        return aVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        b3.a aVarC = c();
        int iA = aVarC.a(4);
        sb.append(Integer.toHexString(iA != 0 ? aVarC.f2311b.getInt(iA + aVarC.f2310a) : 0));
        sb.append(", codepoints:");
        int iB = b();
        for (int i9 = 0; i9 < iB; i9++) {
            sb.append(Integer.toHexString(a(i9)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
