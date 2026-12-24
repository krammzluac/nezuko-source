// [reconstructed] Original obfuscated name: h2.d
// [reconstructed] Recovered name: recovered.h2.ActivityCompatRequireViewById (confidence: Tinggi)
// [reconstructed] Evidence: `a(Activity,int)->T`; string pemakaian `requireViewById<View>(activity, viewId)`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.h2;

import android.app.Activity;

/* JADX INFO: loaded from: classes.dex */
public abstract class ActivityCompatRequireViewById {
    public static <T> T a(Activity activity, int i9) {
        return (T) activity.requireViewById(i9);
    }
}
