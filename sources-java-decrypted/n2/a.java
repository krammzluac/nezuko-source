package n2;

import android.os.Bundle;
import android.os.IBinder;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final void a(Bundle bundle, String str, IBinder iBinder) {
        v4.d.m(bundle, "bundle");
        v4.d.m(str, "key");
        bundle.putBinder(str, iBinder);
    }
}
