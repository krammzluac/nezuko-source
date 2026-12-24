package v1;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.graphics.Path;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Selection;
import android.text.method.TransformationMethod;
import android.util.TypedValue;
import android.view.inputmethod.InputConnection;
import androidx.emoji2.text.b0;
import androidx.lifecycle.m0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import k3.e0;
import k3.k0;
import k3.o0;
import k3.w;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class s implements r3.d, e4.b, s4.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static s f9122s;

    public static int a(int i9) {
        if (i9 < 8191) {
            return 13;
        }
        if (i9 < 32767) {
            return 15;
        }
        if (i9 < 65535) {
            return 16;
        }
        if (i9 < 262143) {
            return 18;
        }
        throw new IllegalArgumentException(a2.a.l("Can't represent a size of ", i9, " in Constraints"));
    }

    public static k0 b(TypedValue typedValue, k0 k0Var, e0 e0Var, String str, String str2) throws XmlPullParserException {
        if (k0Var == null || k0Var == e0Var) {
            return k0Var == null ? e0Var : k0Var;
        }
        throw new XmlPullParserException("Type is " + str + " but found " + str2 + ": " + typedValue.data);
    }

    public static k3.k i(Context context, w wVar, Bundle bundle, androidx.lifecycle.o oVar, k3.r rVar) {
        String string = UUID.randomUUID().toString();
        v4.d.l(string, "randomUUID().toString()");
        v4.d.m(oVar, "hostLifecycleState");
        return new k3.k(context, wVar, bundle, oVar, rVar, string, null);
    }

    public static long k(int i9, int i10, int i11, int i12) {
        long j5;
        int i13 = i12 == Integer.MAX_VALUE ? i11 : i12;
        int iA = a(i13);
        int i14 = i10 == Integer.MAX_VALUE ? i9 : i10;
        int iA2 = a(i14);
        if (iA + iA2 > 31) {
            throw new IllegalArgumentException("Can't represent a width of " + i14 + " and height of " + i13 + " in Constraints");
        }
        if (iA2 == 13) {
            j5 = 3;
        } else if (iA2 == 18) {
            j5 = 1;
        } else if (iA2 == 15) {
            j5 = 2;
        } else {
            if (iA2 != 16) {
                throw new IllegalStateException("Should only have the provided constants.");
            }
            j5 = 0;
        }
        int i15 = i10 == Integer.MAX_VALUE ? 0 : i10 + 1;
        int i16 = i12 != Integer.MAX_VALUE ? i12 + 1 : 0;
        int i17 = w1.a.f9596b[(int) j5];
        return (((long) i15) << 33) | j5 | (((long) i9) << 2) | (((long) i11) << i17) | (((long) i16) << (i17 + 31));
    }

    public static m0 l(Bundle bundle, Bundle bundle2) {
        if (bundle == null) {
            if (bundle2 == null) {
                return new m0();
            }
            HashMap map = new HashMap();
            for (String str : bundle2.keySet()) {
                v4.d.l(str, "key");
                map.put(str, bundle2.get(str));
            }
            return new m0(map);
        }
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
        ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
        if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
            throw new IllegalStateException("Invalid bundle passed as restored state".toString());
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = parcelableArrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            Object obj = parcelableArrayList.get(i9);
            v4.d.k(obj, "null cannot be cast to non-null type kotlin.String");
            linkedHashMap.put((String) obj, parcelableArrayList2.get(i9));
        }
        return new m0(linkedHashMap);
    }

    public static String m(Context context, int i9) {
        String strValueOf;
        v4.d.m(context, "context");
        if (i9 <= 16777215) {
            return String.valueOf(i9);
        }
        try {
            strValueOf = context.getResources().getResourceName(i9);
        } catch (Resources.NotFoundException unused) {
            strValueOf = String.valueOf(i9);
        }
        v4.d.l(strValueOf, "try {\n                co….toString()\n            }");
        return strValueOf;
    }

    public static String o(Class cls) {
        LinkedHashMap linkedHashMap = o0.f6024b;
        String strValue = (String) linkedHashMap.get(cls);
        if (strValue == null) {
            k3.m0 m0Var = (k3.m0) cls.getAnnotation(k3.m0.class);
            strValue = m0Var != null ? m0Var.value() : null;
            if (strValue == null || strValue.length() <= 0) {
                throw new IllegalArgumentException("No @Navigator.Name annotation found for ".concat(cls.getSimpleName()).toString());
            }
            linkedHashMap.put(cls, strValue);
        }
        v4.d.j(strValue);
        return strValue;
    }

    public static Path p(float f9, float f10, float f11, float f12) {
        Path path = new Path();
        path.moveTo(f9, f10);
        path.lineTo(f11, f12);
        return path;
    }

    public static boolean r(InputConnection inputConnection, Editable editable, int i9, int i10, boolean z) {
        int iMin;
        Object obj = androidx.emoji2.text.l.f1230j;
        if (editable == null || inputConnection == null || i9 < 0 || i10 < 0) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (selectionStart == -1 || selectionEnd == -1 || selectionStart != selectionEnd) {
            return false;
        }
        if (z) {
            int iMax = Math.max(i9, 0);
            int length = editable.length();
            if (selectionStart >= 0 && length >= selectionStart && iMax >= 0) {
                loop0: while (true) {
                    boolean z8 = false;
                    while (true) {
                        if (iMax == 0) {
                            break loop0;
                        }
                        selectionStart--;
                        if (selectionStart < 0) {
                            if (!z8) {
                                selectionStart = 0;
                                break loop0;
                            }
                            break;
                        }
                        char cCharAt = editable.charAt(selectionStart);
                        if (z8) {
                            if (Character.isHighSurrogate(cCharAt)) {
                                iMax--;
                            }
                        } else if (!Character.isSurrogate(cCharAt)) {
                            iMax--;
                        } else if (!Character.isHighSurrogate(cCharAt)) {
                            z8 = true;
                        }
                        selectionStart = -1;
                        break;
                    }
                }
            }
            selectionStart = -1;
            break;
            int iMax2 = Math.max(i10, 0);
            iMin = editable.length();
            if (selectionEnd >= 0 && iMin >= selectionEnd && iMax2 >= 0) {
                loop2: while (true) {
                    boolean z9 = false;
                    while (true) {
                        if (iMax2 != 0) {
                            if (selectionEnd >= iMin) {
                                if (!z9) {
                                    break loop2;
                                }
                                break loop2;
                            }
                            char cCharAt2 = editable.charAt(selectionEnd);
                            if (z9) {
                                if (Character.isLowSurrogate(cCharAt2)) {
                                    iMax2--;
                                    selectionEnd++;
                                }
                            } else if (!Character.isSurrogate(cCharAt2)) {
                                iMax2--;
                                selectionEnd++;
                            } else if (!Character.isLowSurrogate(cCharAt2)) {
                                selectionEnd++;
                                z9 = true;
                            }
                            iMin = -1;
                            break loop2;
                        }
                        iMin = selectionEnd;
                        break loop2;
                    }
                }
            }
            iMin = -1;
            break loop2;
            if (selectionStart == -1 || iMin == -1) {
                return false;
            }
        } else {
            selectionStart = Math.max(selectionStart - i9, 0);
            iMin = Math.min(selectionEnd + i10, editable.length());
        }
        b0[] b0VarArr = (b0[]) editable.getSpans(selectionStart, iMin, b0.class);
        if (b0VarArr == null || b0VarArr.length <= 0) {
            return false;
        }
        for (b0 b0Var : b0VarArr) {
            int spanStart = editable.getSpanStart(b0Var);
            int spanEnd = editable.getSpanEnd(b0Var);
            selectionStart = Math.min(spanStart, selectionStart);
            iMin = Math.max(spanEnd, iMin);
        }
        int iMax3 = Math.max(selectionStart, 0);
        int iMin2 = Math.min(iMin, editable.length());
        inputConnection.beginBatchEdit();
        editable.delete(iMax3, iMin2);
        inputConnection.endBatchEdit();
        return true;
    }

    @Override // e4.b
    public final void c(int i9, long j5, long j9) {
    }

    @Override // e4.b
    public final void d(e4.c cVar) {
    }

    @Override // s4.e
    public final s4.d e(Context context, String str, s4.c cVar) {
        s4.d dVar = new s4.d();
        int iC = cVar.c(context, str, true);
        dVar.f8472b = iC;
        if (iC != 0) {
            dVar.f8473c = 1;
        } else {
            int iB = cVar.b(context, str);
            dVar.f8471a = iB;
            if (iB != 0) {
                dVar.f8473c = -1;
            }
        }
        return dVar;
    }

    @Override // e4.b
    public final e4.c f(int i9) {
        return null;
    }

    @Override // e4.b
    public final List g(int i9) {
        return null;
    }

    @Override // r3.d
    public final void h() {
    }

    @Override // r3.d
    public final void j(int i9, Object obj) {
    }

    public InputFilter[] n(InputFilter[] inputFilterArr) {
        return inputFilterArr;
    }

    public Signature[] q(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    @Override // e4.b
    public final void remove(int i9) {
    }

    public boolean s() {
        return false;
    }

    public void t(boolean z) {
    }

    public void u(boolean z) {
    }

    public TransformationMethod v(TransformationMethod transformationMethod) {
        return transformationMethod;
    }
}
