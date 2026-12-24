package w4;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f9736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Boolean f9738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Boolean f9739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Long f9740e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Long f9741f;

    public static Boolean a(long j5, com.google.android.gms.internal.measurement.b2 b2Var) {
        try {
            return d(new BigDecimal(j5), b2Var, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static Boolean b(Boolean bool, boolean z) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() != z);
    }

    public static Boolean c(String str, com.google.android.gms.internal.measurement.e2 e2Var, p4 p4Var) {
        List listW;
        boolean zStartsWith;
        q4.a.v(e2Var);
        if (str == null || !e2Var.A() || e2Var.s() == 1) {
            return null;
        }
        if (e2Var.s() == 7) {
            if (e2Var.r() == 0) {
                return null;
            }
        } else if (!e2Var.z()) {
            return null;
        }
        int iS = e2Var.s();
        boolean zX = e2Var.x();
        String strV = (zX || iS == 2 || iS == 7) ? e2Var.v() : e2Var.v().toUpperCase(Locale.ENGLISH);
        if (e2Var.r() == 0) {
            listW = null;
        } else {
            listW = e2Var.w();
            if (!zX) {
                ArrayList arrayList = new ArrayList(listW.size());
                Iterator it = listW.iterator();
                while (it.hasNext()) {
                    arrayList.add(((String) it.next()).toUpperCase(Locale.ENGLISH));
                }
                listW = Collections.unmodifiableList(arrayList);
            }
        }
        String str2 = iS == 2 ? strV : null;
        if (iS == 7) {
            if (listW == null || listW.isEmpty()) {
                return null;
            }
        } else if (strV == null) {
            return null;
        }
        if (!zX && iS != 2) {
            str = str.toUpperCase(Locale.ENGLISH);
        }
        switch (j8.f9932a[q.i.e(iS)]) {
            case 1:
                if (str2 == null) {
                    return null;
                }
                try {
                    return Boolean.valueOf(Pattern.compile(str2, zX ? 0 : 66).matcher(str).matches());
                } catch (PatternSyntaxException unused) {
                    p4Var.f10085i.c(str2, "Invalid regular expression in REGEXP audience filter. expression");
                    return null;
                }
            case 2:
                zStartsWith = str.startsWith(strV);
                break;
            case 3:
                zStartsWith = str.endsWith(strV);
                break;
            case 4:
                zStartsWith = str.contains(strV);
                break;
            case 5:
                zStartsWith = str.equals(strV);
                break;
            case 6:
                if (listW == null) {
                    return null;
                }
                zStartsWith = listW.contains(str);
                break;
            default:
                return null;
        }
        return Boolean.valueOf(zStartsWith);
    }

    public static Boolean d(BigDecimal bigDecimal, com.google.android.gms.internal.measurement.b2 b2Var, double d9) {
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4;
        q4.a.v(b2Var);
        if (b2Var.y()) {
            if (b2Var.r() != 1) {
                if (b2Var.r() == 5) {
                    if (!b2Var.C() || !b2Var.B()) {
                        return null;
                    }
                } else if (!b2Var.z()) {
                    return null;
                }
                int iR = b2Var.r();
                if (b2Var.r() == 5) {
                    if (b8.Y(b2Var.w()) && b8.Y(b2Var.v())) {
                        try {
                            BigDecimal bigDecimal5 = new BigDecimal(b2Var.w());
                            bigDecimal4 = new BigDecimal(b2Var.v());
                            bigDecimal3 = bigDecimal5;
                            bigDecimal2 = null;
                        } catch (NumberFormatException unused) {
                        }
                    }
                    return null;
                }
                if (!b8.Y(b2Var.u())) {
                    return null;
                }
                try {
                    bigDecimal2 = new BigDecimal(b2Var.u());
                    bigDecimal3 = null;
                    bigDecimal4 = null;
                } catch (NumberFormatException unused2) {
                }
                if (iR == 5) {
                    if (bigDecimal3 == null) {
                        return null;
                    }
                } else if (bigDecimal2 != null) {
                }
                int i9 = j8.f9933b[q.i.e(iR)];
                if (i9 != 1) {
                    if (i9 != 2) {
                        if (i9 != 3) {
                            if (i9 == 4 && bigDecimal3 != null) {
                                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal3) >= 0 && bigDecimal.compareTo(bigDecimal4) <= 0);
                            }
                            return null;
                        }
                        if (bigDecimal2 != null) {
                            if (d9 != 0.0d) {
                                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d9).multiply(new BigDecimal(2)))) > 0 && bigDecimal.compareTo(bigDecimal2.add(new BigDecimal(d9).multiply(new BigDecimal(2)))) < 0);
                            }
                            return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
                        }
                    } else if (bigDecimal2 != null) {
                        return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                    }
                } else if (bigDecimal2 != null) {
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
                }
            }
        }
        return null;
    }
}
