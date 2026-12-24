package w4;

import android.os.Bundle;
import java.util.EnumMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final q f10100f = new q((Boolean) null, 100, (Boolean) null, (String) null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Boolean f10103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f10104d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final EnumMap f10105e;

    public q(Boolean bool, int i9, Boolean bool2, String str) {
        EnumMap enumMap = new EnumMap(z5.class);
        this.f10105e = enumMap;
        enumMap.put(z5.AD_USER_DATA, bool == null ? y5.f10369s : bool.booleanValue() ? y5.f10372v : y5.f10371u);
        this.f10101a = i9;
        this.f10102b = e();
        this.f10103c = bool2;
        this.f10104d = str;
    }

    public static Boolean a(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        int i9 = p.f10074a[a6.d(bundle.getString("ad_personalization")).ordinal()];
        if (i9 == 3) {
            return Boolean.FALSE;
        }
        if (i9 != 4) {
            return null;
        }
        return Boolean.TRUE;
    }

    public static q b(int i9, Bundle bundle) {
        if (bundle == null) {
            return new q((Boolean) null, i9, (Boolean) null, (String) null);
        }
        EnumMap enumMap = new EnumMap(z5.class);
        for (z5 z5Var : b6.DMA.f9705s) {
            enumMap.put(z5Var, a6.d(bundle.getString(z5Var.f10421s)));
        }
        return new q(enumMap, i9, bundle.containsKey("is_dma_region") ? Boolean.valueOf(bundle.getString("is_dma_region")) : null, bundle.getString("cps_display_str"));
    }

    public static q c(String str) {
        if (str == null || str.length() <= 0) {
            return f10100f;
        }
        String[] strArrSplit = str.split(":");
        int i9 = Integer.parseInt(strArrSplit[0]);
        EnumMap enumMap = new EnumMap(z5.class);
        z5[] z5VarArr = b6.DMA.f9705s;
        int length = z5VarArr.length;
        int i10 = 1;
        int i11 = 0;
        while (i11 < length) {
            enumMap.put(z5VarArr[i11], a6.c(strArrSplit[i10].charAt(0)));
            i11++;
            i10++;
        }
        return new q(enumMap, i9, (Boolean) null, (String) null);
    }

    public final y5 d() {
        y5 y5Var = (y5) this.f10105e.get(z5.AD_USER_DATA);
        return y5Var == null ? y5.f10369s : y5Var;
    }

    public final String e() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f10101a);
        for (z5 z5Var : b6.DMA.f9705s) {
            sb.append(":");
            sb.append(a6.a((y5) this.f10105e.get(z5Var)));
        }
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        if (this.f10102b.equalsIgnoreCase(qVar.f10102b) && Objects.equals(this.f10103c, qVar.f10103c)) {
            return Objects.equals(this.f10104d, qVar.f10104d);
        }
        return false;
    }

    public final int hashCode() {
        int i9;
        Boolean bool = this.f10103c;
        if (bool == null) {
            i9 = 3;
        } else {
            i9 = bool == Boolean.TRUE ? 7 : 13;
        }
        String str = this.f10104d;
        return ((str == null ? 17 : str.hashCode()) * 137) + (i9 * 29) + this.f10102b.hashCode();
    }

    public final String toString() {
        int i9;
        String str;
        StringBuilder sb = new StringBuilder("source=");
        sb.append(a6.b(this.f10101a));
        for (z5 z5Var : b6.DMA.f9705s) {
            sb.append(",");
            sb.append(z5Var.f10421s);
            sb.append("=");
            y5 y5Var = (y5) this.f10105e.get(z5Var);
            if (y5Var == null || (i9 = p.f10074a[y5Var.ordinal()]) == 1) {
                sb.append("uninitialized");
            } else {
                if (i9 == 2) {
                    str = "default";
                } else if (i9 == 3) {
                    str = "denied";
                } else if (i9 == 4) {
                    str = "granted";
                }
                sb.append(str);
            }
        }
        Boolean bool = this.f10103c;
        if (bool != null) {
            sb.append(",isDmaRegion=");
            sb.append(bool);
        }
        String str2 = this.f10104d;
        if (str2 != null) {
            sb.append(",cpsDisplayStr=");
            sb.append(str2);
        }
        return sb.toString();
    }

    public q(EnumMap enumMap, int i9, Boolean bool, String str) {
        EnumMap enumMap2 = new EnumMap(z5.class);
        this.f10105e = enumMap2;
        enumMap2.putAll(enumMap);
        this.f10101a = i9;
        this.f10102b = e();
        this.f10103c = bool;
        this.f10104d = str;
    }
}
