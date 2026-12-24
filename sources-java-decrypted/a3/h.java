package a3;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class h implements a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final e f268p = new e(8, "scaleX");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final e f269q = new e(9, "scaleY");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final e f270r = new e(10, "rotation");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final e f271s = new e(11, "rotationX");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final e f272t = new e(12, "rotationY");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final e f273u = new e(2, "alpha");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f276c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f277d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p2.g f278e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f279f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f280g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f281h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f282i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f283j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f284k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f285l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public i f286m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f287n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f288o;

    public h(Object obj) {
        float f9;
        n5.f fVar = n5.g.I;
        this.f274a = 0.0f;
        this.f275b = Float.MAX_VALUE;
        this.f276c = false;
        this.f279f = false;
        this.f280g = Float.MAX_VALUE;
        this.f281h = -3.4028235E38f;
        this.f282i = 0L;
        this.f284k = new ArrayList();
        this.f285l = new ArrayList();
        this.f277d = obj;
        this.f278e = fVar;
        if (fVar != f270r && fVar != f271s && fVar != f272t) {
            if (fVar == f273u || fVar == f268p || fVar == f269q) {
                this.f283j = 0.00390625f;
            } else {
                f9 = 1.0f;
            }
            this.f286m = null;
            this.f287n = Float.MAX_VALUE;
            this.f288o = false;
        }
        f9 = 0.1f;
        this.f283j = f9;
        this.f286m = null;
        this.f287n = Float.MAX_VALUE;
        this.f288o = false;
    }

    public final void a(float f9) {
        this.f278e.j(f9, this.f277d);
        int i9 = 0;
        while (true) {
            ArrayList arrayList = this.f285l;
            if (i9 >= arrayList.size()) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    if (arrayList.get(size) == null) {
                        arrayList.remove(size);
                    }
                }
                return;
            }
            if (arrayList.get(i9) != null) {
                a2.a.v(arrayList.get(i9));
                throw null;
            }
            i9++;
        }
    }

    public final void b() {
        if (this.f286m.f290b <= 0.0d) {
            throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        if (this.f279f) {
            this.f288o = true;
        }
    }
}
