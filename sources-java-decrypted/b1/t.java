package b1;

import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f2230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MotionEvent f2231b;

    public t(ArrayList arrayList, MotionEvent motionEvent) {
        v4.d.m(arrayList, "pointers");
        v4.d.m(motionEvent, "motionEvent");
        this.f2230a = arrayList;
        this.f2231b = motionEvent;
    }
}
