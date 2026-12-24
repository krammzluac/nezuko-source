// [reconstructed] Original obfuscated name: f6.a
// [reconstructed] Recovered name: recovered.f6.MergedInputConnectionCompatRefresh (confidence: Tinggi (synthetic))
// [reconstructed] Evidence: string `androidx.core.view.extra.INPUT_CONTENT_INFO`; `setOnRefreshListener(new f6.a(3/4,this))`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.f6;

import android.content.ClipData;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputContentInfo;
import d.g0;
import j.d4;
import java.util.concurrent.Executor;
import r2.y0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MergedInputConnectionCompatRefresh implements f, s2.d, w3.j {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f4362s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f4363t;

    public /* synthetic */ MergedInputConnectionCompatRefresh(int i9, Object obj) {
        this.f4362s = i9;
        this.f4363t = obj;
    }

    public boolean MergedInputConnectionCompatRefresh(g0 g0Var, int i9, Bundle bundle) {
        View view = (View) this.f4363t;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 25 && (i9 & 1) != 0) {
            try {
                ((u2.g) g0Var.f3661t).a();
                InputContentInfo inputContentInfoA = u2.a.a(((u2.g) g0Var.f3661t).d());
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", inputContentInfoA);
            } catch (Exception e9) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e9);
                return false;
            }
        }
        ClipData clipData = new ClipData(((u2.g) g0Var.f3661t).c(), new ClipData.Item(((u2.g) g0Var.f3661t).e()));
        r2.e dVar = i10 >= 31 ? new r2.d(clipData, 2) : new r2.f(clipData, 2);
        dVar.d(((u2.g) g0Var.f3661t).b());
        dVar.b(bundle);
        return y0.l(view, dVar.a()) == null;
    }

    @Override // f6.f
    public Object b(d4 d4Var) {
        int i9 = this.f4362s;
        Object obj = this.f4363t;
        switch (i9) {
            case 0:
            case 1:
                return obj;
            default:
                return new j6.c((Context) d4Var.b(Context.class), ((a6.g) d4Var.b(a6.g.class)).c(), d4Var.g(j6.d.class), d4Var.c(q6.b.class), (Executor) d4Var.e((t) obj));
        }
    }
}
