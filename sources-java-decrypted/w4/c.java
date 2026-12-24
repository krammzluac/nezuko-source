package w4;

import com.google.android.gms.internal.measurement.e9;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class c extends d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f9710g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h8 f9711h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.google.android.gms.internal.measurement.c6 f9712i;

    public c(h8 h8Var, String str, int i9, com.google.android.gms.internal.measurement.c6 c6Var, int i10) {
        this.f9710g = i10;
        this.f9711h = h8Var;
        this.f9736a = str;
        this.f9737b = i9;
        this.f9712i = c6Var;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x026e  */
    /* JADX WARN: Code duplicated, block: B:107:0x029a  */
    /* JADX WARN: Code duplicated, block: B:110:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:118:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:124:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:129:0x0301  */
    /* JADX WARN: Code duplicated, block: B:131:0x0307  */
    /* JADX WARN: Code duplicated, block: B:132:0x0316  */
    /* JADX WARN: Code duplicated, block: B:134:0x031c  */
    /* JADX WARN: Code duplicated, block: B:136:0x0324  */
    /* JADX WARN: Code duplicated, block: B:138:0x032e  */
    /* JADX WARN: Code duplicated, block: B:144:0x0341  */
    /* JADX WARN: Code duplicated, block: B:151:0x0393  */
    /* JADX WARN: Code duplicated, block: B:152:0x039c  */
    /* JADX WARN: Code duplicated, block: B:190:0x0330 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:193:0x0189 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x01a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:0x022f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:196:0x01c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:0x020e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:199:0x01b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:0x025c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x02b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x027d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x03a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:205:0x0162 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:0x03a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:0x0277 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x02fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:0x02be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x03a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:0x0162 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x037d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x0363 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x0349 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x03a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x0162 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:0x02b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:0x0237 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:220:0x0237 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:0x0237 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0166  */
    /* JADX WARN: Code duplicated, block: B:63:0x0179  */
    /* JADX WARN: Code duplicated, block: B:67:0x019d A[LOOP:1: B:61:0x0173->B:67:0x019d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:71:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:75:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:78:0x01e1 A[PHI: r9
      0x01e1: PHI (r9v13 java.lang.String) = (r9v12 java.lang.String), (r9v15 java.lang.String) binds: [B:83:0x01f4, B:76:0x01d6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:80:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:82:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:84:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:87:0x0205  */
    /* JADX WARN: Code duplicated, block: B:92:0x023d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0251  */
    public final boolean e(Long l9, Long l10, com.google.android.gms.internal.measurement.g3 g3Var, long j5, v vVar, boolean z) {
        HashSet hashSet;
        Iterator it;
        o.b bVar;
        Iterator it2;
        Iterator it3;
        Boolean bool;
        com.google.android.gms.internal.measurement.y1 y1Var;
        boolean z8;
        String strV;
        String strB;
        r4 r4Var;
        String str;
        Object orDefault;
        String strB2;
        String strF;
        r4 r4Var2;
        String str2;
        Boolean boolA;
        Boolean boolD;
        p4 p4VarE;
        String str3;
        com.google.android.gms.internal.measurement.b2 b2VarT;
        Boolean boolD2;
        com.google.android.gms.internal.measurement.k3 k3Var;
        String strG;
        Object objH;
        com.google.android.gms.internal.measurement.y1 y1Var2;
        String string;
        e9.a();
        h8 h8Var = this.f9711h;
        f fVarK = h8Var.k();
        h4 h4Var = y.f10326i0;
        String str4 = this.f9736a;
        boolean zA = fVarK.A(str4, h4Var);
        com.google.android.gms.internal.measurement.w1 w1Var = (com.google.android.gms.internal.measurement.w1) this.f9712i;
        long j9 = w1Var.C() ? vVar.f10227e : j5;
        boolean zW = h8Var.e().w(2);
        int i9 = this.f9737b;
        if (zW) {
            h8Var.e().f10090n.e("Evaluating filter. audience, filter, event", Integer.valueOf(i9), w1Var.E() ? Integer.valueOf(w1Var.v()) : null, h8Var.l().b(w1Var.y()));
            p4 p4VarE2 = h8Var.e();
            b8 b8VarP = h8Var.p();
            if (w1Var == null) {
                string = "null";
            } else {
                StringBuilder sbR = a2.a.r("\nevent_filter {\n");
                if (w1Var.E()) {
                    b8.S(sbR, 0, "filter_id", Integer.valueOf(w1Var.v()));
                }
                b8.S(sbR, 0, "event_name", b8VarP.l().b(w1Var.y()));
                String strD = b8.D(w1Var.A(), w1Var.B(), w1Var.C());
                if (!strD.isEmpty()) {
                    b8.S(sbR, 0, "filter_type", strD);
                }
                if (w1Var.D()) {
                    b8.R(sbR, 1, "event_count_filter", w1Var.x());
                }
                if (w1Var.r() > 0) {
                    sbR.append("  filters {\n");
                    Iterator it4 = w1Var.z().iterator();
                    while (it4.hasNext()) {
                        b8VarP.P(sbR, 2, (com.google.android.gms.internal.measurement.y1) it4.next());
                    }
                }
                b8.K(1, sbR);
                sbR.append("}\n}\n");
                string = sbR.toString();
            }
            p4VarE2.f10090n.c(string, "Filter definition");
        }
        if (!w1Var.E() || w1Var.v() > 256) {
            h8Var.e().f10085i.b(p4.u(str4), String.valueOf(w1Var.E() ? Integer.valueOf(w1Var.v()) : null), "Invalid event filter ID. appId, id");
            return false;
        }
        boolean z9 = w1Var.A() || w1Var.B() || w1Var.C();
        if (z && !z9) {
            h8Var.e().f10090n.b(Integer.valueOf(i9), w1Var.E() ? Integer.valueOf(w1Var.v()) : null, "Event filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID");
            return true;
        }
        String strF2 = g3Var.F();
        if (w1Var.D()) {
            Boolean boolA2 = d.a(j9, w1Var.x());
            if (boolA2 == null) {
                bool = null;
            } else if (boolA2.booleanValue()) {
                hashSet = new HashSet();
                it = w1Var.z().iterator();
                while (true) {
                    if (it.hasNext()) {
                        y1Var2 = (com.google.android.gms.internal.measurement.y1) it.next();
                        if (y1Var2.v().isEmpty()) {
                            p4 p4VarE3 = h8Var.e();
                            strB = h8Var.l().b(strF2);
                            r4Var = p4VarE3.f10085i;
                            str = "null or empty param name in filter. event";
                        } else {
                            hashSet.add(y1Var2.v());
                        }
                    } else {
                        bVar = new o.b();
                        it2 = g3Var.G().iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                k3Var = (com.google.android.gms.internal.measurement.k3) it2.next();
                                if (!hashSet.contains(k3Var.G())) {
                                    if (k3Var.L()) {
                                        strG = k3Var.G();
                                        if (k3Var.L()) {
                                            objH = Long.valueOf(k3Var.D());
                                        } else {
                                            objH = null;
                                        }
                                    } else if (k3Var.J()) {
                                        strG = k3Var.G();
                                        if (k3Var.J()) {
                                            objH = Double.valueOf(k3Var.r());
                                        } else {
                                            objH = null;
                                        }
                                    } else if (k3Var.N()) {
                                        strG = k3Var.G();
                                        objH = k3Var.H();
                                    } else {
                                        h8Var.e().f10085i.b(h8Var.l().b(strF2), h8Var.l().f(k3Var.G()), "Unknown value for param. event, param");
                                        bool = null;
                                    }
                                    bVar.put(strG, objH);
                                }
                            } else {
                                it3 = w1Var.z().iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        y1Var = (com.google.android.gms.internal.measurement.y1) it3.next();
                                        if (y1Var.x()) {
                                            z8 = false;
                                        } else {
                                            z8 = false;
                                        }
                                        strV = y1Var.v();
                                        if (strV.isEmpty()) {
                                            p4 p4VarE4 = h8Var.e();
                                            strB = h8Var.l().b(strF2);
                                            r4Var = p4VarE4.f10085i;
                                            str = "Event has empty param name. event";
                                        } else {
                                            bool = null;
                                            orDefault = bVar.getOrDefault(strV, null);
                                            if (orDefault instanceof Long) {
                                                if (y1Var.y()) {
                                                    boolA = d.a(((Long) orDefault).longValue(), y1Var.t());
                                                    if (boolA != null) {
                                                        if (boolA.booleanValue() == z8) {
                                                            bool = Boolean.FALSE;
                                                        }
                                                    }
                                                } else {
                                                    p4 p4VarE5 = h8Var.e();
                                                    strB2 = h8Var.l().b(strF2);
                                                    strF = h8Var.l().f(strV);
                                                    r4Var2 = p4VarE5.f10085i;
                                                    str2 = "No number filter for long param. event, param";
                                                    r4Var2.b(strB2, strF, str2);
                                                }
                                            } else if (orDefault instanceof Double) {
                                                if (y1Var.y()) {
                                                    double dDoubleValue = ((Double) orDefault).doubleValue();
                                                    boolD = d.d(new BigDecimal(dDoubleValue), y1Var.t(), Math.ulp(dDoubleValue));
                                                    if (boolD != null) {
                                                        if (boolD.booleanValue() == z8) {
                                                            bool = Boolean.FALSE;
                                                        }
                                                    }
                                                } else {
                                                    p4 p4VarE6 = h8Var.e();
                                                    strB2 = h8Var.l().b(strF2);
                                                    strF = h8Var.l().f(strV);
                                                    r4Var2 = p4VarE6.f10085i;
                                                    str2 = "No number filter for double param. event, param";
                                                    r4Var2.b(strB2, strF, str2);
                                                }
                                            } else if (orDefault instanceof String) {
                                                if (y1Var.A()) {
                                                    boolD2 = d.c((String) orDefault, y1Var.u(), h8Var.e());
                                                } else {
                                                    if (y1Var.y()) {
                                                        str3 = (String) orDefault;
                                                        if (b8.Y(str3)) {
                                                            b2VarT = y1Var.t();
                                                            if (b8.Y(str3)) {
                                                                boolD2 = d.d(new BigDecimal(str3), b2VarT, 0.0d);
                                                            } else {
                                                                boolD2 = null;
                                                            }
                                                        } else {
                                                            p4 p4VarE7 = h8Var.e();
                                                            strB2 = h8Var.l().b(strF2);
                                                            strF = h8Var.l().f(strV);
                                                            r4Var2 = p4VarE7.f10085i;
                                                            str2 = "Invalid param value for number filter. event, param";
                                                        }
                                                    } else {
                                                        p4 p4VarE8 = h8Var.e();
                                                        strB2 = h8Var.l().b(strF2);
                                                        strF = h8Var.l().f(strV);
                                                        r4Var2 = p4VarE8.f10085i;
                                                        str2 = "No filter for String param. event, param";
                                                    }
                                                    r4Var2.b(strB2, strF, str2);
                                                }
                                                if (boolD2 != null) {
                                                    if (boolD2.booleanValue() == z8) {
                                                        bool = Boolean.FALSE;
                                                    }
                                                }
                                            } else {
                                                p4VarE = h8Var.e();
                                                strB2 = h8Var.l().b(strF2);
                                                strF = h8Var.l().f(strV);
                                                if (orDefault == null) {
                                                    p4VarE.f10090n.b(strB2, strF, "Missing param for filter. event, param");
                                                    bool = Boolean.FALSE;
                                                } else {
                                                    r4Var2 = p4VarE.f10085i;
                                                    str2 = "Unknown param type. event, param";
                                                    r4Var2.b(strB2, strF, str2);
                                                }
                                            }
                                        }
                                    } else {
                                        bool = Boolean.TRUE;
                                    }
                                }
                            }
                        }
                    }
                    r4Var.c(strB, str);
                    bool = null;
                }
            } else {
                bool = Boolean.FALSE;
            }
        } else {
            hashSet = new HashSet();
            it = w1Var.z().iterator();
            while (true) {
                if (it.hasNext()) {
                    y1Var2 = (com.google.android.gms.internal.measurement.y1) it.next();
                    if (y1Var2.v().isEmpty()) {
                        p4 p4VarE9 = h8Var.e();
                        strB = h8Var.l().b(strF2);
                        r4Var = p4VarE9.f10085i;
                        str = "null or empty param name in filter. event";
                    } else {
                        hashSet.add(y1Var2.v());
                    }
                } else {
                    bVar = new o.b();
                    it2 = g3Var.G().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            k3Var = (com.google.android.gms.internal.measurement.k3) it2.next();
                            if (!hashSet.contains(k3Var.G())) {
                                if (k3Var.L()) {
                                    strG = k3Var.G();
                                    if (k3Var.L()) {
                                        objH = Long.valueOf(k3Var.D());
                                    } else {
                                        objH = null;
                                    }
                                } else if (k3Var.J()) {
                                    strG = k3Var.G();
                                    if (k3Var.J()) {
                                        objH = Double.valueOf(k3Var.r());
                                    } else {
                                        objH = null;
                                    }
                                } else if (k3Var.N()) {
                                    strG = k3Var.G();
                                    objH = k3Var.H();
                                } else {
                                    h8Var.e().f10085i.b(h8Var.l().b(strF2), h8Var.l().f(k3Var.G()), "Unknown value for param. event, param");
                                    bool = null;
                                }
                                bVar.put(strG, objH);
                            }
                        } else {
                            it3 = w1Var.z().iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    y1Var = (com.google.android.gms.internal.measurement.y1) it3.next();
                                    if (y1Var.x() || !y1Var.w()) {
                                        z8 = false;
                                    } else {
                                        z8 = true;
                                    }
                                    strV = y1Var.v();
                                    if (strV.isEmpty()) {
                                        p4 p4VarE10 = h8Var.e();
                                        strB = h8Var.l().b(strF2);
                                        r4Var = p4VarE10.f10085i;
                                        str = "Event has empty param name. event";
                                    } else {
                                        bool = null;
                                        orDefault = bVar.getOrDefault(strV, null);
                                        if (orDefault instanceof Long) {
                                            if (y1Var.y()) {
                                                p4 p4VarE11 = h8Var.e();
                                                strB2 = h8Var.l().b(strF2);
                                                strF = h8Var.l().f(strV);
                                                r4Var2 = p4VarE11.f10085i;
                                                str2 = "No number filter for long param. event, param";
                                                r4Var2.b(strB2, strF, str2);
                                            } else {
                                                boolA = d.a(((Long) orDefault).longValue(), y1Var.t());
                                                if (boolA != null) {
                                                    if (boolA.booleanValue() == z8) {
                                                        bool = Boolean.FALSE;
                                                    }
                                                }
                                            }
                                        } else if (orDefault instanceof Double) {
                                            if (y1Var.y()) {
                                                p4 p4VarE12 = h8Var.e();
                                                strB2 = h8Var.l().b(strF2);
                                                strF = h8Var.l().f(strV);
                                                r4Var2 = p4VarE12.f10085i;
                                                str2 = "No number filter for double param. event, param";
                                                r4Var2.b(strB2, strF, str2);
                                            } else {
                                                double dDoubleValue2 = ((Double) orDefault).doubleValue();
                                                try {
                                                    boolD = d.d(new BigDecimal(dDoubleValue2), y1Var.t(), Math.ulp(dDoubleValue2));
                                                } catch (NumberFormatException unused) {
                                                    boolD = null;
                                                }
                                                if (boolD != null) {
                                                    if (boolD.booleanValue() == z8) {
                                                        bool = Boolean.FALSE;
                                                    }
                                                }
                                            }
                                        } else if (orDefault instanceof String) {
                                            if (y1Var.A()) {
                                                boolD2 = d.c((String) orDefault, y1Var.u(), h8Var.e());
                                            } else {
                                                if (y1Var.y()) {
                                                    str3 = (String) orDefault;
                                                    if (b8.Y(str3)) {
                                                        b2VarT = y1Var.t();
                                                        if (b8.Y(str3)) {
                                                            boolD2 = null;
                                                        } else {
                                                            try {
                                                                boolD2 = d.d(new BigDecimal(str3), b2VarT, 0.0d);
                                                            } catch (NumberFormatException unused2) {
                                                                boolD2 = null;
                                                            }
                                                        }
                                                    } else {
                                                        p4 p4VarE13 = h8Var.e();
                                                        strB2 = h8Var.l().b(strF2);
                                                        strF = h8Var.l().f(strV);
                                                        r4Var2 = p4VarE13.f10085i;
                                                        str2 = "Invalid param value for number filter. event, param";
                                                    }
                                                } else {
                                                    p4 p4VarE14 = h8Var.e();
                                                    strB2 = h8Var.l().b(strF2);
                                                    strF = h8Var.l().f(strV);
                                                    r4Var2 = p4VarE14.f10085i;
                                                    str2 = "No filter for String param. event, param";
                                                }
                                                r4Var2.b(strB2, strF, str2);
                                            }
                                            if (boolD2 != null) {
                                                if (boolD2.booleanValue() == z8) {
                                                    bool = Boolean.FALSE;
                                                }
                                            }
                                        } else {
                                            p4VarE = h8Var.e();
                                            strB2 = h8Var.l().b(strF2);
                                            strF = h8Var.l().f(strV);
                                            if (orDefault == null) {
                                                p4VarE.f10090n.b(strB2, strF, "Missing param for filter. event, param");
                                                bool = Boolean.FALSE;
                                            } else {
                                                r4Var2 = p4VarE.f10085i;
                                                str2 = "Unknown param type. event, param";
                                                r4Var2.b(strB2, strF, str2);
                                            }
                                        }
                                    }
                                } else {
                                    bool = Boolean.TRUE;
                                }
                            }
                        }
                    }
                }
                r4Var.c(strB, str);
                bool = null;
            }
        }
        h8Var.e().f10090n.c(bool != null ? bool : "null", "Event filter result");
        if (bool == null) {
            return false;
        }
        Boolean bool2 = Boolean.TRUE;
        this.f9738c = bool2;
        if (!bool.booleanValue()) {
            return true;
        }
        this.f9739d = bool2;
        if (!z9 || !g3Var.J()) {
            return true;
        }
        Long lValueOf = Long.valueOf(g3Var.D());
        if (w1Var.B()) {
            if (zA && w1Var.D()) {
                lValueOf = l9;
            }
            this.f9741f = lValueOf;
            return true;
        }
        if (zA && w1Var.D()) {
            lValueOf = l10;
        }
        this.f9740e = lValueOf;
        return true;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final boolean f(Long l9, Long l10, com.google.android.gms.internal.measurement.w3 w3Var, boolean z) {
        String strG;
        r4 r4Var;
        String str;
        String strG2;
        r4 r4Var2;
        String str2;
        e9.a();
        h8 h8Var = this.f9711h;
        boolean zA = h8Var.k().A(this.f9736a, y.f10322g0);
        com.google.android.gms.internal.measurement.d2 d2Var = (com.google.android.gms.internal.measurement.d2) this.f9712i;
        boolean zW = d2Var.w();
        boolean zX = d2Var.x();
        boolean zY = d2Var.y();
        boolean z8 = zW || zX || zY;
        Boolean boolC = null;
        boolB = null;
        boolC = null;
        boolB = null;
        Boolean boolB = null;
        if (z && !z8) {
            h8Var.e().f10090n.b(Integer.valueOf(this.f9737b), d2Var.z() ? Integer.valueOf(d2Var.r()) : null, "Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID");
            return true;
        }
        com.google.android.gms.internal.measurement.y1 y1VarT = d2Var.t();
        boolean zW2 = y1VarT.w();
        if (!w3Var.I()) {
            try {
                if (!w3Var.G()) {
                    if (w3Var.K()) {
                        if (y1VarT.A()) {
                            boolC = d.c(w3Var.F(), y1VarT.u(), h8Var.e());
                        } else if (!y1VarT.y()) {
                            p4 p4VarE = h8Var.e();
                            strG = h8Var.l().g(w3Var.E());
                            r4Var = p4VarE.f10085i;
                            str = "No string or number filter defined. property";
                        } else if (b8.Y(w3Var.F())) {
                            String strF = w3Var.F();
                            com.google.android.gms.internal.measurement.b2 b2VarT = y1VarT.t();
                            if (b8.Y(strF)) {
                                boolC = d.d(new BigDecimal(strF), b2VarT, 0.0d);
                            }
                        } else {
                            h8Var.e().f10085i.b(h8Var.l().g(w3Var.E()), w3Var.F(), "Invalid user property value for Numeric number filter. property, value");
                        }
                        boolB = d.b(boolC, zW2);
                    } else {
                        p4 p4VarE2 = h8Var.e();
                        strG = h8Var.l().g(w3Var.E());
                        r4Var = p4VarE2.f10085i;
                        str = "User property has no value, property";
                    }
                    r4Var.c(strG, str);
                } else if (y1VarT.y()) {
                    double dR = w3Var.r();
                    boolC = d.d(new BigDecimal(dR), y1VarT.t(), Math.ulp(dR));
                } else {
                    p4 p4VarE3 = h8Var.e();
                    strG2 = h8Var.l().g(w3Var.E());
                    r4Var2 = p4VarE3.f10085i;
                    str2 = "No number filter for double property. property";
                    r4Var2.c(strG2, str2);
                }
            } catch (NumberFormatException unused) {
            }
            boolB = d.b(boolC, zW2);
        } else if (y1VarT.y()) {
            boolB = d.b(d.a(w3Var.A(), y1VarT.t()), zW2);
        } else {
            p4 p4VarE4 = h8Var.e();
            strG2 = h8Var.l().g(w3Var.E());
            r4Var2 = p4VarE4.f10085i;
            str2 = "No number filter for long property. property";
            r4Var2.c(strG2, str2);
        }
        h8Var.e().f10090n.c(boolB == null ? "null" : boolB, "Property filter result");
        if (boolB == null) {
            return false;
        }
        this.f9738c = Boolean.TRUE;
        if (zY && !boolB.booleanValue()) {
            return true;
        }
        if (!z || d2Var.w()) {
            this.f9739d = boolB;
        }
        if (boolB.booleanValue() && z8 && w3Var.J()) {
            long jC = w3Var.C();
            if (l9 != null) {
                jC = l9.longValue();
            }
            if (zA && d2Var.w() && !d2Var.x() && l10 != null) {
                jC = l10.longValue();
            }
            if (d2Var.x()) {
                this.f9741f = Long.valueOf(jC);
            } else {
                this.f9740e = Long.valueOf(jC);
            }
        }
        return true;
    }
}
