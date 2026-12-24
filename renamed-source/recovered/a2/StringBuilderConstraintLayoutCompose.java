// [reconstructed] Original obfuscated name: a2.a
// [reconstructed] Recovered name: recovered.a2.StringBuilderConstraintLayoutCompose (confidence: Tinggi (bucket))
// [reconstructed] Evidence: method `r(String)->StringBuilder`, `q(StringBuilder,String,String)` pola `$$ExternalSyntheticOutline`; string `HORIZONTAL_DIMENSION`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.a2;

import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.ComposerImpl;
import recovered.c0.AndroidxComposeRuntimeCompositionLocalKt;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.StructuralEqualityPolicy;
import com.google.android.gms.internal.measurement.k6;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import androidx.compose.ui.Modifier;
import recovered.s0.AndroidxComposeUiGraphics;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class StringBuilderConstraintLayoutCompose {
    public static /* synthetic */ String A(int i9) {
        switch (i9) {
            case 1:
                return "UNKNOWN_MATCH_TYPE";
            case 2:
                return "REGEXP";
            case 3:
                return "BEGINS_WITH";
            case 4:
                return "ENDS_WITH";
            case 5:
                return "PARTIAL";
            case 6:
                return "EXACT";
            case 7:
                return "IN_LIST";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String B(int i9) {
        if (i9 == 1) {
            return "NONE";
        }
        if (i9 != 2) {
            return i9 != 3 ? "null" : "REMOVING";
        }
        return "ADDING";
    }

    public static /* synthetic */ String C(int i9) {
        if (i9 == 1) {
            return "REMOVED";
        }
        if (i9 == 2) {
            return "VISIBLE";
        }
        if (i9 != 3) {
            return i9 != 4 ? "null" : "INVISIBLE";
        }
        return "GONE";
    }

    public static /* synthetic */ String D(int i9) {
        switch (i9) {
            case 1:
                return "UNKNOWN";
            case 2:
                return "HORIZONTAL_DIMENSION";
            case 3:
                return "VERTICAL_DIMENSION";
            case 4:
                return "LEFT";
            case 5:
                return "RIGHT";
            case 6:
                return "TOP";
            case 7:
                return "BOTTOM";
            case NezukoMenu.$stable /* 8 */:
                return "BASELINE";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String E(int i9) {
        if (i9 == 1) {
            return "Measuring";
        }
        if (i9 == 2) {
            return "LookaheadMeasuring";
        }
        if (i9 == 3) {
            return "LayingOut";
        }
        if (i9 != 4) {
            return i9 != 5 ? "null" : "Idle";
        }
        return "LookaheadLayingOut";
    }

    public static /* synthetic */ String F(int i9) {
        if (i9 == 1) {
            return "InMeasureBlock";
        }
        if (i9 != 2) {
            return i9 != 3 ? "null" : "NotUsed";
        }
        return "InLayoutBlock";
    }

    public static boolean StringBuilderConstraintLayoutCompose(n0.m mVar, kotlin.jvm.functions.Function1 cVar) {
        recovered.v4.DiDalamnyaXLong.m(cVar, "predicate");
        return ((Boolean) cVar.invoke(mVar)).booleanValue();
    }

    public static o b(o oVar, o oVar2) {
        recovered.v4.DiDalamnyaXLong.m(oVar2, "other");
        return oVar2 == recovered.n0.AndroidxComposeUiModifier.f6638s ? oVar : new n0.i(oVar, oVar2);
    }

    public static final void c(int i9, View view) {
        int i10;
        if (i9 == 0) {
            throw null;
        }
        int i11 = i9 - 1;
        if (i11 == 0) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (viewGroup != null) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup);
                }
                viewGroup.removeView(view);
                return;
            }
            return;
        }
        if (i11 == 1) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
            }
            i10 = 0;
        } else if (i11 == 2) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
            }
            i10 = 8;
        } else {
            if (i11 != 3) {
                return;
            }
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
            }
            i10 = 4;
        }
        view.setVisibility(i10);
    }

    public static int d(int i9) {
        if (i9 == 0) {
            return 2;
        }
        if (i9 == 4) {
            return 4;
        }
        if (i9 == 8) {
            return 3;
        }
        throw new IllegalArgumentException(k("Unknown visibility ", i9));
    }

    public static int e(View view) {
        if (view.getAlpha() == 0.0f && view.getVisibility() == 0) {
            return 4;
        }
        return d(view.getVisibility());
    }

    public static int f(int i9) {
        if (i9 == 0) {
            return 1;
        }
        if (i9 == 1) {
            return 2;
        }
        if (i9 == 2) {
            return 3;
        }
        if (i9 != 3) {
            return i9 != 4 ? 0 : 5;
        }
        return 4;
    }

    public static int g(int i9) {
        if (i9 == 0) {
            return 1;
        }
        if (i9 == 1) {
            return 2;
        }
        if (i9 == 2) {
            return 3;
        }
        if (i9 != 3) {
            return i9 != 4 ? 0 : 5;
        }
        return 4;
    }

    public static int h(int i9) {
        if (i9 == 0) {
            return 1;
        }
        if (i9 == 1) {
            return 2;
        }
        if (i9 == 2) {
            return 3;
        }
        if (i9 != 3) {
            return i9 != 4 ? 0 : 5;
        }
        return 4;
    }

    public static int i(float f9, int i9, int i10) {
        return (Float.floatToIntBits(f9) + i9) * i10;
    }

    public static m1 j(long j5, v2 v2Var) {
        return e0.z(new r(j5), v2Var);
    }

    public static String k(String str, int i9) {
        return str + i9;
    }

    public static String l(String str, int i9, String str2) {
        return str + i9 + str2;
    }

    public static String m(String str, int i9, String str2, int i10) {
        return str + i9 + str2 + i10;
    }

    public static String n(String str, String str2) {
        return str + str2;
    }

    public static String o(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String p(StringBuilder sb, float f9, char c9) {
        sb.append(f9);
        sb.append(c9);
        return sb.toString();
    }

    public static String q(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static StringBuilder r(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        return sb;
    }

    public static /* synthetic */ void s(Parcelable parcelable) {
        if (parcelable != null) {
            throw new ClassCastException();
        }
    }

    public static void t(d0 d0Var, boolean z, boolean z8, boolean z9, boolean z10) {
        d0Var.q(z);
        d0Var.q(z8);
        d0Var.q(z9);
        d0Var.q(z10);
    }

    public static /* synthetic */ void u(k6 k6Var) {
        if (k6Var != null) {
            throw new ClassCastException();
        }
    }

    public static /* synthetic */ void v(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
    }

    public static /* synthetic */ void w(n0.m mVar) {
        throw new ClassCastException();
    }

    public static /* synthetic */ void x(Object obj) {
        throw new ClassCastException();
    }

    public static /* synthetic */ String y(int i9) {
        switch (i9) {
            case 1:
                return "NONE";
            case 2:
                return "LEFT";
            case 3:
                return "TOP";
            case 4:
                return "RIGHT";
            case 5:
                return "BOTTOM";
            case 6:
                return "BASELINE";
            case 7:
                return "CENTER";
            case NezukoMenu.$stable /* 8 */:
                return "CENTER_X";
            case 9:
                return "CENTER_Y";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String z(int i9) {
        if (i9 == 1) {
            return "UNKNOWN_COMPARISON_TYPE";
        }
        if (i9 == 2) {
            return "LESS_THAN";
        }
        if (i9 == 3) {
            return "GREATER_THAN";
        }
        if (i9 == 4) {
            return "EQUAL";
        }
        if (i9 == 5) {
            return "BETWEEN";
        }
        throw null;
    }
}
