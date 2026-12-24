package w4;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class m4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicReference f10000b = new AtomicReference();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicReference f10001c = new AtomicReference();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicReference f10002d = new AtomicReference();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p5 f10003a;

    public m4(p5 p5Var) {
        this.f10003a = p5Var;
    }

    public static String c(String str, String[] strArr, String[] strArr2, AtomicReference atomicReference) {
        String str2;
        q4.a.v(atomicReference);
        q4.a.o(strArr.length == strArr2.length);
        for (int i9 = 0; i9 < strArr.length; i9++) {
            if (Objects.equals(str, strArr[i9])) {
                synchronized (atomicReference) {
                    try {
                        String[] strArr3 = (String[]) atomicReference.get();
                        if (strArr3 == null) {
                            strArr3 = new String[strArr2.length];
                            atomicReference.set(strArr3);
                        }
                        if (strArr3[i9] == null) {
                            strArr3[i9] = strArr2[i9] + "(" + strArr[i9] + ")";
                        }
                        str2 = strArr3[i9];
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str2;
            }
        }
        return str;
    }

    public final String a(Bundle bundle) {
        String strE;
        if (bundle == null) {
            return null;
        }
        if (!this.f10003a.b()) {
            return bundle.toString();
        }
        StringBuilder sbR = a2.a.r("Bundle[{");
        for (String str : bundle.keySet()) {
            if (sbR.length() != 8) {
                sbR.append(", ");
            }
            sbR.append(f(str));
            sbR.append("=");
            Object obj = bundle.get(str);
            if (obj instanceof Bundle) {
                strE = e(new Object[]{obj});
            } else if (obj instanceof Object[]) {
                strE = e((Object[]) obj);
            } else {
                strE = obj instanceof ArrayList ? e(((ArrayList) obj).toArray()) : String.valueOf(obj);
            }
            sbR.append(strE);
        }
        sbR.append("}]");
        return sbR.toString();
    }

    public final String b(String str) {
        if (str == null) {
            return null;
        }
        return !this.f10003a.b() ? str : c(str, c6.f9725g, c6.f9723e, f10000b);
    }

    public final String d(w wVar) {
        String string;
        p5 p5Var = this.f10003a;
        if (!p5Var.b()) {
            return wVar.toString();
        }
        StringBuilder sb = new StringBuilder("origin=");
        sb.append(wVar.f10255u);
        sb.append(",name=");
        sb.append(b(wVar.f10253s));
        sb.append(",params=");
        u uVar = wVar.f10254t;
        if (uVar == null) {
            string = null;
        } else {
            string = !p5Var.b() ? uVar.f10204s.toString() : a(uVar.d());
        }
        sb.append(string);
        return sb.toString();
    }

    public final String e(Object[] objArr) {
        if (objArr == null) {
            return "[]";
        }
        StringBuilder sbR = a2.a.r("[");
        for (Object obj : objArr) {
            String strA = obj instanceof Bundle ? a((Bundle) obj) : String.valueOf(obj);
            if (strA != null) {
                if (sbR.length() != 1) {
                    sbR.append(", ");
                }
                sbR.append(strA);
            }
        }
        sbR.append("]");
        return sbR.toString();
    }

    public final String f(String str) {
        if (str == null) {
            return null;
        }
        return !this.f10003a.b() ? str : c(str, c6.f9720b, c6.f9719a, f10001c);
    }

    public final String g(String str) {
        if (str == null) {
            return null;
        }
        if (this.f10003a.b()) {
            return str.startsWith("_exp_") ? a2.a.o("experiment_id(", str, ")") : c(str, c6.f9728j, c6.f9727i, f10002d);
        }
        return str;
    }
}
