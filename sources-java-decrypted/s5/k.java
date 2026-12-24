package s5;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i8.l f8547a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i8.l f8548b = new i();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public i8.l f8549c = new i();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public i8.l f8550d = new i();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f8551e = new a(0.0f);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f8552f = new a(0.0f);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f8553g = new a(0.0f);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c f8554h = new a(0.0f);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f8555i = c6.h();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public e f8556j = c6.h();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public e f8557k = c6.h();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public e f8558l = c6.h();

    public static j a(Context context, int i9, int i10, a aVar) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i9);
        if (i10 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i10);
        }
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(y4.a.A);
        try {
            int i11 = typedArrayObtainStyledAttributes.getInt(0, 0);
            int i12 = typedArrayObtainStyledAttributes.getInt(3, i11);
            int i13 = typedArrayObtainStyledAttributes.getInt(4, i11);
            int i14 = typedArrayObtainStyledAttributes.getInt(2, i11);
            int i15 = typedArrayObtainStyledAttributes.getInt(1, i11);
            c cVarC = c(typedArrayObtainStyledAttributes, 5, aVar);
            c cVarC2 = c(typedArrayObtainStyledAttributes, 8, cVarC);
            c cVarC3 = c(typedArrayObtainStyledAttributes, 9, cVarC);
            c cVarC4 = c(typedArrayObtainStyledAttributes, 7, cVarC);
            c cVarC5 = c(typedArrayObtainStyledAttributes, 6, cVarC);
            j jVar = new j();
            i8.l lVarG = c6.g(i12);
            jVar.f8535a = lVarG;
            j.b(lVarG);
            jVar.f8539e = cVarC2;
            i8.l lVarG2 = c6.g(i13);
            jVar.f8536b = lVarG2;
            j.b(lVarG2);
            jVar.f8540f = cVarC3;
            i8.l lVarG3 = c6.g(i14);
            jVar.f8537c = lVarG3;
            j.b(lVarG3);
            jVar.f8541g = cVarC4;
            i8.l lVarG4 = c6.g(i15);
            jVar.f8538d = lVarG4;
            j.b(lVarG4);
            jVar.f8542h = cVarC5;
            return jVar;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static j b(Context context, AttributeSet attributeSet, int i9, int i10) {
        a aVar = new a(0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, y4.a.f10838t, i9, i10);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        return a(context, resourceId, resourceId2, aVar);
    }

    public static c c(TypedArray typedArray, int i9, c cVar) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i9);
        if (typedValuePeekValue == null) {
            return cVar;
        }
        int i10 = typedValuePeekValue.type;
        if (i10 == 5) {
            return new a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
        }
        return i10 == 6 ? new h(typedValuePeekValue.getFraction(1.0f, 1.0f)) : cVar;
    }

    public final boolean d(RectF rectF) {
        boolean z = this.f8558l.getClass().equals(e.class) && this.f8556j.getClass().equals(e.class) && this.f8555i.getClass().equals(e.class) && this.f8557k.getClass().equals(e.class);
        float fA = this.f8551e.a(rectF);
        return z && ((this.f8552f.a(rectF) > fA ? 1 : (this.f8552f.a(rectF) == fA ? 0 : -1)) == 0 && (this.f8554h.a(rectF) > fA ? 1 : (this.f8554h.a(rectF) == fA ? 0 : -1)) == 0 && (this.f8553g.a(rectF) > fA ? 1 : (this.f8553g.a(rectF) == fA ? 0 : -1)) == 0) && ((this.f8548b instanceof i) && (this.f8547a instanceof i) && (this.f8549c instanceof i) && (this.f8550d instanceof i));
    }

    public final j e() {
        j jVar = new j();
        jVar.f8535a = new i();
        jVar.f8536b = new i();
        jVar.f8537c = new i();
        jVar.f8538d = new i();
        jVar.f8539e = new a(0.0f);
        jVar.f8540f = new a(0.0f);
        jVar.f8541g = new a(0.0f);
        jVar.f8542h = new a(0.0f);
        jVar.f8543i = c6.h();
        jVar.f8544j = c6.h();
        jVar.f8545k = c6.h();
        jVar.f8535a = this.f8547a;
        jVar.f8536b = this.f8548b;
        jVar.f8537c = this.f8549c;
        jVar.f8538d = this.f8550d;
        jVar.f8539e = this.f8551e;
        jVar.f8540f = this.f8552f;
        jVar.f8541g = this.f8553g;
        jVar.f8542h = this.f8554h;
        jVar.f8543i = this.f8555i;
        jVar.f8544j = this.f8556j;
        jVar.f8545k = this.f8557k;
        jVar.f8546l = this.f8558l;
        return jVar;
    }
}
