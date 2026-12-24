package s5;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f8590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f8591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f8592c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f8593d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f8594e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f8595f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f8596g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f8597h = new ArrayList();

    public u() {
        d(0.0f, 270.0f, 0.0f);
    }

    public final void a(float f9) {
        float f10 = this.f8594e;
        if (f10 == f9) {
            return;
        }
        float f11 = ((f9 - f10) + 360.0f) % 360.0f;
        if (f11 > 180.0f) {
            return;
        }
        float f12 = this.f8592c;
        float f13 = this.f8593d;
        q qVar = new q(f12, f13, f12, f13);
        qVar.f8583f = this.f8594e;
        qVar.f8584g = f11;
        this.f8597h.add(new o(qVar));
        this.f8594e = f9;
    }

    public final void b(Matrix matrix, Path path) {
        ArrayList arrayList = this.f8596g;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((s) arrayList.get(i9)).a(matrix, path);
        }
    }

    public final void c(float f9, float f10) {
        r rVar = new r();
        rVar.f8585b = f9;
        rVar.f8586c = f10;
        this.f8596g.add(rVar);
        p pVar = new p(rVar, this.f8592c, this.f8593d);
        float fB = pVar.b() + 270.0f;
        float fB2 = pVar.b() + 270.0f;
        a(fB);
        this.f8597h.add(pVar);
        this.f8594e = fB2;
        this.f8592c = f9;
        this.f8593d = f10;
    }

    public final void d(float f9, float f10, float f11) {
        this.f8590a = 0.0f;
        this.f8591b = f9;
        this.f8592c = 0.0f;
        this.f8593d = f9;
        this.f8594e = f10;
        this.f8595f = (f10 + f11) % 360.0f;
        this.f8596g.clear();
        this.f8597h.clear();
    }
}
