package r;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputMethodManager;
import c0.s2;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class j0 extends j7.i implements i7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f7618s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f7619t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j0(int i9, Object obj) {
        super(0);
        this.f7618s = i9;
        this.f7619t = obj;
    }

    public final Boolean a() {
        b2 b2Var;
        int i9 = this.f7618s;
        boolean z = false;
        Object obj = this.f7619t;
        switch (i9) {
            case 0:
                ViewParent parent = ((View) obj).getParent();
                while (parent != null && (parent instanceof ViewGroup)) {
                    ViewGroup viewGroup = (ViewGroup) parent;
                    if (viewGroup.shouldDelayChildPressedState()) {
                        z = true;
                        return Boolean.valueOf(z);
                    }
                    parent = viewGroup.getParent();
                }
                return Boolean.valueOf(z);
            case 1:
            default:
                q1.p pVar = (q1.p) obj;
                pVar.f7405b.a(Integer.valueOf(pVar.a() - 1));
                if (pVar.a() >= 0) {
                    if (pVar.a() == 0) {
                        pVar.f7406c.getClass();
                        z = true;
                    }
                    return Boolean.valueOf(z);
                }
                throw new IllegalStateException(("AdapterWithRefCount.decrementRefCount called too many times (refCount=" + pVar.a() + ')').toString());
            case 2:
                s.x1 x1Var = (s.x1) ((s2) obj).getValue();
                if (x1Var.f8313d.e() || ((Boolean) x1Var.f8316g.getValue()).booleanValue() || ((b2Var = x1Var.f8315f) != null && b2Var.d())) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }

    public final List b() {
        int i9 = this.f7618s;
        Object obj = this.f7619t;
        switch (i9) {
            case 26:
                return (List) obj;
            default:
                a8.n nVar = ((e8.k) obj).f4263d;
                v4.d.j(nVar);
                List<Certificate> listA = nVar.a();
                ArrayList arrayList = new ArrayList(r7.e.y0(listA));
                for (Certificate certificate : listA) {
                    if (certificate == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
                    }
                    arrayList.add((X509Certificate) certificate);
                }
                return arrayList;
        }
    }

    @Override // i7.a
    public final Object invoke() {
        y6.l lVar = y6.l.f10897a;
        int i9 = this.f7618s;
        Object obj = this.f7619t;
        switch (i9) {
            case 0:
                return a();
            case 1:
                m55invoke();
                return lVar;
            case 2:
                return a();
            case 3:
                m55invoke();
                return lVar;
            case 4:
                m55invoke();
                return lVar;
            case 5:
                m55invoke();
                return lVar;
            case 6:
                m55invoke();
                return lVar;
            case 7:
                m55invoke();
                return lVar;
            case NezukoMenu.$stable /* 8 */:
                m55invoke();
                return lVar;
            case 9:
                switch (i9) {
                    case 9:
                        return ((a1.d) obj).f119b;
                    default:
                        return ((a1.g) obj).i();
                }
            case 10:
                switch (i9) {
                    case 9:
                        return ((a1.d) obj).f119b;
                    default:
                        return ((a1.g) obj).i();
                }
            case 11:
                m55invoke();
                return lVar;
            case 12:
                m55invoke();
                return lVar;
            case 13:
                m55invoke();
                return lVar;
            case 14:
                m55invoke();
                return lVar;
            case 15:
                m55invoke();
                return lVar;
            case 16:
                m55invoke();
                return lVar;
            case 17:
            default:
                return b();
            case 18:
                k1.a aVar = (k1.a) obj;
                Locale textLocale = aVar.f5754a.f8428g.getTextLocale();
                v4.d.l(textLocale, "paragraphIntrinsics.textPaint.textLocale");
                CharSequence charSequenceH = aVar.f5757d.h();
                j6.d dVar = new j6.d();
                int length = charSequenceH.length();
                if (charSequenceH.length() < 0) {
                    throw new IllegalArgumentException("input start index is outside the CharSequence".toString());
                }
                if (length < 0 || length > charSequenceH.length()) {
                    throw new IllegalArgumentException("input end index is outside the CharSequence".toString());
                }
                BreakIterator wordInstance = BreakIterator.getWordInstance(textLocale);
                v4.d.l(wordInstance, "getWordInstance(locale)");
                Math.max(0, -50);
                Math.min(charSequenceH.length(), length + 50);
                wordInstance.setText(new l1.c(charSequenceH, length));
                return dVar;
            case 19:
                return new l1.f(((l1.s) obj).f6305d);
            case 20:
                Object systemService = ((q1.k) obj).f7403a.getContext().getSystemService("input_method");
                v4.d.k(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                return (InputMethodManager) systemService;
            case 21:
                return a();
            case 22:
                return new BaseInputConnection(((q1.c0) obj).f7380a, false);
            case 23:
                return androidx.lifecycle.o0.e((androidx.lifecycle.z0) obj);
            case 24:
                k3.a0 a0Var = (k3.a0) obj;
                a0Var.getClass();
                return new k3.b0(a0Var.f5916a, a0Var.f5936u);
            case 25:
                return obj;
            case 26:
                return b();
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x02ea */
    /* JADX WARN: Code duplicated, block: B:212:0x014b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0158  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x0165 -> B:67:0x014b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m55invoke() {
        /*
            Method dump skipped, instruction units count: 942
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r.j0.m55invoke():void");
    }
}
