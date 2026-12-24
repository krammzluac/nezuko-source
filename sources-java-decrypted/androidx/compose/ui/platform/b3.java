package androidx.compose.ui.platform;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import com.nezukosamp.game.R;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class b3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkedHashMap f925a = new LinkedHashMap();

    public static final v7.n0 a(Context context) {
        v7.n0 n0Var;
        LinkedHashMap linkedHashMap = f925a;
        synchronized (linkedHashMap) {
            try {
                Object objL0 = linkedHashMap.get(context);
                if (objL0 == null) {
                    ContentResolver contentResolver = context.getContentResolver();
                    Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                    u7.c cVarB = s7.z.b(-1, null, 6);
                    v7.g gVar = new v7.g(new z2(contentResolver, uriFor, new a3(cVarB, a6.b.k(Looper.getMainLooper()), 0), cVarB, context, null));
                    s7.o1 o1Var = new s7.o1(null);
                    y7.d dVar = s7.h0.f8626a;
                    objL0 = v4.d.l0(gVar, new x7.e(o1Var.H(x7.q.f10673a)), new v7.m0(0L, Long.MAX_VALUE), Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
                    linkedHashMap.put(context, objL0);
                }
                n0Var = (v7.n0) objL0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return n0Var;
    }

    public static final c0.g0 b(View view) {
        v4.d.m(view, "<this>");
        Object tag = view.getTag(R.id.androidx_compose_ui_view_composition_context);
        if (tag instanceof c0.g0) {
            return (c0.g0) tag;
        }
        return null;
    }
}
