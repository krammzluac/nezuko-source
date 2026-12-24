package androidx.compose.ui.platform;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class n0 implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Configuration f1048s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ h1.a f1049t;

    public n0(Configuration configuration, h1.a aVar) {
        this.f1048s = configuration;
        this.f1049t = aVar;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        v4.d.m(configuration, "configuration");
        Configuration configuration2 = this.f1048s;
        configuration2.updateFrom(configuration);
        Iterator it = this.f1049t.f4793a.entrySet().iterator();
        while (it.hasNext()) {
            Object next = it.next();
            v4.d.l(next, "it.next()");
            a2.a.v(((WeakReference) ((Map.Entry) next).getValue()).get());
            it.remove();
        }
        configuration2.setTo(configuration);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.f1049t.f4793a.clear();
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i9) {
        this.f1049t.f4793a.clear();
    }
}
