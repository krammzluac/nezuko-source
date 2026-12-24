package s1;

import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.BackgroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.ScaleXSpan;
import androidx.emoji2.text.b0;
import c0.s2;
import g1.d0;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;
import k1.l;
import k1.m;
import k1.o;
import k1.p;
import k1.t;
import k1.z;
import p1.j;
import p1.k;
import r.p1;
import s0.c0;
import s0.g0;
import s0.n;
import v1.q;
import v1.r;
import w0.g1;

/* JADX INFO: loaded from: classes.dex */
public final class c implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f8423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f8424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f8425d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p1.d f8426e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final w1.b f8427f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f8428g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CharSequence f8429h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final l1.g f8430i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public d.e f8431j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f8432k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f8433l;

    /* JADX WARN: Code duplicated, block: B:100:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:103:0x021b  */
    /* JADX WARN: Code duplicated, block: B:110:0x023d  */
    /* JADX WARN: Code duplicated, block: B:112:0x024d  */
    /* JADX WARN: Code duplicated, block: B:114:0x0256  */
    /* JADX WARN: Code duplicated, block: B:120:0x0270  */
    /* JADX WARN: Code duplicated, block: B:123:0x0279  */
    /* JADX WARN: Code duplicated, block: B:126:0x0283  */
    /* JADX WARN: Code duplicated, block: B:129:0x0288  */
    /* JADX WARN: Code duplicated, block: B:133:0x0293  */
    /* JADX WARN: Code duplicated, block: B:135:0x0296 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:138:0x029c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:140:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:142:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:143:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:145:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:146:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:149:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:151:0x02e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:152:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:153:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:155:0x0300  */
    /* JADX WARN: Code duplicated, block: B:158:0x0326  */
    /* JADX WARN: Code duplicated, block: B:161:0x0340  */
    /* JADX WARN: Code duplicated, block: B:164:0x0349  */
    /* JADX WARN: Code duplicated, block: B:171:0x0363  */
    /* JADX WARN: Code duplicated, block: B:173:0x0367  */
    /* JADX WARN: Code duplicated, block: B:174:0x036a  */
    /* JADX WARN: Code duplicated, block: B:177:0x037c  */
    /* JADX WARN: Code duplicated, block: B:180:0x038a  */
    /* JADX WARN: Code duplicated, block: B:184:0x0392  */
    /* JADX WARN: Code duplicated, block: B:188:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:19:0x0081  */
    /* JADX WARN: Code duplicated, block: B:202:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:210:0x0413  */
    /* JADX WARN: Code duplicated, block: B:212:0x0424  */
    /* JADX WARN: Code duplicated, block: B:214:0x042f  */
    /* JADX WARN: Code duplicated, block: B:221:0x044d  */
    /* JADX WARN: Code duplicated, block: B:222:0x0457  */
    /* JADX WARN: Code duplicated, block: B:224:0x0462  */
    /* JADX WARN: Code duplicated, block: B:225:0x0469  */
    /* JADX WARN: Code duplicated, block: B:228:0x047c  */
    /* JADX WARN: Code duplicated, block: B:229:0x0481  */
    /* JADX WARN: Code duplicated, block: B:22:0x008a  */
    /* JADX WARN: Code duplicated, block: B:231:0x0487  */
    /* JADX WARN: Code duplicated, block: B:232:0x048e  */
    /* JADX WARN: Code duplicated, block: B:234:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:237:0x04be  */
    /* JADX WARN: Code duplicated, block: B:239:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:241:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:245:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:249:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:252:0x0526  */
    /* JADX WARN: Code duplicated, block: B:254:0x052d  */
    /* JADX WARN: Code duplicated, block: B:257:0x053b  */
    /* JADX WARN: Code duplicated, block: B:259:0x055c  */
    /* JADX WARN: Code duplicated, block: B:261:0x0567 A[LOOP:5: B:260:0x0565->B:261:0x0567, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:264:0x0578 A[LOOP:6: B:263:0x0576->B:264:0x0578, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:267:0x059a  */
    /* JADX WARN: Code duplicated, block: B:269:0x059f  */
    /* JADX WARN: Code duplicated, block: B:271:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:273:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:274:0x05b8  */
    /* JADX WARN: Code duplicated, block: B:276:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:278:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:287:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:292:0x0616  */
    /* JADX WARN: Code duplicated, block: B:294:0x0620  */
    /* JADX WARN: Code duplicated, block: B:300:0x0630  */
    /* JADX WARN: Code duplicated, block: B:346:0x0747  */
    /* JADX WARN: Code duplicated, block: B:348:0x074e  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:350:0x075c  */
    /* JADX WARN: Code duplicated, block: B:356:0x076c  */
    /* JADX WARN: Code duplicated, block: B:369:0x07bb  */
    /* JADX WARN: Code duplicated, block: B:371:0x07db A[LOOP:4: B:370:0x07d9->B:371:0x07db, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:374:0x07e9  */
    /* JADX WARN: Code duplicated, block: B:377:0x07f9  */
    /* JADX WARN: Code duplicated, block: B:402:0x05e7 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0124  */
    /* JADX WARN: Code duplicated, block: B:59:0x012c  */
    /* JADX WARN: Code duplicated, block: B:61:0x0132  */
    /* JADX WARN: Code duplicated, block: B:64:0x0143  */
    /* JADX WARN: Code duplicated, block: B:66:0x0147  */
    /* JADX WARN: Code duplicated, block: B:69:0x014d  */
    /* JADX WARN: Code duplicated, block: B:70:0x0150  */
    /* JADX WARN: Code duplicated, block: B:73:0x015a  */
    /* JADX WARN: Code duplicated, block: B:74:0x015d  */
    /* JADX WARN: Code duplicated, block: B:78:0x0172  */
    /* JADX WARN: Code duplicated, block: B:80:0x017e  */
    /* JADX WARN: Code duplicated, block: B:82:0x0184  */
    /* JADX WARN: Code duplicated, block: B:83:0x018a  */
    /* JADX WARN: Code duplicated, block: B:85:0x0192  */
    /* JADX WARN: Code duplicated, block: B:86:0x019b  */
    /* JADX WARN: Code duplicated, block: B:90:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:95:0x01b9  */
    /* JADX WARN: Instruction removed from duplicated block: B:369:0x07bb, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v24, types: [java.util.ArrayList] */
    public c(z zVar, p1.d dVar, w1.b bVar, String str, List list, List list2) {
        boolean zBooleanValue;
        Locale locale;
        int i9;
        boolean z;
        long j5;
        long jB;
        r1.d dVar2;
        String str2;
        q qVar;
        long jA;
        long j9;
        long j10;
        String str3;
        boolean z8;
        long j11;
        boolean z9;
        v1.a aVar;
        boolean z10;
        long j12;
        v1.a aVar2;
        t tVar;
        ?? arrayList;
        String str4;
        float textSize;
        z zVar2;
        List list3;
        w1.b bVar2;
        boolean z11;
        CharSequence charSequence;
        boolean zIsEmpty;
        m mVar;
        Spannable spannableString;
        t tVar2;
        v1.l lVar;
        v1.l lVar2;
        p pVar;
        float fC0;
        int i10;
        r rVar;
        List list4;
        v1.l lVar3;
        ArrayList arrayList2;
        int size;
        int i11;
        t tVar3;
        p1 p1Var;
        int size2;
        int i12;
        Integer[] numArr;
        int i13;
        int size3;
        int i14;
        Integer[] numArr2;
        int iIntValue;
        int i15;
        int iIntValue2;
        int size4;
        t tVarB;
        int i16;
        ArrayList arrayList3;
        int i17;
        Integer[] numArr3;
        int i18;
        int i19;
        int size5;
        boolean z12;
        int i20;
        int i21;
        int size6;
        int i22;
        int i23;
        int i24;
        int i25;
        v1.l lVar4;
        int i26;
        Object obj;
        k1.b bVar3;
        long j13;
        boolean zA;
        long j14;
        long jB2;
        long j15;
        float fC;
        long jB3;
        float fC2;
        int length;
        o oVar;
        CharSequence charSequence2;
        int size7;
        int i27;
        k1.b bVar4;
        r1.e eVar;
        r1.c cVarB;
        j jVar;
        int i28;
        k kVar;
        int i29;
        float fC3;
        c cVar = this;
        v4.d.m(str, "text");
        v4.d.m(zVar, "style");
        v4.d.m(dVar, "fontFamilyResolver");
        v4.d.m(bVar, "density");
        cVar.f8422a = str;
        cVar.f8423b = zVar;
        cVar.f8424c = list;
        cVar.f8425d = list2;
        cVar.f8426e = dVar;
        cVar.f8427f = bVar;
        d dVar3 = new d(bVar.getDensity());
        cVar.f8428g = dVar3;
        if (s4.h.e(zVar)) {
            f fVar = g.f8442a;
            f fVar2 = g.f8442a;
            s2 s2VarA = fVar2.f8441a;
            if (s2VarA == null) {
                if (androidx.emoji2.text.l.c()) {
                    s2VarA = fVar2.a();
                    fVar2.f8441a = s2VarA;
                } else {
                    s2VarA = h.f8443a;
                }
            }
            zBooleanValue = ((Boolean) s2VarA.getValue()).booleanValue();
        } else {
            zBooleanValue = false;
        }
        cVar.f8432k = zBooleanValue;
        m mVar2 = zVar.f5894b;
        v1.m mVar3 = mVar2.f5804b;
        t tVar4 = zVar.f5893a;
        r1.d dVar4 = tVar4.f5862k;
        int i30 = mVar3 != null ? mVar3.f9112a : 3;
        int i31 = 1;
        if (v1.m.a(i30, 4)) {
            i9 = 2;
        } else if (v1.m.a(i30, 5)) {
            i9 = 3;
        } else if (v1.m.a(i30, 1)) {
            i9 = 0;
        } else if (v1.m.a(i30, 2)) {
            i9 = 1;
        } else {
            if (!v1.m.a(i30, 3)) {
                throw new IllegalStateException("Invalid TextDirection.".toString());
            }
            if (dVar4 != null) {
                r1.a aVar3 = dVar4.b().f7809a;
                v4.d.k(aVar3, "null cannot be cast to non-null type androidx.compose.ui.text.intl.AndroidLocale");
                locale = aVar3.f7805a;
                locale = locale == null ? Locale.getDefault() : locale;
            }
            int i32 = p2.k.f7068a;
            int iA = p2.j.a(locale);
            if (iA == 0 || iA != 1) {
                i9 = 2;
            } else {
                i9 = 3;
            }
        }
        cVar.f8433l = i9;
        g1 g1Var = new g1(i31, cVar);
        v1.t tVar5 = mVar2.f5811i;
        tVar5 = tVar5 == null ? v1.t.f9123c : tVar5;
        dVar3.setFlags(tVar5.f9126b ? dVar3.getFlags() | 128 : dVar3.getFlags() & (-129));
        int i33 = tVar5.f9125a;
        if (i33 != 1) {
            if (i33 == 2) {
                dVar3.getFlags();
                dVar3.setHinting(1);
            } else if (i33 == 3) {
                dVar3.getFlags();
            } else {
                dVar3.getFlags();
            }
            z = !list.isEmpty();
            j5 = tVar4.f5853b;
            jB = w1.j.b(j5);
            if (w1.k.a(jB, 4294967296L)) {
                fC3 = w1.k.a(jB, 8589934592L) ? w1.j.c(j5) * dVar3.getTextSize() : fC3;
                if (a6.b.z(tVar4)) {
                    p1.l lVar5 = tVar4.f5854c;
                    lVar5 = lVar5 == null ? p1.l.f7031u : lVar5;
                    jVar = tVar4.f5855d;
                    if (jVar != null) {
                        i28 = jVar.f7028a;
                    } else {
                        i28 = 0;
                    }
                    j jVar2 = new j(i28);
                    kVar = tVar4.f5856e;
                    if (kVar != null) {
                        i29 = kVar.f7029a;
                    } else {
                        i29 = 1;
                    }
                    dVar3.setTypeface((Typeface) g1Var.z(tVar4.f5857f, lVar5, jVar2, new k(i29)));
                }
                dVar2 = tVar4.f5862k;
                if (dVar2 != null) {
                    eVar = r1.f.f7812a;
                    if (!v4.d.c(dVar2, eVar.a())) {
                        if (Build.VERSION.SDK_INT >= 24) {
                            t1.a.f8786a.b(dVar3, dVar2);
                        } else {
                            if (dVar2.f7810s.isEmpty()) {
                                cVarB = eVar.a().b();
                            } else {
                                cVarB = dVar2.b();
                            }
                            dVar3.setTextLocale(a6.b.K(cVarB));
                        }
                    }
                }
                str2 = tVar4.f5858g;
                if (str2 != null && !v4.d.c(str2, "")) {
                    dVar3.setFontFeatureSettings(str2);
                }
                qVar = tVar4.f5861j;
                if (qVar != null && !v4.d.c(qVar, q.f9116c)) {
                    dVar3.setTextScaleX(dVar3.getTextScaleX() * qVar.f9117a);
                    dVar3.setTextSkewX(dVar3.getTextSkewX() + qVar.f9118b);
                }
                v1.p pVar2 = tVar4.f5852a;
                jA = pVar2.a();
                j9 = s0.r.f8402g;
                if (jA != j9) {
                    s0.e eVar2 = dVar3.f8434a;
                    eVar2.c(jA);
                    eVar2.d(null);
                }
                dVar3.a(pVar2.b(), r0.f.f7802c, pVar2.c());
                dVar3.c(tVar4.f5865n);
                dVar3.d(tVar4.f5864m);
                dVar3.b(tVar4.f5866o);
                j10 = tVar4.f5859h;
                if (w1.k.a(w1.j.b(j10), 4294967296L) || w1.j.c(j10) == 0.0f) {
                    str3 = "text";
                    if (w1.k.a(w1.j.b(j10), 8589934592L)) {
                        dVar3.setLetterSpacing(w1.j.c(j10));
                    }
                } else {
                    float textScaleX = dVar3.getTextScaleX() * dVar3.getTextSize();
                    float fS = bVar.s(j10);
                    if (textScaleX != 0.0f) {
                        dVar3.setLetterSpacing(fS / textScaleX);
                    }
                    str3 = "text";
                }
                if (z || !w1.k.a(w1.j.b(j10), 4294967296L) || w1.j.c(j10) == 0.0f) {
                    z8 = false;
                } else {
                    z8 = true;
                }
                j11 = tVar4.f5863l;
                if (!s0.r.c(j11, j9) || s0.r.c(j11, s0.r.f8401f)) {
                    z9 = false;
                } else {
                    z9 = true;
                }
                aVar = tVar4.f5860i;
                if (aVar != null || Float.compare(aVar.f9092a, 0.0f) == 0) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (!z8 || z9 || z10) {
                    long j16 = z8 ? j10 : w1.j.f9617c;
                    if (z9) {
                        j12 = j11;
                    } else {
                        j12 = j9;
                    }
                    if (z10) {
                        aVar2 = aVar;
                    } else {
                        aVar2 = null;
                    }
                    tVar = new t(0L, 0L, (p1.l) null, (j) null, (k) null, (p1.e) null, (String) null, j16, aVar2, (q) null, (r1.d) null, j12, (v1.l) null, (c0) null, 13951);
                } else {
                    tVar = null;
                }
                if (tVar != null) {
                    size7 = list.size() + 1;
                    arrayList = new ArrayList(size7);
                    for (i27 = 0; i27 < size7; i27++) {
                        if (i27 == 0) {
                            bVar4 = new k1.b(0, cVar.f8422a.length(), tVar);
                        } else {
                            bVar4 = (k1.b) cVar.f8424c.get(i27 - 1);
                        }
                        arrayList.add(bVar4);
                    }
                } else {
                    arrayList = list;
                }
                str4 = cVar.f8422a;
                textSize = cVar.f8428g.getTextSize();
                zVar2 = cVar.f8423b;
                list3 = cVar.f8425d;
                bVar2 = cVar.f8427f;
                z11 = cVar.f8432k;
                a aVar4 = b.f8421a;
                v4.d.m(str4, str3);
                v4.d.m(zVar2, "contextTextStyle");
                v4.d.m(list3, "placeholders");
                v4.d.m(bVar2, "density");
                if (z11 || !androidx.emoji2.text.l.c()) {
                    charSequence = str4;
                } else {
                    androidx.emoji2.text.l lVarA = androidx.emoji2.text.l.a();
                    lVarA.getClass();
                    CharSequence charSequenceG = lVarA.g(0, str4.length(), str4);
                    v4.d.j(charSequenceG);
                    charSequence = charSequenceG;
                }
                zIsEmpty = arrayList.isEmpty();
                mVar = zVar2.f5894b;
                if (zIsEmpty || !list3.isEmpty() || !v4.d.c(mVar.f5806d, r.f9119c) || !s4.h.S(mVar.f5805c)) {
                    charSequence2 = charSequence;
                    if (charSequence instanceof Spannable) {
                        spannableString = (Spannable) charSequence;
                    } else {
                        spannableString = new SpannableString(charSequence);
                    }
                    tVar2 = zVar2.f5893a;
                    lVar = tVar2.f5864m;
                    lVar2 = v1.l.f9109c;
                    if (v4.d.c(lVar, lVar2)) {
                        s4.h.k0(spannableString, b.f8421a, 0, str4.length());
                    }
                    pVar = zVar2.f5895c;
                    if ((pVar != null || (oVar = pVar.f5818a) == null || oVar.f5817a) && mVar.f5808f == null) {
                        fC0 = s4.h.c0(mVar.f5805c, textSize, bVar2);
                        if (!Float.isNaN(fC0)) {
                            s4.h.k0(spannableString, new n1.g(fC0), 0, spannableString.length());
                        }
                    } else {
                        v1.j jVar3 = mVar.f5808f;
                        jVar3 = jVar3 == null ? v1.j.f9105b : jVar3;
                        v4.d.m(jVar3, "lineHeightStyle");
                        float fC1 = s4.h.c0(mVar.f5805c, textSize, bVar2);
                        if (!Float.isNaN(fC1)) {
                            if (spannableString.length() == 0) {
                                length = spannableString.length() + 1;
                            } else {
                                if (spannableString.length() == 0) {
                                    throw new NoSuchElementException("Char sequence is empty.");
                                }
                                if (spannableString.charAt(r7.i.D0(spannableString)) == '\n') {
                                    length = spannableString.length() + 1;
                                } else {
                                    length = spannableString.length();
                                }
                            }
                            i10 = 0;
                            s4.h.k0(spannableString, new n1.h(fC1, length, true, true, jVar3.f9106a), 0, spannableString.length());
                        }
                        rVar = mVar.f5806d;
                        if (rVar != null) {
                            long jL = s4.h.L(i10);
                            lVar3 = lVar2;
                            j13 = rVar.f9120a;
                            zA = w1.j.a(j13, jL);
                            j14 = rVar.f9121b;
                            list4 = list3;
                            if ((zA || !w1.j.a(j14, s4.h.L(0))) && !s4.h.S(j13) && !s4.h.S(j14)) {
                                jB2 = w1.j.b(j13);
                                if (w1.k.a(jB2, 4294967296L)) {
                                    fC = bVar2.s(j13);
                                    j15 = 8589934592L;
                                } else {
                                    j15 = 8589934592L;
                                    if (w1.k.a(jB2, 8589934592L)) {
                                        fC = w1.j.c(j13) * textSize;
                                    } else {
                                        fC = 0.0f;
                                    }
                                }
                                jB3 = w1.j.b(j14);
                                if (w1.k.a(jB3, 4294967296L)) {
                                    fC2 = bVar2.s(j14);
                                } else if (w1.k.a(jB3, j15)) {
                                    fC2 = w1.j.c(j14) * textSize;
                                } else {
                                    fC2 = 0.0f;
                                }
                                s4.h.k0(spannableString, new LeadingMarginSpan.Standard((int) Math.ceil(fC), (int) Math.ceil(fC2)), 0, spannableString.length());
                            }
                        } else {
                            list4 = list3;
                            lVar3 = lVar2;
                        }
                        arrayList2 = new ArrayList(arrayList.size());
                        size = arrayList.size();
                        for (i11 = 0; i11 < size; i11++) {
                            obj = arrayList.get(i11);
                            bVar3 = (k1.b) obj;
                            if (a6.b.z((t) bVar3.f5760a) || ((t) bVar3.f5760a).f5856e != null) {
                                arrayList2.add(obj);
                            }
                        }
                        if (a6.b.z(tVar2) && tVar2.f5856e == null) {
                            tVar3 = null;
                        } else {
                            tVar3 = new t(0L, 0L, tVar2.f5854c, tVar2.f5855d, tVar2.f5856e, tVar2.f5857f, (String) null, 0L, (v1.a) null, (q) null, (r1.d) null, 0L, (v1.l) null, (c0) null, 16323);
                        }
                        p1Var = new p1(spannableString, 7, g1Var);
                        if (arrayList2.size() <= 1) {
                            size2 = arrayList2.size();
                            i12 = size2 * 2;
                            numArr = new Integer[i12];
                            for (i13 = 0; i13 < i12; i13++) {
                                numArr[i13] = 0;
                            }
                            size3 = arrayList2.size();
                            for (i14 = 0; i14 < size3; i14++) {
                                k1.b bVar5 = (k1.b) arrayList2.get(i14);
                                numArr[i14] = Integer.valueOf(bVar5.f5761b);
                                numArr[i14 + size2] = Integer.valueOf(bVar5.f5762c);
                            }
                            numArr2 = numArr;
                            if (numArr2.length > 1) {
                                Arrays.sort(numArr2);
                            }
                            if (i12 != 0) {
                                throw new NoSuchElementException("Array is empty.");
                            }
                            iIntValue = numArr[0].intValue();
                            i15 = 0;
                            while (i15 < i12) {
                                iIntValue2 = numArr[i15].intValue();
                                if (iIntValue2 == iIntValue) {
                                    arrayList3 = arrayList2;
                                    i17 = i12;
                                    numArr3 = numArr;
                                } else {
                                    size4 = arrayList2.size();
                                    tVarB = tVar3;
                                    i16 = 0;
                                    while (i16 < size4) {
                                        ArrayList arrayList4 = arrayList2;
                                        k1.b bVar6 = (k1.b) arrayList2.get(i16);
                                        int i34 = i12;
                                        i18 = bVar6.f5761b;
                                        Integer[] numArr4 = numArr;
                                        i19 = bVar6.f5762c;
                                        if (i18 == i19 && k1.d.b(iIntValue, iIntValue2, i18, i19)) {
                                            t tVar6 = (t) bVar6.f5760a;
                                            tVarB = tVarB != null ? tVarB.b(tVar6) : tVar6;
                                        }
                                        i16++;
                                        arrayList2 = arrayList4;
                                        i12 = i34;
                                        numArr = numArr4;
                                    }
                                    arrayList3 = arrayList2;
                                    i17 = i12;
                                    numArr3 = numArr;
                                    if (tVarB != null) {
                                        p1Var.invoke(tVarB, Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
                                    }
                                    iIntValue = iIntValue2;
                                }
                                i15++;
                                arrayList2 = arrayList3;
                                i12 = i17;
                                numArr = numArr3;
                            }
                        } else if (!arrayList2.isEmpty()) {
                            t tVar7 = (t) ((k1.b) arrayList2.get(0)).f5760a;
                            p1Var.invoke(tVar3 != null ? tVar3.b(tVar7) : tVar7, Integer.valueOf(((k1.b) arrayList2.get(0)).f5761b), Integer.valueOf(((k1.b) arrayList2.get(0)).f5762c));
                        }
                        size5 = arrayList.size();
                        z12 = false;
                        i20 = 0;
                        while (i20 < size5) {
                            k1.b bVar7 = (k1.b) arrayList.get(i20);
                            i25 = bVar7.f5761b;
                            if (i25 >= 0 || i25 >= spannableString.length() || (i26 = bVar7.f5762c) <= i25 || i26 > spannableString.length()) {
                                lVar4 = lVar3;
                                size5 = size5;
                            } else {
                                int i35 = bVar7.f5761b;
                                int i36 = bVar7.f5762c;
                                t tVar8 = (t) bVar7.f5760a;
                                v1.a aVar5 = tVar8.f5860i;
                                if (aVar5 != null) {
                                    s4.h.k0(spannableString, new n1.a(aVar5.f9092a), i35, i36);
                                }
                                v1.p pVar3 = tVar8.f5852a;
                                s4.h.g0(spannableString, pVar3.a(), i35, i36);
                                n nVarB = pVar3.b();
                                float fC4 = pVar3.c();
                                if (nVarB != null) {
                                    if (nVarB instanceof g0) {
                                        s4.h.g0(spannableString, ((g0) nVarB).f8382a, i35, i36);
                                    } else if (nVarB instanceof s0.o) {
                                        s4.h.k0(spannableString, new u1.b((s0.o) nVarB, fC4), i35, i36);
                                    }
                                }
                                v1.l lVar6 = tVar8.f5864m;
                                if (lVar6 != null) {
                                    lVar4 = lVar3;
                                    boolean zA2 = lVar6.a(lVar4);
                                    int i37 = lVar6.f9111a;
                                    s4.h.k0(spannableString, new n1.l(zA2, (i37 | 2) == i37), i35, i36);
                                } else {
                                    lVar4 = lVar3;
                                }
                                s4.h.h0(spannableString, tVar8.f5853b, bVar2, i35, i36);
                                String str5 = tVar8.f5858g;
                                if (str5 != null) {
                                    s4.h.k0(spannableString, new n1.b(str5), i35, i36);
                                }
                                q qVar2 = tVar8.f5861j;
                                if (qVar2 != null) {
                                    s4.h.k0(spannableString, new ScaleXSpan(qVar2.f9117a), i35, i36);
                                    s4.h.k0(spannableString, new n1.k(qVar2.f9118b), i35, i36);
                                }
                                s4.h.j0(spannableString, tVar8.f5862k, i35, i36);
                                long j17 = s0.r.f8402g;
                                long j18 = tVar8.f5863l;
                                if (j18 != j17) {
                                    s4.h.k0(spannableString, new BackgroundColorSpan(androidx.compose.ui.graphics.a.l(j18)), i35, i36);
                                }
                                c0 c0Var = tVar8.f5865n;
                                if (c0Var != null) {
                                    int iL = androidx.compose.ui.graphics.a.l(c0Var.f8368a);
                                    long j19 = c0Var.f8369b;
                                    float fC5 = r0.c.c(j19);
                                    float fD = r0.c.d(j19);
                                    float f9 = c0Var.f8370c;
                                    s4.h.k0(spannableString, new n1.j(fC5, fD, f9 == 0.0f ? Float.MIN_VALUE : f9, iL), i35, i36);
                                }
                                u0.e eVar3 = tVar8.f5866o;
                                if (eVar3 != null) {
                                    s4.h.k0(spannableString, new u1.a(eVar3), i35, i36);
                                }
                                long j20 = tVar8.f5859h;
                                if (w1.k.a(w1.j.b(j20), 4294967296L) || w1.k.a(w1.j.b(j20), 8589934592L)) {
                                    z12 = true;
                                }
                            }
                            i20++;
                            size5 = size5;
                            lVar3 = lVar4;
                        }
                        if (z12) {
                            size6 = arrayList.size();
                            for (i22 = 0; i22 < size6; i22++) {
                                k1.b bVar8 = (k1.b) arrayList.get(i22);
                                i23 = bVar8.f5761b;
                                t tVar9 = (t) bVar8.f5760a;
                                if (i23 < 0 && i23 < spannableString.length() && (i24 = bVar8.f5762c) > i23 && i24 <= spannableString.length()) {
                                    long j21 = tVar9.f5859h;
                                    long jB4 = w1.j.b(j21);
                                    Object fVar3 = w1.k.a(jB4, 4294967296L) ? new n1.f(bVar2.s(j21)) : w1.k.a(jB4, 8589934592L) ? new n1.e(w1.j.c(j21)) : null;
                                    if (fVar3 != null) {
                                        s4.h.k0(spannableString, fVar3, i23, i24);
                                    }
                                }
                            }
                        }
                        if (list4.size() > 0) {
                            k1.b bVar9 = (k1.b) list4.get(0);
                            a2.a.v(bVar9.f5760a);
                            Object[] spans = spannableString.getSpans(bVar9.f5761b, bVar9.f5762c, b0.class);
                            v4.d.l(spans, "getSpans(start, end, EmojiSpan::class.java)");
                            for (Object obj2 : spans) {
                                spannableString.removeSpan((b0) obj2);
                            }
                            throw null;
                        }
                        cVar = this;
                        charSequence2 = spannableString;
                    }
                    i10 = 0;
                    rVar = mVar.f5806d;
                    if (rVar != null) {
                        long jL2 = s4.h.L(i10);
                        lVar3 = lVar2;
                        j13 = rVar.f9120a;
                        zA = w1.j.a(j13, jL2);
                        j14 = rVar.f9121b;
                        list4 = list3;
                        if (zA) {
                            jB2 = w1.j.b(j13);
                            if (w1.k.a(jB2, 4294967296L)) {
                                fC = bVar2.s(j13);
                                j15 = 8589934592L;
                            } else {
                                j15 = 8589934592L;
                                if (w1.k.a(jB2, 8589934592L)) {
                                    fC = w1.j.c(j13) * textSize;
                                } else {
                                    fC = 0.0f;
                                }
                            }
                            jB3 = w1.j.b(j14);
                            if (w1.k.a(jB3, 4294967296L)) {
                                fC2 = bVar2.s(j14);
                            } else if (w1.k.a(jB3, j15)) {
                                fC2 = w1.j.c(j14) * textSize;
                            } else {
                                fC2 = 0.0f;
                            }
                            s4.h.k0(spannableString, new LeadingMarginSpan.Standard((int) Math.ceil(fC), (int) Math.ceil(fC2)), 0, spannableString.length());
                        } else {
                            jB2 = w1.j.b(j13);
                            if (w1.k.a(jB2, 4294967296L)) {
                                fC = bVar2.s(j13);
                                j15 = 8589934592L;
                            } else {
                                j15 = 8589934592L;
                                if (w1.k.a(jB2, 8589934592L)) {
                                    fC = w1.j.c(j13) * textSize;
                                } else {
                                    fC = 0.0f;
                                }
                            }
                            jB3 = w1.j.b(j14);
                            if (w1.k.a(jB3, 4294967296L)) {
                                fC2 = bVar2.s(j14);
                            } else if (w1.k.a(jB3, j15)) {
                                fC2 = w1.j.c(j14) * textSize;
                            } else {
                                fC2 = 0.0f;
                            }
                            s4.h.k0(spannableString, new LeadingMarginSpan.Standard((int) Math.ceil(fC), (int) Math.ceil(fC2)), 0, spannableString.length());
                        }
                    } else {
                        list4 = list3;
                        lVar3 = lVar2;
                    }
                    arrayList2 = new ArrayList(arrayList.size());
                    size = arrayList.size();
                    while (i11 < size) {
                        obj = arrayList.get(i11);
                        bVar3 = (k1.b) obj;
                        if (a6.b.z((t) bVar3.f5760a)) {
                            arrayList2.add(obj);
                        } else {
                            arrayList2.add(obj);
                        }
                    }
                    if (a6.b.z(tVar2)) {
                        tVar3 = new t(0L, 0L, tVar2.f5854c, tVar2.f5855d, tVar2.f5856e, tVar2.f5857f, (String) null, 0L, (v1.a) null, (q) null, (r1.d) null, 0L, (v1.l) null, (c0) null, 16323);
                    } else {
                        tVar3 = new t(0L, 0L, tVar2.f5854c, tVar2.f5855d, tVar2.f5856e, tVar2.f5857f, (String) null, 0L, (v1.a) null, (q) null, (r1.d) null, 0L, (v1.l) null, (c0) null, 16323);
                    }
                    p1Var = new p1(spannableString, 7, g1Var);
                    if (arrayList2.size() <= 1) {
                        size2 = arrayList2.size();
                        i12 = size2 * 2;
                        numArr = new Integer[i12];
                        while (i13 < i12) {
                            numArr[i13] = 0;
                        }
                        size3 = arrayList2.size();
                        while (i14 < size3) {
                            k1.b bVar10 = (k1.b) arrayList2.get(i14);
                            numArr[i14] = Integer.valueOf(bVar10.f5761b);
                            numArr[i14 + size2] = Integer.valueOf(bVar10.f5762c);
                        }
                        numArr2 = numArr;
                        if (numArr2.length > 1) {
                            Arrays.sort(numArr2);
                        }
                        if (i12 != 0) {
                            throw new NoSuchElementException("Array is empty.");
                        }
                        iIntValue = numArr[0].intValue();
                        i15 = 0;
                        while (i15 < i12) {
                            iIntValue2 = numArr[i15].intValue();
                            if (iIntValue2 == iIntValue) {
                                arrayList3 = arrayList2;
                                i17 = i12;
                                numArr3 = numArr;
                            } else {
                                size4 = arrayList2.size();
                                tVarB = tVar3;
                                i16 = 0;
                                while (i16 < size4) {
                                    ArrayList arrayList5 = arrayList2;
                                    k1.b bVar11 = (k1.b) arrayList2.get(i16);
                                    int i38 = i12;
                                    i18 = bVar11.f5761b;
                                    Integer[] numArr5 = numArr;
                                    i19 = bVar11.f5762c;
                                    if (i18 == i19) {
                                    }
                                    i16++;
                                    arrayList2 = arrayList5;
                                    i12 = i38;
                                    numArr = numArr5;
                                }
                                arrayList3 = arrayList2;
                                i17 = i12;
                                numArr3 = numArr;
                                if (tVarB != null) {
                                    p1Var.invoke(tVarB, Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
                                }
                                iIntValue = iIntValue2;
                            }
                            i15++;
                            arrayList2 = arrayList3;
                            i12 = i17;
                            numArr = numArr3;
                        }
                    } else if (!arrayList2.isEmpty()) {
                        t tVar10 = (t) ((k1.b) arrayList2.get(0)).f5760a;
                        p1Var.invoke(tVar3 != null ? tVar3.b(tVar10) : tVar10, Integer.valueOf(((k1.b) arrayList2.get(0)).f5761b), Integer.valueOf(((k1.b) arrayList2.get(0)).f5762c));
                    }
                    size5 = arrayList.size();
                    z12 = false;
                    i20 = 0;
                    while (i20 < size5) {
                        k1.b bVar12 = (k1.b) arrayList.get(i20);
                        i25 = bVar12.f5761b;
                        if (i25 >= 0) {
                            lVar4 = lVar3;
                            size5 = size5;
                        } else {
                            lVar4 = lVar3;
                            size5 = size5;
                        }
                        i20++;
                        size5 = size5;
                        lVar3 = lVar4;
                    }
                    if (z12) {
                        size6 = arrayList.size();
                        while (i22 < size6) {
                            k1.b bVar13 = (k1.b) arrayList.get(i22);
                            i23 = bVar13.f5761b;
                            t tVar11 = (t) bVar13.f5760a;
                            if (i23 < 0) {
                            }
                        }
                    }
                    if (list4.size() > 0) {
                        k1.b bVar14 = (k1.b) list4.get(0);
                        a2.a.v(bVar14.f5760a);
                        Object[] spans2 = spannableString.getSpans(bVar14.f5761b, bVar14.f5762c, b0.class);
                        v4.d.l(spans2, "getSpans(start, end, EmojiSpan::class.java)");
                        while (i21 < r2) {
                            spannableString.removeSpan((b0) obj2);
                        }
                        throw null;
                    }
                    cVar = this;
                    charSequence2 = spannableString;
                }
                charSequence2 = charSequence;
                cVar.f8429h = charSequence2;
                cVar.f8430i = new l1.g(charSequence2, cVar.f8428g, cVar.f8433l);
            }
            fC3 = bVar.s(j5);
            dVar3.setTextSize(fC3);
            if (a6.b.z(tVar4)) {
                p1.l lVar7 = tVar4.f5854c;
                if (lVar7 == null) {
                }
                jVar = tVar4.f5855d;
                if (jVar != null) {
                    i28 = jVar.f7028a;
                } else {
                    i28 = 0;
                }
                j jVar4 = new j(i28);
                kVar = tVar4.f5856e;
                if (kVar != null) {
                    i29 = kVar.f7029a;
                } else {
                    i29 = 1;
                }
                dVar3.setTypeface((Typeface) g1Var.z(tVar4.f5857f, lVar7, jVar4, new k(i29)));
            }
            dVar2 = tVar4.f5862k;
            if (dVar2 != null) {
                eVar = r1.f.f7812a;
                if (!v4.d.c(dVar2, eVar.a())) {
                    if (Build.VERSION.SDK_INT >= 24) {
                        t1.a.f8786a.b(dVar3, dVar2);
                    } else {
                        if (dVar2.f7810s.isEmpty()) {
                            cVarB = eVar.a().b();
                        } else {
                            cVarB = dVar2.b();
                        }
                        dVar3.setTextLocale(a6.b.K(cVarB));
                    }
                }
            }
            str2 = tVar4.f5858g;
            if (str2 != null) {
                dVar3.setFontFeatureSettings(str2);
            }
            qVar = tVar4.f5861j;
            if (qVar != null) {
                dVar3.setTextScaleX(dVar3.getTextScaleX() * qVar.f9117a);
                dVar3.setTextSkewX(dVar3.getTextSkewX() + qVar.f9118b);
            }
            v1.p pVar4 = tVar4.f5852a;
            jA = pVar4.a();
            j9 = s0.r.f8402g;
            if (jA != j9) {
                s0.e eVar4 = dVar3.f8434a;
                eVar4.c(jA);
                eVar4.d(null);
            }
            dVar3.a(pVar4.b(), r0.f.f7802c, pVar4.c());
            dVar3.c(tVar4.f5865n);
            dVar3.d(tVar4.f5864m);
            dVar3.b(tVar4.f5866o);
            j10 = tVar4.f5859h;
            if (w1.k.a(w1.j.b(j10), 4294967296L)) {
                str3 = "text";
                if (w1.k.a(w1.j.b(j10), 8589934592L)) {
                    dVar3.setLetterSpacing(w1.j.c(j10));
                }
            } else {
                str3 = "text";
                if (w1.k.a(w1.j.b(j10), 8589934592L)) {
                    dVar3.setLetterSpacing(w1.j.c(j10));
                }
            }
            if (z) {
                z8 = false;
            } else {
                z8 = false;
            }
            j11 = tVar4.f5863l;
            if (s0.r.c(j11, j9)) {
                z9 = false;
            } else {
                z9 = false;
            }
            aVar = tVar4.f5860i;
            if (aVar != null) {
                z10 = false;
            } else {
                z10 = false;
            }
            if (z8) {
                long j110 = z8 ? j10 : w1.j.f9617c;
                if (z9) {
                    j12 = j11;
                } else {
                    j12 = j9;
                }
                if (z10) {
                    aVar2 = aVar;
                } else {
                    aVar2 = null;
                }
                tVar = new t(0L, 0L, (p1.l) null, (j) null, (k) null, (p1.e) null, (String) null, j110, aVar2, (q) null, (r1.d) null, j12, (v1.l) null, (c0) null, 13951);
            } else {
                long j111 = z8 ? j10 : w1.j.f9617c;
                if (z9) {
                    j12 = j11;
                } else {
                    j12 = j9;
                }
                if (z10) {
                    aVar2 = aVar;
                } else {
                    aVar2 = null;
                }
                tVar = new t(0L, 0L, (p1.l) null, (j) null, (k) null, (p1.e) null, (String) null, j111, aVar2, (q) null, (r1.d) null, j12, (v1.l) null, (c0) null, 13951);
            }
            if (tVar != null) {
                size7 = list.size() + 1;
                arrayList = new ArrayList(size7);
                while (i27 < size7) {
                    if (i27 == 0) {
                        bVar4 = new k1.b(0, cVar.f8422a.length(), tVar);
                    } else {
                        bVar4 = (k1.b) cVar.f8424c.get(i27 - 1);
                    }
                    arrayList.add(bVar4);
                }
            } else {
                arrayList = list;
            }
            str4 = cVar.f8422a;
            textSize = cVar.f8428g.getTextSize();
            zVar2 = cVar.f8423b;
            list3 = cVar.f8425d;
            bVar2 = cVar.f8427f;
            z11 = cVar.f8432k;
            a aVar6 = b.f8421a;
            v4.d.m(str4, str3);
            v4.d.m(zVar2, "contextTextStyle");
            v4.d.m(list3, "placeholders");
            v4.d.m(bVar2, "density");
            if (z11) {
                charSequence = str4;
            } else {
                charSequence = str4;
            }
            zIsEmpty = arrayList.isEmpty();
            mVar = zVar2.f5894b;
            if (zIsEmpty) {
                charSequence2 = charSequence;
                if (charSequence instanceof Spannable) {
                    spannableString = (Spannable) charSequence;
                } else {
                    spannableString = new SpannableString(charSequence);
                }
                tVar2 = zVar2.f5893a;
                lVar = tVar2.f5864m;
                lVar2 = v1.l.f9109c;
                if (v4.d.c(lVar, lVar2)) {
                    s4.h.k0(spannableString, b.f8421a, 0, str4.length());
                }
                pVar = zVar2.f5895c;
                if (pVar != null) {
                    fC0 = s4.h.c0(mVar.f5805c, textSize, bVar2);
                    if (!Float.isNaN(fC0)) {
                        s4.h.k0(spannableString, new n1.g(fC0), 0, spannableString.length());
                    }
                } else {
                    fC0 = s4.h.c0(mVar.f5805c, textSize, bVar2);
                    if (!Float.isNaN(fC0)) {
                        s4.h.k0(spannableString, new n1.g(fC0), 0, spannableString.length());
                    }
                }
                i10 = 0;
                rVar = mVar.f5806d;
                if (rVar != null) {
                    long jL3 = s4.h.L(i10);
                    lVar3 = lVar2;
                    j13 = rVar.f9120a;
                    zA = w1.j.a(j13, jL3);
                    j14 = rVar.f9121b;
                    list4 = list3;
                    if (zA) {
                        jB2 = w1.j.b(j13);
                        if (w1.k.a(jB2, 4294967296L)) {
                            fC = bVar2.s(j13);
                            j15 = 8589934592L;
                        } else {
                            j15 = 8589934592L;
                            if (w1.k.a(jB2, 8589934592L)) {
                                fC = w1.j.c(j13) * textSize;
                            } else {
                                fC = 0.0f;
                            }
                        }
                        jB3 = w1.j.b(j14);
                        if (w1.k.a(jB3, 4294967296L)) {
                            fC2 = bVar2.s(j14);
                        } else if (w1.k.a(jB3, j15)) {
                            fC2 = w1.j.c(j14) * textSize;
                        } else {
                            fC2 = 0.0f;
                        }
                        s4.h.k0(spannableString, new LeadingMarginSpan.Standard((int) Math.ceil(fC), (int) Math.ceil(fC2)), 0, spannableString.length());
                    } else {
                        jB2 = w1.j.b(j13);
                        if (w1.k.a(jB2, 4294967296L)) {
                            fC = bVar2.s(j13);
                            j15 = 8589934592L;
                        } else {
                            j15 = 8589934592L;
                            if (w1.k.a(jB2, 8589934592L)) {
                                fC = w1.j.c(j13) * textSize;
                            } else {
                                fC = 0.0f;
                            }
                        }
                        jB3 = w1.j.b(j14);
                        if (w1.k.a(jB3, 4294967296L)) {
                            fC2 = bVar2.s(j14);
                        } else if (w1.k.a(jB3, j15)) {
                            fC2 = w1.j.c(j14) * textSize;
                        } else {
                            fC2 = 0.0f;
                        }
                        s4.h.k0(spannableString, new LeadingMarginSpan.Standard((int) Math.ceil(fC), (int) Math.ceil(fC2)), 0, spannableString.length());
                    }
                } else {
                    list4 = list3;
                    lVar3 = lVar2;
                }
                arrayList2 = new ArrayList(arrayList.size());
                size = arrayList.size();
                while (i11 < size) {
                    obj = arrayList.get(i11);
                    bVar3 = (k1.b) obj;
                    if (a6.b.z((t) bVar3.f5760a)) {
                        arrayList2.add(obj);
                    } else {
                        arrayList2.add(obj);
                    }
                }
                if (a6.b.z(tVar2)) {
                    tVar3 = new t(0L, 0L, tVar2.f5854c, tVar2.f5855d, tVar2.f5856e, tVar2.f5857f, (String) null, 0L, (v1.a) null, (q) null, (r1.d) null, 0L, (v1.l) null, (c0) null, 16323);
                } else {
                    tVar3 = new t(0L, 0L, tVar2.f5854c, tVar2.f5855d, tVar2.f5856e, tVar2.f5857f, (String) null, 0L, (v1.a) null, (q) null, (r1.d) null, 0L, (v1.l) null, (c0) null, 16323);
                }
                p1Var = new p1(spannableString, 7, g1Var);
                if (arrayList2.size() <= 1) {
                    size2 = arrayList2.size();
                    i12 = size2 * 2;
                    numArr = new Integer[i12];
                    while (i13 < i12) {
                        numArr[i13] = 0;
                    }
                    size3 = arrayList2.size();
                    while (i14 < size3) {
                        k1.b bVar15 = (k1.b) arrayList2.get(i14);
                        numArr[i14] = Integer.valueOf(bVar15.f5761b);
                        numArr[i14 + size2] = Integer.valueOf(bVar15.f5762c);
                    }
                    numArr2 = numArr;
                    if (numArr2.length > 1) {
                        Arrays.sort(numArr2);
                    }
                    if (i12 != 0) {
                        throw new NoSuchElementException("Array is empty.");
                    }
                    iIntValue = numArr[0].intValue();
                    i15 = 0;
                    while (i15 < i12) {
                        iIntValue2 = numArr[i15].intValue();
                        if (iIntValue2 == iIntValue) {
                            arrayList3 = arrayList2;
                            i17 = i12;
                            numArr3 = numArr;
                        } else {
                            size4 = arrayList2.size();
                            tVarB = tVar3;
                            i16 = 0;
                            while (i16 < size4) {
                                ArrayList arrayList6 = arrayList2;
                                k1.b bVar16 = (k1.b) arrayList2.get(i16);
                                int i39 = i12;
                                i18 = bVar16.f5761b;
                                Integer[] numArr6 = numArr;
                                i19 = bVar16.f5762c;
                                if (i18 == i19) {
                                }
                                i16++;
                                arrayList2 = arrayList6;
                                i12 = i39;
                                numArr = numArr6;
                            }
                            arrayList3 = arrayList2;
                            i17 = i12;
                            numArr3 = numArr;
                            if (tVarB != null) {
                                p1Var.invoke(tVarB, Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
                            }
                            iIntValue = iIntValue2;
                        }
                        i15++;
                        arrayList2 = arrayList3;
                        i12 = i17;
                        numArr = numArr3;
                    }
                } else if (!arrayList2.isEmpty()) {
                    t tVar12 = (t) ((k1.b) arrayList2.get(0)).f5760a;
                    p1Var.invoke(tVar3 != null ? tVar3.b(tVar12) : tVar12, Integer.valueOf(((k1.b) arrayList2.get(0)).f5761b), Integer.valueOf(((k1.b) arrayList2.get(0)).f5762c));
                }
                size5 = arrayList.size();
                z12 = false;
                i20 = 0;
                while (i20 < size5) {
                    k1.b bVar17 = (k1.b) arrayList.get(i20);
                    i25 = bVar17.f5761b;
                    if (i25 >= 0) {
                        lVar4 = lVar3;
                        size5 = size5;
                    } else {
                        lVar4 = lVar3;
                        size5 = size5;
                    }
                    i20++;
                    size5 = size5;
                    lVar3 = lVar4;
                }
                if (z12) {
                    size6 = arrayList.size();
                    while (i22 < size6) {
                        k1.b bVar18 = (k1.b) arrayList.get(i22);
                        i23 = bVar18.f5761b;
                        t tVar13 = (t) bVar18.f5760a;
                        if (i23 < 0) {
                        }
                    }
                }
                if (list4.size() > 0) {
                    k1.b bVar19 = (k1.b) list4.get(0);
                    a2.a.v(bVar19.f5760a);
                    Object[] spans3 = spannableString.getSpans(bVar19.f5761b, bVar19.f5762c, b0.class);
                    v4.d.l(spans3, "getSpans(start, end, EmojiSpan::class.java)");
                    while (i21 < r2) {
                        spannableString.removeSpan((b0) obj2);
                    }
                    throw null;
                }
                cVar = this;
                charSequence2 = spannableString;
            } else {
                charSequence2 = charSequence;
                if (charSequence instanceof Spannable) {
                    spannableString = (Spannable) charSequence;
                } else {
                    spannableString = new SpannableString(charSequence);
                }
                tVar2 = zVar2.f5893a;
                lVar = tVar2.f5864m;
                lVar2 = v1.l.f9109c;
                if (v4.d.c(lVar, lVar2)) {
                    s4.h.k0(spannableString, b.f8421a, 0, str4.length());
                }
                pVar = zVar2.f5895c;
                if (pVar != null) {
                    fC0 = s4.h.c0(mVar.f5805c, textSize, bVar2);
                    if (!Float.isNaN(fC0)) {
                        s4.h.k0(spannableString, new n1.g(fC0), 0, spannableString.length());
                    }
                } else {
                    fC0 = s4.h.c0(mVar.f5805c, textSize, bVar2);
                    if (!Float.isNaN(fC0)) {
                        s4.h.k0(spannableString, new n1.g(fC0), 0, spannableString.length());
                    }
                }
                i10 = 0;
                rVar = mVar.f5806d;
                if (rVar != null) {
                    long jL4 = s4.h.L(i10);
                    lVar3 = lVar2;
                    j13 = rVar.f9120a;
                    zA = w1.j.a(j13, jL4);
                    j14 = rVar.f9121b;
                    list4 = list3;
                    if (zA) {
                        jB2 = w1.j.b(j13);
                        if (w1.k.a(jB2, 4294967296L)) {
                            fC = bVar2.s(j13);
                            j15 = 8589934592L;
                        } else {
                            j15 = 8589934592L;
                            if (w1.k.a(jB2, 8589934592L)) {
                                fC = w1.j.c(j13) * textSize;
                            } else {
                                fC = 0.0f;
                            }
                        }
                        jB3 = w1.j.b(j14);
                        if (w1.k.a(jB3, 4294967296L)) {
                            fC2 = bVar2.s(j14);
                        } else if (w1.k.a(jB3, j15)) {
                            fC2 = w1.j.c(j14) * textSize;
                        } else {
                            fC2 = 0.0f;
                        }
                        s4.h.k0(spannableString, new LeadingMarginSpan.Standard((int) Math.ceil(fC), (int) Math.ceil(fC2)), 0, spannableString.length());
                    } else {
                        jB2 = w1.j.b(j13);
                        if (w1.k.a(jB2, 4294967296L)) {
                            fC = bVar2.s(j13);
                            j15 = 8589934592L;
                        } else {
                            j15 = 8589934592L;
                            if (w1.k.a(jB2, 8589934592L)) {
                                fC = w1.j.c(j13) * textSize;
                            } else {
                                fC = 0.0f;
                            }
                        }
                        jB3 = w1.j.b(j14);
                        if (w1.k.a(jB3, 4294967296L)) {
                            fC2 = bVar2.s(j14);
                        } else if (w1.k.a(jB3, j15)) {
                            fC2 = w1.j.c(j14) * textSize;
                        } else {
                            fC2 = 0.0f;
                        }
                        s4.h.k0(spannableString, new LeadingMarginSpan.Standard((int) Math.ceil(fC), (int) Math.ceil(fC2)), 0, spannableString.length());
                    }
                } else {
                    list4 = list3;
                    lVar3 = lVar2;
                }
                arrayList2 = new ArrayList(arrayList.size());
                size = arrayList.size();
                while (i11 < size) {
                    obj = arrayList.get(i11);
                    bVar3 = (k1.b) obj;
                    if (a6.b.z((t) bVar3.f5760a)) {
                        arrayList2.add(obj);
                    } else {
                        arrayList2.add(obj);
                    }
                }
                if (a6.b.z(tVar2)) {
                    tVar3 = new t(0L, 0L, tVar2.f5854c, tVar2.f5855d, tVar2.f5856e, tVar2.f5857f, (String) null, 0L, (v1.a) null, (q) null, (r1.d) null, 0L, (v1.l) null, (c0) null, 16323);
                } else {
                    tVar3 = new t(0L, 0L, tVar2.f5854c, tVar2.f5855d, tVar2.f5856e, tVar2.f5857f, (String) null, 0L, (v1.a) null, (q) null, (r1.d) null, 0L, (v1.l) null, (c0) null, 16323);
                }
                p1Var = new p1(spannableString, 7, g1Var);
                if (arrayList2.size() <= 1) {
                    size2 = arrayList2.size();
                    i12 = size2 * 2;
                    numArr = new Integer[i12];
                    while (i13 < i12) {
                        numArr[i13] = 0;
                    }
                    size3 = arrayList2.size();
                    while (i14 < size3) {
                        k1.b bVar110 = (k1.b) arrayList2.get(i14);
                        numArr[i14] = Integer.valueOf(bVar110.f5761b);
                        numArr[i14 + size2] = Integer.valueOf(bVar110.f5762c);
                    }
                    numArr2 = numArr;
                    if (numArr2.length > 1) {
                        Arrays.sort(numArr2);
                    }
                    if (i12 != 0) {
                        throw new NoSuchElementException("Array is empty.");
                    }
                    iIntValue = numArr[0].intValue();
                    i15 = 0;
                    while (i15 < i12) {
                        iIntValue2 = numArr[i15].intValue();
                        if (iIntValue2 == iIntValue) {
                            arrayList3 = arrayList2;
                            i17 = i12;
                            numArr3 = numArr;
                        } else {
                            size4 = arrayList2.size();
                            tVarB = tVar3;
                            i16 = 0;
                            while (i16 < size4) {
                                ArrayList arrayList7 = arrayList2;
                                k1.b bVar111 = (k1.b) arrayList2.get(i16);
                                int i310 = i12;
                                i18 = bVar111.f5761b;
                                Integer[] numArr7 = numArr;
                                i19 = bVar111.f5762c;
                                if (i18 == i19) {
                                }
                                i16++;
                                arrayList2 = arrayList7;
                                i12 = i310;
                                numArr = numArr7;
                            }
                            arrayList3 = arrayList2;
                            i17 = i12;
                            numArr3 = numArr;
                            if (tVarB != null) {
                                p1Var.invoke(tVarB, Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
                            }
                            iIntValue = iIntValue2;
                        }
                        i15++;
                        arrayList2 = arrayList3;
                        i12 = i17;
                        numArr = numArr3;
                    }
                } else if (!arrayList2.isEmpty()) {
                    t tVar14 = (t) ((k1.b) arrayList2.get(0)).f5760a;
                    p1Var.invoke(tVar3 != null ? tVar3.b(tVar14) : tVar14, Integer.valueOf(((k1.b) arrayList2.get(0)).f5761b), Integer.valueOf(((k1.b) arrayList2.get(0)).f5762c));
                }
                size5 = arrayList.size();
                z12 = false;
                i20 = 0;
                while (i20 < size5) {
                    k1.b bVar112 = (k1.b) arrayList.get(i20);
                    i25 = bVar112.f5761b;
                    if (i25 >= 0) {
                        lVar4 = lVar3;
                        size5 = size5;
                    } else {
                        lVar4 = lVar3;
                        size5 = size5;
                    }
                    i20++;
                    size5 = size5;
                    lVar3 = lVar4;
                }
                if (z12) {
                    size6 = arrayList.size();
                    while (i22 < size6) {
                        k1.b bVar113 = (k1.b) arrayList.get(i22);
                        i23 = bVar113.f5761b;
                        t tVar15 = (t) bVar113.f5760a;
                        if (i23 < 0) {
                        }
                    }
                }
                if (list4.size() > 0) {
                    k1.b bVar114 = (k1.b) list4.get(0);
                    a2.a.v(bVar114.f5760a);
                    Object[] spans4 = spannableString.getSpans(bVar114.f5761b, bVar114.f5762c, b0.class);
                    v4.d.l(spans4, "getSpans(start, end, EmojiSpan::class.java)");
                    while (i21 < r2) {
                        spannableString.removeSpan((b0) obj2);
                    }
                    throw null;
                }
                cVar = this;
                charSequence2 = spannableString;
            }
            charSequence2 = charSequence;
            cVar.f8429h = charSequence2;
            cVar.f8430i = new l1.g(charSequence2, cVar.f8428g, cVar.f8433l);
        }
        dVar3.setFlags(dVar3.getFlags() | 64);
        dVar3.setHinting(0);
        z = !list.isEmpty();
        j5 = tVar4.f5853b;
        jB = w1.j.b(j5);
        if (w1.k.a(jB, 4294967296L)) {
            if (w1.k.a(jB, 8589934592L)) {
            }
            if (a6.b.z(tVar4)) {
                p1.l lVar8 = tVar4.f5854c;
                if (lVar8 == null) {
                }
                jVar = tVar4.f5855d;
                if (jVar != null) {
                    i28 = jVar.f7028a;
                } else {
                    i28 = 0;
                }
                j jVar5 = new j(i28);
                kVar = tVar4.f5856e;
                if (kVar != null) {
                    i29 = kVar.f7029a;
                } else {
                    i29 = 1;
                }
                dVar3.setTypeface((Typeface) g1Var.z(tVar4.f5857f, lVar8, jVar5, new k(i29)));
            }
            dVar2 = tVar4.f5862k;
            if (dVar2 != null) {
                eVar = r1.f.f7812a;
                if (!v4.d.c(dVar2, eVar.a())) {
                    if (Build.VERSION.SDK_INT >= 24) {
                        t1.a.f8786a.b(dVar3, dVar2);
                    } else {
                        if (dVar2.f7810s.isEmpty()) {
                            cVarB = eVar.a().b();
                        } else {
                            cVarB = dVar2.b();
                        }
                        dVar3.setTextLocale(a6.b.K(cVarB));
                    }
                }
            }
            str2 = tVar4.f5858g;
            if (str2 != null) {
                dVar3.setFontFeatureSettings(str2);
            }
            qVar = tVar4.f5861j;
            if (qVar != null) {
                dVar3.setTextScaleX(dVar3.getTextScaleX() * qVar.f9117a);
                dVar3.setTextSkewX(dVar3.getTextSkewX() + qVar.f9118b);
            }
            v1.p pVar5 = tVar4.f5852a;
            jA = pVar5.a();
            j9 = s0.r.f8402g;
            if (jA != j9) {
                s0.e eVar5 = dVar3.f8434a;
                eVar5.c(jA);
                eVar5.d(null);
            }
            dVar3.a(pVar5.b(), r0.f.f7802c, pVar5.c());
            dVar3.c(tVar4.f5865n);
            dVar3.d(tVar4.f5864m);
            dVar3.b(tVar4.f5866o);
            j10 = tVar4.f5859h;
            if (w1.k.a(w1.j.b(j10), 4294967296L)) {
                str3 = "text";
                if (w1.k.a(w1.j.b(j10), 8589934592L)) {
                    dVar3.setLetterSpacing(w1.j.c(j10));
                }
            } else {
                str3 = "text";
                if (w1.k.a(w1.j.b(j10), 8589934592L)) {
                    dVar3.setLetterSpacing(w1.j.c(j10));
                }
            }
            if (z) {
                z8 = false;
            } else {
                z8 = false;
            }
            j11 = tVar4.f5863l;
            if (s0.r.c(j11, j9)) {
                z9 = false;
            } else {
                z9 = false;
            }
            aVar = tVar4.f5860i;
            if (aVar != null) {
                z10 = false;
            } else {
                z10 = false;
            }
            if (z8) {
                long j112 = z8 ? j10 : w1.j.f9617c;
                if (z9) {
                    j12 = j11;
                } else {
                    j12 = j9;
                }
                if (z10) {
                    aVar2 = aVar;
                } else {
                    aVar2 = null;
                }
                tVar = new t(0L, 0L, (p1.l) null, (j) null, (k) null, (p1.e) null, (String) null, j112, aVar2, (q) null, (r1.d) null, j12, (v1.l) null, (c0) null, 13951);
            } else {
                long j113 = z8 ? j10 : w1.j.f9617c;
                if (z9) {
                    j12 = j11;
                } else {
                    j12 = j9;
                }
                if (z10) {
                    aVar2 = aVar;
                } else {
                    aVar2 = null;
                }
                tVar = new t(0L, 0L, (p1.l) null, (j) null, (k) null, (p1.e) null, (String) null, j113, aVar2, (q) null, (r1.d) null, j12, (v1.l) null, (c0) null, 13951);
            }
            if (tVar != null) {
                size7 = list.size() + 1;
                arrayList = new ArrayList(size7);
                while (i27 < size7) {
                    if (i27 == 0) {
                        bVar4 = new k1.b(0, cVar.f8422a.length(), tVar);
                    } else {
                        bVar4 = (k1.b) cVar.f8424c.get(i27 - 1);
                    }
                    arrayList.add(bVar4);
                }
            } else {
                arrayList = list;
            }
            str4 = cVar.f8422a;
            textSize = cVar.f8428g.getTextSize();
            zVar2 = cVar.f8423b;
            list3 = cVar.f8425d;
            bVar2 = cVar.f8427f;
            z11 = cVar.f8432k;
            a aVar7 = b.f8421a;
            v4.d.m(str4, str3);
            v4.d.m(zVar2, "contextTextStyle");
            v4.d.m(list3, "placeholders");
            v4.d.m(bVar2, "density");
            if (z11) {
                charSequence = str4;
            } else {
                charSequence = str4;
            }
            zIsEmpty = arrayList.isEmpty();
            mVar = zVar2.f5894b;
            if (zIsEmpty) {
                charSequence2 = charSequence;
                if (charSequence instanceof Spannable) {
                    spannableString = (Spannable) charSequence;
                } else {
                    spannableString = new SpannableString(charSequence);
                }
                tVar2 = zVar2.f5893a;
                lVar = tVar2.f5864m;
                lVar2 = v1.l.f9109c;
                if (v4.d.c(lVar, lVar2)) {
                    s4.h.k0(spannableString, b.f8421a, 0, str4.length());
                }
                pVar = zVar2.f5895c;
                if (pVar != null) {
                    fC0 = s4.h.c0(mVar.f5805c, textSize, bVar2);
                    if (!Float.isNaN(fC0)) {
                        s4.h.k0(spannableString, new n1.g(fC0), 0, spannableString.length());
                    }
                } else {
                    fC0 = s4.h.c0(mVar.f5805c, textSize, bVar2);
                    if (!Float.isNaN(fC0)) {
                        s4.h.k0(spannableString, new n1.g(fC0), 0, spannableString.length());
                    }
                }
                i10 = 0;
                rVar = mVar.f5806d;
                if (rVar != null) {
                    long jL5 = s4.h.L(i10);
                    lVar3 = lVar2;
                    j13 = rVar.f9120a;
                    zA = w1.j.a(j13, jL5);
                    j14 = rVar.f9121b;
                    list4 = list3;
                    if (zA) {
                        jB2 = w1.j.b(j13);
                        if (w1.k.a(jB2, 4294967296L)) {
                            fC = bVar2.s(j13);
                            j15 = 8589934592L;
                        } else {
                            j15 = 8589934592L;
                            if (w1.k.a(jB2, 8589934592L)) {
                                fC = w1.j.c(j13) * textSize;
                            } else {
                                fC = 0.0f;
                            }
                        }
                        jB3 = w1.j.b(j14);
                        if (w1.k.a(jB3, 4294967296L)) {
                            fC2 = bVar2.s(j14);
                        } else if (w1.k.a(jB3, j15)) {
                            fC2 = w1.j.c(j14) * textSize;
                        } else {
                            fC2 = 0.0f;
                        }
                        s4.h.k0(spannableString, new LeadingMarginSpan.Standard((int) Math.ceil(fC), (int) Math.ceil(fC2)), 0, spannableString.length());
                    } else {
                        jB2 = w1.j.b(j13);
                        if (w1.k.a(jB2, 4294967296L)) {
                            fC = bVar2.s(j13);
                            j15 = 8589934592L;
                        } else {
                            j15 = 8589934592L;
                            if (w1.k.a(jB2, 8589934592L)) {
                                fC = w1.j.c(j13) * textSize;
                            } else {
                                fC = 0.0f;
                            }
                        }
                        jB3 = w1.j.b(j14);
                        if (w1.k.a(jB3, 4294967296L)) {
                            fC2 = bVar2.s(j14);
                        } else if (w1.k.a(jB3, j15)) {
                            fC2 = w1.j.c(j14) * textSize;
                        } else {
                            fC2 = 0.0f;
                        }
                        s4.h.k0(spannableString, new LeadingMarginSpan.Standard((int) Math.ceil(fC), (int) Math.ceil(fC2)), 0, spannableString.length());
                    }
                } else {
                    list4 = list3;
                    lVar3 = lVar2;
                }
                arrayList2 = new ArrayList(arrayList.size());
                size = arrayList.size();
                while (i11 < size) {
                    obj = arrayList.get(i11);
                    bVar3 = (k1.b) obj;
                    if (a6.b.z((t) bVar3.f5760a)) {
                        arrayList2.add(obj);
                    } else {
                        arrayList2.add(obj);
                    }
                }
                if (a6.b.z(tVar2)) {
                    tVar3 = new t(0L, 0L, tVar2.f5854c, tVar2.f5855d, tVar2.f5856e, tVar2.f5857f, (String) null, 0L, (v1.a) null, (q) null, (r1.d) null, 0L, (v1.l) null, (c0) null, 16323);
                } else {
                    tVar3 = new t(0L, 0L, tVar2.f5854c, tVar2.f5855d, tVar2.f5856e, tVar2.f5857f, (String) null, 0L, (v1.a) null, (q) null, (r1.d) null, 0L, (v1.l) null, (c0) null, 16323);
                }
                p1Var = new p1(spannableString, 7, g1Var);
                if (arrayList2.size() <= 1) {
                    size2 = arrayList2.size();
                    i12 = size2 * 2;
                    numArr = new Integer[i12];
                    while (i13 < i12) {
                        numArr[i13] = 0;
                    }
                    size3 = arrayList2.size();
                    while (i14 < size3) {
                        k1.b bVar115 = (k1.b) arrayList2.get(i14);
                        numArr[i14] = Integer.valueOf(bVar115.f5761b);
                        numArr[i14 + size2] = Integer.valueOf(bVar115.f5762c);
                    }
                    numArr2 = numArr;
                    if (numArr2.length > 1) {
                        Arrays.sort(numArr2);
                    }
                    if (i12 != 0) {
                        throw new NoSuchElementException("Array is empty.");
                    }
                    iIntValue = numArr[0].intValue();
                    i15 = 0;
                    while (i15 < i12) {
                        iIntValue2 = numArr[i15].intValue();
                        if (iIntValue2 == iIntValue) {
                            arrayList3 = arrayList2;
                            i17 = i12;
                            numArr3 = numArr;
                        } else {
                            size4 = arrayList2.size();
                            tVarB = tVar3;
                            i16 = 0;
                            while (i16 < size4) {
                                ArrayList arrayList8 = arrayList2;
                                k1.b bVar116 = (k1.b) arrayList2.get(i16);
                                int i311 = i12;
                                i18 = bVar116.f5761b;
                                Integer[] numArr8 = numArr;
                                i19 = bVar116.f5762c;
                                if (i18 == i19) {
                                }
                                i16++;
                                arrayList2 = arrayList8;
                                i12 = i311;
                                numArr = numArr8;
                            }
                            arrayList3 = arrayList2;
                            i17 = i12;
                            numArr3 = numArr;
                            if (tVarB != null) {
                                p1Var.invoke(tVarB, Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
                            }
                            iIntValue = iIntValue2;
                        }
                        i15++;
                        arrayList2 = arrayList3;
                        i12 = i17;
                        numArr = numArr3;
                    }
                } else if (!arrayList2.isEmpty()) {
                    t tVar16 = (t) ((k1.b) arrayList2.get(0)).f5760a;
                    p1Var.invoke(tVar3 != null ? tVar3.b(tVar16) : tVar16, Integer.valueOf(((k1.b) arrayList2.get(0)).f5761b), Integer.valueOf(((k1.b) arrayList2.get(0)).f5762c));
                }
                size5 = arrayList.size();
                z12 = false;
                i20 = 0;
                while (i20 < size5) {
                    k1.b bVar117 = (k1.b) arrayList.get(i20);
                    i25 = bVar117.f5761b;
                    if (i25 >= 0) {
                        lVar4 = lVar3;
                        size5 = size5;
                    } else {
                        lVar4 = lVar3;
                        size5 = size5;
                    }
                    i20++;
                    size5 = size5;
                    lVar3 = lVar4;
                }
                if (z12) {
                    size6 = arrayList.size();
                    while (i22 < size6) {
                        k1.b bVar118 = (k1.b) arrayList.get(i22);
                        i23 = bVar118.f5761b;
                        t tVar17 = (t) bVar118.f5760a;
                        if (i23 < 0) {
                        }
                    }
                }
                if (list4.size() > 0) {
                    k1.b bVar119 = (k1.b) list4.get(0);
                    a2.a.v(bVar119.f5760a);
                    Object[] spans5 = spannableString.getSpans(bVar119.f5761b, bVar119.f5762c, b0.class);
                    v4.d.l(spans5, "getSpans(start, end, EmojiSpan::class.java)");
                    while (i21 < r2) {
                        spannableString.removeSpan((b0) obj2);
                    }
                    throw null;
                }
                cVar = this;
                charSequence2 = spannableString;
            } else {
                charSequence2 = charSequence;
                if (charSequence instanceof Spannable) {
                    spannableString = (Spannable) charSequence;
                } else {
                    spannableString = new SpannableString(charSequence);
                }
                tVar2 = zVar2.f5893a;
                lVar = tVar2.f5864m;
                lVar2 = v1.l.f9109c;
                if (v4.d.c(lVar, lVar2)) {
                    s4.h.k0(spannableString, b.f8421a, 0, str4.length());
                }
                pVar = zVar2.f5895c;
                if (pVar != null) {
                    fC0 = s4.h.c0(mVar.f5805c, textSize, bVar2);
                    if (!Float.isNaN(fC0)) {
                        s4.h.k0(spannableString, new n1.g(fC0), 0, spannableString.length());
                    }
                } else {
                    fC0 = s4.h.c0(mVar.f5805c, textSize, bVar2);
                    if (!Float.isNaN(fC0)) {
                        s4.h.k0(spannableString, new n1.g(fC0), 0, spannableString.length());
                    }
                }
                i10 = 0;
                rVar = mVar.f5806d;
                if (rVar != null) {
                    long jL6 = s4.h.L(i10);
                    lVar3 = lVar2;
                    j13 = rVar.f9120a;
                    zA = w1.j.a(j13, jL6);
                    j14 = rVar.f9121b;
                    list4 = list3;
                    if (zA) {
                        jB2 = w1.j.b(j13);
                        if (w1.k.a(jB2, 4294967296L)) {
                            fC = bVar2.s(j13);
                            j15 = 8589934592L;
                        } else {
                            j15 = 8589934592L;
                            if (w1.k.a(jB2, 8589934592L)) {
                                fC = w1.j.c(j13) * textSize;
                            } else {
                                fC = 0.0f;
                            }
                        }
                        jB3 = w1.j.b(j14);
                        if (w1.k.a(jB3, 4294967296L)) {
                            fC2 = bVar2.s(j14);
                        } else if (w1.k.a(jB3, j15)) {
                            fC2 = w1.j.c(j14) * textSize;
                        } else {
                            fC2 = 0.0f;
                        }
                        s4.h.k0(spannableString, new LeadingMarginSpan.Standard((int) Math.ceil(fC), (int) Math.ceil(fC2)), 0, spannableString.length());
                    } else {
                        jB2 = w1.j.b(j13);
                        if (w1.k.a(jB2, 4294967296L)) {
                            fC = bVar2.s(j13);
                            j15 = 8589934592L;
                        } else {
                            j15 = 8589934592L;
                            if (w1.k.a(jB2, 8589934592L)) {
                                fC = w1.j.c(j13) * textSize;
                            } else {
                                fC = 0.0f;
                            }
                        }
                        jB3 = w1.j.b(j14);
                        if (w1.k.a(jB3, 4294967296L)) {
                            fC2 = bVar2.s(j14);
                        } else if (w1.k.a(jB3, j15)) {
                            fC2 = w1.j.c(j14) * textSize;
                        } else {
                            fC2 = 0.0f;
                        }
                        s4.h.k0(spannableString, new LeadingMarginSpan.Standard((int) Math.ceil(fC), (int) Math.ceil(fC2)), 0, spannableString.length());
                    }
                } else {
                    list4 = list3;
                    lVar3 = lVar2;
                }
                arrayList2 = new ArrayList(arrayList.size());
                size = arrayList.size();
                while (i11 < size) {
                    obj = arrayList.get(i11);
                    bVar3 = (k1.b) obj;
                    if (a6.b.z((t) bVar3.f5760a)) {
                        arrayList2.add(obj);
                    } else {
                        arrayList2.add(obj);
                    }
                }
                if (a6.b.z(tVar2)) {
                    tVar3 = new t(0L, 0L, tVar2.f5854c, tVar2.f5855d, tVar2.f5856e, tVar2.f5857f, (String) null, 0L, (v1.a) null, (q) null, (r1.d) null, 0L, (v1.l) null, (c0) null, 16323);
                } else {
                    tVar3 = new t(0L, 0L, tVar2.f5854c, tVar2.f5855d, tVar2.f5856e, tVar2.f5857f, (String) null, 0L, (v1.a) null, (q) null, (r1.d) null, 0L, (v1.l) null, (c0) null, 16323);
                }
                p1Var = new p1(spannableString, 7, g1Var);
                if (arrayList2.size() <= 1) {
                    size2 = arrayList2.size();
                    i12 = size2 * 2;
                    numArr = new Integer[i12];
                    while (i13 < i12) {
                        numArr[i13] = 0;
                    }
                    size3 = arrayList2.size();
                    while (i14 < size3) {
                        k1.b bVar1110 = (k1.b) arrayList2.get(i14);
                        numArr[i14] = Integer.valueOf(bVar1110.f5761b);
                        numArr[i14 + size2] = Integer.valueOf(bVar1110.f5762c);
                    }
                    numArr2 = numArr;
                    if (numArr2.length > 1) {
                        Arrays.sort(numArr2);
                    }
                    if (i12 != 0) {
                        throw new NoSuchElementException("Array is empty.");
                    }
                    iIntValue = numArr[0].intValue();
                    i15 = 0;
                    while (i15 < i12) {
                        iIntValue2 = numArr[i15].intValue();
                        if (iIntValue2 == iIntValue) {
                            arrayList3 = arrayList2;
                            i17 = i12;
                            numArr3 = numArr;
                        } else {
                            size4 = arrayList2.size();
                            tVarB = tVar3;
                            i16 = 0;
                            while (i16 < size4) {
                                ArrayList arrayList9 = arrayList2;
                                k1.b bVar1111 = (k1.b) arrayList2.get(i16);
                                int i312 = i12;
                                i18 = bVar1111.f5761b;
                                Integer[] numArr9 = numArr;
                                i19 = bVar1111.f5762c;
                                if (i18 == i19) {
                                }
                                i16++;
                                arrayList2 = arrayList9;
                                i12 = i312;
                                numArr = numArr9;
                            }
                            arrayList3 = arrayList2;
                            i17 = i12;
                            numArr3 = numArr;
                            if (tVarB != null) {
                                p1Var.invoke(tVarB, Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
                            }
                            iIntValue = iIntValue2;
                        }
                        i15++;
                        arrayList2 = arrayList3;
                        i12 = i17;
                        numArr = numArr3;
                    }
                } else if (!arrayList2.isEmpty()) {
                    t tVar18 = (t) ((k1.b) arrayList2.get(0)).f5760a;
                    p1Var.invoke(tVar3 != null ? tVar3.b(tVar18) : tVar18, Integer.valueOf(((k1.b) arrayList2.get(0)).f5761b), Integer.valueOf(((k1.b) arrayList2.get(0)).f5762c));
                }
                size5 = arrayList.size();
                z12 = false;
                i20 = 0;
                while (i20 < size5) {
                    k1.b bVar1112 = (k1.b) arrayList.get(i20);
                    i25 = bVar1112.f5761b;
                    if (i25 >= 0) {
                        lVar4 = lVar3;
                        size5 = size5;
                    } else {
                        lVar4 = lVar3;
                        size5 = size5;
                    }
                    i20++;
                    size5 = size5;
                    lVar3 = lVar4;
                }
                if (z12) {
                    size6 = arrayList.size();
                    while (i22 < size6) {
                        k1.b bVar1113 = (k1.b) arrayList.get(i22);
                        i23 = bVar1113.f5761b;
                        t tVar19 = (t) bVar1113.f5760a;
                        if (i23 < 0) {
                        }
                    }
                }
                if (list4.size() > 0) {
                    k1.b bVar1114 = (k1.b) list4.get(0);
                    a2.a.v(bVar1114.f5760a);
                    Object[] spans6 = spannableString.getSpans(bVar1114.f5761b, bVar1114.f5762c, b0.class);
                    v4.d.l(spans6, "getSpans(start, end, EmojiSpan::class.java)");
                    while (i21 < r2) {
                        spannableString.removeSpan((b0) obj2);
                    }
                    throw null;
                }
                cVar = this;
                charSequence2 = spannableString;
            }
            charSequence2 = charSequence;
            cVar.f8429h = charSequence2;
            cVar.f8430i = new l1.g(charSequence2, cVar.f8428g, cVar.f8433l);
        }
        fC3 = bVar.s(j5);
        dVar3.setTextSize(fC3);
        if (a6.b.z(tVar4)) {
            p1.l lVar9 = tVar4.f5854c;
            if (lVar9 == null) {
            }
            jVar = tVar4.f5855d;
            if (jVar != null) {
                i28 = jVar.f7028a;
            } else {
                i28 = 0;
            }
            j jVar6 = new j(i28);
            kVar = tVar4.f5856e;
            if (kVar != null) {
                i29 = kVar.f7029a;
            } else {
                i29 = 1;
            }
            dVar3.setTypeface((Typeface) g1Var.z(tVar4.f5857f, lVar9, jVar6, new k(i29)));
        }
        dVar2 = tVar4.f5862k;
        if (dVar2 != null) {
            eVar = r1.f.f7812a;
            if (!v4.d.c(dVar2, eVar.a())) {
                if (Build.VERSION.SDK_INT >= 24) {
                    t1.a.f8786a.b(dVar3, dVar2);
                } else {
                    if (dVar2.f7810s.isEmpty()) {
                        cVarB = eVar.a().b();
                    } else {
                        cVarB = dVar2.b();
                    }
                    dVar3.setTextLocale(a6.b.K(cVarB));
                }
            }
        }
        str2 = tVar4.f5858g;
        if (str2 != null) {
            dVar3.setFontFeatureSettings(str2);
        }
        qVar = tVar4.f5861j;
        if (qVar != null) {
            dVar3.setTextScaleX(dVar3.getTextScaleX() * qVar.f9117a);
            dVar3.setTextSkewX(dVar3.getTextSkewX() + qVar.f9118b);
        }
        v1.p pVar6 = tVar4.f5852a;
        jA = pVar6.a();
        j9 = s0.r.f8402g;
        if (jA != j9) {
            s0.e eVar6 = dVar3.f8434a;
            eVar6.c(jA);
            eVar6.d(null);
        }
        dVar3.a(pVar6.b(), r0.f.f7802c, pVar6.c());
        dVar3.c(tVar4.f5865n);
        dVar3.d(tVar4.f5864m);
        dVar3.b(tVar4.f5866o);
        j10 = tVar4.f5859h;
        if (w1.k.a(w1.j.b(j10), 4294967296L)) {
            str3 = "text";
            if (w1.k.a(w1.j.b(j10), 8589934592L)) {
                dVar3.setLetterSpacing(w1.j.c(j10));
            }
        } else {
            str3 = "text";
            if (w1.k.a(w1.j.b(j10), 8589934592L)) {
                dVar3.setLetterSpacing(w1.j.c(j10));
            }
        }
        if (z) {
            z8 = false;
        } else {
            z8 = false;
        }
        j11 = tVar4.f5863l;
        if (s0.r.c(j11, j9)) {
            z9 = false;
        } else {
            z9 = false;
        }
        aVar = tVar4.f5860i;
        if (aVar != null) {
            z10 = false;
        } else {
            z10 = false;
        }
        if (z8) {
            long j114 = z8 ? j10 : w1.j.f9617c;
            if (z9) {
                j12 = j11;
            } else {
                j12 = j9;
            }
            if (z10) {
                aVar2 = aVar;
            } else {
                aVar2 = null;
            }
            tVar = new t(0L, 0L, (p1.l) null, (j) null, (k) null, (p1.e) null, (String) null, j114, aVar2, (q) null, (r1.d) null, j12, (v1.l) null, (c0) null, 13951);
        } else {
            long j115 = z8 ? j10 : w1.j.f9617c;
            if (z9) {
                j12 = j11;
            } else {
                j12 = j9;
            }
            if (z10) {
                aVar2 = aVar;
            } else {
                aVar2 = null;
            }
            tVar = new t(0L, 0L, (p1.l) null, (j) null, (k) null, (p1.e) null, (String) null, j115, aVar2, (q) null, (r1.d) null, j12, (v1.l) null, (c0) null, 13951);
        }
        if (tVar != null) {
            size7 = list.size() + 1;
            arrayList = new ArrayList(size7);
            while (i27 < size7) {
                if (i27 == 0) {
                    bVar4 = new k1.b(0, cVar.f8422a.length(), tVar);
                } else {
                    bVar4 = (k1.b) cVar.f8424c.get(i27 - 1);
                }
                arrayList.add(bVar4);
            }
        } else {
            arrayList = list;
        }
        str4 = cVar.f8422a;
        textSize = cVar.f8428g.getTextSize();
        zVar2 = cVar.f8423b;
        list3 = cVar.f8425d;
        bVar2 = cVar.f8427f;
        z11 = cVar.f8432k;
        a aVar8 = b.f8421a;
        v4.d.m(str4, str3);
        v4.d.m(zVar2, "contextTextStyle");
        v4.d.m(list3, "placeholders");
        v4.d.m(bVar2, "density");
        if (z11) {
            charSequence = str4;
        } else {
            charSequence = str4;
        }
        zIsEmpty = arrayList.isEmpty();
        mVar = zVar2.f5894b;
        if (zIsEmpty) {
            charSequence2 = charSequence;
            if (charSequence instanceof Spannable) {
                spannableString = (Spannable) charSequence;
            } else {
                spannableString = new SpannableString(charSequence);
            }
            tVar2 = zVar2.f5893a;
            lVar = tVar2.f5864m;
            lVar2 = v1.l.f9109c;
            if (v4.d.c(lVar, lVar2)) {
                s4.h.k0(spannableString, b.f8421a, 0, str4.length());
            }
            pVar = zVar2.f5895c;
            if (pVar != null) {
                fC0 = s4.h.c0(mVar.f5805c, textSize, bVar2);
                if (!Float.isNaN(fC0)) {
                    s4.h.k0(spannableString, new n1.g(fC0), 0, spannableString.length());
                }
            } else {
                fC0 = s4.h.c0(mVar.f5805c, textSize, bVar2);
                if (!Float.isNaN(fC0)) {
                    s4.h.k0(spannableString, new n1.g(fC0), 0, spannableString.length());
                }
            }
            i10 = 0;
            rVar = mVar.f5806d;
            if (rVar != null) {
                long jL7 = s4.h.L(i10);
                lVar3 = lVar2;
                j13 = rVar.f9120a;
                zA = w1.j.a(j13, jL7);
                j14 = rVar.f9121b;
                list4 = list3;
                if (zA) {
                    jB2 = w1.j.b(j13);
                    if (w1.k.a(jB2, 4294967296L)) {
                        fC = bVar2.s(j13);
                        j15 = 8589934592L;
                    } else {
                        j15 = 8589934592L;
                        if (w1.k.a(jB2, 8589934592L)) {
                            fC = w1.j.c(j13) * textSize;
                        } else {
                            fC = 0.0f;
                        }
                    }
                    jB3 = w1.j.b(j14);
                    if (w1.k.a(jB3, 4294967296L)) {
                        fC2 = bVar2.s(j14);
                    } else if (w1.k.a(jB3, j15)) {
                        fC2 = w1.j.c(j14) * textSize;
                    } else {
                        fC2 = 0.0f;
                    }
                    s4.h.k0(spannableString, new LeadingMarginSpan.Standard((int) Math.ceil(fC), (int) Math.ceil(fC2)), 0, spannableString.length());
                } else {
                    jB2 = w1.j.b(j13);
                    if (w1.k.a(jB2, 4294967296L)) {
                        fC = bVar2.s(j13);
                        j15 = 8589934592L;
                    } else {
                        j15 = 8589934592L;
                        if (w1.k.a(jB2, 8589934592L)) {
                            fC = w1.j.c(j13) * textSize;
                        } else {
                            fC = 0.0f;
                        }
                    }
                    jB3 = w1.j.b(j14);
                    if (w1.k.a(jB3, 4294967296L)) {
                        fC2 = bVar2.s(j14);
                    } else if (w1.k.a(jB3, j15)) {
                        fC2 = w1.j.c(j14) * textSize;
                    } else {
                        fC2 = 0.0f;
                    }
                    s4.h.k0(spannableString, new LeadingMarginSpan.Standard((int) Math.ceil(fC), (int) Math.ceil(fC2)), 0, spannableString.length());
                }
            } else {
                list4 = list3;
                lVar3 = lVar2;
            }
            arrayList2 = new ArrayList(arrayList.size());
            size = arrayList.size();
            while (i11 < size) {
                obj = arrayList.get(i11);
                bVar3 = (k1.b) obj;
                if (a6.b.z((t) bVar3.f5760a)) {
                    arrayList2.add(obj);
                } else {
                    arrayList2.add(obj);
                }
            }
            if (a6.b.z(tVar2)) {
                tVar3 = new t(0L, 0L, tVar2.f5854c, tVar2.f5855d, tVar2.f5856e, tVar2.f5857f, (String) null, 0L, (v1.a) null, (q) null, (r1.d) null, 0L, (v1.l) null, (c0) null, 16323);
            } else {
                tVar3 = new t(0L, 0L, tVar2.f5854c, tVar2.f5855d, tVar2.f5856e, tVar2.f5857f, (String) null, 0L, (v1.a) null, (q) null, (r1.d) null, 0L, (v1.l) null, (c0) null, 16323);
            }
            p1Var = new p1(spannableString, 7, g1Var);
            if (arrayList2.size() <= 1) {
                size2 = arrayList2.size();
                i12 = size2 * 2;
                numArr = new Integer[i12];
                while (i13 < i12) {
                    numArr[i13] = 0;
                }
                size3 = arrayList2.size();
                while (i14 < size3) {
                    k1.b bVar1115 = (k1.b) arrayList2.get(i14);
                    numArr[i14] = Integer.valueOf(bVar1115.f5761b);
                    numArr[i14 + size2] = Integer.valueOf(bVar1115.f5762c);
                }
                numArr2 = numArr;
                if (numArr2.length > 1) {
                    Arrays.sort(numArr2);
                }
                if (i12 != 0) {
                    throw new NoSuchElementException("Array is empty.");
                }
                iIntValue = numArr[0].intValue();
                i15 = 0;
                while (i15 < i12) {
                    iIntValue2 = numArr[i15].intValue();
                    if (iIntValue2 == iIntValue) {
                        arrayList3 = arrayList2;
                        i17 = i12;
                        numArr3 = numArr;
                    } else {
                        size4 = arrayList2.size();
                        tVarB = tVar3;
                        i16 = 0;
                        while (i16 < size4) {
                            ArrayList arrayList10 = arrayList2;
                            k1.b bVar1116 = (k1.b) arrayList2.get(i16);
                            int i313 = i12;
                            i18 = bVar1116.f5761b;
                            Integer[] numArr10 = numArr;
                            i19 = bVar1116.f5762c;
                            if (i18 == i19) {
                            }
                            i16++;
                            arrayList2 = arrayList10;
                            i12 = i313;
                            numArr = numArr10;
                        }
                        arrayList3 = arrayList2;
                        i17 = i12;
                        numArr3 = numArr;
                        if (tVarB != null) {
                            p1Var.invoke(tVarB, Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
                        }
                        iIntValue = iIntValue2;
                    }
                    i15++;
                    arrayList2 = arrayList3;
                    i12 = i17;
                    numArr = numArr3;
                }
            } else if (!arrayList2.isEmpty()) {
                t tVar110 = (t) ((k1.b) arrayList2.get(0)).f5760a;
                p1Var.invoke(tVar3 != null ? tVar3.b(tVar110) : tVar110, Integer.valueOf(((k1.b) arrayList2.get(0)).f5761b), Integer.valueOf(((k1.b) arrayList2.get(0)).f5762c));
            }
            size5 = arrayList.size();
            z12 = false;
            i20 = 0;
            while (i20 < size5) {
                k1.b bVar1117 = (k1.b) arrayList.get(i20);
                i25 = bVar1117.f5761b;
                if (i25 >= 0) {
                    lVar4 = lVar3;
                    size5 = size5;
                } else {
                    lVar4 = lVar3;
                    size5 = size5;
                }
                i20++;
                size5 = size5;
                lVar3 = lVar4;
            }
            if (z12) {
                size6 = arrayList.size();
                while (i22 < size6) {
                    k1.b bVar1118 = (k1.b) arrayList.get(i22);
                    i23 = bVar1118.f5761b;
                    t tVar111 = (t) bVar1118.f5760a;
                    if (i23 < 0) {
                    }
                }
            }
            if (list4.size() > 0) {
                k1.b bVar1119 = (k1.b) list4.get(0);
                a2.a.v(bVar1119.f5760a);
                Object[] spans7 = spannableString.getSpans(bVar1119.f5761b, bVar1119.f5762c, b0.class);
                v4.d.l(spans7, "getSpans(start, end, EmojiSpan::class.java)");
                while (i21 < r2) {
                    spannableString.removeSpan((b0) obj2);
                }
                throw null;
            }
            cVar = this;
            charSequence2 = spannableString;
        } else {
            charSequence2 = charSequence;
            if (charSequence instanceof Spannable) {
                spannableString = (Spannable) charSequence;
            } else {
                spannableString = new SpannableString(charSequence);
            }
            tVar2 = zVar2.f5893a;
            lVar = tVar2.f5864m;
            lVar2 = v1.l.f9109c;
            if (v4.d.c(lVar, lVar2)) {
                s4.h.k0(spannableString, b.f8421a, 0, str4.length());
            }
            pVar = zVar2.f5895c;
            if (pVar != null) {
                fC0 = s4.h.c0(mVar.f5805c, textSize, bVar2);
                if (!Float.isNaN(fC0)) {
                    s4.h.k0(spannableString, new n1.g(fC0), 0, spannableString.length());
                }
            } else {
                fC0 = s4.h.c0(mVar.f5805c, textSize, bVar2);
                if (!Float.isNaN(fC0)) {
                    s4.h.k0(spannableString, new n1.g(fC0), 0, spannableString.length());
                }
            }
            i10 = 0;
            rVar = mVar.f5806d;
            if (rVar != null) {
                long jL8 = s4.h.L(i10);
                lVar3 = lVar2;
                j13 = rVar.f9120a;
                zA = w1.j.a(j13, jL8);
                j14 = rVar.f9121b;
                list4 = list3;
                if (zA) {
                    jB2 = w1.j.b(j13);
                    if (w1.k.a(jB2, 4294967296L)) {
                        fC = bVar2.s(j13);
                        j15 = 8589934592L;
                    } else {
                        j15 = 8589934592L;
                        if (w1.k.a(jB2, 8589934592L)) {
                            fC = w1.j.c(j13) * textSize;
                        } else {
                            fC = 0.0f;
                        }
                    }
                    jB3 = w1.j.b(j14);
                    if (w1.k.a(jB3, 4294967296L)) {
                        fC2 = bVar2.s(j14);
                    } else if (w1.k.a(jB3, j15)) {
                        fC2 = w1.j.c(j14) * textSize;
                    } else {
                        fC2 = 0.0f;
                    }
                    s4.h.k0(spannableString, new LeadingMarginSpan.Standard((int) Math.ceil(fC), (int) Math.ceil(fC2)), 0, spannableString.length());
                } else {
                    jB2 = w1.j.b(j13);
                    if (w1.k.a(jB2, 4294967296L)) {
                        fC = bVar2.s(j13);
                        j15 = 8589934592L;
                    } else {
                        j15 = 8589934592L;
                        if (w1.k.a(jB2, 8589934592L)) {
                            fC = w1.j.c(j13) * textSize;
                        } else {
                            fC = 0.0f;
                        }
                    }
                    jB3 = w1.j.b(j14);
                    if (w1.k.a(jB3, 4294967296L)) {
                        fC2 = bVar2.s(j14);
                    } else if (w1.k.a(jB3, j15)) {
                        fC2 = w1.j.c(j14) * textSize;
                    } else {
                        fC2 = 0.0f;
                    }
                    s4.h.k0(spannableString, new LeadingMarginSpan.Standard((int) Math.ceil(fC), (int) Math.ceil(fC2)), 0, spannableString.length());
                }
            } else {
                list4 = list3;
                lVar3 = lVar2;
            }
            arrayList2 = new ArrayList(arrayList.size());
            size = arrayList.size();
            while (i11 < size) {
                obj = arrayList.get(i11);
                bVar3 = (k1.b) obj;
                if (a6.b.z((t) bVar3.f5760a)) {
                    arrayList2.add(obj);
                } else {
                    arrayList2.add(obj);
                }
            }
            if (a6.b.z(tVar2)) {
                tVar3 = new t(0L, 0L, tVar2.f5854c, tVar2.f5855d, tVar2.f5856e, tVar2.f5857f, (String) null, 0L, (v1.a) null, (q) null, (r1.d) null, 0L, (v1.l) null, (c0) null, 16323);
            } else {
                tVar3 = new t(0L, 0L, tVar2.f5854c, tVar2.f5855d, tVar2.f5856e, tVar2.f5857f, (String) null, 0L, (v1.a) null, (q) null, (r1.d) null, 0L, (v1.l) null, (c0) null, 16323);
            }
            p1Var = new p1(spannableString, 7, g1Var);
            if (arrayList2.size() <= 1) {
                size2 = arrayList2.size();
                i12 = size2 * 2;
                numArr = new Integer[i12];
                while (i13 < i12) {
                    numArr[i13] = 0;
                }
                size3 = arrayList2.size();
                while (i14 < size3) {
                    k1.b bVar11110 = (k1.b) arrayList2.get(i14);
                    numArr[i14] = Integer.valueOf(bVar11110.f5761b);
                    numArr[i14 + size2] = Integer.valueOf(bVar11110.f5762c);
                }
                numArr2 = numArr;
                if (numArr2.length > 1) {
                    Arrays.sort(numArr2);
                }
                if (i12 != 0) {
                    throw new NoSuchElementException("Array is empty.");
                }
                iIntValue = numArr[0].intValue();
                i15 = 0;
                while (i15 < i12) {
                    iIntValue2 = numArr[i15].intValue();
                    if (iIntValue2 == iIntValue) {
                        arrayList3 = arrayList2;
                        i17 = i12;
                        numArr3 = numArr;
                    } else {
                        size4 = arrayList2.size();
                        tVarB = tVar3;
                        i16 = 0;
                        while (i16 < size4) {
                            ArrayList arrayList11 = arrayList2;
                            k1.b bVar11111 = (k1.b) arrayList2.get(i16);
                            int i314 = i12;
                            i18 = bVar11111.f5761b;
                            Integer[] numArr11 = numArr;
                            i19 = bVar11111.f5762c;
                            if (i18 == i19) {
                            }
                            i16++;
                            arrayList2 = arrayList11;
                            i12 = i314;
                            numArr = numArr11;
                        }
                        arrayList3 = arrayList2;
                        i17 = i12;
                        numArr3 = numArr;
                        if (tVarB != null) {
                            p1Var.invoke(tVarB, Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
                        }
                        iIntValue = iIntValue2;
                    }
                    i15++;
                    arrayList2 = arrayList3;
                    i12 = i17;
                    numArr = numArr3;
                }
            } else if (!arrayList2.isEmpty()) {
                t tVar112 = (t) ((k1.b) arrayList2.get(0)).f5760a;
                p1Var.invoke(tVar3 != null ? tVar3.b(tVar112) : tVar112, Integer.valueOf(((k1.b) arrayList2.get(0)).f5761b), Integer.valueOf(((k1.b) arrayList2.get(0)).f5762c));
            }
            size5 = arrayList.size();
            z12 = false;
            i20 = 0;
            while (i20 < size5) {
                k1.b bVar11112 = (k1.b) arrayList.get(i20);
                i25 = bVar11112.f5761b;
                if (i25 >= 0) {
                    lVar4 = lVar3;
                    size5 = size5;
                } else {
                    lVar4 = lVar3;
                    size5 = size5;
                }
                i20++;
                size5 = size5;
                lVar3 = lVar4;
            }
            if (z12) {
                size6 = arrayList.size();
                while (i22 < size6) {
                    k1.b bVar11113 = (k1.b) arrayList.get(i22);
                    i23 = bVar11113.f5761b;
                    t tVar113 = (t) bVar11113.f5760a;
                    if (i23 < 0) {
                    }
                }
            }
            if (list4.size() > 0) {
                k1.b bVar11114 = (k1.b) list4.get(0);
                a2.a.v(bVar11114.f5760a);
                Object[] spans8 = spannableString.getSpans(bVar11114.f5761b, bVar11114.f5762c, b0.class);
                v4.d.l(spans8, "getSpans(start, end, EmojiSpan::class.java)");
                while (i21 < r2) {
                    spannableString.removeSpan((b0) obj2);
                }
                throw null;
            }
            cVar = this;
            charSequence2 = spannableString;
        }
        charSequence2 = charSequence;
        cVar.f8429h = charSequence2;
        cVar.f8430i = new l1.g(charSequence2, cVar.f8428g, cVar.f8433l);
    }

    @Override // k1.l
    public final float a() {
        y6.e eVar;
        l1.g gVar = this.f8430i;
        if (!Float.isNaN(gVar.f6272e)) {
            return gVar.f6272e;
        }
        CharSequence charSequence = gVar.f6268a;
        v4.d.m(charSequence, "text");
        TextPaint textPaint = gVar.f6269b;
        v4.d.m(textPaint, "paint");
        BreakIterator lineInstance = BreakIterator.getLineInstance(textPaint.getTextLocale());
        lineInstance.setText(new l1.c(charSequence, charSequence.length()));
        PriorityQueue<y6.e> priorityQueue = new PriorityQueue(10, new d0(1));
        int i9 = 0;
        for (int next = lineInstance.next(); next != -1; next = lineInstance.next()) {
            if (priorityQueue.size() < 10) {
                eVar = new y6.e(Integer.valueOf(i9), Integer.valueOf(next));
            } else {
                y6.e eVar2 = (y6.e) priorityQueue.peek();
                if (eVar2 != null && ((Number) eVar2.f10886t).intValue() - ((Number) eVar2.f10885s).intValue() < next - i9) {
                    priorityQueue.poll();
                    eVar = new y6.e(Integer.valueOf(i9), Integer.valueOf(next));
                }
                i9 = next;
            }
            priorityQueue.add(eVar);
            i9 = next;
        }
        float fMax = 0.0f;
        for (y6.e eVar3 : priorityQueue) {
            fMax = Math.max(fMax, Layout.getDesiredWidth(charSequence, ((Number) eVar3.f10885s).intValue(), ((Number) eVar3.f10886t).intValue(), textPaint));
        }
        gVar.f6272e = fMax;
        return fMax;
    }

    @Override // k1.l
    public final boolean b() {
        d.e eVar = this.f8431j;
        if (eVar == null || !eVar.w()) {
            if (!this.f8432k && s4.h.e(this.f8423b)) {
                f fVar = g.f8442a;
                f fVar2 = g.f8442a;
                s2 s2VarA = fVar2.f8441a;
                if (s2VarA == null) {
                    if (androidx.emoji2.text.l.c()) {
                        s2VarA = fVar2.a();
                        fVar2.f8441a = s2VarA;
                    } else {
                        s2VarA = h.f8443a;
                    }
                }
                if (((Boolean) s2VarA.getValue()).booleanValue()) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // k1.l
    public final float c() {
        return this.f8430i.b();
    }
}
