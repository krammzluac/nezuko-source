package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import java.util.Collections;
import java.util.List;
import q1.j;
import r3.g;
import u3.b;
import v1.s;

/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallerInitializer implements b {
    @Override // u3.b
    public final List a() {
        return Collections.emptyList();
    }

    @Override // u3.b
    public final Object b(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new s();
        }
        g.a(new j(this, 4, context.getApplicationContext()));
        return new s();
    }
}
