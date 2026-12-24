package com.google.android.gms.internal.measurement;

import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class p implements n, Iterable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f3085s;

    public p(String str) {
        if (str == null) {
            throw new IllegalArgumentException("StringValue cannot be null.");
        }
        this.f3085s = str;
    }

    @Override // com.google.android.gms.internal.measurement.n
    public final Boolean a() {
        return Boolean.valueOf(!this.f3085s.isEmpty());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof p) {
            return this.f3085s.equals(((p) obj).f3085s);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.n
    public final String f() {
        return this.f3085s;
    }

    @Override // com.google.android.gms.internal.measurement.n
    public final Iterator g() {
        return new r(1, this);
    }

    @Override // com.google.android.gms.internal.measurement.n
    public final n h() {
        return new p(this.f3085s);
    }

    public final int hashCode() {
        return this.f3085s.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.n
    public final Double i() {
        double d9;
        String str = this.f3085s;
        if (str.isEmpty()) {
            d9 = 0.0d;
        } else {
            try {
                return Double.valueOf(str);
            } catch (NumberFormatException unused) {
                d9 = Double.NaN;
            }
        }
        return Double.valueOf(d9);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new r(0, this);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:101:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:104:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:105:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:108:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:109:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:112:0x0206  */
    /* JADX WARN: Code duplicated, block: B:115:0x0219  */
    /* JADX WARN: Code duplicated, block: B:117:0x0221  */
    /* JADX WARN: Code duplicated, block: B:119:0x022d  */
    /* JADX WARN: Code duplicated, block: B:120:0x0232  */
    /* JADX WARN: Code duplicated, block: B:123:0x0249  */
    /* JADX WARN: Code duplicated, block: B:124:0x024c  */
    /* JADX WARN: Code duplicated, block: B:127:0x0273  */
    /* JADX WARN: Code duplicated, block: B:129:0x0285  */
    /* JADX WARN: Code duplicated, block: B:131:0x029b  */
    /* JADX WARN: Code duplicated, block: B:133:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:136:0x02b1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:137:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:139:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:142:0x0305  */
    /* JADX WARN: Code duplicated, block: B:144:0x0313  */
    /* JADX WARN: Code duplicated, block: B:145:0x032c  */
    /* JADX WARN: Code duplicated, block: B:148:0x0334  */
    /* JADX WARN: Code duplicated, block: B:150:0x034d  */
    /* JADX WARN: Code duplicated, block: B:153:0x037c  */
    /* JADX WARN: Code duplicated, block: B:155:0x038a  */
    /* JADX WARN: Code duplicated, block: B:157:0x0396  */
    /* JADX WARN: Code duplicated, block: B:159:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:160:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:162:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:163:0x03da  */
    /* JADX WARN: Code duplicated, block: B:166:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:168:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:176:0x0413  */
    /* JADX WARN: Code duplicated, block: B:179:0x041a  */
    /* JADX WARN: Code duplicated, block: B:181:0x041e A[LOOP:0: B:180:0x041c->B:181:0x041e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:184:0x0431  */
    /* JADX WARN: Code duplicated, block: B:186:0x043f  */
    /* JADX WARN: Code duplicated, block: B:187:0x0453  */
    /* JADX WARN: Code duplicated, block: B:190:0x045f  */
    /* JADX WARN: Code duplicated, block: B:191:0x046a  */
    /* JADX WARN: Code duplicated, block: B:194:0x047b  */
    /* JADX WARN: Code duplicated, block: B:195:0x048e  */
    /* JADX WARN: Code duplicated, block: B:198:0x049d  */
    /* JADX WARN: Code duplicated, block: B:199:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:202:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:204:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:205:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:208:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:210:0x0507  */
    /* JADX WARN: Code duplicated, block: B:212:0x050a  */
    /* JADX WARN: Code duplicated, block: B:214:0x051a  */
    /* JADX WARN: Code duplicated, block: B:216:0x052c  */
    /* JADX WARN: Code duplicated, block: B:218:0x053b  */
    /* JADX WARN: Code duplicated, block: B:219:0x053e  */
    /* JADX WARN: Code duplicated, block: B:222:0x0552  */
    /* JADX WARN: Code duplicated, block: B:223:0x0555  */
    /* JADX WARN: Code duplicated, block: B:226:0x056e  */
    /* JADX WARN: Code duplicated, block: B:227:0x0571  */
    /* JADX WARN: Code duplicated, block: B:230:0x0585  */
    /* JADX WARN: Code duplicated, block: B:232:0x0595  */
    /* JADX WARN: Code duplicated, block: B:234:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:235:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:238:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:240:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:242:0x05de  */
    /* JADX WARN: Code duplicated, block: B:244:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:246:0x05fa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:247:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:250:0x0607 A[LOOP:1: B:248:0x0601->B:250:0x0607, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:253:0x0625  */
    /* JADX WARN: Code duplicated, block: B:255:0x0633  */
    /* JADX WARN: Code duplicated, block: B:256:0x064c  */
    /* JADX WARN: Code duplicated, block: B:265:0x0667  */
    /* JADX WARN: Code duplicated, block: B:267:0x0677  */
    /* JADX WARN: Code duplicated, block: B:269:0x067e  */
    /* JADX WARN: Code duplicated, block: B:271:0x069f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:272:0x06a0  */
    /* JADX WARN: Code duplicated, block: B:284:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:285:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:286:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:287:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:288:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:289:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:290:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:291:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:292:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:293:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:294:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:295:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:296:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ca A[PHI: r6
      0x00ca: PHI (r6v66 java.lang.String) = 
      (r6v6 java.lang.String)
      (r6v7 java.lang.String)
      (r6v8 java.lang.String)
      (r6v10 java.lang.String)
      (r6v12 java.lang.String)
      (r6v14 java.lang.String)
      (r6v16 java.lang.String)
      (r6v18 java.lang.String)
      (r6v20 java.lang.String)
      (r6v22 java.lang.String)
      (r6v24 java.lang.String)
      (r6v26 java.lang.String)
      (r6v28 java.lang.String)
      (r6v30 java.lang.String)
      (r6v32 java.lang.String)
      (r6v67 java.lang.String)
     binds: [B:102:0x01df, B:98:0x01ce, B:296:?, B:295:?, B:294:?, B:293:?, B:292:?, B:291:?, B:290:?, B:289:?, B:288:?, B:287:?, B:286:?, B:285:?, B:284:?, B:43:0x00c8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:45:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:56:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:57:0x0109  */
    /* JADX WARN: Code duplicated, block: B:60:0x0110  */
    /* JADX WARN: Code duplicated, block: B:61:0x011c  */
    /* JADX WARN: Code duplicated, block: B:64:0x0123  */
    /* JADX WARN: Code duplicated, block: B:65:0x012f  */
    /* JADX WARN: Code duplicated, block: B:68:0x0136  */
    /* JADX WARN: Code duplicated, block: B:69:0x0142  */
    /* JADX WARN: Code duplicated, block: B:72:0x014a  */
    /* JADX WARN: Code duplicated, block: B:73:0x0156  */
    /* JADX WARN: Code duplicated, block: B:76:0x015e  */
    /* JADX WARN: Code duplicated, block: B:77:0x016a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0172  */
    /* JADX WARN: Code duplicated, block: B:81:0x017e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0186  */
    /* JADX WARN: Code duplicated, block: B:85:0x0191  */
    /* JADX WARN: Code duplicated, block: B:88:0x0199  */
    /* JADX WARN: Code duplicated, block: B:89:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:92:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:93:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:96:0x01be  */
    /* JADX WARN: Code duplicated, block: B:97:0x01c8  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.n
    public final n o(String str, h.h hVar, ArrayList arrayList) {
        String str2;
        String str3;
        String str4;
        byte b9;
        String str5;
        String str6;
        String str7;
        String str8;
        n nVarU;
        boolean zEquals;
        f fVar;
        int i9;
        int iA;
        StringBuilder sb;
        int i10;
        String strF;
        String strF2;
        double dDoubleValue;
        double dA;
        String strF3;
        double dDoubleValue2;
        double dA2;
        double dMin;
        double length;
        double dA3;
        double dMin2;
        ArrayList arrayList2;
        String strF4;
        long jB;
        String[] strArrSplit;
        int length2;
        int i11;
        int iA2;
        int length3;
        n nVarU2;
        n nVarC;
        String str9;
        int iIndexOf;
        h.h hVar2;
        String strF5;
        double dDoubleValue3;
        if (!"charAt".equals(str) && !"concat".equals(str) && !"hasOwnProperty".equals(str) && !"indexOf".equals(str) && !"lastIndexOf".equals(str) && !"match".equals(str) && !"replace".equals(str) && !"search".equals(str) && !"slice".equals(str) && !"split".equals(str) && !"substring".equals(str) && !"toLowerCase".equals(str) && !"toLocaleLowerCase".equals(str) && !"toString".equals(str)) {
            str3 = "toUpperCase";
            str2 = "toLocaleUpperCase";
            if (!str3.equals(str) && !str2.equals(str)) {
                str4 = "trim";
                if (!str4.equals(str)) {
                    throw new IllegalArgumentException(String.format("%s is not a String function", str));
                }
            }
            b9 = -1;
            switch (str.hashCode()) {
                case -1789698943:
                    str5 = "charAt";
                    str6 = r6;
                    str7 = "toString";
                    if (str.equals(str6)) {
                        b9 = 0;
                    }
                    break;
                case -1776922004:
                    str5 = "charAt";
                    str7 = "toString";
                    str6 = r6;
                    if (str.equals(str7)) {
                        b9 = 1;
                    }
                    break;
                case -1464939364:
                    str5 = "charAt";
                    if (str.equals("toLocaleLowerCase")) {
                        str6 = r6;
                        str7 = "toString";
                        b9 = 2;
                    } else {
                        str6 = "hasOwnProperty";
                        str7 = "toString";
                    }
                    break;
                case -1361633751:
                    str5 = "charAt";
                    if (str.equals(str5)) {
                        str6 = r6;
                        str7 = "toString";
                        b9 = 3;
                    } else {
                        str6 = "hasOwnProperty";
                        str7 = "toString";
                    }
                    break;
                case -1354795244:
                    if (str.equals("concat")) {
                        str5 = "charAt";
                        str6 = r6;
                        str7 = "toString";
                        b9 = 4;
                    } else {
                        str5 = "charAt";
                        str6 = "hasOwnProperty";
                        str7 = "toString";
                    }
                    break;
                case -1137582698:
                    if (str.equals("toLowerCase")) {
                        str5 = "charAt";
                        str6 = r6;
                        str7 = "toString";
                        b9 = 5;
                    } else {
                        str5 = "charAt";
                        str6 = "hasOwnProperty";
                        str7 = "toString";
                    }
                    break;
                case -906336856:
                    if (str.equals("search")) {
                        str5 = "charAt";
                        str6 = r6;
                        str7 = "toString";
                        b9 = 6;
                    } else {
                        str5 = "charAt";
                        str6 = "hasOwnProperty";
                        str7 = "toString";
                    }
                    break;
                case -726908483:
                    if (str.equals(str2)) {
                        str5 = "charAt";
                        str6 = r6;
                        str7 = "toString";
                        b9 = 7;
                    } else {
                        str5 = "charAt";
                        str6 = "hasOwnProperty";
                        str7 = "toString";
                    }
                    break;
                case -467511597:
                    if (str.equals("lastIndexOf")) {
                        str5 = "charAt";
                        str6 = r6;
                        str7 = "toString";
                        b9 = 8;
                    } else {
                        str5 = "charAt";
                        str6 = "hasOwnProperty";
                        str7 = "toString";
                    }
                    break;
                case -399551817:
                    if (str.equals(str3)) {
                        str5 = "charAt";
                        str6 = r6;
                        str7 = "toString";
                        b9 = 9;
                    } else {
                        str5 = "charAt";
                        str6 = "hasOwnProperty";
                        str7 = "toString";
                    }
                    break;
                case 3568674:
                    if (str.equals(str4)) {
                        str5 = "charAt";
                        str6 = r6;
                        str7 = "toString";
                        b9 = 10;
                    } else {
                        str5 = "charAt";
                        str6 = "hasOwnProperty";
                        str7 = "toString";
                    }
                    break;
                case 103668165:
                    if (str.equals("match")) {
                        str5 = "charAt";
                        str6 = r6;
                        str7 = "toString";
                        b9 = 11;
                    } else {
                        str5 = "charAt";
                        str6 = "hasOwnProperty";
                        str7 = "toString";
                    }
                    break;
                case 109526418:
                    if (str.equals("slice")) {
                        str5 = "charAt";
                        str6 = r6;
                        str7 = "toString";
                        b9 = 12;
                    } else {
                        str5 = "charAt";
                        str6 = "hasOwnProperty";
                        str7 = "toString";
                    }
                    break;
                case 109648666:
                    if (str.equals("split")) {
                        str5 = "charAt";
                        str6 = r6;
                        str7 = "toString";
                        b9 = 13;
                    } else {
                        str5 = "charAt";
                        str6 = "hasOwnProperty";
                        str7 = "toString";
                    }
                    break;
                case 530542161:
                    if (str.equals("substring")) {
                        str5 = "charAt";
                        str6 = r6;
                        str7 = "toString";
                        b9 = 14;
                    } else {
                        str5 = "charAt";
                        str6 = "hasOwnProperty";
                        str7 = "toString";
                    }
                    break;
                case 1094496948:
                    if (str.equals("replace")) {
                        str5 = "charAt";
                        str6 = r6;
                        str7 = "toString";
                        b9 = 15;
                    } else {
                        str5 = "charAt";
                        str6 = "hasOwnProperty";
                        str7 = "toString";
                    }
                    break;
                case 1943291465:
                    if (str.equals("indexOf")) {
                        str5 = "charAt";
                        str6 = r6;
                        str7 = "toString";
                        b9 = 16;
                    } else {
                        str5 = "charAt";
                        str6 = "hasOwnProperty";
                        str7 = "toString";
                    }
                    break;
                default:
                    str5 = "charAt";
                    str6 = "hasOwnProperty";
                    str7 = "toString";
                    break;
            }
            str8 = this.f3085s;
            switch (b9) {
                case 0:
                    z5.x(str6, 1, arrayList);
                    nVarU = hVar.u((n) arrayList.get(0));
                    zEquals = "length".equals(nVarU.f());
                    fVar = n.f3044h;
                    if (zEquals) {
                        return fVar;
                    }
                    double dDoubleValue4 = nVarU.i().doubleValue();
                    return (dDoubleValue4 == Math.floor(dDoubleValue4) || (i9 = (int) dDoubleValue4) < 0 || i9 >= str8.length()) ? n.f3045i : fVar;
                case 1:
                    z5.x(str7, 0, arrayList);
                    return this;
                case 2:
                    z5.x("toLocaleLowerCase", 0, arrayList);
                    return new p(str8.toLowerCase());
                case 3:
                    z5.I(str5, 1, arrayList);
                    if (arrayList.isEmpty()) {
                        iA = 0;
                    } else {
                        iA = (int) z5.a(hVar.u((n) arrayList.get(0)).i().doubleValue());
                    }
                    return (iA >= 0 || iA >= str8.length()) ? n.f3046j : new p(String.valueOf(str8.charAt(iA)));
                case 4:
                    if (arrayList.isEmpty()) {
                        return this;
                    }
                    sb = new StringBuilder(str8);
                    for (i10 = 0; i10 < arrayList.size(); i10++) {
                        sb.append(hVar.u((n) arrayList.get(i10)).f());
                    }
                    return new p(sb.toString());
                case 5:
                    z5.x("toLowerCase", 0, arrayList);
                    return new p(str8.toLowerCase(Locale.ENGLISH));
                case 6:
                    z5.I("search", 1, arrayList);
                    if (arrayList.isEmpty()) {
                        strF = "undefined";
                    } else {
                        strF = hVar.u((n) arrayList.get(0)).f();
                    }
                    Matcher matcher = Pattern.compile(strF).matcher(str8);
                    return matcher.find() ? new g(Double.valueOf(matcher.start())) : new g(Double.valueOf(-1.0d));
                case 7:
                    z5.x(str2, 0, arrayList);
                    return new p(str8.toUpperCase());
                case NezukoMenu.$stable /* 8 */:
                    z5.I("lastIndexOf", 2, arrayList);
                    if (arrayList.size() <= 0) {
                        strF2 = "undefined";
                    } else {
                        strF2 = hVar.u((n) arrayList.get(0)).f();
                    }
                    if (arrayList.size() < 2) {
                        dDoubleValue = Double.NaN;
                    } else {
                        dDoubleValue = hVar.u((n) arrayList.get(1)).i().doubleValue();
                    }
                    if (Double.isNaN(dDoubleValue)) {
                        dA = Double.POSITIVE_INFINITY;
                    } else {
                        dA = z5.a(dDoubleValue);
                    }
                    return new g(Double.valueOf(str8.lastIndexOf(strF2, (int) dA)));
                case 9:
                    z5.x(str3, 0, arrayList);
                    return new p(str8.toUpperCase(Locale.ENGLISH));
                case 10:
                    z5.x(str3, 0, arrayList);
                    return new p(str8.trim());
                case 11:
                    z5.I("match", 1, arrayList);
                    if (arrayList.size() <= 0) {
                        strF3 = "";
                    } else {
                        strF3 = hVar.u((n) arrayList.get(0)).f();
                    }
                    Matcher matcher2 = Pattern.compile(strF3).matcher(str8);
                    return matcher2.find() ? new e(new p(matcher2.group())) : n.f3040d;
                case 12:
                    z5.I("slice", 2, arrayList);
                    if (arrayList.isEmpty()) {
                        dDoubleValue2 = 0.0d;
                    } else {
                        dDoubleValue2 = hVar.u((n) arrayList.get(0)).i().doubleValue();
                    }
                    dA2 = z5.a(dDoubleValue2);
                    if (dA2 < 0.0d) {
                        dMin = Math.max(((double) str8.length()) + dA2, 0.0d);
                    } else {
                        dMin = Math.min(dA2, str8.length());
                    }
                    int i12 = (int) dMin;
                    if (arrayList.size() > 1) {
                        length = hVar.u((n) arrayList.get(1)).i().doubleValue();
                    } else {
                        length = str8.length();
                    }
                    dA3 = z5.a(length);
                    if (dA3 < 0.0d) {
                        dMin2 = Math.max(((double) str8.length()) + dA3, 0.0d);
                    } else {
                        dMin2 = Math.min(dA3, str8.length());
                    }
                    return new p(str8.substring(i12, Math.max(0, ((int) dMin2) - i12) + i12));
                case 13:
                    z5.I("split", 2, arrayList);
                    if (str8.length() == 0) {
                        return new e(this);
                    }
                    arrayList2 = new ArrayList();
                    if (arrayList.isEmpty()) {
                        arrayList2.add(this);
                    } else {
                        strF4 = hVar.u((n) arrayList.get(0)).f();
                        if (arrayList.size() > 1) {
                            jB = ((long) z5.B(hVar.u((n) arrayList.get(1)).i().doubleValue())) & 4294967295L;
                        } else {
                            jB = 2147483647L;
                        }
                        if (jB == 0) {
                            return new e();
                        }
                        strArrSplit = str8.split(Pattern.quote(strF4), ((int) jB) + 1);
                        length2 = strArrSplit.length;
                        if (strF4.isEmpty() || strArrSplit.length <= 0) {
                            i11 = 0;
                        } else {
                            boolean zIsEmpty = strArrSplit[0].isEmpty();
                            if (strArrSplit[strArrSplit.length - 1].isEmpty()) {
                                length2 = strArrSplit.length - 1;
                            }
                            i11 = zIsEmpty;
                        }
                        if (strArrSplit.length > jB) {
                            length2--;
                        }
                        while (i11 < length2) {
                            arrayList2.add(new p(strArrSplit[i11]));
                            i11++;
                        }
                    }
                    return new e(arrayList2);
                case 14:
                    z5.I("substring", 2, arrayList);
                    if (arrayList.isEmpty()) {
                        iA2 = 0;
                    } else {
                        iA2 = (int) z5.a(hVar.u((n) arrayList.get(0)).i().doubleValue());
                    }
                    if (arrayList.size() > 1) {
                        length3 = (int) z5.a(hVar.u((n) arrayList.get(1)).i().doubleValue());
                    } else {
                        length3 = str8.length();
                    }
                    int iMin = Math.min(Math.max(iA2, 0), str8.length());
                    int iMin2 = Math.min(Math.max(length3, 0), str8.length());
                    return new p(str8.substring(Math.min(iMin, iMin2), Math.max(iMin, iMin2)));
                case 15:
                    z5.I("replace", 2, arrayList);
                    nVarU2 = n.f3039c;
                    if (arrayList.isEmpty()) {
                        nVarC = nVarU2;
                        str9 = "undefined";
                    } else {
                        String strF6 = hVar.u((n) arrayList.get(0)).f();
                        if (arrayList.size() > 1) {
                            nVarU2 = hVar.u((n) arrayList.get(1));
                        }
                        nVarC = nVarU2;
                        str9 = strF6;
                    }
                    iIndexOf = str8.indexOf(str9);
                    if (iIndexOf < 0) {
                        return this;
                    }
                    if (nVarC instanceof j) {
                        nVarC = ((j) nVarC).c(hVar, Arrays.asList(new p(str9), new g(Double.valueOf(iIndexOf)), this));
                    }
                    return new p(str8.substring(0, iIndexOf) + nVarC.f() + str8.substring(str9.length() + iIndexOf));
                case 16:
                    z5.I("indexOf", 2, arrayList);
                    if (arrayList.size() <= 0) {
                        strF5 = "undefined";
                        hVar2 = hVar;
                    } else {
                        hVar2 = hVar;
                        strF5 = hVar2.u((n) arrayList.get(0)).f();
                    }
                    if (arrayList.size() < 2) {
                        dDoubleValue3 = 0.0d;
                    } else {
                        dDoubleValue3 = hVar2.u((n) arrayList.get(1)).i().doubleValue();
                    }
                    return new g(Double.valueOf(str8.indexOf(strF5, (int) z5.a(dDoubleValue3))));
                default:
                    throw new IllegalArgumentException("Command not supported");
            }
        }
        str2 = "toLocaleUpperCase";
        str3 = "toUpperCase";
        str4 = "trim";
        b9 = -1;
        switch (str.hashCode()) {
            case -1789698943:
                str5 = "charAt";
                str6 = r6;
                str7 = "toString";
                if (str.equals(str6)) {
                    b9 = 0;
                }
                break;
            case -1776922004:
                str5 = "charAt";
                str7 = "toString";
                str6 = r6;
                if (str.equals(str7)) {
                    b9 = 1;
                }
                break;
            case -1464939364:
                str5 = "charAt";
                if (str.equals("toLocaleLowerCase")) {
                    str6 = "hasOwnProperty";
                    str7 = "toString";
                } else {
                    str6 = r6;
                    str7 = "toString";
                    b9 = 2;
                }
                break;
            case -1361633751:
                str5 = "charAt";
                if (str.equals(str5)) {
                    str6 = "hasOwnProperty";
                    str7 = "toString";
                } else {
                    str6 = r6;
                    str7 = "toString";
                    b9 = 3;
                }
                break;
            case -1354795244:
                if (str.equals("concat")) {
                    str5 = "charAt";
                    str6 = "hasOwnProperty";
                    str7 = "toString";
                } else {
                    str5 = "charAt";
                    str6 = r6;
                    str7 = "toString";
                    b9 = 4;
                }
                break;
            case -1137582698:
                if (str.equals("toLowerCase")) {
                    str5 = "charAt";
                    str6 = "hasOwnProperty";
                    str7 = "toString";
                } else {
                    str5 = "charAt";
                    str6 = r6;
                    str7 = "toString";
                    b9 = 5;
                }
                break;
            case -906336856:
                if (str.equals("search")) {
                    str5 = "charAt";
                    str6 = "hasOwnProperty";
                    str7 = "toString";
                } else {
                    str5 = "charAt";
                    str6 = r6;
                    str7 = "toString";
                    b9 = 6;
                }
                break;
            case -726908483:
                if (str.equals(str2)) {
                    str5 = "charAt";
                    str6 = "hasOwnProperty";
                    str7 = "toString";
                } else {
                    str5 = "charAt";
                    str6 = r6;
                    str7 = "toString";
                    b9 = 7;
                }
                break;
            case -467511597:
                if (str.equals("lastIndexOf")) {
                    str5 = "charAt";
                    str6 = "hasOwnProperty";
                    str7 = "toString";
                } else {
                    str5 = "charAt";
                    str6 = r6;
                    str7 = "toString";
                    b9 = 8;
                }
                break;
            case -399551817:
                if (str.equals(str3)) {
                    str5 = "charAt";
                    str6 = "hasOwnProperty";
                    str7 = "toString";
                } else {
                    str5 = "charAt";
                    str6 = r6;
                    str7 = "toString";
                    b9 = 9;
                }
                break;
            case 3568674:
                if (str.equals(str4)) {
                    str5 = "charAt";
                    str6 = "hasOwnProperty";
                    str7 = "toString";
                } else {
                    str5 = "charAt";
                    str6 = r6;
                    str7 = "toString";
                    b9 = 10;
                }
                break;
            case 103668165:
                if (str.equals("match")) {
                    str5 = "charAt";
                    str6 = "hasOwnProperty";
                    str7 = "toString";
                } else {
                    str5 = "charAt";
                    str6 = r6;
                    str7 = "toString";
                    b9 = 11;
                }
                break;
            case 109526418:
                if (str.equals("slice")) {
                    str5 = "charAt";
                    str6 = "hasOwnProperty";
                    str7 = "toString";
                } else {
                    str5 = "charAt";
                    str6 = r6;
                    str7 = "toString";
                    b9 = 12;
                }
                break;
            case 109648666:
                if (str.equals("split")) {
                    str5 = "charAt";
                    str6 = "hasOwnProperty";
                    str7 = "toString";
                } else {
                    str5 = "charAt";
                    str6 = r6;
                    str7 = "toString";
                    b9 = 13;
                }
                break;
            case 530542161:
                if (str.equals("substring")) {
                    str5 = "charAt";
                    str6 = "hasOwnProperty";
                    str7 = "toString";
                } else {
                    str5 = "charAt";
                    str6 = r6;
                    str7 = "toString";
                    b9 = 14;
                }
                break;
            case 1094496948:
                if (str.equals("replace")) {
                    str5 = "charAt";
                    str6 = "hasOwnProperty";
                    str7 = "toString";
                } else {
                    str5 = "charAt";
                    str6 = r6;
                    str7 = "toString";
                    b9 = 15;
                }
                break;
            case 1943291465:
                if (str.equals("indexOf")) {
                    str5 = "charAt";
                    str6 = "hasOwnProperty";
                    str7 = "toString";
                } else {
                    str5 = "charAt";
                    str6 = r6;
                    str7 = "toString";
                    b9 = 16;
                }
                break;
            default:
                str5 = "charAt";
                str6 = "hasOwnProperty";
                str7 = "toString";
                break;
        }
        str8 = this.f3085s;
        switch (b9) {
            case 0:
                z5.x(str6, 1, arrayList);
                nVarU = hVar.u((n) arrayList.get(0));
                zEquals = "length".equals(nVarU.f());
                fVar = n.f3044h;
                if (zEquals) {
                    return fVar;
                }
                double dDoubleValue5 = nVarU.i().doubleValue();
                if (dDoubleValue5 == Math.floor(dDoubleValue5)) {
                }
                break;
            case 1:
                z5.x(str7, 0, arrayList);
                return this;
            case 2:
                z5.x("toLocaleLowerCase", 0, arrayList);
                return new p(str8.toLowerCase());
            case 3:
                z5.I(str5, 1, arrayList);
                if (arrayList.isEmpty()) {
                    iA = (int) z5.a(hVar.u((n) arrayList.get(0)).i().doubleValue());
                } else {
                    iA = 0;
                }
                if (iA >= 0) {
                }
                break;
            case 4:
                if (arrayList.isEmpty()) {
                    return this;
                }
                sb = new StringBuilder(str8);
                while (i10 < arrayList.size()) {
                    sb.append(hVar.u((n) arrayList.get(i10)).f());
                }
                return new p(sb.toString());
            case 5:
                z5.x("toLowerCase", 0, arrayList);
                return new p(str8.toLowerCase(Locale.ENGLISH));
            case 6:
                z5.I("search", 1, arrayList);
                if (arrayList.isEmpty()) {
                    strF = hVar.u((n) arrayList.get(0)).f();
                } else {
                    strF = "undefined";
                }
                Matcher matcher3 = Pattern.compile(strF).matcher(str8);
                if (matcher3.find()) {
                }
            case 7:
                z5.x(str2, 0, arrayList);
                return new p(str8.toUpperCase());
            case NezukoMenu.$stable /* 8 */:
                z5.I("lastIndexOf", 2, arrayList);
                if (arrayList.size() <= 0) {
                    strF2 = "undefined";
                } else {
                    strF2 = hVar.u((n) arrayList.get(0)).f();
                }
                if (arrayList.size() < 2) {
                    dDoubleValue = Double.NaN;
                } else {
                    dDoubleValue = hVar.u((n) arrayList.get(1)).i().doubleValue();
                }
                if (Double.isNaN(dDoubleValue)) {
                    dA = Double.POSITIVE_INFINITY;
                } else {
                    dA = z5.a(dDoubleValue);
                }
                return new g(Double.valueOf(str8.lastIndexOf(strF2, (int) dA)));
            case 9:
                z5.x(str3, 0, arrayList);
                return new p(str8.toUpperCase(Locale.ENGLISH));
            case 10:
                z5.x(str3, 0, arrayList);
                return new p(str8.trim());
            case 11:
                z5.I("match", 1, arrayList);
                if (arrayList.size() <= 0) {
                    strF3 = "";
                } else {
                    strF3 = hVar.u((n) arrayList.get(0)).f();
                }
                Matcher matcher4 = Pattern.compile(strF3).matcher(str8);
                if (matcher4.find()) {
                }
            case 12:
                z5.I("slice", 2, arrayList);
                if (arrayList.isEmpty()) {
                    dDoubleValue2 = hVar.u((n) arrayList.get(0)).i().doubleValue();
                } else {
                    dDoubleValue2 = 0.0d;
                }
                dA2 = z5.a(dDoubleValue2);
                if (dA2 < 0.0d) {
                    dMin = Math.max(((double) str8.length()) + dA2, 0.0d);
                } else {
                    dMin = Math.min(dA2, str8.length());
                }
                int i13 = (int) dMin;
                if (arrayList.size() > 1) {
                    length = hVar.u((n) arrayList.get(1)).i().doubleValue();
                } else {
                    length = str8.length();
                }
                dA3 = z5.a(length);
                if (dA3 < 0.0d) {
                    dMin2 = Math.max(((double) str8.length()) + dA3, 0.0d);
                } else {
                    dMin2 = Math.min(dA3, str8.length());
                }
                return new p(str8.substring(i13, Math.max(0, ((int) dMin2) - i13) + i13));
            case 13:
                z5.I("split", 2, arrayList);
                if (str8.length() == 0) {
                    return new e(this);
                }
                arrayList2 = new ArrayList();
                if (arrayList.isEmpty()) {
                    arrayList2.add(this);
                } else {
                    strF4 = hVar.u((n) arrayList.get(0)).f();
                    if (arrayList.size() > 1) {
                        jB = ((long) z5.B(hVar.u((n) arrayList.get(1)).i().doubleValue())) & 4294967295L;
                    } else {
                        jB = 2147483647L;
                    }
                    if (jB == 0) {
                        return new e();
                    }
                    strArrSplit = str8.split(Pattern.quote(strF4), ((int) jB) + 1);
                    length2 = strArrSplit.length;
                    if (strF4.isEmpty()) {
                        i11 = 0;
                    } else {
                        i11 = 0;
                    }
                    if (strArrSplit.length > jB) {
                        length2--;
                    }
                    while (i11 < length2) {
                        arrayList2.add(new p(strArrSplit[i11]));
                        i11++;
                    }
                }
                return new e(arrayList2);
            case 14:
                z5.I("substring", 2, arrayList);
                if (arrayList.isEmpty()) {
                    iA2 = (int) z5.a(hVar.u((n) arrayList.get(0)).i().doubleValue());
                } else {
                    iA2 = 0;
                }
                if (arrayList.size() > 1) {
                    length3 = (int) z5.a(hVar.u((n) arrayList.get(1)).i().doubleValue());
                } else {
                    length3 = str8.length();
                }
                int iMin3 = Math.min(Math.max(iA2, 0), str8.length());
                int iMin4 = Math.min(Math.max(length3, 0), str8.length());
                return new p(str8.substring(Math.min(iMin3, iMin4), Math.max(iMin3, iMin4)));
            case 15:
                z5.I("replace", 2, arrayList);
                nVarU2 = n.f3039c;
                if (arrayList.isEmpty()) {
                    String strF7 = hVar.u((n) arrayList.get(0)).f();
                    if (arrayList.size() > 1) {
                        nVarU2 = hVar.u((n) arrayList.get(1));
                    }
                    nVarC = nVarU2;
                    str9 = strF7;
                } else {
                    nVarC = nVarU2;
                    str9 = "undefined";
                }
                iIndexOf = str8.indexOf(str9);
                if (iIndexOf < 0) {
                    return this;
                }
                if (nVarC instanceof j) {
                    nVarC = ((j) nVarC).c(hVar, Arrays.asList(new p(str9), new g(Double.valueOf(iIndexOf)), this));
                }
                return new p(str8.substring(0, iIndexOf) + nVarC.f() + str8.substring(str9.length() + iIndexOf));
            case 16:
                z5.I("indexOf", 2, arrayList);
                if (arrayList.size() <= 0) {
                    strF5 = "undefined";
                    hVar2 = hVar;
                } else {
                    hVar2 = hVar;
                    strF5 = hVar2.u((n) arrayList.get(0)).f();
                }
                if (arrayList.size() < 2) {
                    dDoubleValue3 = 0.0d;
                } else {
                    dDoubleValue3 = hVar2.u((n) arrayList.get(1)).i().doubleValue();
                }
                return new g(Double.valueOf(str8.indexOf(strF5, (int) z5.a(dDoubleValue3))));
            default:
                throw new IllegalArgumentException("Command not supported");
        }
    }

    public final String toString() {
        return a2.a.q(new StringBuilder("\""), this.f3085s, "\"");
    }
}
