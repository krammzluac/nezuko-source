package l0;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class m implements Iterable, k7.a {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final m f6202w = new m(0, 0, 0, null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final long f6203s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final long f6204t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f6205u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int[] f6206v;

    public m(long j5, long j9, int i9, int[] iArr) {
        this.f6203s = j5;
        this.f6204t = j9;
        this.f6205u = i9;
        this.f6206v = iArr;
    }

    public final m b(m mVar) {
        int[] iArr;
        v4.d.m(mVar, "bits");
        m mVar2 = f6202w;
        if (mVar == mVar2) {
            return this;
        }
        if (this == mVar2) {
            return mVar2;
        }
        int i9 = this.f6205u;
        if (mVar.f6205u == i9 && mVar.f6206v == (iArr = this.f6206v)) {
            return new m(this.f6203s & (~mVar.f6203s), (~mVar.f6204t) & this.f6204t, i9, iArr);
        }
        Iterator it = mVar.iterator();
        m mVarD = this;
        while (it.hasNext()) {
            mVarD = mVarD.d(((Number) it.next()).intValue());
        }
        return mVarD;
    }

    public final m d(int i9) {
        int[] iArr;
        int iO;
        int i10 = this.f6205u;
        int i11 = i9 - i10;
        if (i11 >= 0 && i11 < 64) {
            long j5 = 1 << i11;
            long j9 = this.f6204t;
            if ((j9 & j5) != 0) {
                return new m(this.f6203s, j9 & (~j5), i10, this.f6206v);
            }
        } else if (i11 >= 64 && i11 < 128) {
            long j10 = 1 << (i11 - 64);
            long j11 = this.f6203s;
            if ((j11 & j10) != 0) {
                return new m(j11 & (~j10), this.f6204t, i10, this.f6206v);
            }
        } else if (i11 < 0 && (iArr = this.f6206v) != null && (iO = s7.z.o(iArr, i9)) >= 0) {
            int length = iArr.length;
            int i12 = length - 1;
            if (i12 == 0) {
                return new m(this.f6203s, this.f6204t, this.f6205u, null);
            }
            int[] iArr2 = new int[i12];
            if (iO > 0) {
                z6.k.C(0, 0, iO, iArr, iArr2);
            }
            if (iO < i12) {
                z6.k.C(iO, iO + 1, length, iArr, iArr2);
            }
            return new m(this.f6203s, this.f6204t, this.f6205u, iArr2);
        }
        return this;
    }

    public final boolean f(int i9) {
        int[] iArr;
        int i10 = i9 - this.f6205u;
        if (i10 >= 0 && i10 < 64) {
            return ((1 << i10) & this.f6204t) != 0;
        }
        if (i10 >= 64 && i10 < 128) {
            return ((1 << (i10 - 64)) & this.f6203s) != 0;
        }
        if (i10 <= 0 && (iArr = this.f6206v) != null) {
            return s7.z.o(iArr, i9) >= 0;
        }
        return false;
    }

    public final m g(m mVar) {
        int[] iArr;
        v4.d.m(mVar, "bits");
        m mVar2 = f6202w;
        if (mVar == mVar2) {
            return this;
        }
        if (this == mVar2) {
            return mVar;
        }
        int i9 = this.f6205u;
        if (mVar.f6205u == i9 && mVar.f6206v == (iArr = this.f6206v)) {
            return new m(this.f6203s | mVar.f6203s, this.f6204t | mVar.f6204t, i9, iArr);
        }
        if (this.f6206v == null) {
            Iterator it = iterator();
            while (it.hasNext()) {
                mVar = mVar.h(((Number) it.next()).intValue());
            }
            return mVar;
        }
        Iterator it2 = mVar.iterator();
        m mVarH = this;
        while (it2.hasNext()) {
            mVarH = mVarH.h(((Number) it2.next()).intValue());
        }
        return mVarH;
    }

    public final m h(int i9) {
        long j5;
        int i10;
        int i11 = this.f6205u;
        int i12 = i9 - i11;
        long j9 = this.f6204t;
        if (i12 < 0 || i12 >= 64) {
            long j10 = this.f6203s;
            if (i12 < 64 || i12 >= 128) {
                int[] iArrR0 = this.f6206v;
                if (i12 < 128) {
                    if (iArrR0 == null) {
                        return new m(j10, j9, i11, new int[]{i9});
                    }
                    int iO = s7.z.o(iArrR0, i9);
                    if (iO < 0) {
                        int i13 = -(iO + 1);
                        int length = iArrR0.length;
                        int[] iArr = new int[length + 1];
                        z6.k.C(0, 0, i13, iArrR0, iArr);
                        z6.k.C(i13 + 1, i13, length, iArrR0, iArr);
                        iArr[i13] = i9;
                        return new m(this.f6203s, this.f6204t, this.f6205u, iArr);
                    }
                } else if (!f(i9)) {
                    int i14 = ((i9 + 1) / 64) * 64;
                    int i15 = this.f6205u;
                    ArrayList arrayList = null;
                    long j11 = j10;
                    while (true) {
                        if (i15 >= i14) {
                            j5 = j9;
                            i10 = i15;
                            break;
                        }
                        if (j9 != 0) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                if (iArrR0 != null) {
                                    for (int i16 : iArrR0) {
                                        arrayList.add(Integer.valueOf(i16));
                                    }
                                }
                            }
                            for (int i17 = 0; i17 < 64; i17++) {
                                if (((1 << i17) & j9) != 0) {
                                    arrayList.add(Integer.valueOf(i17 + i15));
                                }
                            }
                        }
                        if (j11 == 0) {
                            i10 = i14;
                            j5 = 0;
                            break;
                        }
                        i15 += 64;
                        j9 = j11;
                        j11 = 0;
                    }
                    if (arrayList != null) {
                        iArrR0 = z6.o.R0(arrayList);
                    }
                    return new m(j11, j5, i10, iArrR0).h(i9);
                }
            } else {
                long j12 = 1 << (i12 - 64);
                if ((j10 & j12) == 0) {
                    return new m(j10 | j12, j9, i11, this.f6206v);
                }
            }
        } else {
            long j13 = 1 << i12;
            if ((j9 & j13) == 0) {
                return new m(this.f6203s, j9 | j13, i11, this.f6206v);
            }
        }
        return this;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        l lVar = new l(this, null);
        q7.h hVar = new q7.h();
        hVar.f7476u = v4.d.z(hVar, hVar, lVar);
        return hVar;
    }

    public final String toString() {
        CharSequence charSequenceValueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" [");
        ArrayList arrayList = new ArrayList(r7.e.y0(this));
        Iterator it = iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).intValue()));
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "");
        int size = arrayList.size();
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = arrayList.get(i10);
            i9++;
            if (i9 > 1) {
                sb2.append((CharSequence) ", ");
            }
            if (obj == null || (obj instanceof CharSequence)) {
                charSequenceValueOf = (CharSequence) obj;
            } else {
                if (obj instanceof Character) {
                    sb2.append(((Character) obj).charValue());
                } else {
                    charSequenceValueOf = String.valueOf(obj);
                }
            }
            sb2.append(charSequenceValueOf);
        }
        sb2.append((CharSequence) "");
        String string = sb2.toString();
        v4.d.l(string, "fastJoinTo(StringBuilder…form)\n        .toString()");
        sb.append(string);
        sb.append(']');
        return sb.toString();
    }
}
