package m4;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Uri f6447d = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").build();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f6450c;

    public v(String str, String str2, boolean z) {
        q4.a.r(str);
        this.f6448a = str;
        q4.a.r(str2);
        this.f6449b = str2;
        this.f6450c = z;
    }

    public final Intent a(Context context) {
        Bundle bundleCall;
        Intent intent = null;
        String str = this.f6448a;
        if (str == null) {
            return new Intent().setComponent(null);
        }
        if (this.f6450c) {
            Bundle bundle = new Bundle();
            bundle.putString("serviceActionBundleKey", str);
            try {
                bundleCall = context.getContentResolver().call(f6447d, "serviceIntentCall", (String) null, bundle);
            } catch (IllegalArgumentException e9) {
                Log.w("ConnectionStatusConfig", "Dynamic intent resolution failed: ".concat(e9.toString()));
                bundleCall = null;
            }
            intent = bundleCall != null ? (Intent) bundleCall.getParcelable("serviceResponseIntentKey") : null;
            if (intent == null) {
                Log.w("ConnectionStatusConfig", "Dynamic lookup for intent failed for action: ".concat(String.valueOf(str)));
            }
        }
        return intent == null ? new Intent(str).setPackage(this.f6449b) : intent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return i8.l.f(this.f6448a, vVar.f6448a) && i8.l.f(this.f6449b, vVar.f6449b) && i8.l.f(null, null) && this.f6450c == vVar.f6450c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f6448a, this.f6449b, null, 4225, Boolean.valueOf(this.f6450c)});
    }

    public final String toString() {
        String str = this.f6448a;
        if (str != null) {
            return str;
        }
        q4.a.v(null);
        throw null;
    }
}
