package m8;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f6586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f6589d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f6590e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p f6591f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p f6592g;

    public p() {
        this.f6586a = new byte[8192];
        this.f6590e = true;
        this.f6589d = false;
    }

    public final p a() {
        p pVar = this.f6591f;
        if (pVar == this) {
            pVar = null;
        }
        p pVar2 = this.f6592g;
        v4.d.j(pVar2);
        pVar2.f6591f = this.f6591f;
        p pVar3 = this.f6591f;
        v4.d.j(pVar3);
        pVar3.f6592g = this.f6592g;
        this.f6591f = null;
        this.f6592g = null;
        return pVar;
    }

    public final void b(p pVar) {
        pVar.f6592g = this;
        pVar.f6591f = this.f6591f;
        p pVar2 = this.f6591f;
        v4.d.j(pVar2);
        pVar2.f6592g = pVar;
        this.f6591f = pVar;
    }

    public final p c() {
        this.f6589d = true;
        return new p(this.f6586a, this.f6587b, this.f6588c, true);
    }

    public final void d(p pVar, int i9) {
        if (!pVar.f6590e) {
            throw new IllegalStateException("only owner can write".toString());
        }
        int i10 = pVar.f6588c;
        int i11 = i10 + i9;
        byte[] bArr = pVar.f6586a;
        if (i11 > 8192) {
            if (pVar.f6589d) {
                throw new IllegalArgumentException();
            }
            int i12 = pVar.f6587b;
            if (i11 - i12 > 8192) {
                throw new IllegalArgumentException();
            }
            z6.k.B(0, i12, i10, bArr, bArr);
            pVar.f6588c -= pVar.f6587b;
            pVar.f6587b = 0;
        }
        int i13 = pVar.f6588c;
        int i14 = this.f6587b;
        z6.k.B(i13, i14, i14 + i9, this.f6586a, bArr);
        pVar.f6588c += i9;
        this.f6587b += i9;
    }

    public p(byte[] bArr, int i9, int i10, boolean z) {
        v4.d.m(bArr, "data");
        this.f6586a = bArr;
        this.f6587b = i9;
        this.f6588c = i10;
        this.f6589d = z;
        this.f6590e = false;
    }
}
