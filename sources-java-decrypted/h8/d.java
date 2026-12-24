package h8;

import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m8.o f4903b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4906e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4907f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4908g = 4096;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4909h = 4096;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f4902a = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c[] f4904c = new c[8];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4905d = 7;

    public d(w wVar) {
        this.f4903b = new m8.o(wVar);
    }

    public final int a(int i9) {
        int i10;
        int i11 = 0;
        if (i9 > 0) {
            int length = this.f4904c.length;
            while (true) {
                length--;
                i10 = this.f4905d;
                if (length < i10 || i9 <= 0) {
                    break;
                }
                c cVar = this.f4904c[length];
                v4.d.j(cVar);
                int i12 = cVar.f4896a;
                i9 -= i12;
                this.f4907f -= i12;
                this.f4906e--;
                i11++;
            }
            c[] cVarArr = this.f4904c;
            int i13 = i10 + 1;
            System.arraycopy(cVarArr, i13, cVarArr, i13 + i11, this.f4906e);
            this.f4905d += i11;
        }
        return i11;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001f  */
    /* JADX WARN: Code duplicated, block: B:7:0x000e  */
    /* JADX WARN: Code duplicated, block: B:9:0x001a  */
    public final m8.h b(int i9) throws IOException {
        int length;
        c[] cVarArr;
        c cVar;
        if (i9 < 0) {
            length = this.f4905d + 1 + (i9 - f.f4923a.length);
            if (length >= 0) {
                cVarArr = this.f4904c;
                if (length < cVarArr.length) {
                    cVar = cVarArr[length];
                    v4.d.j(cVar);
                }
            }
            throw new IOException("Header index too large " + (i9 + 1));
        }
        c[] cVarArr2 = f.f4923a;
        if (i9 > cVarArr2.length - 1) {
            length = this.f4905d + 1 + (i9 - f.f4923a.length);
            if (length >= 0) {
                cVarArr = this.f4904c;
                if (length < cVarArr.length) {
                    cVar = cVarArr[length];
                    v4.d.j(cVar);
                }
            }
            throw new IOException("Header index too large " + (i9 + 1));
        }
        cVar = cVarArr2[i9];
        return cVar.f4897b;
    }

    public final void c(c cVar) {
        this.f4902a.add(cVar);
        int i9 = this.f4909h;
        int i10 = cVar.f4896a;
        if (i10 > i9) {
            z6.k.H(this.f4904c);
            this.f4905d = this.f4904c.length - 1;
            this.f4906e = 0;
            this.f4907f = 0;
            return;
        }
        a((this.f4907f + i10) - i9);
        int i11 = this.f4906e + 1;
        c[] cVarArr = this.f4904c;
        if (i11 > cVarArr.length) {
            c[] cVarArr2 = new c[cVarArr.length * 2];
            System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
            this.f4905d = this.f4904c.length - 1;
            this.f4904c = cVarArr2;
        }
        int i12 = this.f4905d;
        this.f4905d = i12 - 1;
        this.f4904c[i12] = cVar;
        this.f4906e++;
        this.f4907f += i10;
    }

    public final m8.h d() {
        int i9;
        m8.o oVar = this.f4903b;
        byte bF = oVar.F();
        byte[] bArr = b8.c.f2346a;
        int i10 = bF & 255;
        int i11 = 0;
        boolean z = (bF & 128) == 128;
        long jE = e(i10, 127);
        if (!z) {
            return oVar.i(jE);
        }
        m8.e eVar = new m8.e();
        int[] iArr = d0.f4910a;
        v4.d.m(oVar, "source");
        c0 c0Var = d0.f4912c;
        c0 c0Var2 = c0Var;
        int i12 = 0;
        for (long j5 = 0; j5 < jE; j5++) {
            byte bF2 = oVar.F();
            byte[] bArr2 = b8.c.f2346a;
            i11 = (i11 << 8) | (bF2 & 255);
            i12 += 8;
            while (i12 >= 8) {
                int i13 = i12 - 8;
                c0[] c0VarArr = c0Var2.f4899a;
                v4.d.j(c0VarArr);
                c0Var2 = c0VarArr[(i11 >>> i13) & 255];
                v4.d.j(c0Var2);
                if (c0Var2.f4899a == null) {
                    eVar.H(c0Var2.f4900b);
                    i12 -= c0Var2.f4901c;
                    c0Var2 = c0Var;
                } else {
                    i12 = i13;
                }
            }
        }
        while (i12 > 0) {
            c0[] c0VarArr2 = c0Var2.f4899a;
            v4.d.j(c0VarArr2);
            c0 c0Var3 = c0VarArr2[(i11 << (8 - i12)) & 255];
            v4.d.j(c0Var3);
            if (c0Var3.f4899a != null || (i9 = c0Var3.f4901c) > i12) {
                break;
            }
            eVar.H(c0Var3.f4900b);
            i12 -= i9;
            c0Var2 = c0Var;
        }
        return eVar.i(eVar.f6562t);
    }

    public final int e(int i9, int i10) {
        int i11 = i9 & i10;
        if (i11 < i10) {
            return i11;
        }
        int i12 = 0;
        while (true) {
            byte bF = this.f4903b.F();
            byte[] bArr = b8.c.f2346a;
            int i13 = bF & 255;
            if ((bF & 128) == 0) {
                return i10 + (i13 << i12);
            }
            i10 += (bF & 127) << i12;
            i12 += 7;
        }
    }
}
