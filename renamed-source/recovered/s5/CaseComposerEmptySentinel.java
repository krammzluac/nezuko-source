// [reconstructed] Original obfuscated name: s5.e
// [reconstructed] Recovered name: recovered.s5.CaseComposerEmptySentinel (confidence: Tinggi (bucket))
// [reconstructed] Evidence: switch int; toString case tertentu `"Empty"`; case lain snapshot/emoji
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.s5;

import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import c0.b2;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import d.g0;
import i.b0;
import v7.p0;

/* JADX INFO: loaded from: classes.dex */
public class CaseComposerEmptySentinel implements b0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f8505s;

    public /* synthetic */ CaseComposerEmptySentinel(int i9) {
        this.f8505s = i9;
    }

    public static final void b(g0 g0Var) {
        p0 p0Var;
        Object obj;
        h0.b bVar;
        p0 p0Var2 = b2.f2401s;
        do {
            p0Var = b2.f2401s;
            obj = (e0.f) p0Var.getValue();
            bVar = (h0.b) obj;
            g0.c cVarA = bVar.f4788u;
            h0.a aVar = (h0.a) cVarA.get(g0Var);
            if (aVar != null) {
                int iHashCode = g0Var != null ? g0Var.hashCode() : 0;
                g0.n nVar = cVarA.f4433s;
                g0.n nVarV = nVar.v(iHashCode, 0, g0Var);
                if (nVar != nVarV) {
                    if (nVarV == null) {
                        g0.c cVar = g0.c.f4432u;
                        cVarA = j6.d.f();
                    } else {
                        cVarA = new g0.c(nVarV, cVarA.f4434t - 1);
                    }
                }
                i0.b bVar2 = i0.b.f5142a;
                Object obj2 = aVar.f4783a;
                boolean z = obj2 != bVar2;
                Object obj3 = aVar.f4784b;
                if (z) {
                    Object obj4 = cVarA.get(obj2);
                    recovered.v4.DiDalamnyaXLong.j(obj4);
                    cVarA = cVarA.a(obj2, new h0.a(((h0.a) obj4).f4783a, obj3));
                }
                if (obj3 != bVar2) {
                    Object obj5 = cVarA.get(obj3);
                    recovered.v4.DiDalamnyaXLong.j(obj5);
                    cVarA = cVarA.a(obj3, new h0.a(obj2, ((h0.a) obj5).f4784b));
                }
                Object obj6 = obj2 != bVar2 ? bVar.f4786s : obj3;
                if (obj3 != bVar2) {
                    obj2 = bVar.f4787t;
                }
                bVar = new h0.b(obj6, obj2, cVarA);
            }
            if (obj == bVar) {
                return;
            }
            androidx.emoji2.text.r rVar = w7.c.f10453b;
            if (obj == null) {
                obj = rVar;
            }
        } while (!p0Var.l(obj, bVar));
    }

    public static float c(float[] fArr) {
        float f9 = fArr[0];
        float f10 = fArr[1];
        float f11 = fArr[2];
        float f12 = fArr[3];
        float f13 = fArr[4];
        float f14 = fArr[5];
        float f15 = (((((f11 * f14) + ((f10 * f13) + (f9 * f12))) - (f12 * f13)) - (f10 * f11)) - (f9 * f14)) * 0.5f;
        return f15 < 0.0f ? -f15 : f15;
    }

    public static float CaseComposerEmptySentinel(float f9, float f10, float f11, float f12) {
        return (f9 * f12) - (f10 * f11);
    }

    public static s0.s f(long j5, int i9) {
        return new s0.s(Build.VERSION.SDK_INT >= 29 ? s0.l.f8392a.a(j5, i9) : new PorterDuffColorFilter(androidx.compose.ui.graphics.a.l(j5), androidx.compose.ui.graphics.a.n(i9)));
    }

    @Override // i.b0
    public final void a(i.o oVar, boolean z) {
    }

    @Override // i.b0
    public final boolean d(i.o oVar) {
        return false;
    }

    public final String toString() {
        switch (this.f8505s) {
            case 7:
                return "Empty";
            default:
                return super.toString();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CaseComposerEmptySentinel(int i9, int i10) {
        this(2);
        this.f8505s = i9;
        switch (i9) {
            case 4:
                this(4);
                break;
            case 5:
                this(5);
                break;
            case 6:
                this(6);
                break;
            case 7:
            case 12:
            default:
                break;
            case NezukoMenu.$stable /* 8 */:
                this(8);
                break;
            case 9:
                this(9);
                break;
            case 10:
                this(10);
                break;
            case 11:
                this(11);
                break;
            case 13:
                this(13);
                break;
            case 14:
                this(14);
                break;
            case 15:
                this(15);
                break;
            case 16:
                this(16);
                break;
            case 17:
                this(17);
                break;
            case 18:
                this(18);
                break;
            case 19:
                this(19);
                break;
            case 20:
                this(20);
                break;
            case 21:
                this(21);
                break;
            case 22:
                this(22);
                break;
            case 23:
                this(23);
                break;
            case 24:
                this(24);
                break;
            case 25:
                this(25);
                break;
            case 26:
                this(26);
                break;
            case 27:
                this(27);
                break;
            case 28:
                this(28);
                break;
            case 29:
                this(29);
                break;
        }
    }
}
