package q1;

import android.view.Choreographer;
import android.view.View;
import androidx.compose.ui.platform.AndroidComposeView;
import java.util.ArrayList;
import r.j0;

/* JADX INFO: loaded from: classes.dex */
public final class c0 implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f7380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x f7381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x f7382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y f7383d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f7384e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f7385f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final y6.c f7386g;

    public c0(AndroidComposeView androidComposeView) {
        new k(androidComposeView);
        v4.d.l(Choreographer.getInstance(), "getInstance()");
        this.f7380a = androidComposeView;
        this.f7381b = x.f7423u;
        this.f7382c = x.f7424v;
        this.f7383d = new y(new k1.c(""), k1.y.f5889b, null);
        this.f7384e = i.f7394f;
        this.f7385f = new ArrayList();
        this.f7386g = v4.d.R(new j0(22, this));
    }
}
