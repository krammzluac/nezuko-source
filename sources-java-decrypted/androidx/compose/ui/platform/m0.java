package androidx.compose.ui.platform;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;

/* JADX INFO: loaded from: classes.dex */
public final class m0 extends j7.i implements i7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f1046s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final m0 f1040t = new m0(0);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final m0 f1041u = new m0(1);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final m0 f1042v = new m0(2);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final m0 f1043w = new m0(3);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final m0 f1044x = new m0(4);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final m0 f1045y = new m0(5);
    public static final m0 z = new m0(6);
    public static final m0 A = new m0(7);
    public static final m0 B = new m0(8);
    public static final m0 C = new m0(9);
    public static final m0 D = new m0(10);
    public static final m0 E = new m0(11);
    public static final m0 F = new m0(12);
    public static final m0 G = new m0(13);
    public static final m0 H = new m0(14);
    public static final m0 I = new m0(15);
    public static final m0 J = new m0(16);
    public static final m0 K = new m0(17);
    public static final m0 L = new m0(18);
    public static final m0 M = new m0(19);
    public static final m0 N = new m0(20);
    public static final m0 O = new m0(21);
    public static final m0 P = new m0(22);
    public static final m0 Q = new m0(23);
    public static final m0 R = new m0(24);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m0(int i9) {
        super(0);
        this.f1046s = i9;
    }

    @Override // i7.a
    public final Object invoke() {
        Choreographer choreographer;
        switch (this.f1046s) {
            case 0:
                o0.b("LocalConfiguration");
                throw null;
            case 1:
                o0.b("LocalContext");
                throw null;
            case 2:
                o0.b("LocalImageVectorCache");
                throw null;
            case 3:
                o0.b("LocalLifecycleOwner");
                throw null;
            case 4:
                o0.b("LocalSavedStateRegistryOwner");
                throw null;
            case 5:
                o0.b("LocalView");
                throw null;
            case 6:
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    choreographer = Choreographer.getInstance();
                } else {
                    y7.d dVar = s7.h0.f8626a;
                    choreographer = (Choreographer) j7.v.s(x7.q.f10673a, new p0(2, null));
                }
                v4.d.l(choreographer, "if (isMainThread()) Chor…eographer.getInstance() }");
                Handler handlerK = a6.b.k(Looper.getMainLooper());
                v4.d.l(handlerK, "createAsync(Looper.getMainLooper())");
                s0 s0Var = new s0(choreographer, handlerK);
                return s0Var.H(s0Var.D);
            case 7:
            case NezukoMenu.$stable /* 8 */:
                return null;
            case 9:
                f1.b("LocalAutofillTree");
                throw null;
            case 10:
                f1.b("LocalClipboardManager");
                throw null;
            case 11:
                f1.b("LocalDensity");
                throw null;
            case 12:
                f1.b("LocalFocusManager");
                throw null;
            case 13:
                f1.b("LocalFontFamilyResolver");
                throw null;
            case 14:
                f1.b("LocalFontLoader");
                throw null;
            case 15:
                f1.b("LocalHapticFeedback");
                throw null;
            case 16:
                f1.b("LocalInputManager");
                throw null;
            case 17:
                f1.b("LocalLayoutDirection");
                throw null;
            case 18:
                throw new IllegalStateException("No PlatformTextInputServiceProvider provided".toString());
            case 19:
            case 20:
                return null;
            case 21:
                f1.b("LocalTextToolbar");
                throw null;
            case 22:
                f1.b("LocalUriHandler");
                throw null;
            case 23:
                f1.b("LocalViewConfiguration");
                throw null;
            default:
                f1.b("LocalWindowInfo");
                throw null;
        }
    }
}
