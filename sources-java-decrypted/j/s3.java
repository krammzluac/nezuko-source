package j;

import android.content.Context;
import android.content.ContextWrapper;

/* JADX INFO: loaded from: classes.dex */
public abstract class s3 extends ContextWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f5494a = new Object();

    public static void a(Context context) {
        if (context.getResources() instanceof u3) {
            return;
        }
        context.getResources();
        int i9 = e4.f5348a;
    }
}
