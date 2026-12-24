// [reconstructed] Original obfuscated name: h2.g
// [reconstructed] Recovered name: androidx.core.app.ActivityCompat (confidence: Tinggi)
// [reconstructed] Evidence: `d(Activity,String[],int)` = requestPermissions; string `Permission request for permissions ... must not contain null or empty values`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package androidx.core.app;

import android.app.Activity;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class ActivityCompat extends androidx.core.content.ContextCompat {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f4794b = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static void d(Activity activity, String[] strArr, int i9) {
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < strArr.length; i10++) {
            if (TextUtils.isEmpty(strArr[i10])) {
                throw new IllegalArgumentException(recovered.a2.StringBuilderConstraintLayoutCompose.q(new StringBuilder("Permission request for permissions "), Arrays.toString(strArr), " must not contain null or empty values"));
            }
            if (!recovered.q4.KBComposeRuntimeAndroidX.b0() && TextUtils.equals(strArr[i10], "androiandroidx.appcompat.app.AppCompatActivityermission.POST_NOTIFICATIONS")) {
                hashSet.add(Integer.valueOf(i10));
            }
        }
        int size = hashSet.size();
        String[] strArr2 = size > 0 ? new String[strArr.length - size] : strArr;
        if (size > 0) {
            if (size == strArr.length) {
                return;
            }
            int i11 = 0;
            for (int i12 = 0; i12 < strArr.length; i12++) {
                if (!hashSet.contains(Integer.valueOf(i12))) {
                    strArr2[i11] = strArr[i12];
                    i11++;
                }
            }
        }
        if (Build.VERSION.SDK_INT >= 23) {
            if (activity instanceof f) {
                ((f) activity).validateRequestPermissionsRequestCode(i9);
            }
            c.b(activity, strArr, i9);
        } else if (activity instanceof e) {
            new Handler(Looper.getMainLooper()).post(new androidx.activity.g(activity, strArr2, i9));
        }
    }
}
