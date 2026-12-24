package w4;

import android.os.Bundle;
import java.util.EnumMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class a6 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a6 f9685c = new a6(null, null, 100);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnumMap f9686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9687b;

    public a6(Boolean bool, Boolean bool2, int i9) {
        EnumMap enumMap = new EnumMap(z5.class);
        this.f9686a = enumMap;
        z5 z5Var = z5.AD_STORAGE;
        y5 y5Var = y5.f10371u;
        y5 y5Var2 = y5.f10372v;
        y5 y5Var3 = y5.f10369s;
        enumMap.put(z5Var, bool == null ? y5Var3 : bool.booleanValue() ? y5Var2 : y5Var);
        z5 z5Var2 = z5.ANALYTICS_STORAGE;
        if (bool2 == null) {
            y5Var = y5Var3;
        } else if (bool2.booleanValue()) {
            y5Var = y5Var2;
        }
        enumMap.put(z5Var2, y5Var);
        this.f9687b = i9;
    }

    public static char a(y5 y5Var) {
        if (y5Var == null) {
            return '-';
        }
        int iOrdinal = y5Var.ordinal();
        if (iOrdinal == 1) {
            return '+';
        }
        if (iOrdinal != 2) {
            return iOrdinal != 3 ? '-' : '1';
        }
        return '0';
    }

    public static String b(int i9) {
        if (i9 == -30) {
            return "TCF";
        }
        if (i9 == -20) {
            return "API";
        }
        if (i9 == -10) {
            return "MANIFEST";
        }
        if (i9 == 0) {
            return "1P_API";
        }
        if (i9 == 30) {
            return "1P_INIT";
        }
        if (i9 != 90) {
            return i9 != 100 ? "OTHER" : "UNKNOWN";
        }
        return "REMOTE_CONFIG";
    }

    public static y5 c(char c9) {
        if (c9 == '+') {
            return y5.f10370t;
        }
        if (c9 != '0') {
            return c9 != '1' ? y5.f10369s : y5.f10372v;
        }
        return y5.f10371u;
    }

    public static y5 d(String str) {
        y5 y5Var = y5.f10369s;
        if (str == null) {
            return y5Var;
        }
        if (str.equals("granted")) {
            return y5.f10372v;
        }
        return str.equals("denied") ? y5.f10371u : y5Var;
    }

    public static a6 e(int i9, Bundle bundle) {
        if (bundle == null) {
            return new a6(null, null, i9);
        }
        EnumMap enumMap = new EnumMap(z5.class);
        for (z5 z5Var : b6.STORAGE.f9705s) {
            enumMap.put(z5Var, d(bundle.getString(z5Var.f10421s)));
        }
        return new a6(enumMap, i9);
    }

    public static a6 f(int i9, String str) {
        EnumMap enumMap = new EnumMap(z5.class);
        if (str == null) {
            str = "";
        }
        b6 b6Var = b6.STORAGE;
        int i10 = 0;
        while (true) {
            z5[] z5VarArr = b6Var.f9705s;
            if (i10 >= z5VarArr.length) {
                return new a6(enumMap, i9);
            }
            int i11 = i10 + 2;
            enumMap.put(z5VarArr[i10], i11 < str.length() ? c(str.charAt(i11)) : y5.f10369s);
            i10++;
        }
    }

    public static boolean h(int i9, int i10) {
        if (i9 == -20 && i10 == -30) {
            return true;
        }
        return (i9 == -30 && i10 == -20) || i9 == i10 || i9 < i10;
    }

    public static a6 j(String str) {
        return f(100, str);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a6)) {
            return false;
        }
        a6 a6Var = (a6) obj;
        for (z5 z5Var : b6.STORAGE.f9705s) {
            if (this.f9686a.get(z5Var) != a6Var.f9686a.get(z5Var)) {
                return false;
            }
        }
        return this.f9687b == a6Var.f9687b;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    public final a6 g(a6 a6Var) {
        EnumMap enumMap = new EnumMap(z5.class);
        for (z5 z5Var : b6.STORAGE.f9705s) {
            y5 y5Var = (y5) this.f9686a.get(z5Var);
            y5 y5Var2 = (y5) a6Var.f9686a.get(z5Var);
            if (y5Var == null) {
                y5Var = y5Var2;
            } else if (y5Var2 != null) {
                y5 y5Var3 = y5.f10369s;
                if (y5Var == y5Var3) {
                    y5Var = y5Var2;
                } else if (y5Var2 != y5Var3) {
                    y5 y5Var4 = y5.f10370t;
                    if (y5Var == y5Var4) {
                        y5Var = y5Var2;
                    } else if (y5Var2 != y5Var4) {
                        y5 y5Var5 = y5.f10371u;
                        y5Var = (y5Var == y5Var5 || y5Var2 == y5Var5) ? y5Var5 : y5.f10372v;
                    }
                }
            }
            if (y5Var != null) {
                enumMap.put(z5Var, y5Var);
            }
        }
        return new a6(enumMap, 100);
    }

    public final int hashCode() {
        int iHashCode = this.f9687b * 17;
        Iterator it = this.f9686a.values().iterator();
        while (it.hasNext()) {
            iHashCode = (iHashCode * 31) + ((y5) it.next()).hashCode();
        }
        return iHashCode;
    }

    public final boolean i(z5 z5Var) {
        return ((y5) this.f9686a.get(z5Var)) != y5.f10371u;
    }

    public final a6 k(a6 a6Var) {
        EnumMap enumMap = new EnumMap(z5.class);
        for (z5 z5Var : b6.STORAGE.f9705s) {
            y5 y5Var = (y5) this.f9686a.get(z5Var);
            if (y5Var == y5.f10369s) {
                y5Var = (y5) a6Var.f9686a.get(z5Var);
            }
            if (y5Var != null) {
                enumMap.put(z5Var, y5Var);
            }
        }
        return new a6(enumMap, this.f9687b);
    }

    public final boolean l(a6 a6Var, z5... z5VarArr) {
        for (z5 z5Var : z5VarArr) {
            y5 y5Var = (y5) this.f9686a.get(z5Var);
            y5 y5Var2 = (y5) a6Var.f9686a.get(z5Var);
            y5 y5Var3 = y5.f10371u;
            if (y5Var == y5Var3 && y5Var2 != y5Var3) {
                return true;
            }
        }
        return false;
    }

    public final Boolean m() {
        y5 y5Var = (y5) this.f9686a.get(z5.AD_STORAGE);
        if (y5Var == null) {
            return null;
        }
        int iOrdinal = y5Var.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return Boolean.FALSE;
            }
            if (iOrdinal != 3) {
                return null;
            }
        }
        return Boolean.TRUE;
    }

    public final Boolean n() {
        y5 y5Var = (y5) this.f9686a.get(z5.ANALYTICS_STORAGE);
        if (y5Var == null) {
            return null;
        }
        int iOrdinal = y5Var.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return Boolean.FALSE;
            }
            if (iOrdinal != 3) {
                return null;
            }
        }
        return Boolean.TRUE;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0030  */
    public final String o() {
        int iOrdinal;
        StringBuilder sb = new StringBuilder("G1");
        for (z5 z5Var : b6.STORAGE.f9705s) {
            y5 y5Var = (y5) this.f9686a.get(z5Var);
            char c9 = '-';
            if (y5Var != null && (iOrdinal = y5Var.ordinal()) != 0) {
                if (iOrdinal == 1) {
                    c9 = '1';
                } else if (iOrdinal == 2) {
                    c9 = '0';
                } else if (iOrdinal == 3) {
                    c9 = '1';
                }
            }
            sb.append(c9);
        }
        return sb.toString();
    }

    public final String p() {
        StringBuilder sb = new StringBuilder("G1");
        for (z5 z5Var : b6.STORAGE.f9705s) {
            sb.append(a((y5) this.f9686a.get(z5Var)));
        }
        return sb.toString();
    }

    public final boolean q() {
        return i(z5.AD_STORAGE);
    }

    public final boolean r() {
        return i(z5.ANALYTICS_STORAGE);
    }

    public final boolean s() {
        Iterator it = this.f9686a.values().iterator();
        while (it.hasNext()) {
            if (((y5) it.next()) != y5.f10369s) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        int iOrdinal;
        String str;
        StringBuilder sb = new StringBuilder("source=");
        sb.append(b(this.f9687b));
        for (z5 z5Var : b6.STORAGE.f9705s) {
            sb.append(",");
            sb.append(z5Var.f10421s);
            sb.append("=");
            y5 y5Var = (y5) this.f9686a.get(z5Var);
            if (y5Var == null || (iOrdinal = y5Var.ordinal()) == 0) {
                sb.append("uninitialized");
            } else {
                if (iOrdinal == 1) {
                    str = "default";
                } else if (iOrdinal == 2) {
                    str = "denied";
                } else if (iOrdinal == 3) {
                    str = "granted";
                }
                sb.append(str);
            }
        }
        return sb.toString();
    }

    public a6(EnumMap enumMap, int i9) {
        EnumMap enumMap2 = new EnumMap(z5.class);
        this.f9686a = enumMap2;
        enumMap2.putAll(enumMap);
        this.f9687b = i9;
    }
}
