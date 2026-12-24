package com.google.android.gms.internal.measurement;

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
    public final n b(String r8) {
        if ("length".equals(r8) == false) goto L7;
        return new g(Double.valueOf(r()));
    L7:
        if (d(r8) == false) goto L12;
        n r9 = (n) this.f2803t.get(r8);
        if (r9 == null) goto L12;
        return r9;
    L12:
        return n.f3039c;
    }

    @Override // com.google.android.gms.internal.measurement.i
    public final boolean d(String r8) {
        if ("length".equals(r8) == false) goto L5;
        return true;
    L5:
        if (this.f2803t.containsKey(r8) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof e) == true) goto L8;
        return false;
    L8:
        e r9 = (e) r8;
        if (r() == r9.r()) goto L11;
        return false;
    L11:
        TreeMap r10 = this.f2802s;
        if (r10.isEmpty() == true) goto L14;
        int r11 = ((Integer) r10.firstKey()).intValue();
    L17:
        if (r11 > ((Integer) r10.lastKey()).intValue()) goto L22;
        if (p(r11).equals(r9.p(r11)) == false) goto L20;
        r11 = r11 + 1;
        goto L17
    L20:
        return false;
    L22:
        return true;
    L14:
        return r9.f2802s.isEmpty();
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
        e r8 = new e();
        Iterator r9 = this.f2802s.entrySet().iterator();
    L4:
        if (r9.hasNext() == false) goto L10;
        Map.Entry r10 = (Map.Entry) r9.next();
        boolean r11 = r10.getValue() instanceof i;
        TreeMap r12 = r8.f2802s;
        if (r11 == false) goto L9;
        Integer r13 = (Integer) r10.getKey();
        n r14 = (n) r10.getValue();
    L8:
        r12.put(r13, r14);
        goto L4
    L9:
        r13 = (Integer) r10.getKey();
        r14 = ((n) r10.getValue()).h();
        goto L8
    L10:
        return r8;
    }

    public final int hashCode() {
        return this.f2802s.hashCode() * 31;
    }

    @Override // com.google.android.gms.internal.measurement.n
    public final Double i() {
        TreeMap r8 = this.f2802s;
        if (r8.size() != 1) goto L7;
        return p(0).i();
    L7:
        if (r8.size() > 0) goto L11;
        return Double.valueOf(0.0d);
    L11:
        return Double.valueOf(Double.NaN);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new r(2, this);
    }

    @Override // com.google.android.gms.internal.measurement.i
    public final void n(String r8, n r9) {
        TreeMap r10 = this.f2803t;
        if (r9 != null) goto L6;
        r10.remove(r8);
        return;
    L6:
        r10.put(r8, r9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v91, types: [com.google.android.gms.internal.measurement.n] */
    /* JADX WARN: Type inference failed for: r28v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v103 */
    /* JADX WARN: Type inference failed for: r2v104, types: [com.google.android.gms.internal.measurement.n] */
    /* JADX WARN: Type inference failed for: r2v8, types: [com.google.android.gms.internal.measurement.e] */
    @Override // com.google.android.gms.internal.measurement.n
    public final n o(String r28, h.h r29, ArrayList r30) {
        String r15 = "reduce";
        String r18 = "toString";
        if ("concat".equals(r28) == false) goto L5;
    L50:
        String r8 = "some";
    L49:
        String r9 = "pop";
        String r10 = "sort";
        Object r20 = "splice";
        r15 = "reduce";
        String r16 = "map";
        String r11 = "lastIndexOf";
        String r12 = "unshift";
        String r17 = "filter";
    L51:
        byte r23 = -1;
        switch(r28.hashCode()) {
            case -1776922004: goto L131;
            case -1354795244: goto L127;
            case -1274492040: goto L123;
            case -934873754: goto L119;
            case -895859076: goto L115;
            case -678635926: goto L110;
            case -467511597: goto L107;
            case -277637751: goto L103;
            case 107868: goto L99;
            case 111185: goto L95;
            case 3267882: goto L91;
            case 3452698: goto L87;
            case 3536116: goto L83;
            case 3536286: goto L79;
            case 96891675: goto L75;
            case 109407362: goto L71;
            case 109526418: goto L67;
            case 965561430: goto L63;
            case 1099846370: goto L59;
            case 1943291465: goto L55;
            default: goto L53;
        };
    L53:
        String r13 = r17;
        String r14 = r18;
        String r19 = "forEach";
    L135:
        t r21 = n.f3039c;
        f r110 = n.f3044h;
        f r111 = n.f3045i;
        TreeMap r22 = this.f2802s;
        String r24 = r14;
        String r25 = r13;
        String r26 = r8;
        double r27 = 0.0d;
        switch(r23) {
            case 0: goto L394;
            case 1: goto L378;
            case 2: goto L366;
            case 3: goto L460;
            case 4: goto L323;
            case 5: goto L314;
            case 6: goto L288;
            case 7: goto L270;
            case 8: goto L261;
            case 9: goto L257;
            case 10: goto L243;
            case 11: goto L237;
            case 12: goto L221;
            case 13: goto L207;
            case 14: goto L197;
            case 15: goto L192;
            case 16: goto L175;
            case 17: goto L443;
            case 18: goto L161;
            case 19: goto L139;
            default: goto L138;
        };
    L139:
        z5.I("indexOf", 2, r30);
        if (r30.isEmpty() == true) goto L142;
        h.h r31 = r29;
        n r32 = r31.u((n) r30.get(0));
    L144:
        if (r30.size() <= 1) goto L152;
        double r33 = z5.a(r31.u((n) r30.get(1)).i().doubleValue());
        if (r33 < r()) goto L149;
        return new g(Double.valueOf(-1.0d));
    L149:
        if (r33 >= 0.0d) goto L151;
        r27 = ((double) r()) + r33;
        goto L152
    L151:
        r27 = r33;
    L152:
        Iterator r34 = w();
    L154:
        if (r34.hasNext() == false) goto L441;
        int r35 = ((Integer) r34.next()).intValue();
        double r36 = r35;
        if (r36 < r27) goto L154;
        if (z5.z(p(r35), r32) == false) goto L154;
        return new g(Double.valueOf(r36));
    L441:
        return new g(Double.valueOf(-1.0d));
    L142:
        r31 = r29;
        r32 = r21;
        goto L144
    L161:
        z5.x("reverse", 0, r30);
        int r37 = r();
        if (r37 == 0) goto L442;
        int r38 = 0;
    L165:
        if (r38 >= (r37 / 2)) goto L442;
        if (v(r38) == false) goto L172;
        n r39 = p(r38);
        u(r38, null);
        int r40 = (r37 - 1) - r38;
        if (v(r40) == false) goto L171;
        u(r38, p(r40));
    L171:
        u(r40, r39);
    L172:
        r38 = r38 + 1;
    L442:
        return this;
    L175:
        z5.I("slice", 2, r30);
        if (r30.isEmpty() == true) goto L444;
        double r41 = r();
        double r42 = z5.a(r29.u((n) r30.get(0)).i().doubleValue());
        if (r42 >= 0.0d) goto L181;
        double r43 = Math.max(r42 + r41, 0.0d);
    L183:
        if (r30.size() != 2) goto L188;
        double r44 = z5.a(r29.u((n) r30.get(1)).i().doubleValue());
        if (r44 >= 0.0d) goto L187;
        r41 = Math.max(r41 + r44, 0.0d);
        goto L188
    L187:
        r41 = Math.min(r41, r44);
    L188:
        e r45 = new e();
        int r46 = (int) r43;
    L190:
        if (r46 >= r41) goto L463;
        r45.q(p(r46));
        r46 = r46 + 1;
        goto L190
    L463:
        return r45;
    L181:
        r43 = Math.min(r42, r41);
        goto L183
    L444:
        return h();
    L192:
        int r47 = 0;
        z5.x("shift", 0, r30);
        if (r() == 0) goto L445;
    L195:
        ?? r48 = p(r47);
        t(r47);
    L446:
        return r48;
    L445:
        return r21;
    L197:
        z5.x("every", 1, r30);
        n r49 = r29.u((n) r30.get(0));
        if ((r49 instanceof o) == false) goto L206;
        if (r() == 0) goto L448;
        if (z5.l(this, r29, (o) r49, Boolean.FALSE, Boolean.TRUE).r() == r()) goto L448;
    L447:
        return r111;
    L448:
        return r110;
    L206:
        throw new IllegalArgumentException("Callback should be a method");
    L207:
        z5.I(r10, 1, r30);
        if (r() < 2) goto L442;
        ArrayList r50 = x();
        if (r30.isEmpty() == true) goto L216;
        n r51 = r29.u((n) r30.get(0));
        if ((r51 instanceof j) == false) goto L215;
        j r52 = (j) r51;
    L217:
        Collections.sort(r50, new androidx.compose.ui.platform.e0(r52, 1, r29));
        r22.clear();
        Iterator r53 = r50.iterator();
        int r54 = 0;
    L219:
        if (r53.hasNext() == false) goto L442;
        u(r54, (n) r53.next());
        r54 = r54 + 1;
        goto L219
    L215:
        throw new IllegalArgumentException("Comparator should be a method");
    L216:
        r52 = null;
        goto L217
    L221:
        z5.x(r26, 1, r30);
        n r55 = r29.u((n) r30.get(0));
        if ((r55 instanceof j) == false) goto L235;
        if (r() == 0) goto L447;
        j r56 = (j) r55;
        Iterator r57 = w();
    L227:
        if (r57.hasNext() == false) goto L447;
        int r58 = ((Integer) r57.next()).intValue();
        if (v(r58) == false) goto L227;
        if (r56.c(r29, Arrays.asList(new n[]{p(r58), new g(Double.valueOf(r58)), this})).a().booleanValue() == false) goto L227;
    L235:
        throw new IllegalArgumentException("Callback should be a method");
    L243:
        z5.I("join", 1, r30);
        if (r() != 0) goto L247;
        return n.f3046j;
    L247:
        if (r30.isEmpty() == true) goto L255;
        n r59 = r29.u((n) r30.get(0));
        if ((r59 instanceof l) == false) goto L251;
    L254:
        String r60 = "";
    L451:
        return new p(s(r60));
    L251:
        if ((r59 instanceof t) == true) goto L254;
        r60 = r59.f();
        goto L451
    L255:
        r60 = ",";
        goto L451
    L257:
        z5.x(r9, 0, r30);
        int r61 = r();
        if (r61 == 0) goto L445;
        r47 = r61 - 1;
        goto L195
    L261:
        z5.x(r16, 1, r30);
        n r62 = r29.u((n) r30.get(0));
        if ((r62 instanceof o) == false) goto L268;
        if (r() != 0) goto L453;
        return new e();
    L453:
        return z5.l(this, r29, (o) r62, null, null);
    L268:
        throw new IllegalArgumentException("Callback should be a method");
    L288:
        z5.I(r11, 2, r30);
        if (r30.isEmpty() == true) goto L291;
        n r63 = r29.u((n) r30.get(0));
    L292:
        double r64 = r() - 1;
        if (r30.size() <= 1) goto L303;
        n r65 = r29.u((n) r30.get(1));
        if (Double.isNaN(r65.i().doubleValue()) == false) goto L298;
        double r66 = r() - 1;
    L297:
        r64 = r66;
        if (r64 >= 0.0d) goto L303;
        r64 = r64 + ((double) r());
        goto L303
    L298:
        r66 = z5.a(r65.i().doubleValue());
    L303:
        if (r64 < 0.0d) goto L455;
        int r67 = (int) Math.min(r(), r64);
    L306:
        if (r67 < 0) goto L457;
        if (v(r67) == false) goto L312;
        if (z5.z(p(r67), r63) == false) goto L312;
        return new g(Double.valueOf(r67));
    L312:
        r67 = r67 - 1;
        goto L306
    L457:
        return new g(Double.valueOf(-1.0d));
    L455:
        return new g(Double.valueOf(-1.0d));
    L291:
        r63 = r21;
        goto L292
    L314:
        z5.x(r19, 1, r30);
        n r68 = r29.u((n) r30.get(0));
        if ((r68 instanceof o) == false) goto L321;
        if (r22.size() == 0) goto L445;
        z5.l(this, r29, (o) r68, null, null);
        goto L445
    L321:
        throw new IllegalArgumentException("Callback should be a method");
    L366:
        z5.x(r25, 1, r30);
        n r69 = r29.u((n) r30.get(0));
        if ((r69 instanceof o) == false) goto L377;
        if (r22.size() == 0) goto L461;
        e r70 = (e) h();
        e r71 = z5.l(this, r29, (o) r69, null, Boolean.TRUE);
        e r72 = new e();
        Iterator r73 = r71.w();
    L373:
        if (r73.hasNext() == false) goto L462;
        r72.q(r70.p(((Integer) r73.next()).intValue()));
        goto L373
    L462:
        return r72;
    L461:
        return new e();
    L377:
        throw new IllegalArgumentException("Callback should be a method");
    L378:
        r48 = (e) h();
        if (r30.isEmpty() == true) goto L446;
        Iterator r74 = r30.iterator();
    L382:
        if (r74.hasNext() == false) goto L446;
        n r75 = r29.u((n) r74.next());
        if ((r75 instanceof h) == true) goto L393;
        int r76 = r48.r();
        if ((r75 instanceof e) == true) goto L387;
        r48.u(r76, r75);
        goto L382
    L387:
        e r77 = (e) r75;
        Iterator r78 = r77.w();
    L389:
        if (r78.hasNext() == false) goto L382;
        Integer r79 = (Integer) r78.next();
        r48.u(r79.intValue() + r76, r77.p(r79.intValue()));
        goto L389
    L393:
        throw new IllegalStateException("Failed evaluation of arguments");
    L394:
        z5.x(r24, 0, r30);
        return new p(s(","));
    L138:
        throw new IllegalArgumentException("Command not supported");
    L443:
        return z5.m(this, r29, r30, false);
    L237:
        if (r30.isEmpty() == true) goto L449;
        Iterator r80 = r30.iterator();
    L240:
        if (r80.hasNext() == false) goto L449;
        q(r29.u((n) r80.next()));
    L449:
        return new g(Double.valueOf(r()));
    L270:
        if (r30.isEmpty() == true) goto L454;
        e r81 = new e();
        Iterator r82 = r30.iterator();
    L273:
        if (r82.hasNext() == false) goto L279;
        n r83 = r29.u((n) r82.next());
        if ((r83 instanceof h) == true) goto L278;
        r81.q(r83);
        goto L273
    L278:
        throw new IllegalStateException("Argument evaluation failed");
    L279:
        int r84 = r81.r();
        Iterator r85 = w();
    L281:
        if (r85.hasNext() == false) goto L283;
        Integer r86 = (Integer) r85.next();
        r81.u(r86.intValue() + r84, p(r86.intValue()));
        goto L281
    L283:
        r22.clear();
        Iterator r87 = r81.w();
    L285:
        if (r87.hasNext() == false) goto L454;
        Integer r88 = (Integer) r87.next();
        u(r88.intValue(), r81.p(r88.intValue()));
    L454:
        return new g(Double.valueOf(r()));
    L323:
        if (r30.isEmpty() == true) goto L458;
        int r89 = (int) z5.a(r29.u((n) r30.get(0)).i().doubleValue());
        if (r89 >= 0) goto L329;
        r89 = Math.max(0, r() + r89);
    L331:
        int r90 = r();
        e r91 = new e();
        if (r30.size() <= 1) goto L363;
        int r92 = Math.max(0, (int) z5.a(r29.u((n) r30.get(1)).i().doubleValue()));
        if (r92 <= 0) goto L340;
        int r93 = r89;
    L337:
        if (r93 >= Math.min(r90, r89 + r92)) goto L340;
        r91.q(p(r89));
        t(r89);
        r93 = r93 + 1;
    L340:
        if (r30.size() <= 2) goto L459;
        int r94 = 2;
    L343:
        if (r94 >= r30.size()) goto L459;
        n r95 = r29.u((n) r30.get(r94));
        if ((r95 instanceof h) == true) goto L361;
        int r96 = (r89 + r94) - 2;
        if (r96 < 0) goto L359;
        if (r96 < r()) goto L351;
    L350:
        u(r96, r95);
        r94 = r94 + 1;
        goto L343
    L351:
        int r112 = ((Integer) r22.lastKey()).intValue();
    L352:
        if (r112 < r96) goto L350;
        n r113 = (n) r22.get(Integer.valueOf(r112));
        if (r113 == null) goto L356;
        u(r112 + 1, r113);
        r22.remove(Integer.valueOf(r112));
    L356:
        r112 = r112 - 1;
        goto L352
    L359:
        throw new IllegalArgumentException(a2.a.k("Invalid value index: ", r96));
    L361:
        throw new IllegalArgumentException("Failed to parse elements to add");
    L459:
        return r91;
    L363:
        if (r89 >= r90) goto L459;
        r91.q(p(r89));
        u(r89, null);
        r89 = r89 + 1;
        goto L363
    L329:
        if (r89 <= r()) goto L331;
        r89 = r();
        goto L331
    L458:
        return new e();
    L460:
        return z5.m(this, r29, r30, true);
    L110:
        r19 = "forEach";
        if (r28.equals(r19) == true) goto L114;
    L112:
        r13 = r17;
    L113:
        r14 = r18;
        goto L135
    L114:
        r23 = 5;
        goto L112
    L115:
        r19 = "forEach";
        if (r28.equals(r20) == false) goto L112;
        r23 = 4;
        goto L112
    L119:
        r19 = "forEach";
        if (r28.equals(r15) == false) goto L112;
        r13 = r17;
        r14 = r18;
        r23 = 3;
        goto L135
    L123:
        r13 = r17;
        r19 = "forEach";
        if (r28.equals(r13) == false) goto L113;
        r14 = r18;
        r23 = 2;
        goto L135
    L127:
        r13 = r17;
        r19 = "forEach";
        if (r28.equals("concat") == false) goto L113;
        r14 = r18;
        r23 = 1;
        goto L135
    L131:
        r13 = r17;
        r14 = r18;
        r19 = "forEach";
        if (r28.equals(r14) == false) goto L135;
        r23 = 0;
        goto L135
    L55:
        if (r28.equals("indexOf") == false) goto L53;
        r23 = 19;
        goto L53
    L59:
        if (r28.equals("reverse") == false) goto L53;
        r23 = 18;
        goto L53
    L63:
        if (r28.equals("reduceRight") == false) goto L53;
        r23 = 17;
        goto L53
    L67:
        if (r28.equals("slice") == false) goto L53;
        r23 = 16;
        goto L53
    L71:
        if (r28.equals("shift") == false) goto L53;
        r23 = 15;
        goto L53
    L75:
        if (r28.equals("every") == false) goto L53;
        r23 = 14;
        goto L53
    L79:
        if (r28.equals(r10) == false) goto L53;
        r23 = 13;
        goto L53
    L83:
        if (r28.equals(r8) == false) goto L53;
        r23 = 12;
        goto L53
    L87:
        if (r28.equals("push") == false) goto L53;
        r23 = 11;
        goto L53
    L91:
        if (r28.equals("join") == false) goto L53;
        r23 = 10;
        goto L53
    L95:
        if (r28.equals(r9) == false) goto L53;
        r23 = 9;
        goto L53
    L99:
        if (r28.equals(r16) == false) goto L53;
        r23 = 8;
        goto L53
    L103:
        if (r28.equals(r12) == false) goto L53;
        r23 = 7;
        goto L53
    L107:
        if (r28.equals(r11) == false) goto L53;
        r23 = 6;
        goto L53
    L5:
        if ("every".equals(r28) == true) goto L50;
        if ("filter".equals(r28) == true) goto L50;
        if ("forEach".equals(r28) == true) goto L50;
        if ("indexOf".equals(r28) == true) goto L50;
        if ("join".equals(r28) == true) goto L50;
        if ("lastIndexOf".equals(r28) == true) goto L50;
        if ("map".equals(r28) == true) goto L50;
        if ("pop".equals(r28) == true) goto L50;
        if ("push".equals(r28) == true) goto L50;
        if ("reduce".equals(r28) == true) goto L50;
        if ("reduceRight".equals(r28) == true) goto L50;
        if ("reverse".equals(r28) == true) goto L50;
        if ("shift".equals(r28) == true) goto L50;
        if ("slice".equals(r28) == true) goto L50;
        r8 = "some";
        if (r8.equals(r28) == true) goto L49;
        r10 = "sort";
        if (r10.equals(r28) == false) goto L37;
        r20 = "splice";
        r16 = "map";
    L47:
        r11 = "lastIndexOf";
        r12 = "unshift";
        r17 = "filter";
        r9 = "pop";
        goto L51
    L37:
        if ("splice".equals(r28) == true) goto L46;
        r18 = r18;
        if (r18.equals(r28) == true) goto L45;
        r12 = "unshift";
        if (r12.equals(r28) == false) goto L44;
    L42:
        r17 = "filter";
        r9 = "pop";
        r20 = "splice";
        r11 = "lastIndexOf";
        r15 = "reduce";
        r16 = "map";
        goto L51
    L44:
        return z5.n(this, new p(r28), r29, r30);
    L45:
        r12 = "unshift";
        goto L42
    L46:
        r16 = "map";
        r20 = "splice";
        goto L47
    }

    public final n p(int r8) {
        if (r8 >= r()) goto L12;
        if (v(r8) == false) goto L10;
        n r9 = (n) this.f2802s.get(Integer.valueOf(r8));
        if (r9 == null) goto L10;
        return r9;
    L10:
        return n.f3039c;
    L12:
        throw new IndexOutOfBoundsException("Attempting to get element outside of current array");
    }

    public final void q(n r8) {
        u(r(), r8);
    }

    public final int r() {
        TreeMap r8 = this.f2802s;
        if (r8.isEmpty() == false) goto L7;
        return 0;
    L7:
        return ((Integer) r8.lastKey()).intValue() + 1;
    }

    public final String s(String r8) {
        if (r8 != null) goto L4;
        r8 = "";
    L4:
        StringBuilder r9 = new StringBuilder();
        if (this.f2802s.isEmpty() == true) goto L17;
        int r10 = 0;
    L8:
        if (r10 >= r()) goto L15;
        n r11 = p(r10);
        r9.append(r8);
        if ((r11 instanceof t) == true) goto L14;
        if ((r11 instanceof l) == true) goto L14;
        r9.append(r11.f());
    L14:
        r10 = r10 + 1;
        goto L8
    L15:
        r9.delete(0, r8.length());
    L17:
        return r9.toString();
    }

    public final void t(int r8) {
        TreeMap r9 = this.f2802s;
        int r10 = ((Integer) r9.lastKey()).intValue();
        if (r8 > r10) goto L19;
        if (r8 < 0) goto L27;
        r9.remove(Integer.valueOf(r8));
        if (r8 != r10) goto L13;
        int r11 = r8 - 1;
        if (r9.containsKey(Integer.valueOf(r11)) == true) goto L25;
        if (r11 < 0) goto L26;
        r9.put(Integer.valueOf(r11), n.f3039c);
        return;
    L26:
        return;
    L25:
        return;
    L13:
        r8 = r8 + 1;
        if (r8 > ((Integer) r9.lastKey()).intValue()) goto L28;
        n r12 = (n) r9.get(Integer.valueOf(r8));
        if (r12 == null) goto L13;
        r9.put(Integer.valueOf(r8 - 1), r12);
        r9.remove(Integer.valueOf(r8));
        goto L13
    L28:
        return;
    L27:
        return;
    }

    public final String toString() {
        return s(",");
    }

    public final void u(int r8, n r9) {
        if (r8 > 32468) goto L14;
        if (r8 < 0) goto L12;
        TreeMap r10 = this.f2802s;
        Integer r11 = Integer.valueOf(r8);
        if (r9 != null) goto L9;
        r10.remove(r11);
        return;
    L9:
        r10.put(r11, r9);
        return;
    L12:
        throw new IndexOutOfBoundsException(a2.a.k("Out of bounds index: ", r8));
    L14:
        throw new IllegalStateException("Array too large");
    }

    public final boolean v(int r8) {
        if (r8 < 0) goto L8;
        TreeMap r9 = this.f2802s;
        if (r8 > ((Integer) r9.lastKey()).intValue()) goto L8;
        return r9.containsKey(Integer.valueOf(r8));
    L8:
        throw new IndexOutOfBoundsException(a2.a.k("Out of bounds index: ", r8));
    }

    public final Iterator w() {
        return this.f2802s.keySet().iterator();
    }

    public final ArrayList x() {
        ArrayList r8 = new ArrayList(r());
        int r9 = 0;
    L4:
        if (r9 >= r()) goto L6;
        r8.add(p(r9));
        r9 = r9 + 1;
        goto L4
    L6:
        return r8;
    }

    public e(List r8) {
        this();
        if (r8 == null) goto L8;
        int r9 = 0;
    L6:
        if (r9 >= r8.size()) goto L10;
        u(r9, (n) r8.get(r9));
        r9 = r9 + 1;
        goto L6
    L10:
        return;
    }

    public e(n... r8) {
        this(Arrays.asList(r8));
    }
}
