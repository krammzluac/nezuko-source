package h8;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4914b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4918f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4919g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final m8.e f4921i;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f4920h = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4913a = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4915c = 4096;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c[] f4916d = new c[8];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4917e = 7;

    public e(m8.e eVar) {
        this.f4921i = eVar;
    }

    public final void a(int i9) {
        int i10;
        if (i9 > 0) {
            int length = this.f4916d.length - 1;
            int i11 = 0;
            while (true) {
                i10 = this.f4917e;
                if (length < i10 || i9 <= 0) {
                    break;
                }
                c cVar = this.f4916d[length];
                v4.d.j(cVar);
                i9 -= cVar.f4896a;
                int i12 = this.f4919g;
                c cVar2 = this.f4916d[length];
                v4.d.j(cVar2);
                this.f4919g = i12 - cVar2.f4896a;
                this.f4918f--;
                i11++;
                length--;
            }
            c[] cVarArr = this.f4916d;
            int i13 = i10 + 1;
            System.arraycopy(cVarArr, i13, cVarArr, i13 + i11, this.f4918f);
            c[] cVarArr2 = this.f4916d;
            int i14 = this.f4917e + 1;
            Arrays.fill(cVarArr2, i14, i14 + i11, (Object) null);
            this.f4917e += i11;
        }
    }

    public final void b(c cVar) {
        int i9 = this.f4915c;
        int i10 = cVar.f4896a;
        if (i10 > i9) {
            z6.k.H(this.f4916d);
            this.f4917e = this.f4916d.length - 1;
            this.f4918f = 0;
            this.f4919g = 0;
            return;
        }
        a((this.f4919g + i10) - i9);
        int i11 = this.f4918f + 1;
        c[] cVarArr = this.f4916d;
        if (i11 > cVarArr.length) {
            c[] cVarArr2 = new c[cVarArr.length * 2];
            System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
            this.f4917e = this.f4916d.length - 1;
            this.f4916d = cVarArr2;
        }
        int i12 = this.f4917e;
        this.f4917e = i12 - 1;
        this.f4916d[i12] = cVar;
        this.f4918f++;
        this.f4919g += i10;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x008d  */
    public final void c(m8.h hVar) throws EOFException {
        int iB;
        v4.d.m(hVar, "data");
        boolean z = this.f4920h;
        m8.e eVar = this.f4921i;
        int i9 = 0;
        if (z) {
            int[] iArr = d0.f4910a;
            int iB2 = hVar.b();
            long j5 = 0;
            for (int i10 = 0; i10 < iB2; i10++) {
                byte bE = hVar.e(i10);
                byte[] bArr = b8.c.f2346a;
                j5 += (long) d0.f4911b[bE & 255];
            }
            if (((int) ((j5 + ((long) 7)) >> 3)) < hVar.b()) {
                m8.e eVar2 = new m8.e();
                int[] iArr2 = d0.f4910a;
                int iB3 = hVar.b();
                long j9 = 0;
                int i11 = 0;
                while (i9 < iB3) {
                    byte bE2 = hVar.e(i9);
                    byte[] bArr2 = b8.c.f2346a;
                    int i12 = bE2 & 255;
                    int i13 = d0.f4910a[i12];
                    byte b9 = d0.f4911b[i12];
                    j9 = (j9 << b9) | ((long) i13);
                    i11 += b9;
                    while (i11 >= 8) {
                        i11 -= 8;
                        eVar2.H((int) (j9 >> i11));
                    }
                    i9++;
                }
                if (i11 > 0) {
                    eVar2.H((int) ((255 >>> i11) | (j9 << (8 - i11))));
                }
                hVar = eVar2.i(eVar2.f6562t);
                iB = hVar.b();
                i9 = 128;
            } else {
                iB = hVar.b();
            }
        } else {
            iB = hVar.b();
        }
        e(iB, 127, i9);
        eVar.y(hVar);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0070  */
    /* JADX WARN: Code duplicated, block: B:29:0x0079  */
    /* JADX WARN: Code duplicated, block: B:31:0x0088  */
    /* JADX WARN: Code duplicated, block: B:34:0x009f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:55:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00a9 A[SYNTHETIC] */
    public final void d(ArrayList arrayList) throws EOFException {
        int length;
        int length2;
        m8.h hVar;
        int i9;
        int length3;
        c cVar;
        c cVar2;
        if (this.f4914b) {
            int i10 = this.f4913a;
            if (i10 < this.f4915c) {
                e(i10, 31, 32);
            }
            this.f4914b = false;
            this.f4913a = Integer.MAX_VALUE;
            e(this.f4915c, 31, 32);
        }
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            c cVar3 = (c) arrayList.get(i11);
            m8.h hVarH = cVar3.f4897b.h();
            Integer num = (Integer) f.f4924b.get(hVarH);
            m8.h hVar2 = cVar3.f4898c;
            if (num != null) {
                int iIntValue = num.intValue();
                length2 = iIntValue + 1;
                if (2 <= length2 && 7 >= length2) {
                    c[] cVarArr = f.f4923a;
                    if (v4.d.c(cVarArr[iIntValue].f4898c, hVar2)) {
                        length = length2;
                    } else if (v4.d.c(cVarArr[length2].f4898c, hVar2)) {
                        length2 = iIntValue + 2;
                        length = length2;
                    }
                    if (length2 == -1) {
                        length3 = this.f4916d.length;
                        for (i9 = this.f4917e + 1; i9 < length3; i9++) {
                            cVar = this.f4916d[i9];
                            v4.d.j(cVar);
                            if (v4.d.c(cVar.f4897b, hVarH)) {
                                cVar2 = this.f4916d[i9];
                                v4.d.j(cVar2);
                                if (v4.d.c(cVar2.f4898c, hVar2)) {
                                    length2 = f.f4923a.length + (i9 - this.f4917e);
                                    break;
                                } else if (length == -1) {
                                    length = (i9 - this.f4917e) + f.f4923a.length;
                                }
                            }
                        }
                    }
                    if (length2 != -1) {
                        e(length2, 127, 128);
                    } else {
                        if (length == -1) {
                            this.f4921i.H(64);
                            c(hVarH);
                        } else {
                            hVar = c.f4890d;
                            hVarH.getClass();
                            v4.d.m(hVar, "prefix");
                            if (hVarH.g(hVar, hVar.b()) || !(!v4.d.c(c.f4895i, hVarH))) {
                                e(length, 63, 64);
                            } else {
                                e(length, 15, 0);
                                c(hVar2);
                            }
                        }
                        c(hVar2);
                        b(cVar3);
                    }
                }
                length = length2;
            } else {
                length = -1;
            }
            length2 = -1;
            if (length2 == -1) {
                length3 = this.f4916d.length;
                while (i9 < length3) {
                    cVar = this.f4916d[i9];
                    v4.d.j(cVar);
                    if (v4.d.c(cVar.f4897b, hVarH)) {
                        cVar2 = this.f4916d[i9];
                        v4.d.j(cVar2);
                        if (v4.d.c(cVar2.f4898c, hVar2)) {
                            length2 = f.f4923a.length + (i9 - this.f4917e);
                            break;
                        } else if (length == -1) {
                            length = (i9 - this.f4917e) + f.f4923a.length;
                        }
                    }
                }
            }
            if (length2 != -1) {
                e(length2, 127, 128);
            } else {
                if (length == -1) {
                    this.f4921i.H(64);
                    c(hVarH);
                } else {
                    hVar = c.f4890d;
                    hVarH.getClass();
                    v4.d.m(hVar, "prefix");
                    if (hVarH.g(hVar, hVar.b())) {
                    }
                    e(length, 63, 64);
                }
                c(hVar2);
                b(cVar3);
            }
        }
    }

    public final void e(int i9, int i10, int i11) {
        m8.e eVar = this.f4921i;
        if (i9 < i10) {
            eVar.H(i9 | i11);
            return;
        }
        eVar.H(i11 | i10);
        int i12 = i9 - i10;
        while (i12 >= 128) {
            eVar.H(128 | (i12 & 127));
            i12 >>>= 7;
        }
        eVar.H(i12);
    }
}
