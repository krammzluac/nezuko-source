package w4;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class e5 extends s7 implements g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o.b f9783d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o.b f9784e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o.b f9785f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final o.b f9786g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o.b f9787h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final o.b f9788i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final h5 f9789j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final y3.z f9790k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final o.b f9791l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final o.b f9792m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final o.b f9793n;

    public e5(y7 y7Var) {
        super(y7Var);
        this.f9783d = new o.b();
        this.f9784e = new o.b();
        this.f9785f = new o.b();
        this.f9786g = new o.b();
        this.f9787h = new o.b();
        this.f9791l = new o.b();
        this.f9792m = new o.b();
        this.f9793n = new o.b();
        this.f9788i = new o.b();
        this.f9789j = new h5(this);
        this.f9790k = new y3.z(10, this);
    }

    public static o.b x(com.google.android.gms.internal.measurement.q2 q2Var) {
        o.b bVar = new o.b();
        for (com.google.android.gms.internal.measurement.t2 t2Var : q2Var.G()) {
            bVar.put(t2Var.s(), t2Var.t());
        }
        return bVar;
    }

    public static z5 z(int i9) {
        int[] iArr = i5.f9890b;
        if (i9 == 0) {
            throw null;
        }
        int i10 = iArr[i9 - 1];
        if (i10 == 1) {
            return z5.AD_STORAGE;
        }
        if (i10 == 2) {
            return z5.ANALYTICS_STORAGE;
        }
        if (i10 == 3) {
            return z5.AD_USER_DATA;
        }
        if (i10 != 4) {
            return null;
        }
        return z5.AD_PERSONALIZATION;
    }

    public final void A(String str, com.google.android.gms.internal.measurement.p2 p2Var) {
        HashSet hashSet = new HashSet();
        o.b bVar = new o.b();
        o.b bVar2 = new o.b();
        o.b bVar3 = new o.b();
        Iterator it = Collections.unmodifiableList(((com.google.android.gms.internal.measurement.q2) p2Var.f2757t).E()).iterator();
        while (it.hasNext()) {
            hashSet.add(((com.google.android.gms.internal.measurement.m2) it.next()).s());
        }
        for (int i9 = 0; i9 < ((com.google.android.gms.internal.measurement.q2) p2Var.f2757t).v(); i9++) {
            com.google.android.gms.internal.measurement.n2 n2Var = (com.google.android.gms.internal.measurement.n2) ((com.google.android.gms.internal.measurement.q2) p2Var.f2757t).s(i9).m();
            if (n2Var.f().isEmpty()) {
                e().f10085i.d("EventConfig contained null event name");
            } else {
                String strF = n2Var.f();
                String strR = i8.l.R(n2Var.f(), c6.f9723e, c6.f9725g);
                if (!TextUtils.isEmpty(strR)) {
                    n2Var.d();
                    com.google.android.gms.internal.measurement.o2.s((com.google.android.gms.internal.measurement.o2) n2Var.f2757t, strR);
                    p2Var.d();
                    com.google.android.gms.internal.measurement.q2.u((com.google.android.gms.internal.measurement.q2) p2Var.f2757t, i9, (com.google.android.gms.internal.measurement.o2) n2Var.b());
                }
                if (((com.google.android.gms.internal.measurement.o2) n2Var.f2757t).w() && ((com.google.android.gms.internal.measurement.o2) n2Var.f2757t).u()) {
                    bVar.put(strF, Boolean.TRUE);
                }
                if (((com.google.android.gms.internal.measurement.o2) n2Var.f2757t).x() && ((com.google.android.gms.internal.measurement.o2) n2Var.f2757t).v()) {
                    bVar2.put(n2Var.f(), Boolean.TRUE);
                }
                if (((com.google.android.gms.internal.measurement.o2) n2Var.f2757t).y()) {
                    if (((com.google.android.gms.internal.measurement.o2) n2Var.f2757t).r() < 2 || ((com.google.android.gms.internal.measurement.o2) n2Var.f2757t).r() > 65535) {
                        p4 p4VarE = e();
                        p4VarE.f10085i.b(n2Var.f(), Integer.valueOf(((com.google.android.gms.internal.measurement.o2) n2Var.f2757t).r()), "Invalid sampling rate. Event name, sample rate");
                    } else {
                        bVar3.put(n2Var.f(), Integer.valueOf(((com.google.android.gms.internal.measurement.o2) n2Var.f2757t).r()));
                    }
                }
            }
        }
        this.f9784e.put(str, hashSet);
        this.f9785f.put(str, bVar);
        this.f9786g.put(str, bVar2);
        this.f9788i.put(str, bVar3);
    }

    public final void B(String str, com.google.android.gms.internal.measurement.q2 q2Var) {
        if (q2Var.r() == 0) {
            h5 h5Var = this.f9789j;
            if (str == null) {
                h5Var.getClass();
                throw new NullPointerException("key == null");
            }
            synchronized (h5Var) {
                try {
                    if (h5Var.f6782a.remove(str) != null) {
                        h5Var.f6783b--;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        e().f10090n.c(Integer.valueOf(q2Var.r()), "EES programs found");
        int i9 = 0;
        com.google.android.gms.internal.measurement.c4 c4Var = (com.google.android.gms.internal.measurement.c4) q2Var.F().get(0);
        try {
            com.google.android.gms.internal.measurement.w wVar = new com.google.android.gms.internal.measurement.w();
            ((b1.s) wVar.f3190a.f4736d).f2229a.put("internal.remoteConfig", new f5(this, str, i9));
            int i10 = 2;
            ((b1.s) wVar.f3190a.f4736d).f2229a.put("internal.appMetadata", new f5(this, str, i10));
            ((b1.s) wVar.f3190a.f4736d).f2229a.put("internal.logger", new com.google.android.gms.internal.measurement.a(i10, this));
            wVar.a(c4Var);
            this.f9789j.c(str, wVar);
            e().f10090n.b(str, Integer.valueOf(c4Var.r().r()), "EES program loaded for appId, activities");
            Iterator it = c4Var.r().u().iterator();
            while (it.hasNext()) {
                e().f10090n.c(((com.google.android.gms.internal.measurement.b4) it.next()).s(), "EES program activity");
            }
        } catch (com.google.android.gms.internal.measurement.j0 unused) {
            e().f10082f.c(str, "Failed to load EES program. appId");
        }
    }

    /* JADX WARN: Code duplicated, block: B:73:0x02f0  */
    public final void C(String str, byte[] bArr, String str2, String str3) {
        com.google.android.gms.internal.measurement.p2 p2Var;
        byte[] bArrC;
        boolean z;
        String str4;
        r4 r4Var;
        String str5;
        q4 q4VarU;
        Integer numValueOf;
        boolean z8;
        s();
        o();
        q4.a.r(str);
        com.google.android.gms.internal.measurement.p2 p2Var2 = (com.google.android.gms.internal.measurement.p2) w(str, bArr).m();
        A(str, p2Var2);
        B(str, (com.google.android.gms.internal.measurement.q2) p2Var2.b());
        com.google.android.gms.internal.measurement.q2 q2Var = (com.google.android.gms.internal.measurement.q2) p2Var2.b();
        o.b bVar = this.f9787h;
        bVar.put(str, q2Var);
        this.f9791l.put(str, ((com.google.android.gms.internal.measurement.q2) p2Var2.f2757t).C());
        this.f9792m.put(str, str2);
        this.f9793n.put(str, str3);
        this.f9783d.put(str, x((com.google.android.gms.internal.measurement.q2) p2Var2.b()));
        l lVarQ = q();
        ArrayList<com.google.android.gms.internal.measurement.u1> arrayList = new ArrayList(Collections.unmodifiableList(((com.google.android.gms.internal.measurement.q2) p2Var2.f2757t).D()));
        String str6 = "app_id=? and audience_id=?";
        int i9 = 0;
        while (i9 < arrayList.size()) {
            com.google.android.gms.internal.measurement.t1 t1Var = (com.google.android.gms.internal.measurement.t1) ((com.google.android.gms.internal.measurement.u1) arrayList.get(i9)).m();
            if (((com.google.android.gms.internal.measurement.u1) t1Var.f2757t).v() != 0) {
                int i10 = 0;
                while (i10 < ((com.google.android.gms.internal.measurement.u1) t1Var.f2757t).v()) {
                    com.google.android.gms.internal.measurement.v1 v1Var = (com.google.android.gms.internal.measurement.v1) ((com.google.android.gms.internal.measurement.u1) t1Var.f2757t).s(i10).m();
                    com.google.android.gms.internal.measurement.v1 v1Var2 = (com.google.android.gms.internal.measurement.v1) ((com.google.android.gms.internal.measurement.a6) v1Var.clone());
                    o.b bVar2 = bVar;
                    String strR = i8.l.R(((com.google.android.gms.internal.measurement.w1) v1Var.f2757t).y(), c6.f9723e, c6.f9725g);
                    if (strR != null) {
                        v1Var2.d();
                        com.google.android.gms.internal.measurement.w1.u((com.google.android.gms.internal.measurement.w1) v1Var2.f2757t, strR);
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    int i11 = 0;
                    while (i11 < ((com.google.android.gms.internal.measurement.w1) v1Var.f2757t).r()) {
                        com.google.android.gms.internal.measurement.y1 y1VarS = ((com.google.android.gms.internal.measurement.w1) v1Var.f2757t).s(i11);
                        com.google.android.gms.internal.measurement.v1 v1Var3 = v1Var;
                        com.google.android.gms.internal.measurement.p2 p2Var3 = p2Var2;
                        String str7 = str6;
                        String strR2 = i8.l.R(y1VarS.v(), c6.f9719a, c6.f9720b);
                        if (strR2 != null) {
                            com.google.android.gms.internal.measurement.x1 x1Var = (com.google.android.gms.internal.measurement.x1) y1VarS.m();
                            x1Var.d();
                            com.google.android.gms.internal.measurement.y1.r((com.google.android.gms.internal.measurement.y1) x1Var.f2757t, strR2);
                            com.google.android.gms.internal.measurement.y1 y1Var = (com.google.android.gms.internal.measurement.y1) x1Var.b();
                            v1Var2.d();
                            com.google.android.gms.internal.measurement.w1.t((com.google.android.gms.internal.measurement.w1) v1Var2.f2757t, i11, y1Var);
                            z8 = true;
                        }
                        i11++;
                        v1Var = v1Var3;
                        p2Var2 = p2Var3;
                        str6 = str7;
                    }
                    com.google.android.gms.internal.measurement.p2 p2Var4 = p2Var2;
                    String str8 = str6;
                    if (z8) {
                        t1Var.d();
                        com.google.android.gms.internal.measurement.u1.t((com.google.android.gms.internal.measurement.u1) t1Var.f2757t, i10, (com.google.android.gms.internal.measurement.w1) v1Var2.b());
                        arrayList.set(i9, (com.google.android.gms.internal.measurement.u1) t1Var.b());
                    }
                    i10++;
                    bVar = bVar2;
                    p2Var2 = p2Var4;
                    str6 = str8;
                }
            }
            com.google.android.gms.internal.measurement.p2 p2Var5 = p2Var2;
            o.b bVar3 = bVar;
            String str9 = str6;
            if (((com.google.android.gms.internal.measurement.u1) t1Var.f2757t).x() != 0) {
                for (int i12 = 0; i12 < ((com.google.android.gms.internal.measurement.u1) t1Var.f2757t).x(); i12++) {
                    com.google.android.gms.internal.measurement.d2 d2VarW = ((com.google.android.gms.internal.measurement.u1) t1Var.f2757t).w(i12);
                    String strR3 = i8.l.R(d2VarW.v(), c6.f9727i, c6.f9728j);
                    if (strR3 != null) {
                        com.google.android.gms.internal.measurement.c2 c2Var = (com.google.android.gms.internal.measurement.c2) d2VarW.m();
                        c2Var.d();
                        com.google.android.gms.internal.measurement.d2.s((com.google.android.gms.internal.measurement.d2) c2Var.f2757t, strR3);
                        t1Var.d();
                        com.google.android.gms.internal.measurement.u1.u((com.google.android.gms.internal.measurement.u1) t1Var.f2757t, i12, (com.google.android.gms.internal.measurement.d2) c2Var.b());
                        arrayList.set(i9, (com.google.android.gms.internal.measurement.u1) t1Var.b());
                    }
                }
            }
            i9++;
            bVar = bVar3;
            p2Var2 = p2Var5;
            str6 = str9;
        }
        com.google.android.gms.internal.measurement.p2 p2Var6 = p2Var2;
        o.b bVar4 = bVar;
        String str10 = str6;
        lVarQ.s();
        lVarQ.o();
        q4.a.r(str);
        SQLiteDatabase sQLiteDatabaseV = lVarQ.v();
        sQLiteDatabaseV.beginTransaction();
        try {
            lVarQ.s();
            lVarQ.o();
            q4.a.r(str);
            SQLiteDatabase sQLiteDatabaseV2 = lVarQ.v();
            sQLiteDatabaseV2.delete("property_filters", "app_id=?", new String[]{str});
            sQLiteDatabaseV2.delete("event_filters", "app_id=?", new String[]{str});
            for (com.google.android.gms.internal.measurement.u1 u1Var : arrayList) {
                lVarQ.s();
                lVarQ.o();
                q4.a.r(str);
                q4.a.v(u1Var);
                if (u1Var.A()) {
                    int iR = u1Var.r();
                    Iterator it = u1Var.y().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            Iterator it2 = u1Var.z().iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    Iterator it3 = u1Var.y().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            if (!lVarQ.R(str, iR, (com.google.android.gms.internal.measurement.w1) it3.next())) {
                                                z = false;
                                                break;
                                            }
                                        } else {
                                            z = true;
                                            break;
                                        }
                                    }
                                    if (z) {
                                        Iterator it4 = u1Var.z().iterator();
                                        while (true) {
                                            if (it4.hasNext()) {
                                                if (!lVarQ.S(str, iR, (com.google.android.gms.internal.measurement.d2) it4.next())) {
                                                }
                                            } else if (z) {
                                                str4 = str10;
                                            }
                                            lVarQ.s();
                                            lVarQ.o();
                                            q4.a.r(str);
                                            SQLiteDatabase sQLiteDatabaseV3 = lVarQ.v();
                                            str4 = str10;
                                            sQLiteDatabaseV3.delete("property_filters", str4, new String[]{str, String.valueOf(iR)});
                                            sQLiteDatabaseV3.delete("event_filters", str4, new String[]{str, String.valueOf(iR)});
                                        }
                                    } else if (z) {
                                        lVarQ.s();
                                        lVarQ.o();
                                        q4.a.r(str);
                                        SQLiteDatabase sQLiteDatabaseV4 = lVarQ.v();
                                        str4 = str10;
                                        sQLiteDatabaseV4.delete("property_filters", str4, new String[]{str, String.valueOf(iR)});
                                        sQLiteDatabaseV4.delete("event_filters", str4, new String[]{str, String.valueOf(iR)});
                                    } else {
                                        str4 = str10;
                                    }
                                    str10 = str4;
                                    break;
                                }
                                if (!((com.google.android.gms.internal.measurement.d2) it2.next()).z()) {
                                    r4Var = lVarQ.e().f10085i;
                                    str5 = "Property filter with no ID. Audience definition ignored. appId, audienceId";
                                    q4VarU = p4.u(str);
                                    numValueOf = Integer.valueOf(iR);
                                }
                            }
                        } else if (!((com.google.android.gms.internal.measurement.w1) it.next()).E()) {
                            r4Var = lVarQ.e().f10085i;
                            str5 = "Event filter with no ID. Audience definition ignored. appId, audienceId";
                            q4VarU = p4.u(str);
                            numValueOf = Integer.valueOf(iR);
                        }
                        r4Var.b(q4VarU, numValueOf, str5);
                        break;
                    }
                }
                lVarQ.e().f10085i.c(p4.u(str), "Audience with no ID. appId");
            }
            ArrayList arrayList2 = new ArrayList();
            for (com.google.android.gms.internal.measurement.u1 u1Var2 : arrayList) {
                arrayList2.add(u1Var2.A() ? Integer.valueOf(u1Var2.r()) : null);
            }
            lVarQ.Z(str, arrayList2);
            sQLiteDatabaseV.setTransactionSuccessful();
            sQLiteDatabaseV.endTransaction();
            try {
                p2Var6.d();
                p2Var = p2Var6;
                try {
                    com.google.android.gms.internal.measurement.q2.t((com.google.android.gms.internal.measurement.q2) p2Var.f2757t);
                    bArrC = ((com.google.android.gms.internal.measurement.q2) p2Var.b()).c();
                } catch (RuntimeException e9) {
                    e = e9;
                    e().f10085i.b(p4.u(str), e, "Unable to serialize reduced-size config. Storing full config instead. appId");
                    bArrC = bArr;
                }
            } catch (RuntimeException e10) {
                e = e10;
                p2Var = p2Var6;
            }
            l lVarQ2 = q();
            q4.a.r(str);
            lVarQ2.o();
            lVarQ2.s();
            ContentValues contentValues = new ContentValues();
            contentValues.put("remote_config", bArrC);
            contentValues.put("config_last_modified_time", str2);
            contentValues.put("e_tag", str3);
            try {
                if (lVarQ2.v().update("apps", contentValues, "app_id = ?", new String[]{str}) == 0) {
                    lVarQ2.e().f10082f.c(p4.u(str), "Failed to update remote config (got 0). appId");
                }
            } catch (SQLiteException e11) {
                lVarQ2.e().f10082f.b(p4.u(str), e11, "Error storing remote config. appId");
            }
            bVar4.put(str, (com.google.android.gms.internal.measurement.q2) p2Var.b());
        } catch (Throwable th) {
            sQLiteDatabaseV.endTransaction();
            throw th;
        }
    }

    public final int D(String str, String str2) throws Throwable {
        Integer num;
        o();
        N(str);
        Map map = (Map) this.f9788i.getOrDefault(str, null);
        if (map == null || (num = (Integer) map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    public final com.google.android.gms.internal.measurement.l2 E(String str) throws Throwable {
        o();
        N(str);
        com.google.android.gms.internal.measurement.q2 q2VarG = G(str);
        if (q2VarG == null || !q2VarG.I()) {
            return null;
        }
        return q2VarG.x();
    }

    public final z5 F(String str) throws Throwable {
        z5 z5Var = z5.AD_USER_DATA;
        o();
        N(str);
        com.google.android.gms.internal.measurement.l2 l2VarE = E(str);
        if (l2VarE == null) {
            return null;
        }
        for (com.google.android.gms.internal.measurement.j2 j2Var : l2VarE.v()) {
            if (z5Var == z(j2Var.t())) {
                return z(j2Var.s());
            }
        }
        return null;
    }

    public final com.google.android.gms.internal.measurement.q2 G(String str) {
        s();
        o();
        q4.a.r(str);
        N(str);
        return (com.google.android.gms.internal.measurement.q2) this.f9787h.getOrDefault(str, null);
    }

    public final boolean H(String str, String str2) throws Throwable {
        Boolean bool;
        o();
        N(str);
        if ("ecommerce_purchase".equals(str2) || "purchase".equals(str2) || "refund".equals(str2)) {
            return true;
        }
        Map map = (Map) this.f9786g.getOrDefault(str, null);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final boolean I(String str, z5 z5Var) throws Throwable {
        o();
        N(str);
        com.google.android.gms.internal.measurement.l2 l2VarE = E(str);
        if (l2VarE == null) {
            return false;
        }
        for (com.google.android.gms.internal.measurement.i2 i2Var : l2VarE.u()) {
            if (z5Var == z(i2Var.t())) {
                if (i2Var.s() == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean J(String str, String str2) throws Throwable {
        Boolean bool;
        o();
        N(str);
        if ("1".equals(c(str, "measurement.upload.blacklist_internal")) && g8.u0(str2)) {
            return true;
        }
        if ("1".equals(c(str, "measurement.upload.blacklist_public")) && g8.w0(str2)) {
            return true;
        }
        Map map = (Map) this.f9785f.getOrDefault(str, null);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final String K(String str) throws Throwable {
        o();
        N(str);
        return (String) this.f9791l.getOrDefault(str, null);
    }

    public final boolean L(String str) throws Throwable {
        o();
        N(str);
        o.b bVar = this.f9784e;
        return bVar.getOrDefault(str, null) != null && ((Set) bVar.getOrDefault(str, null)).contains("app_instance_id");
    }

    public final boolean M(String str) throws Throwable {
        o();
        N(str);
        o.b bVar = this.f9784e;
        if (bVar.getOrDefault(str, null) != null) {
            return ((Set) bVar.getOrDefault(str, null)).contains("os_version") || ((Set) bVar.getOrDefault(str, null)).contains("device_info");
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0079 A[PHI: r3
      0x0079: PHI (r3v3 android.database.Cursor) = (r3v2 android.database.Cursor), (r3v6 android.database.Cursor) binds: [B:27:0x009c, B:18:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x0119  */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0072: MOVE (r1 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:115), block:B:15:0x0072 */
    public final void N(String str) throws Throwable {
        Cursor cursorQuery;
        Cursor cursor;
        d.e eVar;
        s();
        o();
        q4.a.r(str);
        o.b bVar = this.f9787h;
        Cursor cursor2 = null;
        if (bVar.getOrDefault(str, null) == null) {
            l lVarQ = q();
            q4.a.r(str);
            lVarQ.o();
            lVarQ.s();
            try {
                try {
                    cursorQuery = lVarQ.v().query("apps", new String[]{"remote_config", "config_last_modified_time", "e_tag"}, "app_id=?", new String[]{str}, null, null, null);
                    try {
                        if (cursorQuery.moveToFirst()) {
                            byte[] blob = cursorQuery.getBlob(0);
                            String string = cursorQuery.getString(1);
                            String string2 = cursorQuery.getString(2);
                            if (cursorQuery.moveToNext()) {
                                lVarQ.e().f10082f.c(p4.u(str), "Got multiple records for app config, expected one. appId");
                            }
                            if (blob == null) {
                                cursorQuery.close();
                                eVar = null;
                            } else {
                                eVar = new d.e((Object) blob, (Object) string, (Comparable) string2, 13);
                                cursorQuery.close();
                            }
                        } else {
                            cursorQuery.close();
                            eVar = null;
                        }
                    } catch (SQLiteException e9) {
                        e = e9;
                        lVarQ.e().f10082f.b(p4.u(str), e, "Error querying remote config. appId");
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor2 = cursor;
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e10) {
                e = e10;
                cursorQuery = null;
            } catch (Throwable th2) {
                th = th2;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
            o.b bVar2 = this.f9793n;
            o.b bVar3 = this.f9792m;
            o.b bVar4 = this.f9791l;
            o.b bVar5 = this.f9783d;
            if (eVar != null) {
                com.google.android.gms.internal.measurement.p2 p2Var = (com.google.android.gms.internal.measurement.p2) w(str, (byte[]) eVar.f3639t).m();
                A(str, p2Var);
                bVar5.put(str, x((com.google.android.gms.internal.measurement.q2) p2Var.b()));
                bVar.put(str, (com.google.android.gms.internal.measurement.q2) p2Var.b());
                B(str, (com.google.android.gms.internal.measurement.q2) p2Var.b());
                bVar4.put(str, ((com.google.android.gms.internal.measurement.q2) p2Var.f2757t).C());
                bVar3.put(str, (String) eVar.f3640u);
                bVar2.put(str, (String) eVar.f3641v);
                return;
            }
            bVar5.put(str, null);
            this.f9785f.put(str, null);
            this.f9784e.put(str, null);
            this.f9786g.put(str, null);
            bVar.put(str, null);
            bVar4.put(str, null);
            bVar3.put(str, null);
            bVar2.put(str, null);
            this.f9788i.put(str, null);
        }
    }

    @Override // w4.g
    public final String c(String str, String str2) throws Throwable {
        o();
        N(str);
        Map map = (Map) this.f9783d.getOrDefault(str, null);
        if (map != null) {
            return (String) map.get(str2);
        }
        return null;
    }

    @Override // w4.s7
    public final boolean u() {
        return false;
    }

    public final long v(String str) throws Throwable {
        String strC = c(str, "measurement.account.time_zone_offset_minutes");
        if (TextUtils.isEmpty(strC)) {
            return 0L;
        }
        try {
            return Long.parseLong(strC);
        } catch (NumberFormatException e9) {
            p4 p4VarE = e();
            p4VarE.f10085i.b(p4.u(str), e9, "Unable to parse timezone offset. appId");
            return 0L;
        }
    }

    public final com.google.android.gms.internal.measurement.q2 w(String str, byte[] bArr) {
        if (bArr == null) {
            return com.google.android.gms.internal.measurement.q2.z();
        }
        try {
            com.google.android.gms.internal.measurement.q2 q2Var = (com.google.android.gms.internal.measurement.q2) ((com.google.android.gms.internal.measurement.p2) b8.B(com.google.android.gms.internal.measurement.q2.y(), bArr)).b();
            e().f10090n.b(q2Var.L() ? Long.valueOf(q2Var.w()) : null, q2Var.J() ? q2Var.B() : null, "Parsed config. version, gmp_app_id");
            return q2Var;
        } catch (com.google.android.gms.internal.measurement.j6 e9) {
            e = e9;
            e().f10085i.b(p4.u(str), e, "Unable to merge remote config. appId");
            return com.google.android.gms.internal.measurement.q2.z();
        } catch (RuntimeException e10) {
            e = e10;
            e().f10085i.b(p4.u(str), e, "Unable to merge remote config. appId");
            return com.google.android.gms.internal.measurement.q2.z();
        }
    }

    public final y5 y(String str, z5 z5Var) throws Throwable {
        o();
        N(str);
        com.google.android.gms.internal.measurement.l2 l2VarE = E(str);
        y5 y5Var = y5.f10369s;
        if (l2VarE == null) {
            return y5Var;
        }
        for (com.google.android.gms.internal.measurement.i2 i2Var : l2VarE.w()) {
            if (z(i2Var.t()) == z5Var) {
                int i9 = i5.f9891c[q.i.e(i2Var.s())];
                if (i9 != 1) {
                    return i9 != 2 ? y5Var : y5.f10372v;
                }
                return y5.f10371u;
            }
        }
        return y5Var;
    }
}
