package l1;

import android.text.Layout;
import android.text.TextUtils;
import java.text.Bidi;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Layout f6263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f6264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f6265c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean[] f6266d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public char[] f6267e;

    public f(Layout layout) {
        v4.d.m(layout, "layout");
        this.f6263a = layout;
        ArrayList arrayList = new ArrayList();
        int length = 0;
        do {
            CharSequence text = this.f6263a.getText();
            v4.d.l(text, "layout.text");
            int iG0 = r7.i.G0(text, '\n', length, false, 4);
            length = iG0 < 0 ? this.f6263a.getText().length() : iG0 + 1;
            arrayList.add(Integer.valueOf(length));
        } while (length < this.f6263a.getText().length());
        this.f6264b = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i9 = 0; i9 < size; i9++) {
            arrayList2.add(null);
        }
        this.f6265c = arrayList2;
        this.f6266d = new boolean[this.f6264b.size()];
        this.f6264b.size();
    }

    /* JADX WARN: Code duplicated, block: B:131:0x0202  */
    /* JADX WARN: Code duplicated, block: B:133:0x020c  */
    /* JADX WARN: Code duplicated, block: B:81:0x0161  */
    /* JADX WARN: Code duplicated, block: B:83:0x0165  */
    /* JADX WARN: Code duplicated, block: B:84:0x0168  */
    public final float a(int i9, boolean z, boolean z8) {
        int lineForOffset;
        boolean z9;
        Bidi bidi;
        Bidi bidi2;
        char[] cArr;
        int i10;
        int i11;
        boolean z10;
        int iB = i9;
        Layout layout = this.f6263a;
        if (!z8) {
            return z ? layout.getPrimaryHorizontal(iB) : layout.getSecondaryHorizontal(iB);
        }
        v4.d.m(layout, "<this>");
        if (iB <= 0) {
            lineForOffset = 0;
        } else if (iB >= layout.getText().length()) {
            lineForOffset = layout.getLineCount() - 1;
        } else {
            lineForOffset = layout.getLineForOffset(iB);
            int lineStart = layout.getLineStart(lineForOffset);
            int lineEnd = layout.getLineEnd(lineForOffset);
            if (lineStart == iB || lineEnd == iB) {
                if (lineStart == iB) {
                    if (z8) {
                        lineForOffset--;
                    }
                } else if (!z8) {
                    lineForOffset++;
                }
            }
        }
        int lineStart2 = layout.getLineStart(lineForOffset);
        int lineEnd2 = layout.getLineEnd(lineForOffset);
        if (iB != lineStart2 && iB != lineEnd2) {
            return z ? layout.getPrimaryHorizontal(iB) : layout.getSecondaryHorizontal(iB);
        }
        if (iB == 0 || iB == layout.getText().length()) {
            return z ? layout.getPrimaryHorizontal(iB) : layout.getSecondaryHorizontal(iB);
        }
        ArrayList arrayList = this.f6264b;
        int iF = v4.d.f(arrayList, Integer.valueOf(i9));
        int i12 = iF < 0 ? -(iF + 1) : iF + 1;
        if (z8 && i12 > 0) {
            int i13 = i12 - 1;
            if (iB == ((Number) arrayList.get(i13)).intValue()) {
                i12 = i13;
            }
        }
        boolean z11 = layout.getParagraphDirection(layout.getLineForOffset(i12 == 0 ? 0 : ((Number) arrayList.get(i12 + (-1))).intValue())) == -1;
        int iB2 = b(lineEnd2);
        int iIntValue = i12 == 0 ? 0 : ((Number) arrayList.get(i12 - 1)).intValue();
        int i14 = lineStart2 - iIntValue;
        int i15 = iB2 - iIntValue;
        boolean[] zArr = this.f6266d;
        boolean z12 = zArr[i12];
        ArrayList arrayList2 = this.f6265c;
        if (z12) {
            bidi2 = (Bidi) arrayList2.get(i12);
        } else {
            int iIntValue2 = i12 == 0 ? 0 : ((Number) arrayList.get(i12 - 1)).intValue();
            int iIntValue3 = ((Number) arrayList.get(i12)).intValue();
            int i16 = iIntValue3 - iIntValue2;
            char[] cArr2 = this.f6267e;
            if (cArr2 == null || cArr2.length < i16) {
                cArr2 = new char[i16];
            }
            TextUtils.getChars(layout.getText(), iIntValue2, iIntValue3, cArr2, 0);
            if (Bidi.requiresBidi(cArr2, 0, i16)) {
                bidi = new Bidi(cArr2, 0, null, 0, i16, layout.getParagraphDirection(layout.getLineForOffset(i12 == 0 ? 0 : ((Number) arrayList.get(i12 + (-1))).intValue())) == -1 ? 1 : 0);
                z9 = true;
                if (bidi.getRunCount() == 1) {
                }
                arrayList2.set(i12, bidi);
                zArr[i12] = z9;
                if (bidi != null) {
                    cArr = this.f6267e;
                    if (cArr2 == cArr) {
                        cArr2 = null;
                    } else {
                        cArr2 = cArr;
                    }
                }
                this.f6267e = cArr2;
                bidi2 = bidi;
            } else {
                z9 = true;
            }
            bidi = null;
            arrayList2.set(i12, bidi);
            zArr[i12] = z9;
            if (bidi != null) {
                cArr = this.f6267e;
                if (cArr2 == cArr) {
                    cArr2 = null;
                } else {
                    cArr2 = cArr;
                }
            }
            this.f6267e = cArr2;
            bidi2 = bidi;
        }
        Bidi bidiCreateLineBidi = bidi2 != null ? bidi2.createLineBidi(i14, i15) : null;
        if (bidiCreateLineBidi == null || bidiCreateLineBidi.getRunCount() == 1) {
            int i17 = lineForOffset;
            boolean z13 = z11;
            boolean zIsRtlCharAt = layout.isRtlCharAt(lineStart2);
            if (z || z13 == zIsRtlCharAt) {
                z13 = !z13;
            }
            return (iB != lineStart2 ? z13 : !z13) ? layout.getLineRight(i17) : layout.getLineLeft(i17);
        }
        int runCount = bidiCreateLineBidi.getRunCount();
        e[] eVarArr = new e[runCount];
        for (int i18 = 0; i18 < runCount; i18++) {
            eVarArr[i18] = new e(bidiCreateLineBidi.getRunStart(i18) + lineStart2, bidiCreateLineBidi.getRunLimit(i18) + lineStart2, bidiCreateLineBidi.getRunLevel(i18) % 2 == 1);
        }
        int runCount2 = bidiCreateLineBidi.getRunCount();
        byte[] bArr = new byte[runCount2];
        for (int i19 = 0; i19 < runCount2; i19++) {
            bArr[i19] = (byte) bidiCreateLineBidi.getRunLevel(i19);
        }
        Bidi.reorderVisually(bArr, 0, eVarArr, 0, runCount);
        if (iB != lineStart2) {
            int i20 = lineForOffset;
            boolean z14 = z11;
            if (iB > iB2) {
                iB = b(i9);
            }
            int i21 = 0;
            while (true) {
                if (i21 >= runCount) {
                    i10 = -1;
                    break;
                }
                if (eVarArr[i21].f6261b == iB) {
                    i10 = i21;
                    break;
                }
                i21++;
            }
            e eVar = eVarArr[i10];
            if (!z && z14 != eVar.f6262c) {
                z14 = !z14;
            }
            if (i10 == 0 && z14) {
                return layout.getLineLeft(i20);
            }
            if (i10 != runCount - 1 || z14) {
                return z14 ? layout.getPrimaryHorizontal(eVarArr[i10 - 1].f6261b) : layout.getPrimaryHorizontal(eVarArr[i10 + 1].f6261b);
            }
            return layout.getLineRight(i20);
        }
        int i22 = 0;
        while (true) {
            if (i22 >= runCount) {
                i11 = -1;
                break;
            }
            if (eVarArr[i22].f6260a == iB) {
                i11 = i22;
                break;
            }
            i22++;
        }
        e eVar2 = eVarArr[i11];
        if (!z) {
            z10 = z11;
            if (z10 == eVar2.f6262c) {
            }
            if (i11 != 0 && z10) {
                return layout.getLineLeft(lineForOffset);
            }
            int i23 = lineForOffset;
            if (i11 == runCount - 1 || z10) {
                return z10 ? layout.getPrimaryHorizontal(eVarArr[i11 - 1].f6260a) : layout.getPrimaryHorizontal(eVarArr[i11 + 1].f6260a);
            }
            return layout.getLineRight(i23);
        }
        z10 = z11;
        z10 = !z10;
        if (i11 != 0) {
        }
        int i24 = lineForOffset;
        if (i11 == runCount - 1) {
        }
        if (z10) {
        }
    }

    public final int b(int i9) {
        while (i9 > 0) {
            char cCharAt = this.f6263a.getText().charAt(i9 - 1);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != 5760 && ((8192 > cCharAt || cCharAt >= 8203 || cCharAt == 8199) && cCharAt != 8287 && cCharAt != 12288)) {
                break;
            }
            i9--;
        }
        return i9;
    }
}
