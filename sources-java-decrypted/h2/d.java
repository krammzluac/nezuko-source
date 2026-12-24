package h2;

import android.app.Activity;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static <T> T a(Activity activity, int i9) {
        return (T) activity.requireViewById(i9);
    }
}
