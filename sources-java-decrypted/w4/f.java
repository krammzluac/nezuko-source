package w4;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.u9;
import com.google.android.gms.internal.measurement.v9;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public final class f extends p2.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Boolean f9819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f9820c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g f9821d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Boolean f9822e;

    public static long C() {
        return ((Long) y.E.a(null)).longValue();
    }

    public final boolean A(String str, h4 h4Var) {
        if (str == null) {
            return ((Boolean) h4Var.a(null)).booleanValue();
        }
        String strC = this.f9821d.c(str, h4Var.f9860a);
        return TextUtils.isEmpty(strC) ? ((Boolean) h4Var.a(null)).booleanValue() : ((Boolean) h4Var.a(Boolean.valueOf("1".equals(strC)))).booleanValue();
    }

    public final boolean B(String str) {
        return "1".equals(this.f9821d.c(str, "measurement.event_sampling_enabled"));
    }

    public final boolean D() {
        Boolean boolZ = z("google_analytics_automatic_screen_reporting_enabled");
        return boolZ == null || boolZ.booleanValue();
    }

    public final boolean E() {
        if (this.f9819b == null) {
            Boolean boolZ = z("app_measurement_lite");
            this.f9819b = boolZ;
            if (boolZ == null) {
                this.f9819b = Boolean.FALSE;
            }
        }
        return this.f9819b.booleanValue() || !((o5) this.f7062a).f10045e;
    }

    public final Bundle F() {
        try {
            if (b().getPackageManager() == null) {
                e().f10082f.d("Failed to load metadata: PackageManager is null");
                return null;
            }
            h.a aVarA = q4.b.a(b());
            ApplicationInfo applicationInfo = aVarA.f4718a.getPackageManager().getApplicationInfo(b().getPackageName(), 128);
            if (applicationInfo != null) {
                return applicationInfo.metaData;
            }
            e().f10082f.d("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e9) {
            e().f10082f.c(e9, "Failed to load metadata: Package name not found");
            return null;
        }
    }

    public final double p(String str, h4 h4Var) {
        if (str == null) {
            return ((Double) h4Var.a(null)).doubleValue();
        }
        String strC = this.f9821d.c(str, h4Var.f9860a);
        if (TextUtils.isEmpty(strC)) {
            return ((Double) h4Var.a(null)).doubleValue();
        }
        try {
            return ((Double) h4Var.a(Double.valueOf(Double.parseDouble(strC)))).doubleValue();
        } catch (NumberFormatException unused) {
            return ((Double) h4Var.a(null)).doubleValue();
        }
    }

    public final int q(String str, boolean z) {
        ((u9) v9.f3187t.get()).getClass();
        if (!k().A(null, y.T0)) {
            return 100;
        }
        if (z) {
            return Math.max(Math.min(t(str, y.S), 500), 100);
        }
        return 500;
    }

    public final String r(String str) {
        p4 p4VarE;
        String str2;
        try {
            String str3 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, "");
            q4.a.v(str3);
            return str3;
        } catch (ClassNotFoundException e9) {
            e = e9;
            p4VarE = e();
            str2 = "Could not find SystemProperties class";
            p4VarE.f10082f.c(e, str2);
            return "";
        } catch (IllegalAccessException e10) {
            e = e10;
            p4VarE = e();
            str2 = "Could not access SystemProperties.get()";
            p4VarE.f10082f.c(e, str2);
            return "";
        } catch (NoSuchMethodException e11) {
            e = e11;
            p4VarE = e();
            str2 = "Could not find SystemProperties.get() method";
            p4VarE.f10082f.c(e, str2);
            return "";
        } catch (InvocationTargetException e12) {
            e = e12;
            p4VarE = e();
            str2 = "SystemProperties.get() threw an exception";
            p4VarE.f10082f.c(e, str2);
            return "";
        }
    }

    public final boolean s(h4 h4Var) {
        return A(null, h4Var);
    }

    public final int t(String str, h4 h4Var) {
        if (str == null) {
            return ((Integer) h4Var.a(null)).intValue();
        }
        String strC = this.f9821d.c(str, h4Var.f9860a);
        if (TextUtils.isEmpty(strC)) {
            return ((Integer) h4Var.a(null)).intValue();
        }
        try {
            return ((Integer) h4Var.a(Integer.valueOf(Integer.parseInt(strC)))).intValue();
        } catch (NumberFormatException unused) {
            return ((Integer) h4Var.a(null)).intValue();
        }
    }

    public final int u(String str) {
        return t(str, y.f10339p);
    }

    public final long v(String str, h4 h4Var) {
        if (str == null) {
            return ((Long) h4Var.a(null)).longValue();
        }
        String strC = this.f9821d.c(str, h4Var.f9860a);
        if (TextUtils.isEmpty(strC)) {
            return ((Long) h4Var.a(null)).longValue();
        }
        try {
            return ((Long) h4Var.a(Long.valueOf(Long.parseLong(strC)))).longValue();
        } catch (NumberFormatException unused) {
            return ((Long) h4Var.a(null)).longValue();
        }
    }

    public final String w(String str, h4 h4Var) {
        return str == null ? (String) h4Var.a(null) : (String) h4Var.a(this.f9821d.c(str, h4Var.f9860a));
    }

    public final y5 x(String str) {
        Object obj;
        q4.a.r(str);
        Bundle bundleF = F();
        if (bundleF == null) {
            e().f10082f.d("Failed to load metadata: Metadata bundle is null");
            obj = null;
        } else {
            obj = bundleF.get(str);
        }
        y5 y5Var = y5.f10369s;
        if (obj == null) {
            return y5Var;
        }
        if (Boolean.TRUE.equals(obj)) {
            return y5.f10372v;
        }
        if (Boolean.FALSE.equals(obj)) {
            return y5.f10371u;
        }
        if ("default".equals(obj)) {
            return y5.f10370t;
        }
        e().f10085i.c(str, "Invalid manifest metadata for");
        return y5Var;
    }

    public final boolean y(String str, h4 h4Var) {
        return A(str, h4Var);
    }

    public final Boolean z(String str) {
        q4.a.r(str);
        Bundle bundleF = F();
        if (bundleF == null) {
            e().f10082f.d("Failed to load metadata: Metadata bundle is null");
            return null;
        }
        if (bundleF.containsKey(str)) {
            return Boolean.valueOf(bundleF.getBoolean(str));
        }
        return null;
    }
}
