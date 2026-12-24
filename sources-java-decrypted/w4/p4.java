package w4;

import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.internal.measurement.i9;
import com.google.android.gms.internal.measurement.j9;

/* JADX INFO: loaded from: classes.dex */
public final class p4 extends w5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public char f10079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f10080d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f10081e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final r4 f10082f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final r4 f10083g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final r4 f10084h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final r4 f10085i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final r4 f10086j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final r4 f10087k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final r4 f10088l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final r4 f10089m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final r4 f10090n;

    public p4(o5 o5Var) {
        super(o5Var);
        this.f10079c = (char) 0;
        this.f10080d = -1L;
        this.f10082f = new r4(this, 6, false, false);
        this.f10083g = new r4(this, 6, true, false);
        this.f10084h = new r4(this, 6, false, true);
        this.f10085i = new r4(this, 5, false, false);
        this.f10086j = new r4(this, 5, true, false);
        this.f10087k = new r4(this, 5, false, true);
        this.f10088l = new r4(this, 4, false, false);
        this.f10089m = new r4(this, 3, false, false);
        this.f10090n = new r4(this, 2, false, false);
    }

    public static String s(Object obj, boolean z) {
        String className;
        if (obj == null) {
            return "";
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Long) {
            if (!z) {
                return String.valueOf(obj);
            }
            Long l9 = (Long) obj;
            long jAbs = Math.abs(l9.longValue());
            String strValueOf = String.valueOf(obj);
            if (jAbs < 100) {
                return strValueOf;
            }
            String str = strValueOf.charAt(0) == '-' ? "-" : "";
            String strValueOf2 = String.valueOf(Math.abs(l9.longValue()));
            return str + Math.round(Math.pow(10.0d, strValueOf2.length() - 1)) + "..." + str + Math.round(Math.pow(10.0d, strValueOf2.length()) - 1.0d);
        }
        if (obj instanceof Boolean) {
            return String.valueOf(obj);
        }
        if (!(obj instanceof Throwable)) {
            if (obj instanceof q4) {
                return ((q4) obj).f10109a;
            }
            return z ? "-" : String.valueOf(obj);
        }
        Throwable th = (Throwable) obj;
        StringBuilder sb = new StringBuilder(z ? th.getClass().getName() : th.toString());
        String strX = x(o5.class.getCanonicalName());
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null && x(className).equals(strX)) {
                sb.append(": ");
                sb.append(stackTraceElement);
                break;
            }
        }
        return sb.toString();
    }

    public static String t(boolean z, String str, Object obj, Object obj2, Object obj3) {
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String strS = s(obj, z);
        String strS2 = s(obj2, z);
        String strS3 = s(obj3, z);
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            str2 = ": ";
        }
        String str3 = ", ";
        if (!TextUtils.isEmpty(strS)) {
            sb.append(str2);
            sb.append(strS);
            str2 = ", ";
        }
        if (TextUtils.isEmpty(strS2)) {
            str3 = str2;
        } else {
            sb.append(str2);
            sb.append(strS2);
        }
        if (!TextUtils.isEmpty(strS3)) {
            sb.append(str3);
            sb.append(strS3);
        }
        return sb.toString();
    }

    public static q4 u(String str) {
        if (str == null) {
            return null;
        }
        return new q4(str);
    }

    public static String x(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf != -1) {
            return str.substring(0, iLastIndexOf);
        }
        ((i9) j9.f2969t.get()).getClass();
        return ((Boolean) y.A0.a(null)).booleanValue() ? "" : str;
    }

    public final r4 A() {
        return this.f10090n;
    }

    public final r4 B() {
        return this.f10085i;
    }

    public final r4 C() {
        return this.f10087k;
    }

    public final String D() {
        long jAbs;
        Pair pair;
        if (m().f10283f == null) {
            return null;
        }
        z4 z4Var = m().f10283f;
        x4 x4Var = (x4) z4Var.f10415e;
        x4Var.o();
        x4Var.o();
        long j5 = ((x4) z4Var.f10415e).x().getLong((String) z4Var.f10412b, 0L);
        if (j5 == 0) {
            z4Var.c();
            jAbs = 0;
        } else {
            ((p4.b) x4Var.g()).getClass();
            jAbs = Math.abs(j5 - System.currentTimeMillis());
        }
        long j9 = z4Var.f10411a;
        if (jAbs < j9) {
            pair = null;
        } else if (jAbs > (j9 << 1)) {
            z4Var.c();
            pair = null;
        } else {
            String string = x4Var.x().getString((String) z4Var.f10414d, null);
            long j10 = x4Var.x().getLong((String) z4Var.f10413c, 0L);
            z4Var.c();
            pair = (string == null || j10 <= 0) ? x4.A : new Pair(string, Long.valueOf(j10));
        }
        if (pair == null || pair == x4.A) {
            return null;
        }
        return String.valueOf(pair.second) + ":" + ((String) pair.first);
    }

    public final String E() {
        String str;
        synchronized (this) {
            try {
                if (this.f10081e == null) {
                    Object obj = this.f7062a;
                    this.f10081e = ((o5) obj).f10044d != null ? ((o5) obj).f10044d : "FA";
                }
                q4.a.v(this.f10081e);
                str = this.f10081e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    @Override // w4.w5
    public final boolean r() {
        return false;
    }

    public final void v(int i9, boolean z, boolean z8, String str, Object obj, Object obj2, Object obj3) {
        if (!z && w(i9)) {
            Log.println(i9, E(), t(false, str, obj, obj2, obj3));
        }
        if (z8 || i9 < 5) {
            return;
        }
        q4.a.v(str);
        j5 j5Var = ((o5) this.f7062a).f10050j;
        if (j5Var == null) {
            Log.println(6, E(), "Scheduler not set. Not logging error/warn");
        } else {
            if (!j5Var.f10264b) {
                Log.println(6, E(), "Scheduler not initialized. Not logging error/warn");
                return;
            }
            if (i9 < 0) {
                i9 = 0;
            }
            j5Var.x(new androidx.fragment.app.z0(this, i9 >= 9 ? 8 : i9, str, obj, obj2, obj3, 1));
        }
    }

    public final boolean w(int i9) {
        return Log.isLoggable(E(), i9);
    }

    public final r4 y() {
        return this.f10089m;
    }

    public final r4 z() {
        return this.f10082f;
    }
}
