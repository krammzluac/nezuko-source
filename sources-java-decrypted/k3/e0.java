package k3;

import android.os.Bundle;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends k0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f5968m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e0(int i9) {
        super(true);
        this.f5968m = i9;
    }

    @Override // k3.k0
    public final Object a(String str, Bundle bundle) {
        switch (this.f5968m) {
            case 0:
                return (boolean[]) bundle.get(str);
            case 1:
                return (Boolean) bundle.get(str);
            case 2:
                return (float[]) bundle.get(str);
            case 3:
                Object obj = bundle.get(str);
                if (obj != null) {
                    return Float.valueOf(((Float) obj).floatValue());
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
            case 4:
                return (int[]) bundle.get(str);
            case 5:
                return e(str, bundle);
            case 6:
                return (long[]) bundle.get(str);
            case 7:
                Object obj2 = bundle.get(str);
                if (obj2 != null) {
                    return Long.valueOf(((Long) obj2).longValue());
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
            case NezukoMenu.$stable /* 8 */:
                return e(str, bundle);
            case 9:
                return (String[]) bundle.get(str);
            default:
                return (String) bundle.get(str);
        }
    }

    @Override // k3.k0
    public final String b() {
        switch (this.f5968m) {
            case 0:
                return "boolean[]";
            case 1:
                return "boolean";
            case 2:
                return "float[]";
            case 3:
                return "float";
            case 4:
                return "integer[]";
            case 5:
                return "integer";
            case 6:
                return "long[]";
            case 7:
                return "long";
            case NezukoMenu.$stable /* 8 */:
                return "reference";
            case 9:
                return "string[]";
            default:
                return "string";
        }
    }

    @Override // k3.k0
    public final Object c(String str) {
        String strSubstring;
        long j5;
        boolean z = true;
        switch (this.f5968m) {
            case 0:
                v4.d.m(str, "value");
                throw new UnsupportedOperationException("Arrays don't support default values.");
            case 1:
                v4.d.m(str, "value");
                if (!v4.d.c(str, "true")) {
                    if (!v4.d.c(str, "false")) {
                        throw new IllegalArgumentException("A boolean NavType only accepts \"true\" or \"false\" values.");
                    }
                    z = false;
                }
                return Boolean.valueOf(z);
            case 2:
                v4.d.m(str, "value");
                throw new UnsupportedOperationException("Arrays don't support default values.");
            case 3:
                v4.d.m(str, "value");
                return Float.valueOf(Float.parseFloat(str));
            case 4:
                v4.d.m(str, "value");
                throw new UnsupportedOperationException("Arrays don't support default values.");
            case 5:
                return f(str);
            case 6:
                v4.d.m(str, "value");
                throw new UnsupportedOperationException("Arrays don't support default values.");
            case 7:
                v4.d.m(str, "value");
                if (str.endsWith("L")) {
                    strSubstring = str.substring(0, str.length() - 1);
                    v4.d.l(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                } else {
                    strSubstring = str;
                }
                if (r7.i.U0(str, "0x", false)) {
                    String strSubstring2 = strSubstring.substring(2);
                    v4.d.l(strSubstring2, "this as java.lang.String).substring(startIndex)");
                    v4.d.q(16);
                    j5 = Long.parseLong(strSubstring2, 16);
                } else {
                    j5 = Long.parseLong(strSubstring);
                }
                return Long.valueOf(j5);
            case NezukoMenu.$stable /* 8 */:
                return f(str);
            case 9:
                v4.d.m(str, "value");
                throw new UnsupportedOperationException("Arrays don't support default values.");
            default:
                v4.d.m(str, "value");
                return str;
        }
    }

    @Override // k3.k0
    public final void d(Bundle bundle, String str, Object obj) {
        int i9 = this.f5968m;
        switch (i9) {
            case 0:
                v4.d.m(str, "key");
                bundle.putBooleanArray(str, (boolean[]) obj);
                break;
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                v4.d.m(str, "key");
                bundle.putBoolean(str, zBooleanValue);
                break;
            case 2:
                v4.d.m(str, "key");
                bundle.putFloatArray(str, (float[]) obj);
                break;
            case 3:
                float fFloatValue = ((Number) obj).floatValue();
                v4.d.m(str, "key");
                bundle.putFloat(str, fFloatValue);
                break;
            case 4:
                v4.d.m(str, "key");
                bundle.putIntArray(str, (int[]) obj);
                break;
            case 5:
                int iIntValue = ((Number) obj).intValue();
                switch (i9) {
                    case 5:
                        v4.d.m(str, "key");
                        bundle.putInt(str, iIntValue);
                        break;
                    default:
                        v4.d.m(str, "key");
                        bundle.putInt(str, iIntValue);
                        break;
                }
                break;
            case 6:
                v4.d.m(str, "key");
                bundle.putLongArray(str, (long[]) obj);
                break;
            case 7:
                long jLongValue = ((Number) obj).longValue();
                v4.d.m(str, "key");
                bundle.putLong(str, jLongValue);
                break;
            case NezukoMenu.$stable /* 8 */:
                int iIntValue2 = ((Number) obj).intValue();
                switch (i9) {
                    case 5:
                        v4.d.m(str, "key");
                        bundle.putInt(str, iIntValue2);
                        break;
                    default:
                        v4.d.m(str, "key");
                        bundle.putInt(str, iIntValue2);
                        break;
                }
                break;
            case 9:
                v4.d.m(str, "key");
                bundle.putStringArray(str, (String[]) obj);
                break;
            default:
                v4.d.m(str, "key");
                bundle.putString(str, (String) obj);
                break;
        }
    }

    public final Integer e(String str, Bundle bundle) {
        switch (this.f5968m) {
            case 5:
                Object obj = bundle.get(str);
                if (obj != null) {
                    return Integer.valueOf(((Integer) obj).intValue());
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            default:
                Object obj2 = bundle.get(str);
                if (obj2 != null) {
                    return Integer.valueOf(((Integer) obj2).intValue());
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
        }
    }

    public final Integer f(String str) {
        int i9;
        int i10;
        switch (this.f5968m) {
            case 5:
                v4.d.m(str, "value");
                if (r7.i.U0(str, "0x", false)) {
                    String strSubstring = str.substring(2);
                    v4.d.l(strSubstring, "this as java.lang.String).substring(startIndex)");
                    v4.d.q(16);
                    i9 = Integer.parseInt(strSubstring, 16);
                } else {
                    i9 = Integer.parseInt(str);
                }
                return Integer.valueOf(i9);
            default:
                v4.d.m(str, "value");
                if (r7.i.U0(str, "0x", false)) {
                    String strSubstring2 = str.substring(2);
                    v4.d.l(strSubstring2, "this as java.lang.String).substring(startIndex)");
                    v4.d.q(16);
                    i10 = Integer.parseInt(strSubstring2, 16);
                } else {
                    i10 = Integer.parseInt(str);
                }
                return Integer.valueOf(i10);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e0(int i9, int i10) {
        super(false);
        this.f5968m = i9;
    }
}
