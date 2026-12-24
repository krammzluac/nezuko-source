package z3;

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class k extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f11028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f11029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f11030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f11031d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f11032e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f11033f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f11034g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f11035h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f11036i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Matrix f11037j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f11038k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f11039l;

    public k() {
        this.f11028a = new Matrix();
        this.f11029b = new ArrayList();
        this.f11030c = 0.0f;
        this.f11031d = 0.0f;
        this.f11032e = 0.0f;
        this.f11033f = 1.0f;
        this.f11034g = 1.0f;
        this.f11035h = 0.0f;
        this.f11036i = 0.0f;
        this.f11037j = new Matrix();
        this.f11039l = null;
    }

    @Override // z3.l
    public final boolean a() {
        int i9 = 0;
        while (true) {
            ArrayList arrayList = this.f11029b;
            if (i9 >= arrayList.size()) {
                return false;
            }
            if (((l) arrayList.get(i9)).a()) {
                return true;
            }
            i9++;
        }
    }

    @Override // z3.l
    public final boolean b(int[] iArr) {
        int i9 = 0;
        boolean zB = false;
        while (true) {
            ArrayList arrayList = this.f11029b;
            if (i9 >= arrayList.size()) {
                return zB;
            }
            zB |= ((l) arrayList.get(i9)).b(iArr);
            i9++;
        }
    }

    public final void c() {
        Matrix matrix = this.f11037j;
        matrix.reset();
        matrix.postTranslate(-this.f11031d, -this.f11032e);
        matrix.postScale(this.f11033f, this.f11034g);
        matrix.postRotate(this.f11030c, 0.0f, 0.0f);
        matrix.postTranslate(this.f11035h + this.f11031d, this.f11036i + this.f11032e);
    }

    public String getGroupName() {
        return this.f11039l;
    }

    public Matrix getLocalMatrix() {
        return this.f11037j;
    }

    public float getPivotX() {
        return this.f11031d;
    }

    public float getPivotY() {
        return this.f11032e;
    }

    public float getRotation() {
        return this.f11030c;
    }

    public float getScaleX() {
        return this.f11033f;
    }

    public float getScaleY() {
        return this.f11034g;
    }

    public float getTranslateX() {
        return this.f11035h;
    }

    public float getTranslateY() {
        return this.f11036i;
    }

    public void setPivotX(float f9) {
        if (f9 != this.f11031d) {
            this.f11031d = f9;
            c();
        }
    }

    public void setPivotY(float f9) {
        if (f9 != this.f11032e) {
            this.f11032e = f9;
            c();
        }
    }

    public void setRotation(float f9) {
        if (f9 != this.f11030c) {
            this.f11030c = f9;
            c();
        }
    }

    public void setScaleX(float f9) {
        if (f9 != this.f11033f) {
            this.f11033f = f9;
            c();
        }
    }

    public void setScaleY(float f9) {
        if (f9 != this.f11034g) {
            this.f11034g = f9;
            c();
        }
    }

    public void setTranslateX(float f9) {
        if (f9 != this.f11035h) {
            this.f11035h = f9;
            c();
        }
    }

    public void setTranslateY(float f9) {
        if (f9 != this.f11036i) {
            this.f11036i = f9;
            c();
        }
    }

    public k(k kVar, o.b bVar) {
        m iVar;
        this.f11028a = new Matrix();
        this.f11029b = new ArrayList();
        this.f11030c = 0.0f;
        this.f11031d = 0.0f;
        this.f11032e = 0.0f;
        this.f11033f = 1.0f;
        this.f11034g = 1.0f;
        this.f11035h = 0.0f;
        this.f11036i = 0.0f;
        Matrix matrix = new Matrix();
        this.f11037j = matrix;
        this.f11039l = null;
        this.f11030c = kVar.f11030c;
        this.f11031d = kVar.f11031d;
        this.f11032e = kVar.f11032e;
        this.f11033f = kVar.f11033f;
        this.f11034g = kVar.f11034g;
        this.f11035h = kVar.f11035h;
        this.f11036i = kVar.f11036i;
        String str = kVar.f11039l;
        this.f11039l = str;
        this.f11038k = kVar.f11038k;
        if (str != null) {
            bVar.put(str, this);
        }
        matrix.set(kVar.f11037j);
        ArrayList arrayList = kVar.f11029b;
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            Object obj = arrayList.get(i9);
            if (obj instanceof k) {
                this.f11029b.add(new k((k) obj, bVar));
            } else {
                if (obj instanceof j) {
                    j jVar = (j) obj;
                    j jVar2 = new j(jVar);
                    jVar2.f11018f = 0.0f;
                    jVar2.f11020h = 1.0f;
                    jVar2.f11021i = 1.0f;
                    jVar2.f11022j = 0.0f;
                    jVar2.f11023k = 1.0f;
                    jVar2.f11024l = 0.0f;
                    jVar2.f11025m = Paint.Cap.BUTT;
                    jVar2.f11026n = Paint.Join.MITER;
                    jVar2.f11027o = 4.0f;
                    jVar2.f11017e = jVar.f11017e;
                    jVar2.f11018f = jVar.f11018f;
                    jVar2.f11020h = jVar.f11020h;
                    jVar2.f11019g = jVar.f11019g;
                    jVar2.f11042c = jVar.f11042c;
                    jVar2.f11021i = jVar.f11021i;
                    jVar2.f11022j = jVar.f11022j;
                    jVar2.f11023k = jVar.f11023k;
                    jVar2.f11024l = jVar.f11024l;
                    jVar2.f11025m = jVar.f11025m;
                    jVar2.f11026n = jVar.f11026n;
                    jVar2.f11027o = jVar.f11027o;
                    iVar = jVar2;
                } else {
                    if (!(obj instanceof i)) {
                        throw new IllegalStateException("Unknown object in the tree!");
                    }
                    iVar = new i((i) obj);
                }
                this.f11029b.add(iVar);
                Object obj2 = iVar.f11041b;
                if (obj2 != null) {
                    bVar.put(obj2, iVar);
                }
            }
        }
    }
}
