package com.google.android.gms.internal.measurement;

import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class e implements i, n, Iterable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final TreeMap f2802s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TreeMap f2803t;

    public e() {
        this.f2802s = new TreeMap();
        this.f2803t = new TreeMap();
    }

    @Override // com.google.android.gms.internal.measurement.n
    public final Boolean a() {
        return Boolean.TRUE;
    }

    @Override // com.google.android.gms.internal.measurement.i
    public final n b(String str) {
        n nVar;
        if ("length".equals(str)) {
            return new g(Double.valueOf(r()));
        }
        return (!d(str) || (nVar = (n) this.f2803t.get(str)) == null) ? n.f3039c : nVar;
    }

    @Override // com.google.android.gms.internal.measurement.i
    public final boolean d(String str) {
        return "length".equals(str) || this.f2803t.containsKey(str);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (r() != eVar.r()) {
            return false;
        }
        TreeMap treeMap = this.f2802s;
        if (treeMap.isEmpty()) {
            return eVar.f2802s.isEmpty();
        }
        for (int iIntValue = ((Integer) treeMap.firstKey()).intValue(); iIntValue <= ((Integer) treeMap.lastKey()).intValue(); iIntValue++) {
            if (!p(iIntValue).equals(eVar.p(iIntValue))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.n
    public final String f() {
        return s(",");
    }

    @Override // com.google.android.gms.internal.measurement.n
    public final Iterator g() {
        return new d(this.f2802s.keySet().iterator(), this.f2803t.keySet().iterator());
    }

    @Override // com.google.android.gms.internal.measurement.n
    public final n h() {
        Integer num;
        n nVarH;
        e eVar = new e();
        for (Map.Entry entry : this.f2802s.entrySet()) {
            boolean z = entry.getValue() instanceof i;
            TreeMap treeMap = eVar.f2802s;
            if (z) {
                num = (Integer) entry.getKey();
                nVarH = (n) entry.getValue();
            } else {
                num = (Integer) entry.getKey();
                nVarH = ((n) entry.getValue()).h();
            }
            treeMap.put(num, nVarH);
        }
        return eVar;
    }

    public final int hashCode() {
        return this.f2802s.hashCode() * 31;
    }

    @Override // com.google.android.gms.internal.measurement.n
    public final Double i() {
        TreeMap treeMap = this.f2802s;
        if (treeMap.size() == 1) {
            return p(0).i();
        }
        return treeMap.size() <= 0 ? Double.valueOf(0.0d) : Double.valueOf(Double.NaN);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new r(2, this);
    }

    @Override // com.google.android.gms.internal.measurement.i
    public final void n(String str, n nVar) {
        TreeMap treeMap = this.f2803t;
        if (nVar == null) {
            treeMap.remove(str);
        } else {
            treeMap.put(str, nVar);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x0199  */
    /* JADX WARN: Code duplicated, block: B:102:0x019c  */
    /* JADX WARN: Code duplicated, block: B:105:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:106:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:109:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:110:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:112:0x01bc A[PHI: r3 r23
      0x01bc: PHI (r3v10 java.lang.String) = 
      (r3v7 java.lang.String)
      (r3v8 java.lang.String)
      (r3v8 java.lang.String)
      (r3v11 java.lang.String)
      (r3v11 java.lang.String)
     binds: [B:120:0x01db, B:116:0x01cd, B:118:0x01d0, B:111:0x01ba, B:114:0x01c2] A[DONT_GENERATE, DONT_INLINE]
      0x01bc: PHI (r23v7 byte) = (r23v0 byte), (r23v0 byte), (r23v5 byte), (r23v0 byte), (r23v8 byte) binds: [B:120:0x01db, B:116:0x01cd, B:118:0x01d0, B:111:0x01ba, B:114:0x01c2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:113:0x01be A[PHI: r3 r4 r23
      0x01be: PHI (r3v9 java.lang.String) = (r3v5 java.lang.String), (r3v6 java.lang.String), (r3v10 java.lang.String) binds: [B:128:0x01ff, B:124:0x01ed, B:112:0x01bc] A[DONT_GENERATE, DONT_INLINE]
      0x01be: PHI (r4v8 java.lang.String) = (r4v3 java.lang.String), (r4v4 java.lang.String), (r4v9 java.lang.String) binds: [B:128:0x01ff, B:124:0x01ed, B:112:0x01bc] A[DONT_GENERATE, DONT_INLINE]
      0x01be: PHI (r23v6 byte) = (r23v0 byte), (r23v0 byte), (r23v7 byte) binds: [B:128:0x01ff, B:124:0x01ed, B:112:0x01bc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:114:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:115:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:118:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:119:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:122:0x01de  */
    /* JADX WARN: Code duplicated, block: B:123:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:126:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:127:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:130:0x0202  */
    /* JADX WARN: Code duplicated, block: B:131:0x0207  */
    /* JADX WARN: Code duplicated, block: B:134:0x0214  */
    /* JADX WARN: Code duplicated, block: B:137:0x0235  */
    /* JADX WARN: Code duplicated, block: B:139:0x023d  */
    /* JADX WARN: Code duplicated, block: B:141:0x0249  */
    /* JADX WARN: Code duplicated, block: B:142:0x0257  */
    /* JADX WARN: Code duplicated, block: B:145:0x0262  */
    /* JADX WARN: Code duplicated, block: B:147:0x0281  */
    /* JADX WARN: Code duplicated, block: B:148:0x028c  */
    /* JADX WARN: Code duplicated, block: B:150:0x0290  */
    /* JADX WARN: Code duplicated, block: B:151:0x0297  */
    /* JADX WARN: Code duplicated, block: B:155:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:161:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:163:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:166:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:168:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:170:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:174:0x0309  */
    /* JADX WARN: Code duplicated, block: B:175:0x0314  */
    /* JADX WARN: Code duplicated, block: B:177:0x0323  */
    /* JADX WARN: Code duplicated, block: B:178:0x0329  */
    /* JADX WARN: Code duplicated, block: B:180:0x0348  */
    /* JADX WARN: Code duplicated, block: B:181:0x034e  */
    /* JADX WARN: Code duplicated, block: B:184:0x0359  */
    /* JADX WARN: Code duplicated, block: B:186:0x0374  */
    /* JADX WARN: Code duplicated, block: B:187:0x037a  */
    /* JADX WARN: Code duplicated, block: B:191:0x0389 A[LOOP:2: B:189:0x0384->B:191:0x0389, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:192:0x0393  */
    /* JADX WARN: Code duplicated, block: B:197:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:199:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:201:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:205:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:207:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:209:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:211:0x0405  */
    /* JADX WARN: Code duplicated, block: B:213:0x0414  */
    /* JADX WARN: Code duplicated, block: B:214:0x0418  */
    /* JADX WARN: Code duplicated, block: B:216:0x0420  */
    /* JADX WARN: Code duplicated, block: B:220:0x0438 A[LOOP:3: B:218:0x0432->B:220:0x0438, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:221:0x0445  */
    /* JADX WARN: Code duplicated, block: B:223:0x045e  */
    /* JADX WARN: Code duplicated, block: B:225:0x0464  */
    /* JADX WARN: Code duplicated, block: B:228:0x0470  */
    /* JADX WARN: Code duplicated, block: B:234:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:236:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:238:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:241:0x04ca A[LOOP:5: B:239:0x04c4->B:241:0x04ca, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:243:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:245:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:246:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:248:0x0500  */
    /* JADX WARN: Code duplicated, block: B:254:0x0519  */
    /* JADX WARN: Code duplicated, block: B:255:0x051c  */
    /* JADX WARN: Code duplicated, block: B:257:0x0529  */
    /* JADX WARN: Code duplicated, block: B:260:0x0537  */
    /* JADX WARN: Code duplicated, block: B:261:0x053b  */
    /* JADX WARN: Code duplicated, block: B:263:0x0552  */
    /* JADX WARN: Code duplicated, block: B:265:0x0558  */
    /* JADX WARN: Code duplicated, block: B:266:0x055f  */
    /* JADX WARN: Code duplicated, block: B:267:0x0568  */
    /* JADX WARN: Code duplicated, block: B:269:0x056e  */
    /* JADX WARN: Code duplicated, block: B:271:0x0578  */
    /* JADX WARN: Code duplicated, block: B:274:0x0587  */
    /* JADX WARN: Code duplicated, block: B:276:0x0595 A[LOOP:6: B:272:0x0581->B:276:0x0595, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:282:0x05af A[LOOP:7: B:280:0x05a9->B:282:0x05af, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:286:0x05d3 A[LOOP:8: B:284:0x05cd->B:286:0x05d3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:288:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:290:0x0607  */
    /* JADX WARN: Code duplicated, block: B:291:0x0613  */
    /* JADX WARN: Code duplicated, block: B:294:0x0622  */
    /* JADX WARN: Code duplicated, block: B:296:0x063a  */
    /* JADX WARN: Code duplicated, block: B:298:0x0642  */
    /* JADX WARN: Code duplicated, block: B:301:0x0653  */
    /* JADX WARN: Code duplicated, block: B:304:0x065d  */
    /* JADX WARN: Code duplicated, block: B:305:0x0668  */
    /* JADX WARN: Code duplicated, block: B:307:0x0674  */
    /* JADX WARN: Code duplicated, block: B:314:0x069e  */
    /* JADX WARN: Code duplicated, block: B:316:0x06b5  */
    /* JADX WARN: Code duplicated, block: B:319:0x06bd  */
    /* JADX WARN: Code duplicated, block: B:320:0x06c5  */
    /* JADX WARN: Code duplicated, block: B:322:0x06cb  */
    /* JADX WARN: Code duplicated, block: B:324:0x06d5  */
    /* JADX WARN: Code duplicated, block: B:325:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:327:0x06f6  */
    /* JADX WARN: Code duplicated, block: B:328:0x0700  */
    /* JADX WARN: Code duplicated, block: B:330:0x0706  */
    /* JADX WARN: Code duplicated, block: B:333:0x071a  */
    /* JADX WARN: Code duplicated, block: B:335:0x0738  */
    /* JADX WARN: Code duplicated, block: B:338:0x0741 A[LOOP:10: B:336:0x0739->B:338:0x0741, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:341:0x0755  */
    /* JADX WARN: Code duplicated, block: B:344:0x075c  */
    /* JADX WARN: Code duplicated, block: B:346:0x076a  */
    /* JADX WARN: Code duplicated, block: B:348:0x076f  */
    /* JADX WARN: Code duplicated, block: B:351:0x0779  */
    /* JADX WARN: Code duplicated, block: B:353:0x0785  */
    /* JADX WARN: Code duplicated, block: B:355:0x0791  */
    /* JADX WARN: Code duplicated, block: B:363:0x07ba A[ADDED_TO_REGION, LOOP:13: B:363:0x07ba->B:364:0x07bc, LOOP_START, PHI: r3
      0x07ba: PHI (r3v32 int) = (r3v31 int), (r3v33 int) binds: [B:332:0x0718, B:364:0x07bc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:364:0x07bc A[LOOP:13: B:363:0x07ba->B:364:0x07bc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:365:0x07ca  */
    /* JADX WARN: Code duplicated, block: B:366:0x07d5  */
    /* JADX WARN: Code duplicated, block: B:368:0x07ee  */
    /* JADX WARN: Code duplicated, block: B:370:0x07f4  */
    /* JADX WARN: Code duplicated, block: B:371:0x07fb  */
    /* JADX WARN: Code duplicated, block: B:374:0x0819 A[LOOP:14: B:372:0x0813->B:374:0x0819, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:376:0x082e  */
    /* JADX WARN: Code duplicated, block: B:378:0x0834  */
    /* JADX WARN: Code duplicated, block: B:380:0x0844  */
    /* JADX WARN: Code duplicated, block: B:383:0x084e  */
    /* JADX WARN: Code duplicated, block: B:385:0x085c  */
    /* JADX WARN: Code duplicated, block: B:390:0x0870 A[LOOP:16: B:388:0x086a->B:390:0x0870, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:394:0x0893  */
    /* JADX WARN: Code duplicated, block: B:404:0x0303 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:416:0x0599 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:425:0x07af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:426:0x07a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:429:0x079d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:432:0x088b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:433:0x0887 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:435:0x0864 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x011c A[PHI: r23
      0x011c: PHI (r23v24 byte) = 
      (r23v0 byte)
      (r23v0 byte)
      (r23v9 byte)
      (r23v0 byte)
      (r23v10 byte)
      (r23v0 byte)
      (r23v11 byte)
      (r23v0 byte)
      (r23v12 byte)
      (r23v0 byte)
      (r23v13 byte)
      (r23v0 byte)
      (r23v14 byte)
      (r23v0 byte)
      (r23v15 byte)
      (r23v0 byte)
      (r23v16 byte)
      (r23v0 byte)
      (r23v17 byte)
      (r23v0 byte)
      (r23v18 byte)
      (r23v0 byte)
      (r23v19 byte)
      (r23v0 byte)
      (r23v20 byte)
      (r23v0 byte)
      (r23v21 byte)
      (r23v0 byte)
      (r23v22 byte)
     binds: [B:52:0x0119, B:107:0x01ac, B:109:0x01b0, B:103:0x01a0, B:105:0x01a4, B:99:0x0196, B:101:0x0199, B:95:0x018c, B:97:0x018f, B:91:0x0182, B:93:0x0185, B:87:0x0178, B:89:0x017b, B:83:0x016e, B:85:0x0171, B:79:0x0164, B:81:0x0167, B:75:0x015a, B:77:0x015d, B:71:0x0150, B:73:0x0153, B:67:0x0146, B:69:0x0149, B:63:0x013c, B:65:0x013f, B:59:0x0132, B:61:0x0135, B:55:0x0128, B:57:0x012b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:54:0x0124  */
    /* JADX WARN: Code duplicated, block: B:57:0x012b  */
    /* JADX WARN: Code duplicated, block: B:58:0x012e  */
    /* JADX WARN: Code duplicated, block: B:61:0x0135  */
    /* JADX WARN: Code duplicated, block: B:62:0x0138  */
    /* JADX WARN: Code duplicated, block: B:65:0x013f  */
    /* JADX WARN: Code duplicated, block: B:66:0x0142  */
    /* JADX WARN: Code duplicated, block: B:69:0x0149  */
    /* JADX WARN: Code duplicated, block: B:70:0x014c  */
    /* JADX WARN: Code duplicated, block: B:73:0x0153  */
    /* JADX WARN: Code duplicated, block: B:74:0x0156  */
    /* JADX WARN: Code duplicated, block: B:77:0x015d  */
    /* JADX WARN: Code duplicated, block: B:78:0x0160  */
    /* JADX WARN: Code duplicated, block: B:81:0x0167  */
    /* JADX WARN: Code duplicated, block: B:82:0x016a  */
    /* JADX WARN: Code duplicated, block: B:85:0x0171  */
    /* JADX WARN: Code duplicated, block: B:86:0x0174  */
    /* JADX WARN: Code duplicated, block: B:89:0x017b  */
    /* JADX WARN: Code duplicated, block: B:90:0x017e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0185  */
    /* JADX WARN: Code duplicated, block: B:94:0x0188  */
    /* JADX WARN: Code duplicated, block: B:97:0x018f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0192  */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x039d, code lost:
    
        if (r() == 0) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x03dc, code lost:
    
        if (com.google.android.gms.internal.measurement.z5.l(r27, r29, (com.google.android.gms.internal.measurement.o) r0, java.lang.Boolean.FALSE, java.lang.Boolean.TRUE).r() != r()) goto L203;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v91, types: [com.google.android.gms.internal.measurement.n] */
    /* JADX WARN: Type inference failed for: r28v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v103 */
    /* JADX WARN: Type inference failed for: r2v104, types: [com.google.android.gms.internal.measurement.n] */
    /* JADX WARN: Type inference failed for: r2v8, types: [com.google.android.gms.internal.measurement.e] */
    @Override // com.google.android.gms.internal.measurement.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final n o(String str, h.h hVar, ArrayList arrayList) {
        String str2;
        String str3;
        String str4;
        Object obj;
        String str5;
        String str6;
        String str7;
        String str8;
        byte b9;
        String str9;
        String str10;
        String str11;
        t tVar;
        f fVar;
        f fVar2;
        TreeMap treeMap;
        String str12;
        String str13;
        String str14;
        double dR;
        ?? P;
        Iterator it;
        n nVarU;
        int iR;
        e eVar;
        Iterator itW;
        n nVarU2;
        e eVar2;
        e eVar3;
        Iterator itW2;
        int iA;
        int iR2;
        e eVar4;
        int iMax;
        int i9;
        n nVarU3;
        int i10;
        int iIntValue;
        n nVar;
        int i11;
        n nVarU4;
        n nVarU5;
        double dR2;
        int iMin;
        n nVarU6;
        double dA;
        e eVar5;
        Iterator it2;
        int iR3;
        Iterator itW3;
        Iterator itW4;
        n nVarU7;
        n nVarU8;
        int iR4;
        int i12;
        String strF;
        n nVarU9;
        Iterator it3;
        n nVarU10;
        Iterator itW5;
        int iIntValue2;
        j jVar;
        Iterator it4;
        int i13;
        n nVarU11;
        n nVarU12;
        double dR3;
        double dA2;
        double dMin;
        e eVar6;
        int i14;
        double dA3;
        int iR5;
        int i15;
        int i16;
        h.h hVar2;
        n nVarU13;
        Iterator itW6;
        double d9;
        double dA4;
        String str15 = "reduce";
        String str16 = "toString";
        if ("concat".equals(str) || "every".equals(str) || "filter".equals(str) || "forEach".equals(str) || "indexOf".equals(str) || "join".equals(str) || "lastIndexOf".equals(str) || "map".equals(str) || "pop".equals(str) || "push".equals(str) || "reduce".equals(str) || "reduceRight".equals(str) || "reverse".equals(str) || "shift".equals(str) || "slice".equals(str)) {
            str2 = "some";
        } else {
            str2 = "some";
            if (!str2.equals(str)) {
                str4 = "sort";
                if (str4.equals(str)) {
                    obj = "splice";
                    str5 = "map";
                } else if ("splice".equals(str)) {
                    str5 = "map";
                    obj = "splice";
                } else {
                    str16 = str16;
                    if (str16.equals(str)) {
                        str7 = "unshift";
                    } else {
                        str7 = "unshift";
                        if (!str7.equals(str)) {
                            return z5.n(this, new p(str), hVar, arrayList);
                        }
                    }
                    str8 = "filter";
                    str3 = "pop";
                    obj = "splice";
                    str6 = "lastIndexOf";
                    str15 = "reduce";
                    str5 = "map";
                }
                str6 = "lastIndexOf";
                str7 = "unshift";
                str8 = "filter";
                str3 = "pop";
            }
            b9 = -1;
            switch (str.hashCode()) {
                case -1776922004:
                    str9 = str8;
                    str10 = str16;
                    str11 = "forEach";
                    if (str.equals(str10)) {
                        b9 = 0;
                    }
                    break;
                case -1354795244:
                    str9 = str8;
                    str11 = "forEach";
                    if (str.equals("concat")) {
                        str10 = str16;
                        b9 = 1;
                    } else {
                        str10 = str16;
                    }
                    break;
                case -1274492040:
                    str9 = str8;
                    str11 = "forEach";
                    if (str.equals(str9)) {
                        str10 = str16;
                        b9 = 2;
                    } else {
                        str10 = str16;
                    }
                    break;
                case -934873754:
                    str11 = "forEach";
                    if (str.equals(str15)) {
                        str9 = str8;
                        str10 = str16;
                        b9 = 3;
                    } else {
                        str9 = str8;
                        str10 = str16;
                    }
                    break;
                case -895859076:
                    str11 = "forEach";
                    if (str.equals(obj)) {
                        b9 = 4;
                    }
                    str9 = str8;
                    str10 = str16;
                    break;
                case -678635926:
                    str11 = "forEach";
                    if (str.equals(str11)) {
                        b9 = 5;
                    }
                    str9 = str8;
                    str10 = str16;
                    break;
                case -467511597:
                    if (str.equals(str6)) {
                        b9 = 6;
                    }
                    str9 = str8;
                    str10 = str16;
                    str11 = "forEach";
                    break;
                case -277637751:
                    if (str.equals(str7)) {
                        b9 = 7;
                    }
                    str9 = str8;
                    str10 = str16;
                    str11 = "forEach";
                    break;
                case 107868:
                    if (str.equals(str5)) {
                        b9 = 8;
                    }
                    str9 = str8;
                    str10 = str16;
                    str11 = "forEach";
                    break;
                case 111185:
                    if (str.equals(str3)) {
                        b9 = 9;
                    }
                    str9 = str8;
                    str10 = str16;
                    str11 = "forEach";
                    break;
                case 3267882:
                    if (str.equals("join")) {
                        b9 = 10;
                    }
                    str9 = str8;
                    str10 = str16;
                    str11 = "forEach";
                    break;
                case 3452698:
                    if (str.equals("push")) {
                        b9 = 11;
                    }
                    str9 = str8;
                    str10 = str16;
                    str11 = "forEach";
                    break;
                case 3536116:
                    if (str.equals(str2)) {
                        b9 = 12;
                    }
                    str9 = str8;
                    str10 = str16;
                    str11 = "forEach";
                    break;
                case 3536286:
                    if (str.equals(str4)) {
                        b9 = 13;
                    }
                    str9 = str8;
                    str10 = str16;
                    str11 = "forEach";
                    break;
                case 96891675:
                    if (str.equals("every")) {
                        b9 = 14;
                    }
                    str9 = str8;
                    str10 = str16;
                    str11 = "forEach";
                    break;
                case 109407362:
                    if (str.equals("shift")) {
                        b9 = 15;
                    }
                    str9 = str8;
                    str10 = str16;
                    str11 = "forEach";
                    break;
                case 109526418:
                    if (str.equals("slice")) {
                        b9 = 16;
                    }
                    str9 = str8;
                    str10 = str16;
                    str11 = "forEach";
                    break;
                case 965561430:
                    if (str.equals("reduceRight")) {
                        b9 = 17;
                    }
                    str9 = str8;
                    str10 = str16;
                    str11 = "forEach";
                    break;
                case 1099846370:
                    if (str.equals("reverse")) {
                        b9 = 18;
                    }
                    str9 = str8;
                    str10 = str16;
                    str11 = "forEach";
                    break;
                case 1943291465:
                    if (str.equals("indexOf")) {
                        b9 = 19;
                    }
                    str9 = str8;
                    str10 = str16;
                    str11 = "forEach";
                    break;
                default:
                    str9 = str8;
                    str10 = str16;
                    str11 = "forEach";
                    break;
            }
            tVar = n.f3039c;
            fVar = n.f3044h;
            fVar2 = n.f3045i;
            treeMap = this.f2802s;
            str12 = str10;
            str13 = str9;
            str14 = str2;
            dR = 0.0d;
            switch (b9) {
                case 0:
                    z5.x(str12, 0, arrayList);
                    return new p(s(","));
                case 1:
                    P = (e) h();
                    if (!arrayList.isEmpty()) {
                        it = arrayList.iterator();
                        while (it.hasNext()) {
                            nVarU = hVar.u((n) it.next());
                            if (!(nVarU instanceof h)) {
                                throw new IllegalStateException("Failed evaluation of arguments");
                            }
                            iR = P.r();
                            if (nVarU instanceof e) {
                                eVar = (e) nVarU;
                                itW = eVar.w();
                                while (itW.hasNext()) {
                                    Integer num = (Integer) itW.next();
                                    P.u(num.intValue() + iR, eVar.p(num.intValue()));
                                }
                            } else {
                                P.u(iR, nVarU);
                            }
                        }
                    }
                    return P;
                case 2:
                    z5.x(str13, 1, arrayList);
                    nVarU2 = hVar.u((n) arrayList.get(0));
                    if (nVarU2 instanceof o) {
                        throw new IllegalArgumentException("Callback should be a method");
                    }
                    if (treeMap.size() == 0) {
                        return new e();
                    }
                    eVar2 = (e) h();
                    e eVarL = z5.l(this, hVar, (o) nVarU2, null, Boolean.TRUE);
                    eVar3 = new e();
                    itW2 = eVarL.w();
                    while (itW2.hasNext()) {
                        eVar3.q(eVar2.p(((Integer) itW2.next()).intValue()));
                    }
                    return eVar3;
                case 3:
                    return z5.m(this, hVar, arrayList, true);
                case 4:
                    if (arrayList.isEmpty()) {
                        return new e();
                    }
                    iA = (int) z5.a(hVar.u((n) arrayList.get(0)).i().doubleValue());
                    if (iA < 0) {
                        iA = Math.max(0, r() + iA);
                    } else if (iA > r()) {
                        iA = r();
                    }
                    iR2 = r();
                    eVar4 = new e();
                    if (arrayList.size() > 1) {
                        iMax = Math.max(0, (int) z5.a(hVar.u((n) arrayList.get(1)).i().doubleValue()));
                        if (iMax > 0) {
                            for (i11 = iA; i11 < Math.min(iR2, iA + iMax); i11++) {
                                eVar4.q(p(iA));
                                t(iA);
                            }
                        }
                        if (arrayList.size() > 2) {
                            for (i9 = 2; i9 < arrayList.size(); i9++) {
                                nVarU3 = hVar.u((n) arrayList.get(i9));
                                if (!(nVarU3 instanceof h)) {
                                    throw new IllegalArgumentException("Failed to parse elements to add");
                                }
                                i10 = (iA + i9) - 2;
                                if (i10 >= 0) {
                                    throw new IllegalArgumentException(a2.a.k("Invalid value index: ", i10));
                                }
                                if (i10 < r()) {
                                    for (iIntValue = ((Integer) treeMap.lastKey()).intValue(); iIntValue >= i10; iIntValue--) {
                                        nVar = (n) treeMap.get(Integer.valueOf(iIntValue));
                                        if (nVar != null) {
                                            u(iIntValue + 1, nVar);
                                            treeMap.remove(Integer.valueOf(iIntValue));
                                        }
                                    }
                                }
                                u(i10, nVarU3);
                            }
                        }
                    } else {
                        while (iA < iR2) {
                            eVar4.q(p(iA));
                            u(iA, null);
                            iA++;
                        }
                    }
                    return eVar4;
                case 5:
                    z5.x(str11, 1, arrayList);
                    nVarU4 = hVar.u((n) arrayList.get(0));
                    if (nVarU4 instanceof o) {
                        throw new IllegalArgumentException("Callback should be a method");
                    }
                    if (treeMap.size() != 0) {
                        z5.l(this, hVar, (o) nVarU4, null, null);
                    }
                    return tVar;
                case 6:
                    z5.I(str6, 2, arrayList);
                    if (arrayList.isEmpty()) {
                        nVarU5 = tVar;
                    } else {
                        nVarU5 = hVar.u((n) arrayList.get(0));
                    }
                    dR2 = r() - 1;
                    if (arrayList.size() > 1) {
                        nVarU6 = hVar.u((n) arrayList.get(1));
                        if (Double.isNaN(nVarU6.i().doubleValue())) {
                            dA = r() - 1;
                        } else {
                            dA = z5.a(nVarU6.i().doubleValue());
                        }
                        dR2 = dA;
                        if (dR2 < 0.0d) {
                            dR2 += (double) r();
                        }
                    }
                    if (dR2 < 0.0d) {
                        return new g(Double.valueOf(-1.0d));
                    }
                    for (iMin = (int) Math.min(r(), dR2); iMin >= 0; iMin--) {
                        if (!v(iMin) && z5.z(p(iMin), nVarU5)) {
                            return new g(Double.valueOf(iMin));
                        }
                    }
                    return new g(Double.valueOf(-1.0d));
                case 7:
                    if (!arrayList.isEmpty()) {
                        eVar5 = new e();
                        it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            nVarU7 = hVar.u((n) it2.next());
                            if (!(nVarU7 instanceof h)) {
                                throw new IllegalStateException("Argument evaluation failed");
                            }
                            eVar5.q(nVarU7);
                        }
                        iR3 = eVar5.r();
                        itW3 = w();
                        while (itW3.hasNext()) {
                            Integer num2 = (Integer) itW3.next();
                            eVar5.u(num2.intValue() + iR3, p(num2.intValue()));
                        }
                        treeMap.clear();
                        itW4 = eVar5.w();
                        while (itW4.hasNext()) {
                            Integer num3 = (Integer) itW4.next();
                            u(num3.intValue(), eVar5.p(num3.intValue()));
                        }
                    }
                    return new g(Double.valueOf(r()));
                case NezukoMenu.$stable /* 8 */:
                    z5.x(str5, 1, arrayList);
                    nVarU8 = hVar.u((n) arrayList.get(0));
                    if (nVarU8 instanceof o) {
                        return r() == 0 ? new e() : z5.l(this, hVar, (o) nVarU8, null, null);
                    }
                    throw new IllegalArgumentException("Callback should be a method");
                case 9:
                    z5.x(str3, 0, arrayList);
                    iR4 = r();
                    if (iR4 != 0) {
                        i12 = iR4 - 1;
                        P = p(i12);
                        t(i12);
                        return P;
                    }
                    return tVar;
                case 10:
                    z5.I("join", 1, arrayList);
                    if (r() == 0) {
                        return n.f3046j;
                    }
                    if (arrayList.isEmpty()) {
                        strF = ",";
                    } else {
                        nVarU9 = hVar.u((n) arrayList.get(0));
                        if (!(nVarU9 instanceof l) || (nVarU9 instanceof t)) {
                            strF = "";
                        } else {
                            strF = nVarU9.f();
                        }
                    }
                    return new p(s(strF));
                case 11:
                    if (!arrayList.isEmpty()) {
                        it3 = arrayList.iterator();
                        while (it3.hasNext()) {
                            q(hVar.u((n) it3.next()));
                        }
                    }
                    return new g(Double.valueOf(r()));
                case 12:
                    z5.x(str14, 1, arrayList);
                    nVarU10 = hVar.u((n) arrayList.get(0));
                    if (nVarU10 instanceof j) {
                        throw new IllegalArgumentException("Callback should be a method");
                    }
                    if (r() != 0) {
                        j jVar2 = (j) nVarU10;
                        itW5 = w();
                        while (itW5.hasNext()) {
                            iIntValue2 = ((Integer) itW5.next()).intValue();
                            if (v(iIntValue2) && jVar2.c(hVar, Arrays.asList(p(iIntValue2), new g(Double.valueOf(iIntValue2)), this)).a().booleanValue()) {
                                return fVar;
                            }
                        }
                    }
                    return fVar2;
                case 13:
                    z5.I(str4, 1, arrayList);
                    if (r() >= 2) {
                        ArrayList arrayListX = x();
                        if (arrayList.isEmpty()) {
                            jVar = null;
                        } else {
                            nVarU11 = hVar.u((n) arrayList.get(0));
                            if (nVarU11 instanceof j) {
                                throw new IllegalArgumentException("Comparator should be a method");
                            }
                            jVar = (j) nVarU11;
                        }
                        Collections.sort(arrayListX, new androidx.compose.ui.platform.e0(jVar, 1, hVar));
                        treeMap.clear();
                        it4 = arrayListX.iterator();
                        i13 = 0;
                        while (it4.hasNext()) {
                            u(i13, (n) it4.next());
                            i13++;
                        }
                    }
                    return this;
                case 14:
                    z5.x("every", 1, arrayList);
                    nVarU12 = hVar.u((n) arrayList.get(0));
                    if (nVarU12 instanceof o) {
                        throw new IllegalArgumentException("Callback should be a method");
                    }
                    if (r() != 0) {
                        break;
                    }
                    return fVar;
                case 15:
                    i12 = 0;
                    z5.x("shift", 0, arrayList);
                    break;
                case 16:
                    z5.I("slice", 2, arrayList);
                    if (arrayList.isEmpty()) {
                        return h();
                    }
                    dR3 = r();
                    dA2 = z5.a(hVar.u((n) arrayList.get(0)).i().doubleValue());
                    if (dA2 < 0.0d) {
                        dMin = Math.max(dA2 + dR3, 0.0d);
                    } else {
                        dMin = Math.min(dA2, dR3);
                    }
                    if (arrayList.size() == 2) {
                        dA3 = z5.a(hVar.u((n) arrayList.get(1)).i().doubleValue());
                        if (dA3 < 0.0d) {
                            dR3 = Math.max(dR3 + dA3, 0.0d);
                        } else {
                            dR3 = Math.min(dR3, dA3);
                        }
                    }
                    eVar6 = new e();
                    for (i14 = (int) dMin; i14 < dR3; i14++) {
                        eVar6.q(p(i14));
                    }
                    return eVar6;
                case 17:
                    return z5.m(this, hVar, arrayList, false);
                case 18:
                    z5.x("reverse", 0, arrayList);
                    iR5 = r();
                    if (iR5 != 0) {
                        for (i15 = 0; i15 < iR5 / 2; i15++) {
                            if (v(i15)) {
                                n nVarP = p(i15);
                                u(i15, null);
                                i16 = (iR5 - 1) - i15;
                                if (v(i16)) {
                                    u(i15, p(i16));
                                }
                                u(i16, nVarP);
                            }
                        }
                    }
                    return this;
                case 19:
                    z5.I("indexOf", 2, arrayList);
                    if (arrayList.isEmpty()) {
                        hVar2 = hVar;
                        nVarU13 = tVar;
                    } else {
                        hVar2 = hVar;
                        nVarU13 = hVar2.u((n) arrayList.get(0));
                    }
                    if (arrayList.size() > 1) {
                        dA4 = z5.a(hVar2.u((n) arrayList.get(1)).i().doubleValue());
                        if (dA4 >= r()) {
                            return new g(Double.valueOf(-1.0d));
                        }
                        if (dA4 < 0.0d) {
                            dR = ((double) r()) + dA4;
                        } else {
                            dR = dA4;
                        }
                    }
                    itW6 = w();
                    while (itW6.hasNext()) {
                        int iIntValue3 = ((Integer) itW6.next()).intValue();
                        d9 = iIntValue3;
                        if (d9 < dR && z5.z(p(iIntValue3), nVarU13)) {
                            return new g(Double.valueOf(d9));
                        }
                    }
                    return new g(Double.valueOf(-1.0d));
                default:
                    throw new IllegalArgumentException("Command not supported");
            }
        }
        str3 = "pop";
        str4 = "sort";
        obj = "splice";
        str15 = "reduce";
        str5 = "map";
        str6 = "lastIndexOf";
        str7 = "unshift";
        str8 = "filter";
        b9 = -1;
        switch (str.hashCode()) {
            case -1776922004:
                str9 = str8;
                str10 = str16;
                str11 = "forEach";
                if (str.equals(str10)) {
                    b9 = 0;
                }
                break;
            case -1354795244:
                str9 = str8;
                str11 = "forEach";
                if (str.equals("concat")) {
                    str10 = str16;
                } else {
                    str10 = str16;
                    b9 = 1;
                }
                break;
            case -1274492040:
                str9 = str8;
                str11 = "forEach";
                if (str.equals(str9)) {
                    str10 = str16;
                } else {
                    str10 = str16;
                    b9 = 2;
                }
                break;
            case -934873754:
                str11 = "forEach";
                if (str.equals(str15)) {
                    str9 = str8;
                    str10 = str16;
                } else {
                    str9 = str8;
                    str10 = str16;
                    b9 = 3;
                }
                break;
            case -895859076:
                str11 = "forEach";
                if (str.equals(obj)) {
                    b9 = 4;
                }
                str9 = str8;
                str10 = str16;
                break;
            case -678635926:
                str11 = "forEach";
                if (str.equals(str11)) {
                    b9 = 5;
                }
                str9 = str8;
                str10 = str16;
                break;
            case -467511597:
                if (str.equals(str6)) {
                    b9 = 6;
                }
                str9 = str8;
                str10 = str16;
                str11 = "forEach";
                break;
            case -277637751:
                if (str.equals(str7)) {
                    b9 = 7;
                }
                str9 = str8;
                str10 = str16;
                str11 = "forEach";
                break;
            case 107868:
                if (str.equals(str5)) {
                    b9 = 8;
                }
                str9 = str8;
                str10 = str16;
                str11 = "forEach";
                break;
            case 111185:
                if (str.equals(str3)) {
                    b9 = 9;
                }
                str9 = str8;
                str10 = str16;
                str11 = "forEach";
                break;
            case 3267882:
                if (str.equals("join")) {
                    b9 = 10;
                }
                str9 = str8;
                str10 = str16;
                str11 = "forEach";
                break;
            case 3452698:
                if (str.equals("push")) {
                    b9 = 11;
                }
                str9 = str8;
                str10 = str16;
                str11 = "forEach";
                break;
            case 3536116:
                if (str.equals(str2)) {
                    b9 = 12;
                }
                str9 = str8;
                str10 = str16;
                str11 = "forEach";
                break;
            case 3536286:
                if (str.equals(str4)) {
                    b9 = 13;
                }
                str9 = str8;
                str10 = str16;
                str11 = "forEach";
                break;
            case 96891675:
                if (str.equals("every")) {
                    b9 = 14;
                }
                str9 = str8;
                str10 = str16;
                str11 = "forEach";
                break;
            case 109407362:
                if (str.equals("shift")) {
                    b9 = 15;
                }
                str9 = str8;
                str10 = str16;
                str11 = "forEach";
                break;
            case 109526418:
                if (str.equals("slice")) {
                    b9 = 16;
                }
                str9 = str8;
                str10 = str16;
                str11 = "forEach";
                break;
            case 965561430:
                if (str.equals("reduceRight")) {
                    b9 = 17;
                }
                str9 = str8;
                str10 = str16;
                str11 = "forEach";
                break;
            case 1099846370:
                if (str.equals("reverse")) {
                    b9 = 18;
                }
                str9 = str8;
                str10 = str16;
                str11 = "forEach";
                break;
            case 1943291465:
                if (str.equals("indexOf")) {
                    b9 = 19;
                }
                str9 = str8;
                str10 = str16;
                str11 = "forEach";
                break;
            default:
                str9 = str8;
                str10 = str16;
                str11 = "forEach";
                break;
        }
        tVar = n.f3039c;
        fVar = n.f3044h;
        fVar2 = n.f3045i;
        treeMap = this.f2802s;
        str12 = str10;
        str13 = str9;
        str14 = str2;
        dR = 0.0d;
        switch (b9) {
            case 0:
                z5.x(str12, 0, arrayList);
                return new p(s(","));
            case 1:
                P = (e) h();
                if (!arrayList.isEmpty()) {
                    it = arrayList.iterator();
                    while (it.hasNext()) {
                        nVarU = hVar.u((n) it.next());
                        if (!(nVarU instanceof h)) {
                            throw new IllegalStateException("Failed evaluation of arguments");
                        }
                        iR = P.r();
                        if (nVarU instanceof e) {
                            eVar = (e) nVarU;
                            itW = eVar.w();
                            while (itW.hasNext()) {
                                Integer num4 = (Integer) itW.next();
                                P.u(num4.intValue() + iR, eVar.p(num4.intValue()));
                            }
                        } else {
                            P.u(iR, nVarU);
                        }
                    }
                }
                return P;
            case 2:
                z5.x(str13, 1, arrayList);
                nVarU2 = hVar.u((n) arrayList.get(0));
                if (nVarU2 instanceof o) {
                    throw new IllegalArgumentException("Callback should be a method");
                }
                if (treeMap.size() == 0) {
                    return new e();
                }
                eVar2 = (e) h();
                e eVarL2 = z5.l(this, hVar, (o) nVarU2, null, Boolean.TRUE);
                eVar3 = new e();
                itW2 = eVarL2.w();
                while (itW2.hasNext()) {
                    eVar3.q(eVar2.p(((Integer) itW2.next()).intValue()));
                }
                return eVar3;
            case 3:
                return z5.m(this, hVar, arrayList, true);
            case 4:
                if (arrayList.isEmpty()) {
                    return new e();
                }
                iA = (int) z5.a(hVar.u((n) arrayList.get(0)).i().doubleValue());
                if (iA < 0) {
                    iA = Math.max(0, r() + iA);
                } else if (iA > r()) {
                    iA = r();
                }
                iR2 = r();
                eVar4 = new e();
                if (arrayList.size() > 1) {
                    iMax = Math.max(0, (int) z5.a(hVar.u((n) arrayList.get(1)).i().doubleValue()));
                    if (iMax > 0) {
                        while (i11 < Math.min(iR2, iA + iMax)) {
                            eVar4.q(p(iA));
                            t(iA);
                        }
                    }
                    if (arrayList.size() > 2) {
                        while (i9 < arrayList.size()) {
                            nVarU3 = hVar.u((n) arrayList.get(i9));
                            if (!(nVarU3 instanceof h)) {
                                throw new IllegalArgumentException("Failed to parse elements to add");
                            }
                            i10 = (iA + i9) - 2;
                            if (i10 >= 0) {
                                throw new IllegalArgumentException(a2.a.k("Invalid value index: ", i10));
                            }
                            if (i10 < r()) {
                                while (iIntValue >= i10) {
                                    nVar = (n) treeMap.get(Integer.valueOf(iIntValue));
                                    if (nVar != null) {
                                        u(iIntValue + 1, nVar);
                                        treeMap.remove(Integer.valueOf(iIntValue));
                                    }
                                }
                            }
                            u(i10, nVarU3);
                        }
                    }
                } else {
                    while (iA < iR2) {
                        eVar4.q(p(iA));
                        u(iA, null);
                        iA++;
                    }
                }
                return eVar4;
            case 5:
                z5.x(str11, 1, arrayList);
                nVarU4 = hVar.u((n) arrayList.get(0));
                if (nVarU4 instanceof o) {
                    throw new IllegalArgumentException("Callback should be a method");
                }
                if (treeMap.size() != 0) {
                    z5.l(this, hVar, (o) nVarU4, null, null);
                }
                return tVar;
            case 6:
                z5.I(str6, 2, arrayList);
                if (arrayList.isEmpty()) {
                    nVarU5 = hVar.u((n) arrayList.get(0));
                } else {
                    nVarU5 = tVar;
                }
                dR2 = r() - 1;
                if (arrayList.size() > 1) {
                    nVarU6 = hVar.u((n) arrayList.get(1));
                    if (Double.isNaN(nVarU6.i().doubleValue())) {
                        dA = r() - 1;
                    } else {
                        dA = z5.a(nVarU6.i().doubleValue());
                    }
                    dR2 = dA;
                    if (dR2 < 0.0d) {
                        dR2 += (double) r();
                    }
                }
                if (dR2 < 0.0d) {
                    return new g(Double.valueOf(-1.0d));
                }
                while (iMin >= 0) {
                    if (!v(iMin)) {
                    }
                }
                return new g(Double.valueOf(-1.0d));
            case 7:
                if (!arrayList.isEmpty()) {
                    eVar5 = new e();
                    it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        nVarU7 = hVar.u((n) it2.next());
                        if (!(nVarU7 instanceof h)) {
                            throw new IllegalStateException("Argument evaluation failed");
                        }
                        eVar5.q(nVarU7);
                    }
                    iR3 = eVar5.r();
                    itW3 = w();
                    while (itW3.hasNext()) {
                        Integer num5 = (Integer) itW3.next();
                        eVar5.u(num5.intValue() + iR3, p(num5.intValue()));
                    }
                    treeMap.clear();
                    itW4 = eVar5.w();
                    while (itW4.hasNext()) {
                        Integer num6 = (Integer) itW4.next();
                        u(num6.intValue(), eVar5.p(num6.intValue()));
                    }
                }
                return new g(Double.valueOf(r()));
            case NezukoMenu.$stable /* 8 */:
                z5.x(str5, 1, arrayList);
                nVarU8 = hVar.u((n) arrayList.get(0));
                if (nVarU8 instanceof o) {
                    if (r() == 0) {
                    }
                }
                throw new IllegalArgumentException("Callback should be a method");
            case 9:
                z5.x(str3, 0, arrayList);
                iR4 = r();
                if (iR4 != 0) {
                    i12 = iR4 - 1;
                    P = p(i12);
                    t(i12);
                    return P;
                }
                return tVar;
            case 10:
                z5.I("join", 1, arrayList);
                if (r() == 0) {
                    return n.f3046j;
                }
                if (arrayList.isEmpty()) {
                    nVarU9 = hVar.u((n) arrayList.get(0));
                    if (nVarU9 instanceof l) {
                        strF = "";
                    } else {
                        strF = "";
                    }
                } else {
                    strF = ",";
                }
                return new p(s(strF));
            case 11:
                if (!arrayList.isEmpty()) {
                    it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        q(hVar.u((n) it3.next()));
                    }
                }
                return new g(Double.valueOf(r()));
            case 12:
                z5.x(str14, 1, arrayList);
                nVarU10 = hVar.u((n) arrayList.get(0));
                if (nVarU10 instanceof j) {
                    throw new IllegalArgumentException("Callback should be a method");
                }
                if (r() != 0) {
                    j jVar3 = (j) nVarU10;
                    itW5 = w();
                    while (itW5.hasNext()) {
                        iIntValue2 = ((Integer) itW5.next()).intValue();
                        if (v(iIntValue2)) {
                            return fVar;
                        }
                    }
                }
                return fVar2;
            case 13:
                z5.I(str4, 1, arrayList);
                if (r() >= 2) {
                    ArrayList arrayListX2 = x();
                    if (arrayList.isEmpty()) {
                        nVarU11 = hVar.u((n) arrayList.get(0));
                        if (nVarU11 instanceof j) {
                            throw new IllegalArgumentException("Comparator should be a method");
                        }
                        jVar = (j) nVarU11;
                    } else {
                        jVar = null;
                    }
                    Collections.sort(arrayListX2, new androidx.compose.ui.platform.e0(jVar, 1, hVar));
                    treeMap.clear();
                    it4 = arrayListX2.iterator();
                    i13 = 0;
                    while (it4.hasNext()) {
                        u(i13, (n) it4.next());
                        i13++;
                    }
                }
                return this;
            case 14:
                z5.x("every", 1, arrayList);
                nVarU12 = hVar.u((n) arrayList.get(0));
                if (nVarU12 instanceof o) {
                    throw new IllegalArgumentException("Callback should be a method");
                }
                if (r() != 0) {
                    break;
                }
                return fVar;
            case 15:
                i12 = 0;
                z5.x("shift", 0, arrayList);
                break;
            case 16:
                z5.I("slice", 2, arrayList);
                if (arrayList.isEmpty()) {
                    return h();
                }
                dR3 = r();
                dA2 = z5.a(hVar.u((n) arrayList.get(0)).i().doubleValue());
                if (dA2 < 0.0d) {
                    dMin = Math.max(dA2 + dR3, 0.0d);
                } else {
                    dMin = Math.min(dA2, dR3);
                }
                if (arrayList.size() == 2) {
                    dA3 = z5.a(hVar.u((n) arrayList.get(1)).i().doubleValue());
                    if (dA3 < 0.0d) {
                        dR3 = Math.max(dR3 + dA3, 0.0d);
                    } else {
                        dR3 = Math.min(dR3, dA3);
                    }
                }
                eVar6 = new e();
                while (i14 < dR3) {
                    eVar6.q(p(i14));
                }
                return eVar6;
            case 17:
                return z5.m(this, hVar, arrayList, false);
            case 18:
                z5.x("reverse", 0, arrayList);
                iR5 = r();
                if (iR5 != 0) {
                    while (i15 < iR5 / 2) {
                        if (v(i15)) {
                            n nVarP2 = p(i15);
                            u(i15, null);
                            i16 = (iR5 - 1) - i15;
                            if (v(i16)) {
                                u(i15, p(i16));
                            }
                            u(i16, nVarP2);
                        }
                    }
                }
                return this;
            case 19:
                z5.I("indexOf", 2, arrayList);
                if (arrayList.isEmpty()) {
                    hVar2 = hVar;
                    nVarU13 = hVar2.u((n) arrayList.get(0));
                } else {
                    hVar2 = hVar;
                    nVarU13 = tVar;
                }
                if (arrayList.size() > 1) {
                    dA4 = z5.a(hVar2.u((n) arrayList.get(1)).i().doubleValue());
                    if (dA4 >= r()) {
                        return new g(Double.valueOf(-1.0d));
                    }
                    if (dA4 < 0.0d) {
                        dR = ((double) r()) + dA4;
                    } else {
                        dR = dA4;
                    }
                }
                itW6 = w();
                while (itW6.hasNext()) {
                    int iIntValue4 = ((Integer) itW6.next()).intValue();
                    d9 = iIntValue4;
                    if (d9 < dR) {
                    }
                }
                return new g(Double.valueOf(-1.0d));
            default:
                throw new IllegalArgumentException("Command not supported");
        }
    }

    public final n p(int i9) {
        n nVar;
        if (i9 < r()) {
            return (!v(i9) || (nVar = (n) this.f2802s.get(Integer.valueOf(i9))) == null) ? n.f3039c : nVar;
        }
        throw new IndexOutOfBoundsException("Attempting to get element outside of current array");
    }

    public final void q(n nVar) {
        u(r(), nVar);
    }

    public final int r() {
        TreeMap treeMap = this.f2802s;
        if (treeMap.isEmpty()) {
            return 0;
        }
        return ((Integer) treeMap.lastKey()).intValue() + 1;
    }

    public final String s(String str) {
        if (str == null) {
            str = "";
        }
        StringBuilder sb = new StringBuilder();
        if (!this.f2802s.isEmpty()) {
            for (int i9 = 0; i9 < r(); i9++) {
                n nVarP = p(i9);
                sb.append(str);
                if (!(nVarP instanceof t) && !(nVarP instanceof l)) {
                    sb.append(nVarP.f());
                }
            }
            sb.delete(0, str.length());
        }
        return sb.toString();
    }

    public final void t(int i9) {
        TreeMap treeMap = this.f2802s;
        int iIntValue = ((Integer) treeMap.lastKey()).intValue();
        if (i9 > iIntValue || i9 < 0) {
            return;
        }
        treeMap.remove(Integer.valueOf(i9));
        if (i9 == iIntValue) {
            int i10 = i9 - 1;
            if (treeMap.containsKey(Integer.valueOf(i10)) || i10 < 0) {
                return;
            }
            treeMap.put(Integer.valueOf(i10), n.f3039c);
            return;
        }
        while (true) {
            i9++;
            if (i9 > ((Integer) treeMap.lastKey()).intValue()) {
                return;
            }
            n nVar = (n) treeMap.get(Integer.valueOf(i9));
            if (nVar != null) {
                treeMap.put(Integer.valueOf(i9 - 1), nVar);
                treeMap.remove(Integer.valueOf(i9));
            }
        }
    }

    public final String toString() {
        return s(",");
    }

    public final void u(int i9, n nVar) {
        if (i9 > 32468) {
            throw new IllegalStateException("Array too large");
        }
        if (i9 < 0) {
            throw new IndexOutOfBoundsException(a2.a.k("Out of bounds index: ", i9));
        }
        TreeMap treeMap = this.f2802s;
        Integer numValueOf = Integer.valueOf(i9);
        if (nVar == null) {
            treeMap.remove(numValueOf);
        } else {
            treeMap.put(numValueOf, nVar);
        }
    }

    public final boolean v(int i9) {
        if (i9 >= 0) {
            TreeMap treeMap = this.f2802s;
            if (i9 <= ((Integer) treeMap.lastKey()).intValue()) {
                return treeMap.containsKey(Integer.valueOf(i9));
            }
        }
        throw new IndexOutOfBoundsException(a2.a.k("Out of bounds index: ", i9));
    }

    public final Iterator w() {
        return this.f2802s.keySet().iterator();
    }

    public final ArrayList x() {
        ArrayList arrayList = new ArrayList(r());
        for (int i9 = 0; i9 < r(); i9++) {
            arrayList.add(p(i9));
        }
        return arrayList;
    }

    public e(List list) {
        this();
        if (list != null) {
            for (int i9 = 0; i9 < list.size(); i9++) {
                u(i9, (n) list.get(i9));
            }
        }
    }

    public e(n... nVarArr) {
        this(Arrays.asList(nVarArr));
    }
}
