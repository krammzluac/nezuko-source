package s5;

import android.graphics.Canvas;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class n extends t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f8572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Matrix f8573d;

    public n(ArrayList arrayList, Matrix matrix) {
        this.f8572c = arrayList;
        this.f8573d = matrix;
    }

    @Override // s5.t
    public final void a(Matrix matrix, r5.a aVar, int i9, Canvas canvas) {
        Iterator it = this.f8572c.iterator();
        while (it.hasNext()) {
            ((t) it.next()).a(this.f8573d, aVar, i9, canvas);
        }
    }
}
