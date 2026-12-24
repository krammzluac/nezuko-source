// [reconstructed] Original obfuscated name: q1.j
// [reconstructed] Recovered name: recovered.q1.RunnableMerged (confidence: Tinggi (synthetic))
// [reconstructed] Evidence: string `FragmentStrictMode`, `Policy violation with PENALTY_DEATH in`; `view.post(new j(this,10,view))` HeightProvider
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.q1;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.StrictMode;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.profileinstaller.ProfileInstallerInitializer;
import com.nezukosamp.game.ui.widgets.HeightProvider;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableMerged implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f7400s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f7401t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f7402u;

    public /* synthetic */ RunnableMerged(Object obj, int i9, Object obj2) {
        this.f7400s = i9;
        this.f7401t = obj;
        this.f7402u = obj2;
    }

    private final void a() {
        g6.j jVar;
        f6.r rVar = (f6.r) this.f7401t;
        k6.a aVar = (k6.a) this.f7402u;
        if (rVar.f4406b != f6.r.f4404d) {
            throw new IllegalStateException("provide() can be called only once.");
        }
        synchronized (rVar) {
            jVar = rVar.f4405a;
            rVar.f4405a = null;
            rVar.f4406b = aVar;
        }
        jVar.getClass();
    }

    private final void b() {
        Set set;
        k6.a aVar;
        f6.q qVar = (f6.q) this.f7401t;
        k6.a aVar2 = (k6.a) this.f7402u;
        synchronized (qVar) {
            try {
                if (qVar.f4402b == null) {
                    set = qVar.f4401a;
                    aVar = aVar2;
                } else {
                    set = qVar.f4402b;
                    aVar = aVar2.get();
                }
                set.add(aVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9 = 0;
        switch (this.f7400s) {
            case 0:
                InputMethodManager inputMethodManager = (InputMethodManager) this.f7401t;
                recovererecovered.d.AndroidxAppcompatAppAlertDialog8.DatabindingParcelZipOkHttp lVar = (recovererecovered.d.AndroidxAppcompatAppAlertDialog8.DatabindingParcelZipOkHttp) this.f7402u;
                recovered.v4.DiDalamnyaXLong.m(inputMethodManager, "$imm");
                recovered.v4.DiDalamnyaXLong.m(lVar, "this$0");
                lVar.getClass();
                inputMethodManageandroidx.compose.foundation.BorderStrokehowSoftInput(null, 0);
                return;
            case 1:
                ((recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial) this.f7401t).Q((Typeface) this.f7402u);
                return;
            case 2:
            case 7:
            default:
                ((HeightProvider) this.f7401t).lambda$init$0((View) this.f7402u);
                return;
            case 3:
                String str = (String) this.f7401t;
                e3.e eVar = (e3.e) this.f7402u;
                e3.b bVar = e3.c.f4176a;
                recovered.v4.DiDalamnyaXLong.m(eVar, "$violation");
                Log.e("FragmentStrictMode", "Policy violation with PENALTY_DEATH in " + str, eVar);
                throw eVar;
            case 4:
                ProfileInstallerInitializer profileInstallerInitializer = (ProfileInstallerInitializer) this.f7401t;
                Context context = (Context) this.f7402u;
                profileInstallerInitializer.getClass();
                (Build.VERSION.SDK_INT >= 28 ? r3.h.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new r3.f(context, i9), new Random().nextInt(Math.max(1000, 1)) + 5000);
                return;
            case 5:
                a();
                return;
            case 6:
                b();
                return;
            case NezukoMenu.$stable /* 8 */:
                g6.a aVar = (g6.a) this.f7401t;
                Runnable runnable = (Runnable) this.f7402u;
                Process.setThreadPriority(aVar.f4663c);
                StrictMode.ThreadPolicy threadPolicy = aVar.f4664d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                runnable.run();
                return;
            case 9:
                Callable callable = (Callable) this.f7401t;
                recovered.y3.GMSFirebasePRDownloaderDB zVar = (recovered.y3.GMSFirebasePRDownloaderDB) this.f7402u;
                try {
                    Object objCall = callable.call();
                    g6.i iVar = (g6.i) zVar.f10818t;
                    int i10 = g6.i.A;
                    iVar.i(objCall);
                    return;
                } catch (Exception e9) {
                    g6.i iVar2 = (g6.i) zVar.f10818t;
                    int i11 = g6.i.A;
                    iVar2.j(e9);
                    return;
                }
        }
    }
}
