package androidx.constraintlayout.widget;

import a2.e;
import a2.h;
import a2.i;
import a2.l;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.j;
import b2.k;
import b2.n;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import d2.b;
import d2.c;
import d2.d;
import d2.f;
import d2.m;
import d2.p;
import d2.q;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {
    public static q J;
    public int A;
    public m B;
    public f C;
    public int D;
    public HashMap E;
    public final SparseArray F;
    public final n G;
    public int H;
    public int I;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final SparseArray f1166s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ArrayList f1167t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final a2.f f1168u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f1169v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f1170w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f1171x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f1172y;
    public boolean z;

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1166s = new SparseArray();
        this.f1167t = new ArrayList(4);
        this.f1168u = new a2.f();
        this.f1169v = 0;
        this.f1170w = 0;
        this.f1171x = Integer.MAX_VALUE;
        this.f1172y = Integer.MAX_VALUE;
        this.z = true;
        this.A = 257;
        this.B = null;
        this.C = null;
        this.D = -1;
        this.E = new HashMap();
        this.F = new SparseArray();
        this.G = new n(this, this);
        this.H = 0;
        this.I = 0;
        h(attributeSet, 0);
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int iMax2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    public static q getSharedValues() {
        if (J == null) {
            q qVar = new q();
            new SparseIntArray();
            new HashMap();
            J = qVar;
        }
        return J;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList arrayList = this.f1167t;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i9 = 0; i9 < size; i9++) {
                ((b) arrayList.get(i9)).getClass();
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = getChildAt(i10);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i11 = Integer.parseInt(strArrSplit[0]);
                        int i12 = Integer.parseInt(strArrSplit[1]);
                        int i13 = Integer.parseInt(strArrSplit[2]);
                        int i14 = (int) ((i11 / 1080.0f) * width);
                        int i15 = (int) ((i12 / 1920.0f) * height);
                        int i16 = (int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f9 = i14;
                        float f10 = i15;
                        float f11 = i14 + ((int) ((i13 / 1080.0f) * width));
                        canvas.drawLine(f9, f10, f11, f10, paint);
                        float f12 = i15 + i16;
                        canvas.drawLine(f11, f10, f11, f12, paint);
                        canvas.drawLine(f11, f12, f9, f12, paint);
                        canvas.drawLine(f9, f12, f9, f10, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f9, f10, f11, f12, paint);
                        canvas.drawLine(f9, f12, f11, f10, paint);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final void forceLayout() {
        this.z = true;
        super.forceLayout();
    }

    public final e g(View view) {
        if (view == this) {
            return this.f1168u;
        }
        if (view == null) {
            return null;
        }
        if (!(view.getLayoutParams() instanceof d)) {
            view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
            if (!(view.getLayoutParams() instanceof d)) {
                return null;
            }
        }
        return ((d) view.getLayoutParams()).f3857o0;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new d(-2, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        String str;
        Context context = getContext();
        d dVar = new d(context, attributeSet);
        dVar.f3828a = -1;
        dVar.f3830b = -1;
        dVar.f3832c = -1.0f;
        dVar.f3834d = -1;
        dVar.f3836e = -1;
        dVar.f3838f = -1;
        dVar.f3840g = -1;
        dVar.f3842h = -1;
        dVar.f3844i = -1;
        dVar.f3846j = -1;
        dVar.f3848k = -1;
        dVar.f3850l = -1;
        dVar.f3852m = -1;
        dVar.f3854n = -1;
        dVar.f3856o = -1;
        dVar.f3858p = 0;
        dVar.f3859q = 0.0f;
        dVar.f3860r = -1;
        dVar.f3861s = -1;
        dVar.f3862t = -1;
        dVar.f3863u = -1;
        dVar.f3864v = Integer.MIN_VALUE;
        dVar.f3865w = Integer.MIN_VALUE;
        dVar.f3866x = Integer.MIN_VALUE;
        dVar.f3867y = Integer.MIN_VALUE;
        dVar.z = Integer.MIN_VALUE;
        dVar.A = Integer.MIN_VALUE;
        dVar.B = Integer.MIN_VALUE;
        dVar.C = 0;
        dVar.D = 0.5f;
        dVar.E = 0.5f;
        dVar.F = null;
        dVar.G = -1.0f;
        dVar.H = -1.0f;
        dVar.I = 0;
        dVar.J = 0;
        dVar.K = 0;
        dVar.L = 0;
        dVar.M = 0;
        dVar.N = 0;
        dVar.O = 0;
        dVar.P = 0;
        dVar.Q = 1.0f;
        dVar.R = 1.0f;
        dVar.S = -1;
        dVar.T = -1;
        dVar.U = -1;
        dVar.V = false;
        dVar.W = false;
        dVar.X = null;
        dVar.Y = 0;
        dVar.Z = true;
        dVar.f3829a0 = true;
        dVar.f3831b0 = false;
        dVar.f3833c0 = false;
        dVar.f3835d0 = false;
        dVar.f3837e0 = -1;
        dVar.f3839f0 = -1;
        dVar.f3841g0 = -1;
        dVar.f3843h0 = -1;
        dVar.f3845i0 = Integer.MIN_VALUE;
        dVar.f3847j0 = Integer.MIN_VALUE;
        dVar.f3849k0 = 0.5f;
        dVar.f3857o0 = new e();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p.f3968b);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i9 = 0; i9 < indexCount; i9++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i9);
            int i10 = c.f3827a.get(index);
            switch (i10) {
                case 1:
                    dVar.U = typedArrayObtainStyledAttributes.getInt(index, dVar.U);
                    continue;
                    break;
                case 2:
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, dVar.f3856o);
                    dVar.f3856o = resourceId;
                    if (resourceId == -1) {
                        dVar.f3856o = typedArrayObtainStyledAttributes.getInt(index, -1);
                    } else {
                        continue;
                    }
                    break;
                case 3:
                    dVar.f3858p = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, dVar.f3858p);
                    continue;
                    break;
                case 4:
                    float f9 = typedArrayObtainStyledAttributes.getFloat(index, dVar.f3859q) % 360.0f;
                    dVar.f3859q = f9;
                    if (f9 < 0.0f) {
                        dVar.f3859q = (360.0f - f9) % 360.0f;
                    } else {
                        continue;
                    }
                    break;
                case 5:
                    dVar.f3828a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, dVar.f3828a);
                    continue;
                    break;
                case 6:
                    dVar.f3830b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, dVar.f3830b);
                    continue;
                    break;
                case 7:
                    dVar.f3832c = typedArrayObtainStyledAttributes.getFloat(index, dVar.f3832c);
                    continue;
                    break;
                case NezukoMenu.$stable /* 8 */:
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, dVar.f3834d);
                    dVar.f3834d = resourceId2;
                    if (resourceId2 == -1) {
                        dVar.f3834d = typedArrayObtainStyledAttributes.getInt(index, -1);
                    } else {
                        continue;
                    }
                    break;
                case 9:
                    int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, dVar.f3836e);
                    dVar.f3836e = resourceId3;
                    if (resourceId3 == -1) {
                        dVar.f3836e = typedArrayObtainStyledAttributes.getInt(index, -1);
                    } else {
                        continue;
                    }
                    break;
                case 10:
                    int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, dVar.f3838f);
                    dVar.f3838f = resourceId4;
                    if (resourceId4 == -1) {
                        dVar.f3838f = typedArrayObtainStyledAttributes.getInt(index, -1);
                    } else {
                        continue;
                    }
                    break;
                case 11:
                    int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, dVar.f3840g);
                    dVar.f3840g = resourceId5;
                    if (resourceId5 == -1) {
                        dVar.f3840g = typedArrayObtainStyledAttributes.getInt(index, -1);
                    } else {
                        continue;
                    }
                    break;
                case 12:
                    int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, dVar.f3842h);
                    dVar.f3842h = resourceId6;
                    if (resourceId6 == -1) {
                        dVar.f3842h = typedArrayObtainStyledAttributes.getInt(index, -1);
                    } else {
                        continue;
                    }
                    break;
                case 13:
                    int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, dVar.f3844i);
                    dVar.f3844i = resourceId7;
                    if (resourceId7 == -1) {
                        dVar.f3844i = typedArrayObtainStyledAttributes.getInt(index, -1);
                    } else {
                        continue;
                    }
                    break;
                case 14:
                    int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, dVar.f3846j);
                    dVar.f3846j = resourceId8;
                    if (resourceId8 == -1) {
                        dVar.f3846j = typedArrayObtainStyledAttributes.getInt(index, -1);
                    } else {
                        continue;
                    }
                    break;
                case 15:
                    int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, dVar.f3848k);
                    dVar.f3848k = resourceId9;
                    if (resourceId9 == -1) {
                        dVar.f3848k = typedArrayObtainStyledAttributes.getInt(index, -1);
                    } else {
                        continue;
                    }
                    break;
                case 16:
                    int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, dVar.f3850l);
                    dVar.f3850l = resourceId10;
                    if (resourceId10 == -1) {
                        dVar.f3850l = typedArrayObtainStyledAttributes.getInt(index, -1);
                    } else {
                        continue;
                    }
                    break;
                case 17:
                    int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, dVar.f3860r);
                    dVar.f3860r = resourceId11;
                    if (resourceId11 == -1) {
                        dVar.f3860r = typedArrayObtainStyledAttributes.getInt(index, -1);
                    } else {
                        continue;
                    }
                    break;
                case 18:
                    int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, dVar.f3861s);
                    dVar.f3861s = resourceId12;
                    if (resourceId12 == -1) {
                        dVar.f3861s = typedArrayObtainStyledAttributes.getInt(index, -1);
                    } else {
                        continue;
                    }
                    break;
                case 19:
                    int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, dVar.f3862t);
                    dVar.f3862t = resourceId13;
                    if (resourceId13 == -1) {
                        dVar.f3862t = typedArrayObtainStyledAttributes.getInt(index, -1);
                    } else {
                        continue;
                    }
                    break;
                case 20:
                    int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, dVar.f3863u);
                    dVar.f3863u = resourceId14;
                    if (resourceId14 == -1) {
                        dVar.f3863u = typedArrayObtainStyledAttributes.getInt(index, -1);
                    } else {
                        continue;
                    }
                    break;
                case 21:
                    dVar.f3864v = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, dVar.f3864v);
                    continue;
                    break;
                case 22:
                    dVar.f3865w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, dVar.f3865w);
                    continue;
                    break;
                case 23:
                    dVar.f3866x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, dVar.f3866x);
                    continue;
                    break;
                case 24:
                    dVar.f3867y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, dVar.f3867y);
                    continue;
                    break;
                case 25:
                    dVar.z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, dVar.z);
                    continue;
                    break;
                case 26:
                    dVar.A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, dVar.A);
                    continue;
                    break;
                case 27:
                    dVar.V = typedArrayObtainStyledAttributes.getBoolean(index, dVar.V);
                    continue;
                    break;
                case 28:
                    dVar.W = typedArrayObtainStyledAttributes.getBoolean(index, dVar.W);
                    continue;
                    break;
                case 29:
                    dVar.D = typedArrayObtainStyledAttributes.getFloat(index, dVar.D);
                    continue;
                    break;
                case 30:
                    dVar.E = typedArrayObtainStyledAttributes.getFloat(index, dVar.E);
                    continue;
                    break;
                case 31:
                    int i11 = typedArrayObtainStyledAttributes.getInt(index, 0);
                    dVar.K = i11;
                    if (i11 == 1) {
                        str = "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.";
                        break;
                    }
                    break;
                case 32:
                    int i12 = typedArrayObtainStyledAttributes.getInt(index, 0);
                    dVar.L = i12;
                    if (i12 == 1) {
                        str = "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.";
                        break;
                    }
                    break;
                case 33:
                    try {
                        dVar.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, dVar.M);
                        continue;
                    } catch (Exception unused) {
                        if (typedArrayObtainStyledAttributes.getInt(index, dVar.M) == -2) {
                            dVar.M = -2;
                        }
                    }
                    break;
                case 34:
                    try {
                        dVar.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, dVar.O);
                        continue;
                    } catch (Exception unused2) {
                        if (typedArrayObtainStyledAttributes.getInt(index, dVar.O) == -2) {
                            dVar.O = -2;
                        }
                    }
                    break;
                case 35:
                    dVar.Q = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, dVar.Q));
                    dVar.K = 2;
                    continue;
                    break;
                case 36:
                    try {
                        dVar.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, dVar.N);
                        continue;
                    } catch (Exception unused3) {
                        if (typedArrayObtainStyledAttributes.getInt(index, dVar.N) == -2) {
                            dVar.N = -2;
                        }
                    }
                    break;
                case 37:
                    try {
                        dVar.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, dVar.P);
                        continue;
                    } catch (Exception unused4) {
                        if (typedArrayObtainStyledAttributes.getInt(index, dVar.P) == -2) {
                            dVar.P = -2;
                        }
                    }
                    break;
                case 38:
                    dVar.R = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, dVar.R));
                    dVar.L = 2;
                    continue;
                    break;
                default:
                    switch (i10) {
                        case 44:
                            m.h(dVar, typedArrayObtainStyledAttributes.getString(index));
                            break;
                        case 45:
                            dVar.G = typedArrayObtainStyledAttributes.getFloat(index, dVar.G);
                            break;
                        case 46:
                            dVar.H = typedArrayObtainStyledAttributes.getFloat(index, dVar.H);
                            break;
                        case 47:
                            dVar.I = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case 48:
                            dVar.J = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case 49:
                            dVar.S = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, dVar.S);
                            break;
                        case 50:
                            dVar.T = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, dVar.T);
                            break;
                        case 51:
                            dVar.X = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 52:
                            int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, dVar.f3852m);
                            dVar.f3852m = resourceId15;
                            if (resourceId15 == -1) {
                                dVar.f3852m = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            break;
                        case 53:
                            int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(index, dVar.f3854n);
                            dVar.f3854n = resourceId16;
                            if (resourceId16 == -1) {
                                dVar.f3854n = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            break;
                        case 54:
                            dVar.C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, dVar.C);
                            break;
                        case 55:
                            dVar.B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, dVar.B);
                            break;
                        default:
                            switch (i10) {
                                case 64:
                                    m.g(dVar, typedArrayObtainStyledAttributes, index, 0);
                                    break;
                                case 65:
                                    m.g(dVar, typedArrayObtainStyledAttributes, index, 1);
                                    break;
                                case 66:
                                    dVar.Y = typedArrayObtainStyledAttributes.getInt(index, dVar.Y);
                                    continue;
                            }
                            break;
                    }
                    break;
            }
            Log.e("ConstraintLayout", str);
        }
        typedArrayObtainStyledAttributes.recycle();
        dVar.a();
        return dVar;
    }

    public int getMaxHeight() {
        return this.f1172y;
    }

    public int getMaxWidth() {
        return this.f1171x;
    }

    public int getMinHeight() {
        return this.f1170w;
    }

    public int getMinWidth() {
        return this.f1169v;
    }

    public int getOptimizationLevel() {
        return this.f1168u.C0;
    }

    public final void h(AttributeSet attributeSet, int i9) {
        a2.f fVar = this.f1168u;
        fVar.f176e0 = this;
        n nVar = this.G;
        fVar.f210t0 = nVar;
        fVar.f208r0.f2264f = nVar;
        this.f1166s.put(getId(), this);
        this.B = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, p.f3968b, i9, 0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 16) {
                    this.f1169v = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1169v);
                } else if (index == 17) {
                    this.f1170w = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1170w);
                } else if (index == 14) {
                    this.f1171x = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1171x);
                } else if (index == 15) {
                    this.f1172y = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1172y);
                } else if (index == 112) {
                    this.A = typedArrayObtainStyledAttributes.getInt(index, this.A);
                } else if (index == 55) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            i(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.C = null;
                        }
                    }
                } else if (index == 34) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        m mVar = new m();
                        this.B = mVar;
                        mVar.e(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.B = null;
                    }
                    this.D = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        fVar.C0 = this.A;
        y1.d.f10711p = fVar.S(512);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0071  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void i(int i9) {
        Context context = getContext();
        f fVar = new f();
        fVar.f3873a = new SparseArray();
        fVar.f3874b = new SparseArray();
        XmlResourceParser xml = context.getResources().getXml(i9);
        try {
            int eventType = xml.getEventType();
            j jVar = null;
            while (true) {
                byte b9 = 1;
                if (eventType != 1) {
                    if (eventType == 0) {
                        xml.getName();
                    } else if (eventType == 2) {
                        String name = xml.getName();
                        switch (name.hashCode()) {
                            case -1349929691:
                                if (!name.equals("ConstraintSet")) {
                                    b9 = -1;
                                } else {
                                    b9 = 4;
                                }
                                break;
                            case 80204913:
                                if (!name.equals("State")) {
                                    b9 = -1;
                                } else {
                                    b9 = 2;
                                }
                                break;
                            case 1382829617:
                                if (!name.equals("StateSet")) {
                                    b9 = -1;
                                }
                                break;
                            case 1657696882:
                                if (!name.equals("layoutDescription")) {
                                    b9 = -1;
                                } else {
                                    b9 = 0;
                                }
                                break;
                            case 1901439077:
                                if (!name.equals("Variant")) {
                                    b9 = -1;
                                } else {
                                    b9 = 3;
                                }
                                break;
                            default:
                                b9 = -1;
                                break;
                        }
                        if (b9 == 2) {
                            jVar = new j(context, xml);
                            fVar.f3873a.put(jVar.f590s, jVar);
                        } else if (b9 == 3) {
                            d2.e eVar = new d2.e(context, xml);
                            if (jVar != null) {
                                ((ArrayList) jVar.f592u).add(eVar);
                            }
                        } else if (b9 == 4) {
                            fVar.a(context, xml);
                        }
                    }
                    eventType = xml.next();
                }
                this.C = fVar;
                return;
            }
        } catch (IOException e9) {
            e9.printStackTrace();
        } catch (XmlPullParserException e10) {
            e10.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01be  */
    /* JADX WARN: Code duplicated, block: B:106:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:110:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:114:0x01f2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:157:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:159:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:161:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:166:0x0321  */
    /* JADX WARN: Code duplicated, block: B:175:0x033e  */
    /* JADX WARN: Code duplicated, block: B:197:0x037a  */
    /* JADX WARN: Code duplicated, block: B:199:0x038a  */
    /* JADX WARN: Code duplicated, block: B:202:0x0396 A[LOOP:11: B:200:0x0390->B:202:0x0396, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:204:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:207:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:208:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:210:0x0403  */
    /* JADX WARN: Code duplicated, block: B:211:0x040c  */
    /* JADX WARN: Code duplicated, block: B:213:0x040f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:214:0x0411  */
    /* JADX WARN: Code duplicated, block: B:215:0x0413  */
    /* JADX WARN: Code duplicated, block: B:217:0x0416  */
    /* JADX WARN: Code duplicated, block: B:218:0x0418  */
    /* JADX WARN: Code duplicated, block: B:220:0x041d  */
    /* JADX WARN: Code duplicated, block: B:222:0x0429  */
    /* JADX WARN: Code duplicated, block: B:226:0x0430  */
    /* JADX WARN: Code duplicated, block: B:228:0x0441  */
    /* JADX WARN: Code duplicated, block: B:230:0x044d  */
    /* JADX WARN: Code duplicated, block: B:231:0x0451  */
    /* JADX WARN: Code duplicated, block: B:249:0x047f  */
    /* JADX WARN: Code duplicated, block: B:255:0x048b  */
    /* JADX WARN: Code duplicated, block: B:257:0x048e  */
    /* JADX WARN: Code duplicated, block: B:26:0x00ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x00af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:283:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:286:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:290:0x04de A[LOOP:4: B:289:0x04dc->B:290:0x04de, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:293:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:295:0x04ef A[LOOP:5: B:294:0x04ed->B:295:0x04ef, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:298:0x050d  */
    /* JADX WARN: Code duplicated, block: B:300:0x0512  */
    /* JADX WARN: Code duplicated, block: B:302:0x0519  */
    /* JADX WARN: Code duplicated, block: B:304:0x051c  */
    /* JADX WARN: Code duplicated, block: B:307:0x0522  */
    /* JADX WARN: Code duplicated, block: B:308:0x0524  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:311:0x0545  */
    /* JADX WARN: Code duplicated, block: B:313:0x0553  */
    /* JADX WARN: Code duplicated, block: B:314:0x0559  */
    /* JADX WARN: Code duplicated, block: B:316:0x0578  */
    /* JADX WARN: Code duplicated, block: B:318:0x057d  */
    /* JADX WARN: Code duplicated, block: B:31:0x00be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:323:0x059f  */
    /* JADX WARN: Code duplicated, block: B:325:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:329:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:335:0x05dc  */
    /* JADX WARN: Code duplicated, block: B:337:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:339:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:341:0x05f2  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:358:0x062c  */
    /* JADX WARN: Code duplicated, block: B:35:0x00cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:361:0x063e  */
    /* JADX WARN: Code duplicated, block: B:363:0x0643  */
    /* JADX WARN: Code duplicated, block: B:366:0x0662  */
    /* JADX WARN: Code duplicated, block: B:368:0x0665  */
    /* JADX WARN: Code duplicated, block: B:370:0x0668  */
    /* JADX WARN: Code duplicated, block: B:372:0x066d  */
    /* JADX WARN: Code duplicated, block: B:375:0x068c  */
    /* JADX WARN: Code duplicated, block: B:377:0x068f  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:380:0x0694  */
    /* JADX WARN: Code duplicated, block: B:383:0x069a  */
    /* JADX WARN: Code duplicated, block: B:387:0x06ae A[LOOP:7: B:333:0x05d9->B:387:0x06ae, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:391:0x06c5  */
    /* JADX WARN: Code duplicated, block: B:399:0x01b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:408:0x036d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:423:0x04cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:429:0x06be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:430:0x06c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0115  */
    /* JADX WARN: Code duplicated, block: B:48:0x0118  */
    /* JADX WARN: Code duplicated, block: B:51:0x011f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0122  */
    /* JADX WARN: Code duplicated, block: B:55:0x0147  */
    /* JADX WARN: Code duplicated, block: B:59:0x0150  */
    /* JADX WARN: Code duplicated, block: B:62:0x0154  */
    /* JADX WARN: Code duplicated, block: B:64:0x0157  */
    /* JADX WARN: Code duplicated, block: B:66:0x0167  */
    /* JADX WARN: Code duplicated, block: B:68:0x016b  */
    /* JADX WARN: Code duplicated, block: B:71:0x0171  */
    /* JADX WARN: Code duplicated, block: B:72:0x0173  */
    /* JADX WARN: Code duplicated, block: B:74:0x0176 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:78:0x0181  */
    /* JADX WARN: Code duplicated, block: B:81:0x0188 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:83:0x018e  */
    /* JADX WARN: Code duplicated, block: B:96:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:98:0x01b4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:99:0x01b6 A[ADDED_TO_REGION] */
    /* JADX WARN: Instruction removed from duplicated block: B:28:0x00b1, please report this as an issue */
    public final void j(a2.f fVar, int i9, int i10, int i11) {
        int iMax;
        int i12;
        int iMax2;
        int i13;
        int iO;
        b2.e eVar;
        int i14;
        int[] iArr;
        int i15;
        int i16;
        d.e eVar2;
        n nVar;
        int size;
        int iO2;
        int iL;
        boolean zB;
        boolean z;
        int i17;
        boolean z8;
        boolean z9;
        n nVar2;
        int i18;
        int i19;
        boolean zQ;
        int i20;
        int size2;
        int i21;
        int i22;
        int i23;
        a2.f fVar2;
        int[] iArr2;
        boolean z10;
        boolean z11;
        int iMax3;
        int iMax4;
        int i24;
        boolean z12;
        n nVar3;
        int i25;
        boolean z13;
        int i26;
        n nVar4;
        int i27;
        e eVar3;
        int iO3;
        int iL2;
        int i28;
        boolean zX;
        int iO4;
        n nVar5;
        int iL3;
        e eVar4;
        int iO5;
        int iL4;
        n nVar6;
        int iO6;
        boolean z14;
        int iL5;
        boolean z15;
        int size3;
        n nVar7;
        int i29;
        ConstraintLayout constraintLayout;
        int childCount;
        int i30;
        ArrayList arrayList;
        int size4;
        int i31;
        e eVar5;
        int iK;
        boolean z16;
        k kVar;
        b2.m mVar;
        int iMin;
        int iMin2;
        boolean z17;
        a2.f fVar3;
        int i32;
        int i33;
        int i34;
        boolean zQ2;
        boolean z18;
        boolean z19;
        int i35;
        int i36;
        int[] iArr3;
        int i37;
        int i38;
        boolean z20;
        Iterator it;
        boolean z21;
        b2.p pVar;
        int i39;
        e eVar6;
        int[] iArr4;
        boolean z22;
        boolean z23;
        boolean z24;
        a2.f fVar4 = fVar;
        int mode = View.MeasureSpec.getMode(i10);
        int size5 = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size6 = View.MeasureSpec.getSize(i11);
        int iMax5 = Math.max(0, getPaddingTop());
        int iMax6 = Math.max(0, getPaddingBottom());
        int i40 = iMax5 + iMax6;
        int paddingWidth = getPaddingWidth();
        n nVar8 = this.G;
        nVar8.f2286a = iMax5;
        nVar8.f2287b = iMax6;
        nVar8.f2288c = paddingWidth;
        nVar8.f2289d = i40;
        nVar8.f2290e = i10;
        nVar8.f2291f = i11;
        int iMax7 = Math.max(0, getPaddingStart());
        int iMax8 = Math.max(0, getPaddingEnd());
        if (iMax7 <= 0 && iMax8 <= 0) {
            iMax7 = Math.max(0, getPaddingLeft());
        } else if ((getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection()) {
            iMax7 = iMax8;
        }
        int i41 = size5 - paddingWidth;
        int i42 = size6 - i40;
        int i43 = nVar8.f2289d;
        int i44 = nVar8.f2288c;
        int childCount2 = getChildCount();
        if (mode == Integer.MIN_VALUE) {
            if (childCount2 != 0) {
                iMax = i41;
            }
            i12 = 2;
            if (mode2 != Integer.MIN_VALUE) {
                if (childCount2 == 0) {
                    iMax2 = i42;
                }
                i13 = 2;
                iO = fVar.o();
                eVar = fVar4.f208r0;
                i14 = iMax;
                if (i14 == iO) {
                    eVar.f2261c = true;
                } else {
                    eVar.f2261c = true;
                }
                fVar4.X = 0;
                fVar4.Y = 0;
                int i45 = this.f1171x - i44;
                iArr = fVar4.B;
                iArr[0] = i45;
                iArr[1] = this.f1172y - i43;
                fVar4.f168a0 = 0;
                fVar4.f170b0 = 0;
                fVar4.I(i12);
                fVar4.K(i14);
                fVar4.J(i13);
                fVar4.H(iMax2);
                i15 = this.f1169v - i44;
                if (i15 < 0) {
                    fVar4.f168a0 = 0;
                } else {
                    fVar4.f168a0 = i15;
                }
                i16 = this.f1170w - i43;
                if (i16 < 0) {
                    fVar4.f170b0 = 0;
                } else {
                    fVar4.f170b0 = i16;
                }
                fVar4.f213w0 = iMax7;
                fVar4.f214x0 = iMax5;
                eVar2 = fVar4.f207q0;
                eVar2.getClass();
                nVar = fVar4.f210t0;
                size = fVar4.f254p0.size();
                iO2 = fVar.o();
                iL = fVar.l();
                zB = l.b(i9, 128);
                if (zB) {
                    z = true;
                } else {
                    z = true;
                }
                if (z) {
                    i39 = 0;
                    while (true) {
                        if (i39 < size) {
                            eVar6 = (e) fVar4.f254p0.get(i39);
                            iArr4 = eVar6.f196o0;
                            if (iArr4[0] == 3) {
                                z22 = true;
                            } else {
                                z22 = false;
                            }
                            if (iArr4[1] == 3) {
                                z23 = true;
                            } else {
                                z23 = false;
                            }
                            if (z22) {
                                z24 = false;
                            } else {
                                z24 = false;
                            }
                            if (!eVar6.v()) {
                            }
                            i17 = 1073741824;
                            z = false;
                        } else {
                            i17 = 1073741824;
                        }
                    }
                } else {
                    i17 = 1073741824;
                }
                z8 = ((mode != i17 && mode2 == i17) || zB) & z;
                if (z8) {
                    iMin = Math.min(iArr[0], i41);
                    iMin2 = Math.min(iArr[1], i42);
                    if (mode == 1073741824) {
                        fVar4.K(iMin);
                        fVar4.f208r0.f2260b = true;
                    }
                    if (mode2 == 1073741824) {
                        fVar4.H(iMin2);
                        fVar4.f208r0.f2260b = true;
                    }
                    if (mode == 1073741824) {
                        z9 = z8;
                        nVar2 = nVar;
                        iO2 = iO2;
                        i18 = iL;
                        z17 = eVar.f2260b;
                        fVar3 = eVar.f2259a;
                        if (z17) {
                            for (e eVar7 : fVar3.f254p0) {
                                eVar7.i();
                                eVar7.f167a = false;
                                k kVar2 = eVar7.f173d;
                                kVar2.f2304e.f2276j = false;
                                kVar2.f2306g = false;
                                kVar2.n();
                                b2.m mVar2 = eVar7.f175e;
                                mVar2.f2304e.f2276j = false;
                                mVar2.f2306g = false;
                                mVar2.m();
                            }
                            i32 = 0;
                            fVar3.i();
                            fVar3.f167a = false;
                            k kVar3 = fVar3.f173d;
                            kVar3.f2304e.f2276j = false;
                            kVar3.f2306g = false;
                            kVar3.n();
                            b2.m mVar3 = fVar3.f175e;
                            mVar3.f2304e.f2276j = false;
                            mVar3.f2306g = false;
                            mVar3.m();
                            eVar.c();
                        } else {
                            i32 = 0;
                        }
                        eVar.b(eVar.f2262d);
                        fVar3.X = i32;
                        fVar3.Y = i32;
                        fVar3.f173d.f2307h.d(i32);
                        fVar3.f175e.f2307h.d(i32);
                        i33 = 1073741824;
                        if (mode == 1073741824) {
                            i34 = 1;
                            zQ2 = fVar4.Q(i32, zB) & true;
                            i19 = 1;
                        } else {
                            i34 = 1;
                            i19 = 0;
                            zQ2 = true;
                        }
                        if (mode2 == 1073741824) {
                            zQ = zQ2 & fVar4.Q(i34, zB);
                            i19++;
                        } else {
                            zQ = zQ2;
                        }
                    } else {
                        z9 = z8;
                        nVar2 = nVar;
                        iO2 = iO2;
                        i18 = iL;
                        z17 = eVar.f2260b;
                        fVar3 = eVar.f2259a;
                        if (z17) {
                            while (r0.hasNext()) {
                                eVar7.i();
                                eVar7.f167a = false;
                                k kVar4 = eVar7.f173d;
                                kVar4.f2304e.f2276j = false;
                                kVar4.f2306g = false;
                                kVar4.n();
                                b2.m mVar4 = eVar7.f175e;
                                mVar4.f2304e.f2276j = false;
                                mVar4.f2306g = false;
                                mVar4.m();
                            }
                            i32 = 0;
                            fVar3.i();
                            fVar3.f167a = false;
                            k kVar5 = fVar3.f173d;
                            kVar5.f2304e.f2276j = false;
                            kVar5.f2306g = false;
                            kVar5.n();
                            b2.m mVar5 = fVar3.f175e;
                            mVar5.f2304e.f2276j = false;
                            mVar5.f2306g = false;
                            mVar5.m();
                            eVar.c();
                        } else {
                            i32 = 0;
                        }
                        eVar.b(eVar.f2262d);
                        fVar3.X = i32;
                        fVar3.Y = i32;
                        fVar3.f173d.f2307h.d(i32);
                        fVar3.f175e.f2307h.d(i32);
                        i33 = 1073741824;
                        if (mode == 1073741824) {
                            i34 = 1;
                            zQ2 = fVar4.Q(i32, zB) & true;
                            i19 = 1;
                        } else {
                            i34 = 1;
                            i19 = 0;
                            zQ2 = true;
                        }
                        if (mode2 == 1073741824) {
                            zQ = zQ2 & fVar4.Q(i34, zB);
                            i19++;
                        } else {
                            zQ = zQ2;
                        }
                    }
                    if (zQ) {
                        if (mode == i33) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        if (mode2 == i33) {
                            z19 = true;
                        } else {
                            z19 = false;
                        }
                        fVar4.L(z18, z19);
                    }
                } else {
                    z9 = z8;
                    nVar2 = nVar;
                    iO2 = iO2;
                    i18 = iL;
                    i19 = 0;
                    zQ = false;
                }
                if (zQ) {
                }
                i20 = fVar4.C0;
                if (size > 0) {
                    size3 = fVar4.f254p0.size();
                    boolean zS = fVar4.S(64);
                    nVar7 = fVar4.f210t0;
                    for (i29 = 0; i29 < size3; i29++) {
                        eVar5 = (e) fVar4.f254p0.get(i29);
                        if (!(eVar5 instanceof i)) {
                            iK = eVar5.k(0);
                            int iK2 = eVar5.k(1);
                            if (iK == 3) {
                                z16 = false;
                            } else {
                                z16 = false;
                            }
                            if (!z16) {
                                if (z16) {
                                    eVar2.x(0, eVar5, nVar7);
                                }
                            } else if (z16) {
                                eVar2.x(0, eVar5, nVar7);
                            }
                        }
                    }
                    constraintLayout = (ConstraintLayout) nVar7.f2292g;
                    childCount = constraintLayout.getChildCount();
                    for (i30 = 0; i30 < childCount; i30++) {
                        constraintLayout.getChildAt(i30);
                    }
                    arrayList = constraintLayout.f1167t;
                    size4 = arrayList.size();
                    if (size4 > 0) {
                        for (i31 = 0; i31 < size4; i31++) {
                            ((b) arrayList.get(i31)).getClass();
                        }
                    }
                }
                eVar2.B(fVar4);
                size2 = ((ArrayList) eVar2.f3639t).size();
                i21 = iO2;
                i22 = i18;
                if (size > 0) {
                    eVar2.A(fVar4, 0, i21, i22);
                }
                if (size2 > 0) {
                    iArr2 = fVar4.f196o0;
                    if (iArr2[0] == 2) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (iArr2[1] == 2) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    iMax3 = Math.max(fVar.o(), ((a2.f) eVar2.f3641v).f168a0);
                    iMax4 = Math.max(fVar.l(), ((a2.f) eVar2.f3641v).f170b0);
                    i24 = 0;
                    z12 = false;
                    while (i24 < size2) {
                        eVar4 = (e) ((ArrayList) eVar2.f3639t).get(i24);
                        if (eVar4 instanceof h) {
                            iO5 = eVar4.o();
                            iL4 = eVar4.l();
                            nVar6 = nVar2;
                            boolean zX2 = z12 | eVar2.x(1, eVar4, nVar6);
                            iO6 = eVar4.o();
                            z14 = zX2;
                            iL5 = eVar4.l();
                            if (iO6 != iO5) {
                                eVar4.K(iO6);
                                if (z10) {
                                    iMax3 = Math.max(iMax3, eVar4.j(4).e() + eVar4.p() + eVar4.T);
                                }
                                z14 = true;
                            }
                            if (iL5 != iL4) {
                                eVar4.H(iL5);
                                if (z11) {
                                    iMax4 = Math.max(iMax4, eVar4.j(5).e() + eVar4.q() + eVar4.U);
                                }
                                z15 = true;
                            } else {
                                z15 = z14;
                            }
                            z12 = ((h) eVar4).f242x0 | z15;
                        } else {
                            nVar6 = nVar2;
                        }
                        i24++;
                        nVar2 = nVar6;
                        i20 = i20;
                    }
                    i23 = i20;
                    nVar3 = nVar2;
                    i25 = 0;
                    while (true) {
                        if (i25 < 2) {
                            z13 = z12;
                            i26 = 0;
                            while (i26 < size2) {
                                eVar3 = (e) ((ArrayList) eVar2.f3639t).get(i26);
                                if (eVar3 instanceof a2.j) {
                                    iO3 = eVar3.o();
                                    iL2 = eVar3.l();
                                    i28 = size2;
                                    int i46 = eVar3.Z;
                                    zX = eVar2.x(i25 == 1 ? 2 : 1, eVar3, nVar3) | z13;
                                    iO4 = eVar3.o();
                                    nVar5 = nVar3;
                                    iL3 = eVar3.l();
                                    if (iO4 != iO3) {
                                        eVar3.K(iO4);
                                        if (!z10) {
                                        }
                                        zX = true;
                                    }
                                    if (iL3 != iL2) {
                                        eVar3.H(iL3);
                                        if (!z11) {
                                        }
                                        zX = true;
                                    }
                                    if (eVar3.D) {
                                        z13 = zX;
                                    } else {
                                        z13 = zX;
                                    }
                                } else {
                                    iO3 = eVar3.o();
                                    iL2 = eVar3.l();
                                    i28 = size2;
                                    int i47 = eVar3.Z;
                                    zX = eVar2.x(i25 == 1 ? 2 : 1, eVar3, nVar3) | z13;
                                    iO4 = eVar3.o();
                                    nVar5 = nVar3;
                                    iL3 = eVar3.l();
                                    if (iO4 != iO3) {
                                        eVar3.K(iO4);
                                        if (!z10) {
                                        }
                                        zX = true;
                                    }
                                    if (iL3 != iL2) {
                                        eVar3.H(iL3);
                                        if (!z11) {
                                        }
                                        zX = true;
                                    }
                                    if (eVar3.D) {
                                        z13 = zX;
                                    } else {
                                        z13 = zX;
                                    }
                                }
                                i26++;
                                size2 = i28;
                                nVar3 = nVar5;
                            }
                            nVar4 = nVar3;
                            i27 = size2;
                            if (z13) {
                                fVar2 = fVar;
                                break;
                            }
                            i25++;
                            eVar2.A(fVar, i25, i21, i22);
                            fVar4 = fVar;
                            size2 = i27;
                            nVar3 = nVar4;
                            z12 = false;
                        }
                    }
                    fVar2.C0 = i23;
                    y1.d.f10711p = fVar2.S(512);
                }
                i23 = i20;
                fVar2 = fVar4;
                fVar2.C0 = i23;
                y1.d.f10711p = fVar2.S(512);
            }
            if (mode2 != 0) {
                if (mode2 != 1073741824) {
                    iMax2 = Math.min(this.f1172y - i43, i42);
                    i13 = 1;
                }
                iO = fVar.o();
                eVar = fVar4.f208r0;
                i14 = iMax;
                if (i14 == iO) {
                    eVar.f2261c = true;
                } else {
                    eVar.f2261c = true;
                }
                fVar4.X = 0;
                fVar4.Y = 0;
                int i48 = this.f1171x - i44;
                iArr = fVar4.B;
                iArr[0] = i48;
                iArr[1] = this.f1172y - i43;
                fVar4.f168a0 = 0;
                fVar4.f170b0 = 0;
                fVar4.I(i12);
                fVar4.K(i14);
                fVar4.J(i13);
                fVar4.H(iMax2);
                i15 = this.f1169v - i44;
                if (i15 < 0) {
                    fVar4.f168a0 = 0;
                } else {
                    fVar4.f168a0 = i15;
                }
                i16 = this.f1170w - i43;
                if (i16 < 0) {
                    fVar4.f170b0 = 0;
                } else {
                    fVar4.f170b0 = i16;
                }
                fVar4.f213w0 = iMax7;
                fVar4.f214x0 = iMax5;
                eVar2 = fVar4.f207q0;
                eVar2.getClass();
                nVar = fVar4.f210t0;
                size = fVar4.f254p0.size();
                iO2 = fVar.o();
                iL = fVar.l();
                zB = l.b(i9, 128);
                if (zB) {
                    z = true;
                } else {
                    z = true;
                }
                if (z) {
                    i39 = 0;
                    while (true) {
                        if (i39 < size) {
                            eVar6 = (e) fVar4.f254p0.get(i39);
                            iArr4 = eVar6.f196o0;
                            if (iArr4[0] == 3) {
                                z22 = true;
                            } else {
                                z22 = false;
                            }
                            if (iArr4[1] == 3) {
                                z23 = true;
                            } else {
                                z23 = false;
                            }
                            if (z22) {
                                z24 = false;
                            } else {
                                z24 = false;
                            }
                            if (!eVar6.v()) {
                            }
                            i17 = 1073741824;
                            z = false;
                        } else {
                            i17 = 1073741824;
                        }
                    }
                } else {
                    i17 = 1073741824;
                }
                z8 = ((mode != i17 && mode2 == i17) || zB) & z;
                if (z8) {
                    iMin = Math.min(iArr[0], i41);
                    iMin2 = Math.min(iArr[1], i42);
                    if (mode == 1073741824) {
                        fVar4.K(iMin);
                        fVar4.f208r0.f2260b = true;
                    }
                    if (mode2 == 1073741824) {
                        fVar4.H(iMin2);
                        fVar4.f208r0.f2260b = true;
                    }
                    if (mode == 1073741824) {
                        z9 = z8;
                        nVar2 = nVar;
                        iO2 = iO2;
                        i18 = iL;
                        z17 = eVar.f2260b;
                        fVar3 = eVar.f2259a;
                        if (z17) {
                            while (r0.hasNext()) {
                                eVar7.i();
                                eVar7.f167a = false;
                                k kVar6 = eVar7.f173d;
                                kVar6.f2304e.f2276j = false;
                                kVar6.f2306g = false;
                                kVar6.n();
                                b2.m mVar6 = eVar7.f175e;
                                mVar6.f2304e.f2276j = false;
                                mVar6.f2306g = false;
                                mVar6.m();
                            }
                            i32 = 0;
                            fVar3.i();
                            fVar3.f167a = false;
                            k kVar7 = fVar3.f173d;
                            kVar7.f2304e.f2276j = false;
                            kVar7.f2306g = false;
                            kVar7.n();
                            b2.m mVar7 = fVar3.f175e;
                            mVar7.f2304e.f2276j = false;
                            mVar7.f2306g = false;
                            mVar7.m();
                            eVar.c();
                        } else {
                            i32 = 0;
                        }
                        eVar.b(eVar.f2262d);
                        fVar3.X = i32;
                        fVar3.Y = i32;
                        fVar3.f173d.f2307h.d(i32);
                        fVar3.f175e.f2307h.d(i32);
                        i33 = 1073741824;
                        if (mode == 1073741824) {
                            i34 = 1;
                            zQ2 = fVar4.Q(i32, zB) & true;
                            i19 = 1;
                        } else {
                            i34 = 1;
                            i19 = 0;
                            zQ2 = true;
                        }
                        if (mode2 == 1073741824) {
                            zQ = zQ2 & fVar4.Q(i34, zB);
                            i19++;
                        } else {
                            zQ = zQ2;
                        }
                    } else {
                        z9 = z8;
                        nVar2 = nVar;
                        iO2 = iO2;
                        i18 = iL;
                        z17 = eVar.f2260b;
                        fVar3 = eVar.f2259a;
                        if (z17) {
                            while (r0.hasNext()) {
                                eVar7.i();
                                eVar7.f167a = false;
                                k kVar8 = eVar7.f173d;
                                kVar8.f2304e.f2276j = false;
                                kVar8.f2306g = false;
                                kVar8.n();
                                b2.m mVar8 = eVar7.f175e;
                                mVar8.f2304e.f2276j = false;
                                mVar8.f2306g = false;
                                mVar8.m();
                            }
                            i32 = 0;
                            fVar3.i();
                            fVar3.f167a = false;
                            k kVar9 = fVar3.f173d;
                            kVar9.f2304e.f2276j = false;
                            kVar9.f2306g = false;
                            kVar9.n();
                            b2.m mVar9 = fVar3.f175e;
                            mVar9.f2304e.f2276j = false;
                            mVar9.f2306g = false;
                            mVar9.m();
                            eVar.c();
                        } else {
                            i32 = 0;
                        }
                        eVar.b(eVar.f2262d);
                        fVar3.X = i32;
                        fVar3.Y = i32;
                        fVar3.f173d.f2307h.d(i32);
                        fVar3.f175e.f2307h.d(i32);
                        i33 = 1073741824;
                        if (mode == 1073741824) {
                            i34 = 1;
                            zQ2 = fVar4.Q(i32, zB) & true;
                            i19 = 1;
                        } else {
                            i34 = 1;
                            i19 = 0;
                            zQ2 = true;
                        }
                        if (mode2 == 1073741824) {
                            zQ = zQ2 & fVar4.Q(i34, zB);
                            i19++;
                        } else {
                            zQ = zQ2;
                        }
                    }
                    if (zQ) {
                        if (mode == i33) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        if (mode2 == i33) {
                            z19 = true;
                        } else {
                            z19 = false;
                        }
                        fVar4.L(z18, z19);
                    }
                } else {
                    z9 = z8;
                    nVar2 = nVar;
                    iO2 = iO2;
                    i18 = iL;
                    i19 = 0;
                    zQ = false;
                }
                if (zQ) {
                }
                i20 = fVar4.C0;
                if (size > 0) {
                    size3 = fVar4.f254p0.size();
                    boolean zS2 = fVar4.S(64);
                    nVar7 = fVar4.f210t0;
                    while (i29 < size3) {
                        eVar5 = (e) fVar4.f254p0.get(i29);
                        if (!(eVar5 instanceof i)) {
                            iK = eVar5.k(0);
                            int iK3 = eVar5.k(1);
                            if (iK == 3) {
                                z16 = false;
                            } else {
                                z16 = false;
                            }
                            if (!z16) {
                                if (z16) {
                                    eVar2.x(0, eVar5, nVar7);
                                }
                            } else if (z16) {
                                eVar2.x(0, eVar5, nVar7);
                            }
                        }
                    }
                    constraintLayout = (ConstraintLayout) nVar7.f2292g;
                    childCount = constraintLayout.getChildCount();
                    while (i30 < childCount) {
                        constraintLayout.getChildAt(i30);
                    }
                    arrayList = constraintLayout.f1167t;
                    size4 = arrayList.size();
                    if (size4 > 0) {
                        while (i31 < size4) {
                            ((b) arrayList.get(i31)).getClass();
                        }
                    }
                }
                eVar2.B(fVar4);
                size2 = ((ArrayList) eVar2.f3639t).size();
                i21 = iO2;
                i22 = i18;
                if (size > 0) {
                    eVar2.A(fVar4, 0, i21, i22);
                }
                if (size2 > 0) {
                    iArr2 = fVar4.f196o0;
                    if (iArr2[0] == 2) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (iArr2[1] == 2) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    iMax3 = Math.max(fVar.o(), ((a2.f) eVar2.f3641v).f168a0);
                    iMax4 = Math.max(fVar.l(), ((a2.f) eVar2.f3641v).f170b0);
                    i24 = 0;
                    z12 = false;
                    while (i24 < size2) {
                        eVar4 = (e) ((ArrayList) eVar2.f3639t).get(i24);
                        if (eVar4 instanceof h) {
                            nVar6 = nVar2;
                        } else {
                            iO5 = eVar4.o();
                            iL4 = eVar4.l();
                            nVar6 = nVar2;
                            boolean zX3 = z12 | eVar2.x(1, eVar4, nVar6);
                            iO6 = eVar4.o();
                            z14 = zX3;
                            iL5 = eVar4.l();
                            if (iO6 != iO5) {
                                eVar4.K(iO6);
                                if (z10) {
                                    iMax3 = Math.max(iMax3, eVar4.j(4).e() + eVar4.p() + eVar4.T);
                                }
                                z14 = true;
                            }
                            if (iL5 != iL4) {
                                eVar4.H(iL5);
                                if (z11) {
                                    iMax4 = Math.max(iMax4, eVar4.j(5).e() + eVar4.q() + eVar4.U);
                                }
                                z15 = true;
                            } else {
                                z15 = z14;
                            }
                            z12 = ((h) eVar4).f242x0 | z15;
                        }
                        i24++;
                        nVar2 = nVar6;
                        i20 = i20;
                    }
                    i23 = i20;
                    nVar3 = nVar2;
                    i25 = 0;
                    while (true) {
                        if (i25 < 2) {
                            z13 = z12;
                            i26 = 0;
                            while (i26 < size2) {
                                eVar3 = (e) ((ArrayList) eVar2.f3639t).get(i26);
                                if (eVar3 instanceof a2.j) {
                                    iO3 = eVar3.o();
                                    iL2 = eVar3.l();
                                    i28 = size2;
                                    int i49 = eVar3.Z;
                                    zX = eVar2.x(i25 == 1 ? 2 : 1, eVar3, nVar3) | z13;
                                    iO4 = eVar3.o();
                                    nVar5 = nVar3;
                                    iL3 = eVar3.l();
                                    if (iO4 != iO3) {
                                        eVar3.K(iO4);
                                        if (!z10) {
                                        }
                                        zX = true;
                                    }
                                    if (iL3 != iL2) {
                                        eVar3.H(iL3);
                                        if (!z11) {
                                        }
                                        zX = true;
                                    }
                                    if (eVar3.D) {
                                        z13 = zX;
                                    } else {
                                        z13 = zX;
                                    }
                                } else {
                                    iO3 = eVar3.o();
                                    iL2 = eVar3.l();
                                    i28 = size2;
                                    int i410 = eVar3.Z;
                                    zX = eVar2.x(i25 == 1 ? 2 : 1, eVar3, nVar3) | z13;
                                    iO4 = eVar3.o();
                                    nVar5 = nVar3;
                                    iL3 = eVar3.l();
                                    if (iO4 != iO3) {
                                        eVar3.K(iO4);
                                        if (!z10) {
                                        }
                                        zX = true;
                                    }
                                    if (iL3 != iL2) {
                                        eVar3.H(iL3);
                                        if (!z11) {
                                        }
                                        zX = true;
                                    }
                                    if (eVar3.D) {
                                        z13 = zX;
                                    } else {
                                        z13 = zX;
                                    }
                                }
                                i26++;
                                size2 = i28;
                                nVar3 = nVar5;
                            }
                            nVar4 = nVar3;
                            i27 = size2;
                            if (z13) {
                                fVar2 = fVar;
                                break;
                            }
                            i25++;
                            eVar2.A(fVar, i25, i21, i22);
                            fVar4 = fVar;
                            size2 = i27;
                            nVar3 = nVar4;
                            z12 = false;
                        }
                    }
                    fVar2.C0 = i23;
                    y1.d.f10711p = fVar2.S(512);
                }
                i23 = i20;
                fVar2 = fVar4;
                fVar2.C0 = i23;
                y1.d.f10711p = fVar2.S(512);
            }
            if (childCount2 != 0) {
            }
            iMax2 = 0;
            iO = fVar.o();
            eVar = fVar4.f208r0;
            i14 = iMax;
            if (i14 == iO) {
                eVar.f2261c = true;
            } else {
                eVar.f2261c = true;
            }
            fVar4.X = 0;
            fVar4.Y = 0;
            int i411 = this.f1171x - i44;
            iArr = fVar4.B;
            iArr[0] = i411;
            iArr[1] = this.f1172y - i43;
            fVar4.f168a0 = 0;
            fVar4.f170b0 = 0;
            fVar4.I(i12);
            fVar4.K(i14);
            fVar4.J(i13);
            fVar4.H(iMax2);
            i15 = this.f1169v - i44;
            if (i15 < 0) {
                fVar4.f168a0 = 0;
            } else {
                fVar4.f168a0 = i15;
            }
            i16 = this.f1170w - i43;
            if (i16 < 0) {
                fVar4.f170b0 = 0;
            } else {
                fVar4.f170b0 = i16;
            }
            fVar4.f213w0 = iMax7;
            fVar4.f214x0 = iMax5;
            eVar2 = fVar4.f207q0;
            eVar2.getClass();
            nVar = fVar4.f210t0;
            size = fVar4.f254p0.size();
            iO2 = fVar.o();
            iL = fVar.l();
            zB = l.b(i9, 128);
            if (zB) {
                z = true;
            } else {
                z = true;
            }
            if (z) {
                i39 = 0;
                while (true) {
                    if (i39 < size) {
                        eVar6 = (e) fVar4.f254p0.get(i39);
                        iArr4 = eVar6.f196o0;
                        if (iArr4[0] == 3) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        if (iArr4[1] == 3) {
                            z23 = true;
                        } else {
                            z23 = false;
                        }
                        if (z22) {
                            z24 = false;
                        } else {
                            z24 = false;
                        }
                        if (!eVar6.v()) {
                        }
                        i17 = 1073741824;
                        z = false;
                    } else {
                        i17 = 1073741824;
                    }
                }
            } else {
                i17 = 1073741824;
            }
            z8 = ((mode != i17 && mode2 == i17) || zB) & z;
            if (z8) {
                iMin = Math.min(iArr[0], i41);
                iMin2 = Math.min(iArr[1], i42);
                if (mode == 1073741824) {
                    fVar4.K(iMin);
                    fVar4.f208r0.f2260b = true;
                }
                if (mode2 == 1073741824) {
                    fVar4.H(iMin2);
                    fVar4.f208r0.f2260b = true;
                }
                if (mode == 1073741824) {
                    z9 = z8;
                    nVar2 = nVar;
                    iO2 = iO2;
                    i18 = iL;
                    z17 = eVar.f2260b;
                    fVar3 = eVar.f2259a;
                    if (z17) {
                        while (r0.hasNext()) {
                            eVar7.i();
                            eVar7.f167a = false;
                            k kVar10 = eVar7.f173d;
                            kVar10.f2304e.f2276j = false;
                            kVar10.f2306g = false;
                            kVar10.n();
                            b2.m mVar10 = eVar7.f175e;
                            mVar10.f2304e.f2276j = false;
                            mVar10.f2306g = false;
                            mVar10.m();
                        }
                        i32 = 0;
                        fVar3.i();
                        fVar3.f167a = false;
                        k kVar11 = fVar3.f173d;
                        kVar11.f2304e.f2276j = false;
                        kVar11.f2306g = false;
                        kVar11.n();
                        b2.m mVar11 = fVar3.f175e;
                        mVar11.f2304e.f2276j = false;
                        mVar11.f2306g = false;
                        mVar11.m();
                        eVar.c();
                    } else {
                        i32 = 0;
                    }
                    eVar.b(eVar.f2262d);
                    fVar3.X = i32;
                    fVar3.Y = i32;
                    fVar3.f173d.f2307h.d(i32);
                    fVar3.f175e.f2307h.d(i32);
                    i33 = 1073741824;
                    if (mode == 1073741824) {
                        i34 = 1;
                        zQ2 = fVar4.Q(i32, zB) & true;
                        i19 = 1;
                    } else {
                        i34 = 1;
                        i19 = 0;
                        zQ2 = true;
                    }
                    if (mode2 == 1073741824) {
                        zQ = zQ2 & fVar4.Q(i34, zB);
                        i19++;
                    } else {
                        zQ = zQ2;
                    }
                } else {
                    z9 = z8;
                    nVar2 = nVar;
                    iO2 = iO2;
                    i18 = iL;
                    z17 = eVar.f2260b;
                    fVar3 = eVar.f2259a;
                    if (z17) {
                        while (r0.hasNext()) {
                            eVar7.i();
                            eVar7.f167a = false;
                            k kVar12 = eVar7.f173d;
                            kVar12.f2304e.f2276j = false;
                            kVar12.f2306g = false;
                            kVar12.n();
                            b2.m mVar12 = eVar7.f175e;
                            mVar12.f2304e.f2276j = false;
                            mVar12.f2306g = false;
                            mVar12.m();
                        }
                        i32 = 0;
                        fVar3.i();
                        fVar3.f167a = false;
                        k kVar13 = fVar3.f173d;
                        kVar13.f2304e.f2276j = false;
                        kVar13.f2306g = false;
                        kVar13.n();
                        b2.m mVar13 = fVar3.f175e;
                        mVar13.f2304e.f2276j = false;
                        mVar13.f2306g = false;
                        mVar13.m();
                        eVar.c();
                    } else {
                        i32 = 0;
                    }
                    eVar.b(eVar.f2262d);
                    fVar3.X = i32;
                    fVar3.Y = i32;
                    fVar3.f173d.f2307h.d(i32);
                    fVar3.f175e.f2307h.d(i32);
                    i33 = 1073741824;
                    if (mode == 1073741824) {
                        i34 = 1;
                        zQ2 = fVar4.Q(i32, zB) & true;
                        i19 = 1;
                    } else {
                        i34 = 1;
                        i19 = 0;
                        zQ2 = true;
                    }
                    if (mode2 == 1073741824) {
                        zQ = zQ2 & fVar4.Q(i34, zB);
                        i19++;
                    } else {
                        zQ = zQ2;
                    }
                }
                if (zQ) {
                    if (mode == i33) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    if (mode2 == i33) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    fVar4.L(z18, z19);
                }
            } else {
                z9 = z8;
                nVar2 = nVar;
                iO2 = iO2;
                i18 = iL;
                i19 = 0;
                zQ = false;
            }
            if (zQ) {
            }
            i20 = fVar4.C0;
            if (size > 0) {
                size3 = fVar4.f254p0.size();
                boolean zS3 = fVar4.S(64);
                nVar7 = fVar4.f210t0;
                while (i29 < size3) {
                    eVar5 = (e) fVar4.f254p0.get(i29);
                    if (!(eVar5 instanceof i)) {
                        iK = eVar5.k(0);
                        int iK4 = eVar5.k(1);
                        if (iK == 3) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        if (!z16) {
                            if (z16) {
                                eVar2.x(0, eVar5, nVar7);
                            }
                        } else if (z16) {
                            eVar2.x(0, eVar5, nVar7);
                        }
                    }
                }
                constraintLayout = (ConstraintLayout) nVar7.f2292g;
                childCount = constraintLayout.getChildCount();
                while (i30 < childCount) {
                    constraintLayout.getChildAt(i30);
                }
                arrayList = constraintLayout.f1167t;
                size4 = arrayList.size();
                if (size4 > 0) {
                    while (i31 < size4) {
                        ((b) arrayList.get(i31)).getClass();
                    }
                }
            }
            eVar2.B(fVar4);
            size2 = ((ArrayList) eVar2.f3639t).size();
            i21 = iO2;
            i22 = i18;
            if (size > 0) {
                eVar2.A(fVar4, 0, i21, i22);
            }
            if (size2 > 0) {
                iArr2 = fVar4.f196o0;
                if (iArr2[0] == 2) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (iArr2[1] == 2) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                iMax3 = Math.max(fVar.o(), ((a2.f) eVar2.f3641v).f168a0);
                iMax4 = Math.max(fVar.l(), ((a2.f) eVar2.f3641v).f170b0);
                i24 = 0;
                z12 = false;
                while (i24 < size2) {
                    eVar4 = (e) ((ArrayList) eVar2.f3639t).get(i24);
                    if (eVar4 instanceof h) {
                        nVar6 = nVar2;
                    } else {
                        iO5 = eVar4.o();
                        iL4 = eVar4.l();
                        nVar6 = nVar2;
                        boolean zX4 = z12 | eVar2.x(1, eVar4, nVar6);
                        iO6 = eVar4.o();
                        z14 = zX4;
                        iL5 = eVar4.l();
                        if (iO6 != iO5) {
                            eVar4.K(iO6);
                            if (z10) {
                                iMax3 = Math.max(iMax3, eVar4.j(4).e() + eVar4.p() + eVar4.T);
                            }
                            z14 = true;
                        }
                        if (iL5 != iL4) {
                            eVar4.H(iL5);
                            if (z11) {
                                iMax4 = Math.max(iMax4, eVar4.j(5).e() + eVar4.q() + eVar4.U);
                            }
                            z15 = true;
                        } else {
                            z15 = z14;
                        }
                        z12 = ((h) eVar4).f242x0 | z15;
                    }
                    i24++;
                    nVar2 = nVar6;
                    i20 = i20;
                }
                i23 = i20;
                nVar3 = nVar2;
                i25 = 0;
                while (true) {
                    if (i25 < 2) {
                        z13 = z12;
                        i26 = 0;
                        while (i26 < size2) {
                            eVar3 = (e) ((ArrayList) eVar2.f3639t).get(i26);
                            if (eVar3 instanceof a2.j) {
                                iO3 = eVar3.o();
                                iL2 = eVar3.l();
                                i28 = size2;
                                int i412 = eVar3.Z;
                                zX = eVar2.x(i25 == 1 ? 2 : 1, eVar3, nVar3) | z13;
                                iO4 = eVar3.o();
                                nVar5 = nVar3;
                                iL3 = eVar3.l();
                                if (iO4 != iO3) {
                                    eVar3.K(iO4);
                                    if (!z10) {
                                    }
                                    zX = true;
                                }
                                if (iL3 != iL2) {
                                    eVar3.H(iL3);
                                    if (!z11) {
                                    }
                                    zX = true;
                                }
                                if (eVar3.D) {
                                    z13 = zX;
                                } else {
                                    z13 = zX;
                                }
                            } else {
                                iO3 = eVar3.o();
                                iL2 = eVar3.l();
                                i28 = size2;
                                int i413 = eVar3.Z;
                                zX = eVar2.x(i25 == 1 ? 2 : 1, eVar3, nVar3) | z13;
                                iO4 = eVar3.o();
                                nVar5 = nVar3;
                                iL3 = eVar3.l();
                                if (iO4 != iO3) {
                                    eVar3.K(iO4);
                                    if (!z10) {
                                    }
                                    zX = true;
                                }
                                if (iL3 != iL2) {
                                    eVar3.H(iL3);
                                    if (!z11) {
                                    }
                                    zX = true;
                                }
                                if (eVar3.D) {
                                    z13 = zX;
                                } else {
                                    z13 = zX;
                                }
                            }
                            i26++;
                            size2 = i28;
                            nVar3 = nVar5;
                        }
                        nVar4 = nVar3;
                        i27 = size2;
                        if (z13) {
                            fVar2 = fVar;
                            break;
                        }
                        i25++;
                        eVar2.A(fVar, i25, i21, i22);
                        fVar4 = fVar;
                        size2 = i27;
                        nVar3 = nVar4;
                        z12 = false;
                    }
                }
                fVar2.C0 = i23;
                y1.d.f10711p = fVar2.S(512);
            }
            i23 = i20;
            fVar2 = fVar4;
            fVar2.C0 = i23;
            y1.d.f10711p = fVar2.S(512);
            iMax2 = Math.max(0, this.f1170w);
            i13 = 2;
            iO = fVar.o();
            eVar = fVar4.f208r0;
            i14 = iMax;
            if (i14 == iO) {
                eVar.f2261c = true;
            } else {
                eVar.f2261c = true;
            }
            fVar4.X = 0;
            fVar4.Y = 0;
            int i414 = this.f1171x - i44;
            iArr = fVar4.B;
            iArr[0] = i414;
            iArr[1] = this.f1172y - i43;
            fVar4.f168a0 = 0;
            fVar4.f170b0 = 0;
            fVar4.I(i12);
            fVar4.K(i14);
            fVar4.J(i13);
            fVar4.H(iMax2);
            i15 = this.f1169v - i44;
            if (i15 < 0) {
                fVar4.f168a0 = 0;
            } else {
                fVar4.f168a0 = i15;
            }
            i16 = this.f1170w - i43;
            if (i16 < 0) {
                fVar4.f170b0 = 0;
            } else {
                fVar4.f170b0 = i16;
            }
            fVar4.f213w0 = iMax7;
            fVar4.f214x0 = iMax5;
            eVar2 = fVar4.f207q0;
            eVar2.getClass();
            nVar = fVar4.f210t0;
            size = fVar4.f254p0.size();
            iO2 = fVar.o();
            iL = fVar.l();
            zB = l.b(i9, 128);
            if (zB) {
                z = true;
            } else {
                z = true;
            }
            if (z) {
                i39 = 0;
                while (true) {
                    if (i39 < size) {
                        eVar6 = (e) fVar4.f254p0.get(i39);
                        iArr4 = eVar6.f196o0;
                        if (iArr4[0] == 3) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        if (iArr4[1] == 3) {
                            z23 = true;
                        } else {
                            z23 = false;
                        }
                        if (z22) {
                            z24 = false;
                        } else {
                            z24 = false;
                        }
                        if (!eVar6.v()) {
                        }
                        i17 = 1073741824;
                        z = false;
                    } else {
                        i17 = 1073741824;
                    }
                }
            } else {
                i17 = 1073741824;
            }
            z8 = ((mode != i17 && mode2 == i17) || zB) & z;
            if (z8) {
                iMin = Math.min(iArr[0], i41);
                iMin2 = Math.min(iArr[1], i42);
                if (mode == 1073741824) {
                    fVar4.K(iMin);
                    fVar4.f208r0.f2260b = true;
                }
                if (mode2 == 1073741824) {
                    fVar4.H(iMin2);
                    fVar4.f208r0.f2260b = true;
                }
                if (mode == 1073741824) {
                    z9 = z8;
                    nVar2 = nVar;
                    iO2 = iO2;
                    i18 = iL;
                    z17 = eVar.f2260b;
                    fVar3 = eVar.f2259a;
                    if (z17) {
                        while (r0.hasNext()) {
                            eVar7.i();
                            eVar7.f167a = false;
                            k kVar14 = eVar7.f173d;
                            kVar14.f2304e.f2276j = false;
                            kVar14.f2306g = false;
                            kVar14.n();
                            b2.m mVar14 = eVar7.f175e;
                            mVar14.f2304e.f2276j = false;
                            mVar14.f2306g = false;
                            mVar14.m();
                        }
                        i32 = 0;
                        fVar3.i();
                        fVar3.f167a = false;
                        k kVar15 = fVar3.f173d;
                        kVar15.f2304e.f2276j = false;
                        kVar15.f2306g = false;
                        kVar15.n();
                        b2.m mVar15 = fVar3.f175e;
                        mVar15.f2304e.f2276j = false;
                        mVar15.f2306g = false;
                        mVar15.m();
                        eVar.c();
                    } else {
                        i32 = 0;
                    }
                    eVar.b(eVar.f2262d);
                    fVar3.X = i32;
                    fVar3.Y = i32;
                    fVar3.f173d.f2307h.d(i32);
                    fVar3.f175e.f2307h.d(i32);
                    i33 = 1073741824;
                    if (mode == 1073741824) {
                        i34 = 1;
                        zQ2 = fVar4.Q(i32, zB) & true;
                        i19 = 1;
                    } else {
                        i34 = 1;
                        i19 = 0;
                        zQ2 = true;
                    }
                    if (mode2 == 1073741824) {
                        zQ = zQ2 & fVar4.Q(i34, zB);
                        i19++;
                    } else {
                        zQ = zQ2;
                    }
                } else {
                    z9 = z8;
                    nVar2 = nVar;
                    iO2 = iO2;
                    i18 = iL;
                    z17 = eVar.f2260b;
                    fVar3 = eVar.f2259a;
                    if (z17) {
                        while (r0.hasNext()) {
                            eVar7.i();
                            eVar7.f167a = false;
                            k kVar16 = eVar7.f173d;
                            kVar16.f2304e.f2276j = false;
                            kVar16.f2306g = false;
                            kVar16.n();
                            b2.m mVar16 = eVar7.f175e;
                            mVar16.f2304e.f2276j = false;
                            mVar16.f2306g = false;
                            mVar16.m();
                        }
                        i32 = 0;
                        fVar3.i();
                        fVar3.f167a = false;
                        k kVar17 = fVar3.f173d;
                        kVar17.f2304e.f2276j = false;
                        kVar17.f2306g = false;
                        kVar17.n();
                        b2.m mVar17 = fVar3.f175e;
                        mVar17.f2304e.f2276j = false;
                        mVar17.f2306g = false;
                        mVar17.m();
                        eVar.c();
                    } else {
                        i32 = 0;
                    }
                    eVar.b(eVar.f2262d);
                    fVar3.X = i32;
                    fVar3.Y = i32;
                    fVar3.f173d.f2307h.d(i32);
                    fVar3.f175e.f2307h.d(i32);
                    i33 = 1073741824;
                    if (mode == 1073741824) {
                        i34 = 1;
                        zQ2 = fVar4.Q(i32, zB) & true;
                        i19 = 1;
                    } else {
                        i34 = 1;
                        i19 = 0;
                        zQ2 = true;
                    }
                    if (mode2 == 1073741824) {
                        zQ = zQ2 & fVar4.Q(i34, zB);
                        i19++;
                    } else {
                        zQ = zQ2;
                    }
                }
                if (zQ) {
                    if (mode == i33) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    if (mode2 == i33) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    fVar4.L(z18, z19);
                }
            } else {
                z9 = z8;
                nVar2 = nVar;
                iO2 = iO2;
                i18 = iL;
                i19 = 0;
                zQ = false;
            }
            if (zQ) {
            }
            i20 = fVar4.C0;
            if (size > 0) {
                size3 = fVar4.f254p0.size();
                boolean zS4 = fVar4.S(64);
                nVar7 = fVar4.f210t0;
                while (i29 < size3) {
                    eVar5 = (e) fVar4.f254p0.get(i29);
                    if (!(eVar5 instanceof i)) {
                        iK = eVar5.k(0);
                        int iK5 = eVar5.k(1);
                        if (iK == 3) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        if (!z16) {
                            if (z16) {
                                eVar2.x(0, eVar5, nVar7);
                            }
                        } else if (z16) {
                            eVar2.x(0, eVar5, nVar7);
                        }
                    }
                }
                constraintLayout = (ConstraintLayout) nVar7.f2292g;
                childCount = constraintLayout.getChildCount();
                while (i30 < childCount) {
                    constraintLayout.getChildAt(i30);
                }
                arrayList = constraintLayout.f1167t;
                size4 = arrayList.size();
                if (size4 > 0) {
                    while (i31 < size4) {
                        ((b) arrayList.get(i31)).getClass();
                    }
                }
            }
            eVar2.B(fVar4);
            size2 = ((ArrayList) eVar2.f3639t).size();
            i21 = iO2;
            i22 = i18;
            if (size > 0) {
                eVar2.A(fVar4, 0, i21, i22);
            }
            if (size2 > 0) {
                iArr2 = fVar4.f196o0;
                if (iArr2[0] == 2) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (iArr2[1] == 2) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                iMax3 = Math.max(fVar.o(), ((a2.f) eVar2.f3641v).f168a0);
                iMax4 = Math.max(fVar.l(), ((a2.f) eVar2.f3641v).f170b0);
                i24 = 0;
                z12 = false;
                while (i24 < size2) {
                    eVar4 = (e) ((ArrayList) eVar2.f3639t).get(i24);
                    if (eVar4 instanceof h) {
                        nVar6 = nVar2;
                    } else {
                        iO5 = eVar4.o();
                        iL4 = eVar4.l();
                        nVar6 = nVar2;
                        boolean zX5 = z12 | eVar2.x(1, eVar4, nVar6);
                        iO6 = eVar4.o();
                        z14 = zX5;
                        iL5 = eVar4.l();
                        if (iO6 != iO5) {
                            eVar4.K(iO6);
                            if (z10) {
                                iMax3 = Math.max(iMax3, eVar4.j(4).e() + eVar4.p() + eVar4.T);
                            }
                            z14 = true;
                        }
                        if (iL5 != iL4) {
                            eVar4.H(iL5);
                            if (z11) {
                                iMax4 = Math.max(iMax4, eVar4.j(5).e() + eVar4.q() + eVar4.U);
                            }
                            z15 = true;
                        } else {
                            z15 = z14;
                        }
                        z12 = ((h) eVar4).f242x0 | z15;
                    }
                    i24++;
                    nVar2 = nVar6;
                    i20 = i20;
                }
                i23 = i20;
                nVar3 = nVar2;
                i25 = 0;
                while (true) {
                    if (i25 < 2) {
                        z13 = z12;
                        i26 = 0;
                        while (i26 < size2) {
                            eVar3 = (e) ((ArrayList) eVar2.f3639t).get(i26);
                            if (eVar3 instanceof a2.j) {
                                iO3 = eVar3.o();
                                iL2 = eVar3.l();
                                i28 = size2;
                                int i415 = eVar3.Z;
                                zX = eVar2.x(i25 == 1 ? 2 : 1, eVar3, nVar3) | z13;
                                iO4 = eVar3.o();
                                nVar5 = nVar3;
                                iL3 = eVar3.l();
                                if (iO4 != iO3) {
                                    eVar3.K(iO4);
                                    if (!z10) {
                                    }
                                    zX = true;
                                }
                                if (iL3 != iL2) {
                                    eVar3.H(iL3);
                                    if (!z11) {
                                    }
                                    zX = true;
                                }
                                if (eVar3.D) {
                                    z13 = zX;
                                } else {
                                    z13 = zX;
                                }
                            } else {
                                iO3 = eVar3.o();
                                iL2 = eVar3.l();
                                i28 = size2;
                                int i416 = eVar3.Z;
                                zX = eVar2.x(i25 == 1 ? 2 : 1, eVar3, nVar3) | z13;
                                iO4 = eVar3.o();
                                nVar5 = nVar3;
                                iL3 = eVar3.l();
                                if (iO4 != iO3) {
                                    eVar3.K(iO4);
                                    if (!z10) {
                                    }
                                    zX = true;
                                }
                                if (iL3 != iL2) {
                                    eVar3.H(iL3);
                                    if (!z11) {
                                    }
                                    zX = true;
                                }
                                if (eVar3.D) {
                                    z13 = zX;
                                } else {
                                    z13 = zX;
                                }
                            }
                            i26++;
                            size2 = i28;
                            nVar3 = nVar5;
                        }
                        nVar4 = nVar3;
                        i27 = size2;
                        if (z13) {
                            fVar2 = fVar;
                            break;
                        }
                        i25++;
                        eVar2.A(fVar, i25, i21, i22);
                        fVar4 = fVar;
                        size2 = i27;
                        nVar3 = nVar4;
                        z12 = false;
                    }
                }
                fVar2.C0 = i23;
                y1.d.f10711p = fVar2.S(512);
            }
            i23 = i20;
            fVar2 = fVar4;
            fVar2.C0 = i23;
            y1.d.f10711p = fVar2.S(512);
        }
        if (mode != 0) {
            if (mode == 1073741824) {
                iMax = Math.min(this.f1171x - i44, i41);
                i12 = 1;
            }
            if (mode2 != Integer.MIN_VALUE) {
                if (childCount2 == 0) {
                    iMax2 = i42;
                }
                i13 = 2;
                iO = fVar.o();
                eVar = fVar4.f208r0;
                i14 = iMax;
                if (i14 == iO) {
                    eVar.f2261c = true;
                } else {
                    eVar.f2261c = true;
                }
                fVar4.X = 0;
                fVar4.Y = 0;
                int i417 = this.f1171x - i44;
                iArr = fVar4.B;
                iArr[0] = i417;
                iArr[1] = this.f1172y - i43;
                fVar4.f168a0 = 0;
                fVar4.f170b0 = 0;
                fVar4.I(i12);
                fVar4.K(i14);
                fVar4.J(i13);
                fVar4.H(iMax2);
                i15 = this.f1169v - i44;
                if (i15 < 0) {
                    fVar4.f168a0 = 0;
                } else {
                    fVar4.f168a0 = i15;
                }
                i16 = this.f1170w - i43;
                if (i16 < 0) {
                    fVar4.f170b0 = 0;
                } else {
                    fVar4.f170b0 = i16;
                }
                fVar4.f213w0 = iMax7;
                fVar4.f214x0 = iMax5;
                eVar2 = fVar4.f207q0;
                eVar2.getClass();
                nVar = fVar4.f210t0;
                size = fVar4.f254p0.size();
                iO2 = fVar.o();
                iL = fVar.l();
                zB = l.b(i9, 128);
                if (zB) {
                    z = true;
                } else {
                    z = true;
                }
                if (z) {
                    i39 = 0;
                    while (true) {
                        if (i39 < size) {
                            eVar6 = (e) fVar4.f254p0.get(i39);
                            iArr4 = eVar6.f196o0;
                            if (iArr4[0] == 3) {
                                z22 = true;
                            } else {
                                z22 = false;
                            }
                            if (iArr4[1] == 3) {
                                z23 = true;
                            } else {
                                z23 = false;
                            }
                            if (z22) {
                                z24 = false;
                            } else {
                                z24 = false;
                            }
                            if (!eVar6.v()) {
                            }
                            i17 = 1073741824;
                            z = false;
                        } else {
                            i17 = 1073741824;
                        }
                    }
                } else {
                    i17 = 1073741824;
                }
                z8 = ((mode != i17 && mode2 == i17) || zB) & z;
                if (z8) {
                    iMin = Math.min(iArr[0], i41);
                    iMin2 = Math.min(iArr[1], i42);
                    if (mode == 1073741824) {
                        fVar4.K(iMin);
                        fVar4.f208r0.f2260b = true;
                    }
                    if (mode2 == 1073741824) {
                        fVar4.H(iMin2);
                        fVar4.f208r0.f2260b = true;
                    }
                    if (mode == 1073741824) {
                        z9 = z8;
                        nVar2 = nVar;
                        iO2 = iO2;
                        i18 = iL;
                        z17 = eVar.f2260b;
                        fVar3 = eVar.f2259a;
                        if (z17) {
                            while (r0.hasNext()) {
                                eVar7.i();
                                eVar7.f167a = false;
                                k kVar18 = eVar7.f173d;
                                kVar18.f2304e.f2276j = false;
                                kVar18.f2306g = false;
                                kVar18.n();
                                b2.m mVar18 = eVar7.f175e;
                                mVar18.f2304e.f2276j = false;
                                mVar18.f2306g = false;
                                mVar18.m();
                            }
                            i32 = 0;
                            fVar3.i();
                            fVar3.f167a = false;
                            k kVar19 = fVar3.f173d;
                            kVar19.f2304e.f2276j = false;
                            kVar19.f2306g = false;
                            kVar19.n();
                            b2.m mVar19 = fVar3.f175e;
                            mVar19.f2304e.f2276j = false;
                            mVar19.f2306g = false;
                            mVar19.m();
                            eVar.c();
                        } else {
                            i32 = 0;
                        }
                        eVar.b(eVar.f2262d);
                        fVar3.X = i32;
                        fVar3.Y = i32;
                        fVar3.f173d.f2307h.d(i32);
                        fVar3.f175e.f2307h.d(i32);
                        i33 = 1073741824;
                        if (mode == 1073741824) {
                            i34 = 1;
                            zQ2 = fVar4.Q(i32, zB) & true;
                            i19 = 1;
                        } else {
                            i34 = 1;
                            i19 = 0;
                            zQ2 = true;
                        }
                        if (mode2 == 1073741824) {
                            zQ = zQ2 & fVar4.Q(i34, zB);
                            i19++;
                        } else {
                            zQ = zQ2;
                        }
                    } else {
                        z9 = z8;
                        nVar2 = nVar;
                        iO2 = iO2;
                        i18 = iL;
                        z17 = eVar.f2260b;
                        fVar3 = eVar.f2259a;
                        if (z17) {
                            while (r0.hasNext()) {
                                eVar7.i();
                                eVar7.f167a = false;
                                k kVar110 = eVar7.f173d;
                                kVar110.f2304e.f2276j = false;
                                kVar110.f2306g = false;
                                kVar110.n();
                                b2.m mVar110 = eVar7.f175e;
                                mVar110.f2304e.f2276j = false;
                                mVar110.f2306g = false;
                                mVar110.m();
                            }
                            i32 = 0;
                            fVar3.i();
                            fVar3.f167a = false;
                            k kVar111 = fVar3.f173d;
                            kVar111.f2304e.f2276j = false;
                            kVar111.f2306g = false;
                            kVar111.n();
                            b2.m mVar111 = fVar3.f175e;
                            mVar111.f2304e.f2276j = false;
                            mVar111.f2306g = false;
                            mVar111.m();
                            eVar.c();
                        } else {
                            i32 = 0;
                        }
                        eVar.b(eVar.f2262d);
                        fVar3.X = i32;
                        fVar3.Y = i32;
                        fVar3.f173d.f2307h.d(i32);
                        fVar3.f175e.f2307h.d(i32);
                        i33 = 1073741824;
                        if (mode == 1073741824) {
                            i34 = 1;
                            zQ2 = fVar4.Q(i32, zB) & true;
                            i19 = 1;
                        } else {
                            i34 = 1;
                            i19 = 0;
                            zQ2 = true;
                        }
                        if (mode2 == 1073741824) {
                            zQ = zQ2 & fVar4.Q(i34, zB);
                            i19++;
                        } else {
                            zQ = zQ2;
                        }
                    }
                    if (zQ) {
                        if (mode == i33) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        if (mode2 == i33) {
                            z19 = true;
                        } else {
                            z19 = false;
                        }
                        fVar4.L(z18, z19);
                    }
                } else {
                    z9 = z8;
                    nVar2 = nVar;
                    iO2 = iO2;
                    i18 = iL;
                    i19 = 0;
                    zQ = false;
                }
                if (zQ) {
                }
                i20 = fVar4.C0;
                if (size > 0) {
                    size3 = fVar4.f254p0.size();
                    boolean zS5 = fVar4.S(64);
                    nVar7 = fVar4.f210t0;
                    while (i29 < size3) {
                        eVar5 = (e) fVar4.f254p0.get(i29);
                        if (!(eVar5 instanceof i)) {
                            iK = eVar5.k(0);
                            int iK6 = eVar5.k(1);
                            if (iK == 3) {
                                z16 = false;
                            } else {
                                z16 = false;
                            }
                            if (!z16) {
                                if (z16) {
                                    eVar2.x(0, eVar5, nVar7);
                                }
                            } else if (z16) {
                                eVar2.x(0, eVar5, nVar7);
                            }
                        }
                    }
                    constraintLayout = (ConstraintLayout) nVar7.f2292g;
                    childCount = constraintLayout.getChildCount();
                    while (i30 < childCount) {
                        constraintLayout.getChildAt(i30);
                    }
                    arrayList = constraintLayout.f1167t;
                    size4 = arrayList.size();
                    if (size4 > 0) {
                        while (i31 < size4) {
                            ((b) arrayList.get(i31)).getClass();
                        }
                    }
                }
                eVar2.B(fVar4);
                size2 = ((ArrayList) eVar2.f3639t).size();
                i21 = iO2;
                i22 = i18;
                if (size > 0) {
                    eVar2.A(fVar4, 0, i21, i22);
                }
                if (size2 > 0) {
                    iArr2 = fVar4.f196o0;
                    if (iArr2[0] == 2) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (iArr2[1] == 2) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    iMax3 = Math.max(fVar.o(), ((a2.f) eVar2.f3641v).f168a0);
                    iMax4 = Math.max(fVar.l(), ((a2.f) eVar2.f3641v).f170b0);
                    i24 = 0;
                    z12 = false;
                    while (i24 < size2) {
                        eVar4 = (e) ((ArrayList) eVar2.f3639t).get(i24);
                        if (eVar4 instanceof h) {
                            nVar6 = nVar2;
                        } else {
                            iO5 = eVar4.o();
                            iL4 = eVar4.l();
                            nVar6 = nVar2;
                            boolean zX6 = z12 | eVar2.x(1, eVar4, nVar6);
                            iO6 = eVar4.o();
                            z14 = zX6;
                            iL5 = eVar4.l();
                            if (iO6 != iO5) {
                                eVar4.K(iO6);
                                if (z10) {
                                    iMax3 = Math.max(iMax3, eVar4.j(4).e() + eVar4.p() + eVar4.T);
                                }
                                z14 = true;
                            }
                            if (iL5 != iL4) {
                                eVar4.H(iL5);
                                if (z11) {
                                    iMax4 = Math.max(iMax4, eVar4.j(5).e() + eVar4.q() + eVar4.U);
                                }
                                z15 = true;
                            } else {
                                z15 = z14;
                            }
                            z12 = ((h) eVar4).f242x0 | z15;
                        }
                        i24++;
                        nVar2 = nVar6;
                        i20 = i20;
                    }
                    i23 = i20;
                    nVar3 = nVar2;
                    i25 = 0;
                    while (true) {
                        if (i25 < 2) {
                            z13 = z12;
                            i26 = 0;
                            while (i26 < size2) {
                                eVar3 = (e) ((ArrayList) eVar2.f3639t).get(i26);
                                if (eVar3 instanceof a2.j) {
                                    iO3 = eVar3.o();
                                    iL2 = eVar3.l();
                                    i28 = size2;
                                    int i418 = eVar3.Z;
                                    zX = eVar2.x(i25 == 1 ? 2 : 1, eVar3, nVar3) | z13;
                                    iO4 = eVar3.o();
                                    nVar5 = nVar3;
                                    iL3 = eVar3.l();
                                    if (iO4 != iO3) {
                                        eVar3.K(iO4);
                                        if (!z10) {
                                        }
                                        zX = true;
                                    }
                                    if (iL3 != iL2) {
                                        eVar3.H(iL3);
                                        if (!z11) {
                                        }
                                        zX = true;
                                    }
                                    if (eVar3.D) {
                                        z13 = zX;
                                    } else {
                                        z13 = zX;
                                    }
                                } else {
                                    iO3 = eVar3.o();
                                    iL2 = eVar3.l();
                                    i28 = size2;
                                    int i419 = eVar3.Z;
                                    zX = eVar2.x(i25 == 1 ? 2 : 1, eVar3, nVar3) | z13;
                                    iO4 = eVar3.o();
                                    nVar5 = nVar3;
                                    iL3 = eVar3.l();
                                    if (iO4 != iO3) {
                                        eVar3.K(iO4);
                                        if (!z10) {
                                        }
                                        zX = true;
                                    }
                                    if (iL3 != iL2) {
                                        eVar3.H(iL3);
                                        if (!z11) {
                                        }
                                        zX = true;
                                    }
                                    if (eVar3.D) {
                                        z13 = zX;
                                    } else {
                                        z13 = zX;
                                    }
                                }
                                i26++;
                                size2 = i28;
                                nVar3 = nVar5;
                            }
                            nVar4 = nVar3;
                            i27 = size2;
                            if (z13) {
                                fVar2 = fVar;
                                break;
                            }
                            i25++;
                            eVar2.A(fVar, i25, i21, i22);
                            fVar4 = fVar;
                            size2 = i27;
                            nVar3 = nVar4;
                            z12 = false;
                        }
                    }
                    fVar2.C0 = i23;
                    y1.d.f10711p = fVar2.S(512);
                }
                i23 = i20;
                fVar2 = fVar4;
                fVar2.C0 = i23;
                y1.d.f10711p = fVar2.S(512);
            }
            if (mode2 != 0) {
                if (mode2 != 1073741824) {
                    iMax2 = Math.min(this.f1172y - i43, i42);
                    i13 = 1;
                }
                iO = fVar.o();
                eVar = fVar4.f208r0;
                i14 = iMax;
                if (i14 == iO || iMax2 != fVar.l()) {
                    eVar.f2261c = true;
                }
                fVar4.X = 0;
                fVar4.Y = 0;
                int i4110 = this.f1171x - i44;
                iArr = fVar4.B;
                iArr[0] = i4110;
                iArr[1] = this.f1172y - i43;
                fVar4.f168a0 = 0;
                fVar4.f170b0 = 0;
                fVar4.I(i12);
                fVar4.K(i14);
                fVar4.J(i13);
                fVar4.H(iMax2);
                i15 = this.f1169v - i44;
                if (i15 < 0) {
                    fVar4.f168a0 = 0;
                } else {
                    fVar4.f168a0 = i15;
                }
                i16 = this.f1170w - i43;
                if (i16 < 0) {
                    fVar4.f170b0 = 0;
                } else {
                    fVar4.f170b0 = i16;
                }
                fVar4.f213w0 = iMax7;
                fVar4.f214x0 = iMax5;
                eVar2 = fVar4.f207q0;
                eVar2.getClass();
                nVar = fVar4.f210t0;
                size = fVar4.f254p0.size();
                iO2 = fVar.o();
                iL = fVar.l();
                zB = l.b(i9, 128);
                if (zB || l.b(i9, 64)) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    i39 = 0;
                    while (true) {
                        if (i39 < size) {
                            eVar6 = (e) fVar4.f254p0.get(i39);
                            iArr4 = eVar6.f196o0;
                            if (iArr4[0] == 3) {
                                z22 = true;
                            } else {
                                z22 = false;
                            }
                            if (iArr4[1] == 3) {
                                z23 = true;
                            } else {
                                z23 = false;
                            }
                            if (z22 || !z23 || eVar6.V <= 0.0f) {
                                z24 = false;
                            } else {
                                z24 = true;
                            }
                            if ((!eVar6.v() && z24) || ((eVar6.w() && z24) || (eVar6 instanceof h) || eVar6.v() || eVar6.w())) {
                                i17 = 1073741824;
                                z = false;
                            }
                        } else {
                            i17 = 1073741824;
                        }
                    }
                } else {
                    i17 = 1073741824;
                }
                z8 = ((mode != i17 && mode2 == i17) || zB) & z;
                if (z8) {
                    iMin = Math.min(iArr[0], i41);
                    iMin2 = Math.min(iArr[1], i42);
                    if (mode == 1073741824 && fVar.o() != iMin) {
                        fVar4.K(iMin);
                        fVar4.f208r0.f2260b = true;
                    }
                    if (mode2 == 1073741824 && fVar.l() != iMin2) {
                        fVar4.H(iMin2);
                        fVar4.f208r0.f2260b = true;
                    }
                    if (mode == 1073741824 || mode2 != 1073741824) {
                        z9 = z8;
                        nVar2 = nVar;
                        iO2 = iO2;
                        i18 = iL;
                        z17 = eVar.f2260b;
                        fVar3 = eVar.f2259a;
                        if (z17) {
                            while (r0.hasNext()) {
                                eVar7.i();
                                eVar7.f167a = false;
                                k kVar112 = eVar7.f173d;
                                kVar112.f2304e.f2276j = false;
                                kVar112.f2306g = false;
                                kVar112.n();
                                b2.m mVar112 = eVar7.f175e;
                                mVar112.f2304e.f2276j = false;
                                mVar112.f2306g = false;
                                mVar112.m();
                            }
                            i32 = 0;
                            fVar3.i();
                            fVar3.f167a = false;
                            k kVar113 = fVar3.f173d;
                            kVar113.f2304e.f2276j = false;
                            kVar113.f2306g = false;
                            kVar113.n();
                            b2.m mVar113 = fVar3.f175e;
                            mVar113.f2304e.f2276j = false;
                            mVar113.f2306g = false;
                            mVar113.m();
                            eVar.c();
                        } else {
                            i32 = 0;
                        }
                        eVar.b(eVar.f2262d);
                        fVar3.X = i32;
                        fVar3.Y = i32;
                        fVar3.f173d.f2307h.d(i32);
                        fVar3.f175e.f2307h.d(i32);
                        i33 = 1073741824;
                        if (mode == 1073741824) {
                            i34 = 1;
                            zQ2 = fVar4.Q(i32, zB) & true;
                            i19 = 1;
                        } else {
                            i34 = 1;
                            i19 = 0;
                            zQ2 = true;
                        }
                        if (mode2 == 1073741824) {
                            zQ = zQ2 & fVar4.Q(i34, zB);
                            i19++;
                        } else {
                            zQ = zQ2;
                        }
                    } else {
                        boolean z25 = zB & true;
                        boolean z26 = eVar.f2260b;
                        a2.f fVar5 = eVar.f2259a;
                        if (z26 || eVar.f2261c) {
                            for (e eVar8 : fVar5.f254p0) {
                                eVar8.i();
                                eVar8.f167a = false;
                                eVar8.f173d.n();
                                eVar8.f175e.m();
                            }
                            i35 = 0;
                            fVar5.i();
                            fVar5.f167a = false;
                            fVar5.f173d.n();
                            fVar5.f175e.m();
                            eVar.f2261c = false;
                        } else {
                            i35 = 0;
                        }
                        eVar.b(eVar.f2262d);
                        fVar5.X = i35;
                        fVar5.Y = i35;
                        int iK7 = fVar5.k(i35);
                        int iK8 = fVar5.k(1);
                        if (eVar.f2260b) {
                            eVar.c();
                        }
                        int iP = fVar5.p();
                        int iQ = fVar5.q();
                        z9 = z8;
                        fVar5.f173d.f2307h.d(iP);
                        fVar5.f175e.f2307h.d(iQ);
                        eVar.g();
                        ArrayList<b2.p> arrayList2 = eVar.f2263e;
                        nVar2 = nVar;
                        if (iK7 == 2 || iK8 == 2) {
                            if (z25) {
                                Iterator it2 = arrayList2.iterator();
                                while (it2.hasNext()) {
                                    if (!((b2.p) it2.next()).k()) {
                                        z25 = false;
                                        break;
                                    }
                                }
                            }
                            if (z25 && iK7 == 2) {
                                fVar5.I(1);
                                fVar5.K(eVar.d(fVar5, 0));
                                fVar5.f173d.f2304e.d(fVar5.o());
                            }
                            if (z25 && iK8 == 2) {
                                i36 = 1;
                                fVar5.J(1);
                                fVar5.H(eVar.d(fVar5, 1));
                                fVar5.f175e.f2304e.d(fVar5.l());
                            }
                            iArr3 = fVar5.f196o0;
                            i18 = iL;
                            i37 = iArr3[0];
                            if (i37 != i36 || i37 == 4) {
                                int iO7 = fVar5.o() + iP;
                                fVar5.f173d.f2308i.d(iO7);
                                fVar5.f173d.f2304e.d(iO7 - iP);
                                eVar.g();
                                i38 = iArr3[1];
                                if (i38 != 1 || i38 == 4) {
                                    int iL6 = fVar5.l() + iQ;
                                    fVar5.f175e.f2308i.d(iL6);
                                    fVar5.f175e.f2304e.d(iL6 - iQ);
                                }
                                eVar.g();
                                z20 = true;
                            } else {
                                z20 = false;
                            }
                            for (b2.p pVar2 : arrayList2) {
                                if (pVar2.f2301b == fVar5 || pVar2.f2306g) {
                                    pVar2.e();
                                }
                            }
                            it = arrayList2.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    z21 = true;
                                    break;
                                }
                                pVar = (b2.p) it.next();
                                if (!z20 || pVar.f2301b != fVar5) {
                                    if (pVar.f2307h.f2276j || ((!pVar.f2308i.f2276j && !(pVar instanceof b2.i)) || (!pVar.f2304e.f2276j && !(pVar instanceof b2.c) && !(pVar instanceof b2.i)))) {
                                        z21 = false;
                                        break;
                                    }
                                }
                            }
                            fVar5.I(iK7);
                            fVar5.J(iK8);
                            zQ = z21;
                            i33 = 1073741824;
                            i19 = 2;
                        } else {
                            iO2 = iO2;
                        }
                        i36 = 1;
                        iArr3 = fVar5.f196o0;
                        i18 = iL;
                        i37 = iArr3[0];
                        if (i37 != i36) {
                            int iO8 = fVar5.o() + iP;
                            fVar5.f173d.f2308i.d(iO8);
                            fVar5.f173d.f2304e.d(iO8 - iP);
                            eVar.g();
                            i38 = iArr3[1];
                            if (i38 != 1) {
                                int iL7 = fVar5.l() + iQ;
                                fVar5.f175e.f2308i.d(iL7);
                                fVar5.f175e.f2304e.d(iL7 - iQ);
                            } else {
                                int iL8 = fVar5.l() + iQ;
                                fVar5.f175e.f2308i.d(iL8);
                                fVar5.f175e.f2304e.d(iL8 - iQ);
                            }
                            eVar.g();
                            z20 = true;
                        } else {
                            int iO9 = fVar5.o() + iP;
                            fVar5.f173d.f2308i.d(iO9);
                            fVar5.f173d.f2304e.d(iO9 - iP);
                            eVar.g();
                            i38 = iArr3[1];
                            if (i38 != 1) {
                                int iL9 = fVar5.l() + iQ;
                                fVar5.f175e.f2308i.d(iL9);
                                fVar5.f175e.f2304e.d(iL9 - iQ);
                            } else {
                                int iL10 = fVar5.l() + iQ;
                                fVar5.f175e.f2308i.d(iL10);
                                fVar5.f175e.f2304e.d(iL10 - iQ);
                            }
                            eVar.g();
                            z20 = true;
                        }
                        while (r8.hasNext()) {
                            if (pVar2.f2301b == fVar5) {
                            }
                            pVar2.e();
                        }
                        it = arrayList2.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                z21 = true;
                                break;
                            }
                            pVar = (b2.p) it.next();
                            if (!z20) {
                            }
                            if (pVar.f2307h.f2276j) {
                            }
                            z21 = false;
                            break;
                        }
                        fVar5.I(iK7);
                        fVar5.J(iK8);
                        zQ = z21;
                        i33 = 1073741824;
                        i19 = 2;
                    }
                    if (zQ) {
                        if (mode == i33) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        if (mode2 == i33) {
                            z19 = true;
                        } else {
                            z19 = false;
                        }
                        fVar4.L(z18, z19);
                    }
                } else {
                    z9 = z8;
                    nVar2 = nVar;
                    iO2 = iO2;
                    i18 = iL;
                    i19 = 0;
                    zQ = false;
                }
                if (zQ || i19 != 2) {
                    i20 = fVar4.C0;
                    if (size > 0) {
                        size3 = fVar4.f254p0.size();
                        boolean zS6 = fVar4.S(64);
                        nVar7 = fVar4.f210t0;
                        while (i29 < size3) {
                            eVar5 = (e) fVar4.f254p0.get(i29);
                            if (!(eVar5 instanceof i) && !(eVar5 instanceof a2.b) && !eVar5.E && (!zS6 || (kVar = eVar5.f173d) == null || (mVar = eVar5.f175e) == null || !kVar.f2304e.f2276j || !mVar.f2304e.f2276j)) {
                                iK = eVar5.k(0);
                                int iK9 = eVar5.k(1);
                                if (iK == 3 || eVar5.f198q == 1 || iK9 != 3 || eVar5.f199r == 1) {
                                    z16 = false;
                                } else {
                                    z16 = true;
                                }
                                if (!z16 && fVar4.S(1) && !(eVar5 instanceof h)) {
                                    if (iK == 3 && eVar5.f198q == 0 && iK9 != 3 && !eVar5.v()) {
                                        z16 = true;
                                    }
                                    if (iK9 == 3 && eVar5.f199r == 0 && iK != 3 && !eVar5.v()) {
                                        z16 = true;
                                    }
                                    if (iK == 3 || iK9 == 3) {
                                        if (eVar5.V > 0.0f) {
                                        }
                                    }
                                    if (z16) {
                                        eVar2.x(0, eVar5, nVar7);
                                    }
                                }
                                if (z16) {
                                    eVar2.x(0, eVar5, nVar7);
                                }
                            }
                        }
                        constraintLayout = (ConstraintLayout) nVar7.f2292g;
                        childCount = constraintLayout.getChildCount();
                        while (i30 < childCount) {
                            constraintLayout.getChildAt(i30);
                        }
                        arrayList = constraintLayout.f1167t;
                        size4 = arrayList.size();
                        if (size4 > 0) {
                            while (i31 < size4) {
                                ((b) arrayList.get(i31)).getClass();
                            }
                        }
                    }
                    eVar2.B(fVar4);
                    size2 = ((ArrayList) eVar2.f3639t).size();
                    i21 = iO2;
                    i22 = i18;
                    if (size > 0) {
                        eVar2.A(fVar4, 0, i21, i22);
                    }
                    if (size2 > 0) {
                        iArr2 = fVar4.f196o0;
                        if (iArr2[0] == 2) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (iArr2[1] == 2) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        iMax3 = Math.max(fVar.o(), ((a2.f) eVar2.f3641v).f168a0);
                        iMax4 = Math.max(fVar.l(), ((a2.f) eVar2.f3641v).f170b0);
                        i24 = 0;
                        z12 = false;
                        while (i24 < size2) {
                            eVar4 = (e) ((ArrayList) eVar2.f3639t).get(i24);
                            if (eVar4 instanceof h) {
                                nVar6 = nVar2;
                            } else {
                                iO5 = eVar4.o();
                                iL4 = eVar4.l();
                                nVar6 = nVar2;
                                boolean zX7 = z12 | eVar2.x(1, eVar4, nVar6);
                                iO6 = eVar4.o();
                                z14 = zX7;
                                iL5 = eVar4.l();
                                if (iO6 != iO5) {
                                    eVar4.K(iO6);
                                    if (z10 && eVar4.p() + eVar4.T > iMax3) {
                                        iMax3 = Math.max(iMax3, eVar4.j(4).e() + eVar4.p() + eVar4.T);
                                    }
                                    z14 = true;
                                }
                                if (iL5 != iL4) {
                                    eVar4.H(iL5);
                                    if (z11 && eVar4.q() + eVar4.U > iMax4) {
                                        iMax4 = Math.max(iMax4, eVar4.j(5).e() + eVar4.q() + eVar4.U);
                                    }
                                    z15 = true;
                                } else {
                                    z15 = z14;
                                }
                                z12 = ((h) eVar4).f242x0 | z15;
                            }
                            i24++;
                            nVar2 = nVar6;
                            i20 = i20;
                        }
                        i23 = i20;
                        nVar3 = nVar2;
                        i25 = 0;
                        while (true) {
                            if (i25 < 2) {
                                z13 = z12;
                                i26 = 0;
                                while (i26 < size2) {
                                    eVar3 = (e) ((ArrayList) eVar2.f3639t).get(i26);
                                    if (!((eVar3 instanceof a2.j) || (eVar3 instanceof h)) || (eVar3 instanceof i) || eVar3.f178f0 == 8 || ((z9 && eVar3.f173d.f2304e.f2276j && eVar3.f175e.f2304e.f2276j) || (eVar3 instanceof h))) {
                                        nVar5 = nVar3;
                                        i28 = size2;
                                    } else {
                                        iO3 = eVar3.o();
                                        iL2 = eVar3.l();
                                        i28 = size2;
                                        int i4111 = eVar3.Z;
                                        zX = eVar2.x(i25 == 1 ? 2 : 1, eVar3, nVar3) | z13;
                                        iO4 = eVar3.o();
                                        nVar5 = nVar3;
                                        iL3 = eVar3.l();
                                        if (iO4 != iO3) {
                                            eVar3.K(iO4);
                                            if (!z10 && eVar3.p() + eVar3.T > iMax3) {
                                                iMax3 = Math.max(iMax3, eVar3.j(4).e() + eVar3.p() + eVar3.T);
                                            }
                                            zX = true;
                                        }
                                        if (iL3 != iL2) {
                                            eVar3.H(iL3);
                                            if (!z11 && eVar3.q() + eVar3.U > iMax4) {
                                                iMax4 = Math.max(iMax4, eVar3.j(5).e() + eVar3.q() + eVar3.U);
                                            }
                                            zX = true;
                                        }
                                        if (eVar3.D || i4111 == eVar3.Z) {
                                            z13 = zX;
                                        } else {
                                            z13 = true;
                                        }
                                    }
                                    i26++;
                                    size2 = i28;
                                    nVar3 = nVar5;
                                }
                                nVar4 = nVar3;
                                i27 = size2;
                                if (z13) {
                                    fVar2 = fVar;
                                    break;
                                }
                                i25++;
                                eVar2.A(fVar, i25, i21, i22);
                                fVar4 = fVar;
                                size2 = i27;
                                nVar3 = nVar4;
                                z12 = false;
                            }
                        }
                        fVar2.C0 = i23;
                        y1.d.f10711p = fVar2.S(512);
                    }
                    i23 = i20;
                    fVar2 = fVar4;
                    fVar2.C0 = i23;
                    y1.d.f10711p = fVar2.S(512);
                }
                return;
            }
            i13 = childCount2 != 0 ? 2 : 1;
            iMax2 = 0;
            iO = fVar.o();
            eVar = fVar4.f208r0;
            i14 = iMax;
            if (i14 == iO) {
                eVar.f2261c = true;
            } else {
                eVar.f2261c = true;
            }
            fVar4.X = 0;
            fVar4.Y = 0;
            int i4112 = this.f1171x - i44;
            iArr = fVar4.B;
            iArr[0] = i4112;
            iArr[1] = this.f1172y - i43;
            fVar4.f168a0 = 0;
            fVar4.f170b0 = 0;
            fVar4.I(i12);
            fVar4.K(i14);
            fVar4.J(i13);
            fVar4.H(iMax2);
            i15 = this.f1169v - i44;
            if (i15 < 0) {
                fVar4.f168a0 = 0;
            } else {
                fVar4.f168a0 = i15;
            }
            i16 = this.f1170w - i43;
            if (i16 < 0) {
                fVar4.f170b0 = 0;
            } else {
                fVar4.f170b0 = i16;
            }
            fVar4.f213w0 = iMax7;
            fVar4.f214x0 = iMax5;
            eVar2 = fVar4.f207q0;
            eVar2.getClass();
            nVar = fVar4.f210t0;
            size = fVar4.f254p0.size();
            iO2 = fVar.o();
            iL = fVar.l();
            zB = l.b(i9, 128);
            if (zB) {
                z = true;
            } else {
                z = true;
            }
            if (z) {
                i39 = 0;
                while (true) {
                    if (i39 < size) {
                        eVar6 = (e) fVar4.f254p0.get(i39);
                        iArr4 = eVar6.f196o0;
                        if (iArr4[0] == 3) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        if (iArr4[1] == 3) {
                            z23 = true;
                        } else {
                            z23 = false;
                        }
                        if (z22) {
                            z24 = false;
                        } else {
                            z24 = false;
                        }
                        i39 = !eVar6.v() ? i39 + 1 : i39 + 1;
                        i17 = 1073741824;
                        z = false;
                    } else {
                        i17 = 1073741824;
                    }
                }
            } else {
                i17 = 1073741824;
            }
            z8 = ((mode != i17 && mode2 == i17) || zB) & z;
            if (z8) {
                iMin = Math.min(iArr[0], i41);
                iMin2 = Math.min(iArr[1], i42);
                if (mode == 1073741824) {
                    fVar4.K(iMin);
                    fVar4.f208r0.f2260b = true;
                }
                if (mode2 == 1073741824) {
                    fVar4.H(iMin2);
                    fVar4.f208r0.f2260b = true;
                }
                if (mode == 1073741824) {
                    z9 = z8;
                    nVar2 = nVar;
                    iO2 = iO2;
                    i18 = iL;
                    z17 = eVar.f2260b;
                    fVar3 = eVar.f2259a;
                    if (z17) {
                        while (r0.hasNext()) {
                            eVar7.i();
                            eVar7.f167a = false;
                            k kVar114 = eVar7.f173d;
                            kVar114.f2304e.f2276j = false;
                            kVar114.f2306g = false;
                            kVar114.n();
                            b2.m mVar114 = eVar7.f175e;
                            mVar114.f2304e.f2276j = false;
                            mVar114.f2306g = false;
                            mVar114.m();
                        }
                        i32 = 0;
                        fVar3.i();
                        fVar3.f167a = false;
                        k kVar115 = fVar3.f173d;
                        kVar115.f2304e.f2276j = false;
                        kVar115.f2306g = false;
                        kVar115.n();
                        b2.m mVar115 = fVar3.f175e;
                        mVar115.f2304e.f2276j = false;
                        mVar115.f2306g = false;
                        mVar115.m();
                        eVar.c();
                    } else {
                        i32 = 0;
                    }
                    eVar.b(eVar.f2262d);
                    fVar3.X = i32;
                    fVar3.Y = i32;
                    fVar3.f173d.f2307h.d(i32);
                    fVar3.f175e.f2307h.d(i32);
                    i33 = 1073741824;
                    if (mode == 1073741824) {
                        i34 = 1;
                        zQ2 = fVar4.Q(i32, zB) & true;
                        i19 = 1;
                    } else {
                        i34 = 1;
                        i19 = 0;
                        zQ2 = true;
                    }
                    if (mode2 == 1073741824) {
                        zQ = zQ2 & fVar4.Q(i34, zB);
                        i19++;
                    } else {
                        zQ = zQ2;
                    }
                } else {
                    z9 = z8;
                    nVar2 = nVar;
                    iO2 = iO2;
                    i18 = iL;
                    z17 = eVar.f2260b;
                    fVar3 = eVar.f2259a;
                    if (z17) {
                        while (r0.hasNext()) {
                            eVar7.i();
                            eVar7.f167a = false;
                            k kVar116 = eVar7.f173d;
                            kVar116.f2304e.f2276j = false;
                            kVar116.f2306g = false;
                            kVar116.n();
                            b2.m mVar116 = eVar7.f175e;
                            mVar116.f2304e.f2276j = false;
                            mVar116.f2306g = false;
                            mVar116.m();
                        }
                        i32 = 0;
                        fVar3.i();
                        fVar3.f167a = false;
                        k kVar117 = fVar3.f173d;
                        kVar117.f2304e.f2276j = false;
                        kVar117.f2306g = false;
                        kVar117.n();
                        b2.m mVar117 = fVar3.f175e;
                        mVar117.f2304e.f2276j = false;
                        mVar117.f2306g = false;
                        mVar117.m();
                        eVar.c();
                    } else {
                        i32 = 0;
                    }
                    eVar.b(eVar.f2262d);
                    fVar3.X = i32;
                    fVar3.Y = i32;
                    fVar3.f173d.f2307h.d(i32);
                    fVar3.f175e.f2307h.d(i32);
                    i33 = 1073741824;
                    if (mode == 1073741824) {
                        i34 = 1;
                        zQ2 = fVar4.Q(i32, zB) & true;
                        i19 = 1;
                    } else {
                        i34 = 1;
                        i19 = 0;
                        zQ2 = true;
                    }
                    if (mode2 == 1073741824) {
                        zQ = zQ2 & fVar4.Q(i34, zB);
                        i19++;
                    } else {
                        zQ = zQ2;
                    }
                }
                if (zQ) {
                    if (mode == i33) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    if (mode2 == i33) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    fVar4.L(z18, z19);
                }
            } else {
                z9 = z8;
                nVar2 = nVar;
                iO2 = iO2;
                i18 = iL;
                i19 = 0;
                zQ = false;
            }
            if (zQ) {
            }
            i20 = fVar4.C0;
            if (size > 0) {
                size3 = fVar4.f254p0.size();
                boolean zS7 = fVar4.S(64);
                nVar7 = fVar4.f210t0;
                while (i29 < size3) {
                    eVar5 = (e) fVar4.f254p0.get(i29);
                    if (!(eVar5 instanceof i)) {
                        iK = eVar5.k(0);
                        int iK10 = eVar5.k(1);
                        if (iK == 3) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        if (!z16) {
                            if (z16) {
                                eVar2.x(0, eVar5, nVar7);
                            }
                        } else if (z16) {
                            eVar2.x(0, eVar5, nVar7);
                        }
                    }
                }
                constraintLayout = (ConstraintLayout) nVar7.f2292g;
                childCount = constraintLayout.getChildCount();
                while (i30 < childCount) {
                    constraintLayout.getChildAt(i30);
                }
                arrayList = constraintLayout.f1167t;
                size4 = arrayList.size();
                if (size4 > 0) {
                    while (i31 < size4) {
                        ((b) arrayList.get(i31)).getClass();
                    }
                }
            }
            eVar2.B(fVar4);
            size2 = ((ArrayList) eVar2.f3639t).size();
            i21 = iO2;
            i22 = i18;
            if (size > 0) {
                eVar2.A(fVar4, 0, i21, i22);
            }
            if (size2 > 0) {
                iArr2 = fVar4.f196o0;
                if (iArr2[0] == 2) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (iArr2[1] == 2) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                iMax3 = Math.max(fVar.o(), ((a2.f) eVar2.f3641v).f168a0);
                iMax4 = Math.max(fVar.l(), ((a2.f) eVar2.f3641v).f170b0);
                i24 = 0;
                z12 = false;
                while (i24 < size2) {
                    eVar4 = (e) ((ArrayList) eVar2.f3639t).get(i24);
                    if (eVar4 instanceof h) {
                        nVar6 = nVar2;
                    } else {
                        iO5 = eVar4.o();
                        iL4 = eVar4.l();
                        nVar6 = nVar2;
                        boolean zX8 = z12 | eVar2.x(1, eVar4, nVar6);
                        iO6 = eVar4.o();
                        z14 = zX8;
                        iL5 = eVar4.l();
                        if (iO6 != iO5) {
                            eVar4.K(iO6);
                            if (z10) {
                                iMax3 = Math.max(iMax3, eVar4.j(4).e() + eVar4.p() + eVar4.T);
                            }
                            z14 = true;
                        }
                        if (iL5 != iL4) {
                            eVar4.H(iL5);
                            if (z11) {
                                iMax4 = Math.max(iMax4, eVar4.j(5).e() + eVar4.q() + eVar4.U);
                            }
                            z15 = true;
                        } else {
                            z15 = z14;
                        }
                        z12 = ((h) eVar4).f242x0 | z15;
                    }
                    i24++;
                    nVar2 = nVar6;
                    i20 = i20;
                }
                i23 = i20;
                nVar3 = nVar2;
                i25 = 0;
                while (true) {
                    if (i25 < 2) {
                        z13 = z12;
                        i26 = 0;
                        while (i26 < size2) {
                            eVar3 = (e) ((ArrayList) eVar2.f3639t).get(i26);
                            if (eVar3 instanceof a2.j) {
                                iO3 = eVar3.o();
                                iL2 = eVar3.l();
                                i28 = size2;
                                int i4113 = eVar3.Z;
                                zX = eVar2.x(i25 == 1 ? 2 : 1, eVar3, nVar3) | z13;
                                iO4 = eVar3.o();
                                nVar5 = nVar3;
                                iL3 = eVar3.l();
                                if (iO4 != iO3) {
                                    eVar3.K(iO4);
                                    if (!z10) {
                                    }
                                    zX = true;
                                }
                                if (iL3 != iL2) {
                                    eVar3.H(iL3);
                                    if (!z11) {
                                    }
                                    zX = true;
                                }
                                if (eVar3.D) {
                                    z13 = zX;
                                } else {
                                    z13 = zX;
                                }
                            } else {
                                iO3 = eVar3.o();
                                iL2 = eVar3.l();
                                i28 = size2;
                                int i4114 = eVar3.Z;
                                zX = eVar2.x(i25 == 1 ? 2 : 1, eVar3, nVar3) | z13;
                                iO4 = eVar3.o();
                                nVar5 = nVar3;
                                iL3 = eVar3.l();
                                if (iO4 != iO3) {
                                    eVar3.K(iO4);
                                    if (!z10) {
                                    }
                                    zX = true;
                                }
                                if (iL3 != iL2) {
                                    eVar3.H(iL3);
                                    if (!z11) {
                                    }
                                    zX = true;
                                }
                                if (eVar3.D) {
                                    z13 = zX;
                                } else {
                                    z13 = zX;
                                }
                            }
                            i26++;
                            size2 = i28;
                            nVar3 = nVar5;
                        }
                        nVar4 = nVar3;
                        i27 = size2;
                        if (z13) {
                            fVar2 = fVar;
                            break;
                        }
                        i25++;
                        eVar2.A(fVar, i25, i21, i22);
                        fVar4 = fVar;
                        size2 = i27;
                        nVar3 = nVar4;
                        z12 = false;
                    }
                }
                fVar2.C0 = i23;
                y1.d.f10711p = fVar2.S(512);
            }
            i23 = i20;
            fVar2 = fVar4;
            fVar2.C0 = i23;
            y1.d.f10711p = fVar2.S(512);
            iMax2 = Math.max(0, this.f1170w);
            i13 = 2;
            iO = fVar.o();
            eVar = fVar4.f208r0;
            i14 = iMax;
            if (i14 == iO) {
                eVar.f2261c = true;
            } else {
                eVar.f2261c = true;
            }
            fVar4.X = 0;
            fVar4.Y = 0;
            int i4115 = this.f1171x - i44;
            iArr = fVar4.B;
            iArr[0] = i4115;
            iArr[1] = this.f1172y - i43;
            fVar4.f168a0 = 0;
            fVar4.f170b0 = 0;
            fVar4.I(i12);
            fVar4.K(i14);
            fVar4.J(i13);
            fVar4.H(iMax2);
            i15 = this.f1169v - i44;
            if (i15 < 0) {
                fVar4.f168a0 = 0;
            } else {
                fVar4.f168a0 = i15;
            }
            i16 = this.f1170w - i43;
            if (i16 < 0) {
                fVar4.f170b0 = 0;
            } else {
                fVar4.f170b0 = i16;
            }
            fVar4.f213w0 = iMax7;
            fVar4.f214x0 = iMax5;
            eVar2 = fVar4.f207q0;
            eVar2.getClass();
            nVar = fVar4.f210t0;
            size = fVar4.f254p0.size();
            iO2 = fVar.o();
            iL = fVar.l();
            zB = l.b(i9, 128);
            if (zB) {
                z = true;
            } else {
                z = true;
            }
            if (z) {
                i39 = 0;
                while (true) {
                    if (i39 < size) {
                        eVar6 = (e) fVar4.f254p0.get(i39);
                        iArr4 = eVar6.f196o0;
                        if (iArr4[0] == 3) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        if (iArr4[1] == 3) {
                            z23 = true;
                        } else {
                            z23 = false;
                        }
                        if (z22) {
                            z24 = false;
                        } else {
                            z24 = false;
                        }
                        if (!eVar6.v()) {
                        }
                        i17 = 1073741824;
                        z = false;
                    } else {
                        i17 = 1073741824;
                    }
                }
            } else {
                i17 = 1073741824;
            }
            z8 = ((mode != i17 && mode2 == i17) || zB) & z;
            if (z8) {
                iMin = Math.min(iArr[0], i41);
                iMin2 = Math.min(iArr[1], i42);
                if (mode == 1073741824) {
                    fVar4.K(iMin);
                    fVar4.f208r0.f2260b = true;
                }
                if (mode2 == 1073741824) {
                    fVar4.H(iMin2);
                    fVar4.f208r0.f2260b = true;
                }
                if (mode == 1073741824) {
                    z9 = z8;
                    nVar2 = nVar;
                    iO2 = iO2;
                    i18 = iL;
                    z17 = eVar.f2260b;
                    fVar3 = eVar.f2259a;
                    if (z17) {
                        while (r0.hasNext()) {
                            eVar7.i();
                            eVar7.f167a = false;
                            k kVar118 = eVar7.f173d;
                            kVar118.f2304e.f2276j = false;
                            kVar118.f2306g = false;
                            kVar118.n();
                            b2.m mVar118 = eVar7.f175e;
                            mVar118.f2304e.f2276j = false;
                            mVar118.f2306g = false;
                            mVar118.m();
                        }
                        i32 = 0;
                        fVar3.i();
                        fVar3.f167a = false;
                        k kVar119 = fVar3.f173d;
                        kVar119.f2304e.f2276j = false;
                        kVar119.f2306g = false;
                        kVar119.n();
                        b2.m mVar119 = fVar3.f175e;
                        mVar119.f2304e.f2276j = false;
                        mVar119.f2306g = false;
                        mVar119.m();
                        eVar.c();
                    } else {
                        i32 = 0;
                    }
                    eVar.b(eVar.f2262d);
                    fVar3.X = i32;
                    fVar3.Y = i32;
                    fVar3.f173d.f2307h.d(i32);
                    fVar3.f175e.f2307h.d(i32);
                    i33 = 1073741824;
                    if (mode == 1073741824) {
                        i34 = 1;
                        zQ2 = fVar4.Q(i32, zB) & true;
                        i19 = 1;
                    } else {
                        i34 = 1;
                        i19 = 0;
                        zQ2 = true;
                    }
                    if (mode2 == 1073741824) {
                        zQ = zQ2 & fVar4.Q(i34, zB);
                        i19++;
                    } else {
                        zQ = zQ2;
                    }
                } else {
                    z9 = z8;
                    nVar2 = nVar;
                    iO2 = iO2;
                    i18 = iL;
                    z17 = eVar.f2260b;
                    fVar3 = eVar.f2259a;
                    if (z17) {
                        while (r0.hasNext()) {
                            eVar7.i();
                            eVar7.f167a = false;
                            k kVar1110 = eVar7.f173d;
                            kVar1110.f2304e.f2276j = false;
                            kVar1110.f2306g = false;
                            kVar1110.n();
                            b2.m mVar1110 = eVar7.f175e;
                            mVar1110.f2304e.f2276j = false;
                            mVar1110.f2306g = false;
                            mVar1110.m();
                        }
                        i32 = 0;
                        fVar3.i();
                        fVar3.f167a = false;
                        k kVar1111 = fVar3.f173d;
                        kVar1111.f2304e.f2276j = false;
                        kVar1111.f2306g = false;
                        kVar1111.n();
                        b2.m mVar1111 = fVar3.f175e;
                        mVar1111.f2304e.f2276j = false;
                        mVar1111.f2306g = false;
                        mVar1111.m();
                        eVar.c();
                    } else {
                        i32 = 0;
                    }
                    eVar.b(eVar.f2262d);
                    fVar3.X = i32;
                    fVar3.Y = i32;
                    fVar3.f173d.f2307h.d(i32);
                    fVar3.f175e.f2307h.d(i32);
                    i33 = 1073741824;
                    if (mode == 1073741824) {
                        i34 = 1;
                        zQ2 = fVar4.Q(i32, zB) & true;
                        i19 = 1;
                    } else {
                        i34 = 1;
                        i19 = 0;
                        zQ2 = true;
                    }
                    if (mode2 == 1073741824) {
                        zQ = zQ2 & fVar4.Q(i34, zB);
                        i19++;
                    } else {
                        zQ = zQ2;
                    }
                }
                if (zQ) {
                    if (mode == i33) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    if (mode2 == i33) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    fVar4.L(z18, z19);
                }
            } else {
                z9 = z8;
                nVar2 = nVar;
                iO2 = iO2;
                i18 = iL;
                i19 = 0;
                zQ = false;
            }
            if (zQ) {
            }
            i20 = fVar4.C0;
            if (size > 0) {
                size3 = fVar4.f254p0.size();
                boolean zS8 = fVar4.S(64);
                nVar7 = fVar4.f210t0;
                while (i29 < size3) {
                    eVar5 = (e) fVar4.f254p0.get(i29);
                    if (!(eVar5 instanceof i)) {
                        iK = eVar5.k(0);
                        int iK11 = eVar5.k(1);
                        if (iK == 3) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        if (!z16) {
                            if (z16) {
                                eVar2.x(0, eVar5, nVar7);
                            }
                        } else if (z16) {
                            eVar2.x(0, eVar5, nVar7);
                        }
                    }
                }
                constraintLayout = (ConstraintLayout) nVar7.f2292g;
                childCount = constraintLayout.getChildCount();
                while (i30 < childCount) {
                    constraintLayout.getChildAt(i30);
                }
                arrayList = constraintLayout.f1167t;
                size4 = arrayList.size();
                if (size4 > 0) {
                    while (i31 < size4) {
                        ((b) arrayList.get(i31)).getClass();
                    }
                }
            }
            eVar2.B(fVar4);
            size2 = ((ArrayList) eVar2.f3639t).size();
            i21 = iO2;
            i22 = i18;
            if (size > 0) {
                eVar2.A(fVar4, 0, i21, i22);
            }
            if (size2 > 0) {
                iArr2 = fVar4.f196o0;
                if (iArr2[0] == 2) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (iArr2[1] == 2) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                iMax3 = Math.max(fVar.o(), ((a2.f) eVar2.f3641v).f168a0);
                iMax4 = Math.max(fVar.l(), ((a2.f) eVar2.f3641v).f170b0);
                i24 = 0;
                z12 = false;
                while (i24 < size2) {
                    eVar4 = (e) ((ArrayList) eVar2.f3639t).get(i24);
                    if (eVar4 instanceof h) {
                        nVar6 = nVar2;
                    } else {
                        iO5 = eVar4.o();
                        iL4 = eVar4.l();
                        nVar6 = nVar2;
                        boolean zX9 = z12 | eVar2.x(1, eVar4, nVar6);
                        iO6 = eVar4.o();
                        z14 = zX9;
                        iL5 = eVar4.l();
                        if (iO6 != iO5) {
                            eVar4.K(iO6);
                            if (z10) {
                                iMax3 = Math.max(iMax3, eVar4.j(4).e() + eVar4.p() + eVar4.T);
                            }
                            z14 = true;
                        }
                        if (iL5 != iL4) {
                            eVar4.H(iL5);
                            if (z11) {
                                iMax4 = Math.max(iMax4, eVar4.j(5).e() + eVar4.q() + eVar4.U);
                            }
                            z15 = true;
                        } else {
                            z15 = z14;
                        }
                        z12 = ((h) eVar4).f242x0 | z15;
                    }
                    i24++;
                    nVar2 = nVar6;
                    i20 = i20;
                }
                i23 = i20;
                nVar3 = nVar2;
                i25 = 0;
                while (true) {
                    if (i25 < 2) {
                        z13 = z12;
                        i26 = 0;
                        while (i26 < size2) {
                            eVar3 = (e) ((ArrayList) eVar2.f3639t).get(i26);
                            if (eVar3 instanceof a2.j) {
                                iO3 = eVar3.o();
                                iL2 = eVar3.l();
                                i28 = size2;
                                int i4116 = eVar3.Z;
                                zX = eVar2.x(i25 == 1 ? 2 : 1, eVar3, nVar3) | z13;
                                iO4 = eVar3.o();
                                nVar5 = nVar3;
                                iL3 = eVar3.l();
                                if (iO4 != iO3) {
                                    eVar3.K(iO4);
                                    if (!z10) {
                                    }
                                    zX = true;
                                }
                                if (iL3 != iL2) {
                                    eVar3.H(iL3);
                                    if (!z11) {
                                    }
                                    zX = true;
                                }
                                if (eVar3.D) {
                                    z13 = zX;
                                } else {
                                    z13 = zX;
                                }
                            } else {
                                iO3 = eVar3.o();
                                iL2 = eVar3.l();
                                i28 = size2;
                                int i4117 = eVar3.Z;
                                zX = eVar2.x(i25 == 1 ? 2 : 1, eVar3, nVar3) | z13;
                                iO4 = eVar3.o();
                                nVar5 = nVar3;
                                iL3 = eVar3.l();
                                if (iO4 != iO3) {
                                    eVar3.K(iO4);
                                    if (!z10) {
                                    }
                                    zX = true;
                                }
                                if (iL3 != iL2) {
                                    eVar3.H(iL3);
                                    if (!z11) {
                                    }
                                    zX = true;
                                }
                                if (eVar3.D) {
                                    z13 = zX;
                                } else {
                                    z13 = zX;
                                }
                            }
                            i26++;
                            size2 = i28;
                            nVar3 = nVar5;
                        }
                        nVar4 = nVar3;
                        i27 = size2;
                        if (z13) {
                            fVar2 = fVar;
                            break;
                        }
                        i25++;
                        eVar2.A(fVar, i25, i21, i22);
                        fVar4 = fVar;
                        size2 = i27;
                        nVar3 = nVar4;
                        z12 = false;
                    }
                }
                fVar2.C0 = i23;
                y1.d.f10711p = fVar2.S(512);
            }
            i23 = i20;
            fVar2 = fVar4;
            fVar2.C0 = i23;
            y1.d.f10711p = fVar2.S(512);
        }
        i12 = childCount2 != 0 ? 2 : 1;
        iMax = 0;
        if (mode2 != Integer.MIN_VALUE) {
            if (childCount2 == 0) {
                iMax2 = i42;
            }
            i13 = 2;
            iO = fVar.o();
            eVar = fVar4.f208r0;
            i14 = iMax;
            if (i14 == iO) {
                eVar.f2261c = true;
            } else {
                eVar.f2261c = true;
            }
            fVar4.X = 0;
            fVar4.Y = 0;
            int i4118 = this.f1171x - i44;
            iArr = fVar4.B;
            iArr[0] = i4118;
            iArr[1] = this.f1172y - i43;
            fVar4.f168a0 = 0;
            fVar4.f170b0 = 0;
            fVar4.I(i12);
            fVar4.K(i14);
            fVar4.J(i13);
            fVar4.H(iMax2);
            i15 = this.f1169v - i44;
            if (i15 < 0) {
                fVar4.f168a0 = 0;
            } else {
                fVar4.f168a0 = i15;
            }
            i16 = this.f1170w - i43;
            if (i16 < 0) {
                fVar4.f170b0 = 0;
            } else {
                fVar4.f170b0 = i16;
            }
            fVar4.f213w0 = iMax7;
            fVar4.f214x0 = iMax5;
            eVar2 = fVar4.f207q0;
            eVar2.getClass();
            nVar = fVar4.f210t0;
            size = fVar4.f254p0.size();
            iO2 = fVar.o();
            iL = fVar.l();
            zB = l.b(i9, 128);
            if (zB) {
                z = true;
            } else {
                z = true;
            }
            if (z) {
                i39 = 0;
                while (true) {
                    if (i39 < size) {
                        eVar6 = (e) fVar4.f254p0.get(i39);
                        iArr4 = eVar6.f196o0;
                        if (iArr4[0] == 3) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        if (iArr4[1] == 3) {
                            z23 = true;
                        } else {
                            z23 = false;
                        }
                        if (z22) {
                            z24 = false;
                        } else {
                            z24 = false;
                        }
                        if (!eVar6.v()) {
                        }
                        i17 = 1073741824;
                        z = false;
                    } else {
                        i17 = 1073741824;
                    }
                }
            } else {
                i17 = 1073741824;
            }
            z8 = ((mode != i17 && mode2 == i17) || zB) & z;
            if (z8) {
                iMin = Math.min(iArr[0], i41);
                iMin2 = Math.min(iArr[1], i42);
                if (mode == 1073741824) {
                    fVar4.K(iMin);
                    fVar4.f208r0.f2260b = true;
                }
                if (mode2 == 1073741824) {
                    fVar4.H(iMin2);
                    fVar4.f208r0.f2260b = true;
                }
                if (mode == 1073741824) {
                    z9 = z8;
                    nVar2 = nVar;
                    iO2 = iO2;
                    i18 = iL;
                    z17 = eVar.f2260b;
                    fVar3 = eVar.f2259a;
                    if (z17) {
                        while (r0.hasNext()) {
                            eVar7.i();
                            eVar7.f167a = false;
                            k kVar1112 = eVar7.f173d;
                            kVar1112.f2304e.f2276j = false;
                            kVar1112.f2306g = false;
                            kVar1112.n();
                            b2.m mVar1112 = eVar7.f175e;
                            mVar1112.f2304e.f2276j = false;
                            mVar1112.f2306g = false;
                            mVar1112.m();
                        }
                        i32 = 0;
                        fVar3.i();
                        fVar3.f167a = false;
                        k kVar1113 = fVar3.f173d;
                        kVar1113.f2304e.f2276j = false;
                        kVar1113.f2306g = false;
                        kVar1113.n();
                        b2.m mVar1113 = fVar3.f175e;
                        mVar1113.f2304e.f2276j = false;
                        mVar1113.f2306g = false;
                        mVar1113.m();
                        eVar.c();
                    } else {
                        i32 = 0;
                    }
                    eVar.b(eVar.f2262d);
                    fVar3.X = i32;
                    fVar3.Y = i32;
                    fVar3.f173d.f2307h.d(i32);
                    fVar3.f175e.f2307h.d(i32);
                    i33 = 1073741824;
                    if (mode == 1073741824) {
                        i34 = 1;
                        zQ2 = fVar4.Q(i32, zB) & true;
                        i19 = 1;
                    } else {
                        i34 = 1;
                        i19 = 0;
                        zQ2 = true;
                    }
                    if (mode2 == 1073741824) {
                        zQ = zQ2 & fVar4.Q(i34, zB);
                        i19++;
                    } else {
                        zQ = zQ2;
                    }
                } else {
                    z9 = z8;
                    nVar2 = nVar;
                    iO2 = iO2;
                    i18 = iL;
                    z17 = eVar.f2260b;
                    fVar3 = eVar.f2259a;
                    if (z17) {
                        while (r0.hasNext()) {
                            eVar7.i();
                            eVar7.f167a = false;
                            k kVar1114 = eVar7.f173d;
                            kVar1114.f2304e.f2276j = false;
                            kVar1114.f2306g = false;
                            kVar1114.n();
                            b2.m mVar1114 = eVar7.f175e;
                            mVar1114.f2304e.f2276j = false;
                            mVar1114.f2306g = false;
                            mVar1114.m();
                        }
                        i32 = 0;
                        fVar3.i();
                        fVar3.f167a = false;
                        k kVar1115 = fVar3.f173d;
                        kVar1115.f2304e.f2276j = false;
                        kVar1115.f2306g = false;
                        kVar1115.n();
                        b2.m mVar1115 = fVar3.f175e;
                        mVar1115.f2304e.f2276j = false;
                        mVar1115.f2306g = false;
                        mVar1115.m();
                        eVar.c();
                    } else {
                        i32 = 0;
                    }
                    eVar.b(eVar.f2262d);
                    fVar3.X = i32;
                    fVar3.Y = i32;
                    fVar3.f173d.f2307h.d(i32);
                    fVar3.f175e.f2307h.d(i32);
                    i33 = 1073741824;
                    if (mode == 1073741824) {
                        i34 = 1;
                        zQ2 = fVar4.Q(i32, zB) & true;
                        i19 = 1;
                    } else {
                        i34 = 1;
                        i19 = 0;
                        zQ2 = true;
                    }
                    if (mode2 == 1073741824) {
                        zQ = zQ2 & fVar4.Q(i34, zB);
                        i19++;
                    } else {
                        zQ = zQ2;
                    }
                }
                if (zQ) {
                    if (mode == i33) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    if (mode2 == i33) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    fVar4.L(z18, z19);
                }
            } else {
                z9 = z8;
                nVar2 = nVar;
                iO2 = iO2;
                i18 = iL;
                i19 = 0;
                zQ = false;
            }
            if (zQ) {
            }
            i20 = fVar4.C0;
            if (size > 0) {
                size3 = fVar4.f254p0.size();
                boolean zS9 = fVar4.S(64);
                nVar7 = fVar4.f210t0;
                while (i29 < size3) {
                    eVar5 = (e) fVar4.f254p0.get(i29);
                    if (!(eVar5 instanceof i)) {
                        iK = eVar5.k(0);
                        int iK12 = eVar5.k(1);
                        if (iK == 3) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        if (!z16) {
                            if (z16) {
                                eVar2.x(0, eVar5, nVar7);
                            }
                        } else if (z16) {
                            eVar2.x(0, eVar5, nVar7);
                        }
                    }
                }
                constraintLayout = (ConstraintLayout) nVar7.f2292g;
                childCount = constraintLayout.getChildCount();
                while (i30 < childCount) {
                    constraintLayout.getChildAt(i30);
                }
                arrayList = constraintLayout.f1167t;
                size4 = arrayList.size();
                if (size4 > 0) {
                    while (i31 < size4) {
                        ((b) arrayList.get(i31)).getClass();
                    }
                }
            }
            eVar2.B(fVar4);
            size2 = ((ArrayList) eVar2.f3639t).size();
            i21 = iO2;
            i22 = i18;
            if (size > 0) {
                eVar2.A(fVar4, 0, i21, i22);
            }
            if (size2 > 0) {
                iArr2 = fVar4.f196o0;
                if (iArr2[0] == 2) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (iArr2[1] == 2) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                iMax3 = Math.max(fVar.o(), ((a2.f) eVar2.f3641v).f168a0);
                iMax4 = Math.max(fVar.l(), ((a2.f) eVar2.f3641v).f170b0);
                i24 = 0;
                z12 = false;
                while (i24 < size2) {
                    eVar4 = (e) ((ArrayList) eVar2.f3639t).get(i24);
                    if (eVar4 instanceof h) {
                        nVar6 = nVar2;
                    } else {
                        iO5 = eVar4.o();
                        iL4 = eVar4.l();
                        nVar6 = nVar2;
                        boolean zX10 = z12 | eVar2.x(1, eVar4, nVar6);
                        iO6 = eVar4.o();
                        z14 = zX10;
                        iL5 = eVar4.l();
                        if (iO6 != iO5) {
                            eVar4.K(iO6);
                            if (z10) {
                                iMax3 = Math.max(iMax3, eVar4.j(4).e() + eVar4.p() + eVar4.T);
                            }
                            z14 = true;
                        }
                        if (iL5 != iL4) {
                            eVar4.H(iL5);
                            if (z11) {
                                iMax4 = Math.max(iMax4, eVar4.j(5).e() + eVar4.q() + eVar4.U);
                            }
                            z15 = true;
                        } else {
                            z15 = z14;
                        }
                        z12 = ((h) eVar4).f242x0 | z15;
                    }
                    i24++;
                    nVar2 = nVar6;
                    i20 = i20;
                }
                i23 = i20;
                nVar3 = nVar2;
                i25 = 0;
                while (true) {
                    if (i25 < 2) {
                        z13 = z12;
                        i26 = 0;
                        while (i26 < size2) {
                            eVar3 = (e) ((ArrayList) eVar2.f3639t).get(i26);
                            if (eVar3 instanceof a2.j) {
                                iO3 = eVar3.o();
                                iL2 = eVar3.l();
                                i28 = size2;
                                int i4119 = eVar3.Z;
                                zX = eVar2.x(i25 == 1 ? 2 : 1, eVar3, nVar3) | z13;
                                iO4 = eVar3.o();
                                nVar5 = nVar3;
                                iL3 = eVar3.l();
                                if (iO4 != iO3) {
                                    eVar3.K(iO4);
                                    if (!z10) {
                                    }
                                    zX = true;
                                }
                                if (iL3 != iL2) {
                                    eVar3.H(iL3);
                                    if (!z11) {
                                    }
                                    zX = true;
                                }
                                if (eVar3.D) {
                                    z13 = zX;
                                } else {
                                    z13 = zX;
                                }
                            } else {
                                iO3 = eVar3.o();
                                iL2 = eVar3.l();
                                i28 = size2;
                                int i41110 = eVar3.Z;
                                zX = eVar2.x(i25 == 1 ? 2 : 1, eVar3, nVar3) | z13;
                                iO4 = eVar3.o();
                                nVar5 = nVar3;
                                iL3 = eVar3.l();
                                if (iO4 != iO3) {
                                    eVar3.K(iO4);
                                    if (!z10) {
                                    }
                                    zX = true;
                                }
                                if (iL3 != iL2) {
                                    eVar3.H(iL3);
                                    if (!z11) {
                                    }
                                    zX = true;
                                }
                                if (eVar3.D) {
                                    z13 = zX;
                                } else {
                                    z13 = zX;
                                }
                            }
                            i26++;
                            size2 = i28;
                            nVar3 = nVar5;
                        }
                        nVar4 = nVar3;
                        i27 = size2;
                        if (z13) {
                            fVar2 = fVar;
                            break;
                        }
                        i25++;
                        eVar2.A(fVar, i25, i21, i22);
                        fVar4 = fVar;
                        size2 = i27;
                        nVar3 = nVar4;
                        z12 = false;
                    }
                }
                fVar2.C0 = i23;
                y1.d.f10711p = fVar2.S(512);
            }
            i23 = i20;
            fVar2 = fVar4;
            fVar2.C0 = i23;
            y1.d.f10711p = fVar2.S(512);
        }
        if (mode2 != 0) {
            if (mode2 != 1073741824) {
                iMax2 = Math.min(this.f1172y - i43, i42);
                i13 = 1;
            }
            iO = fVar.o();
            eVar = fVar4.f208r0;
            i14 = iMax;
            if (i14 == iO) {
                eVar.f2261c = true;
            } else {
                eVar.f2261c = true;
            }
            fVar4.X = 0;
            fVar4.Y = 0;
            int i41111 = this.f1171x - i44;
            iArr = fVar4.B;
            iArr[0] = i41111;
            iArr[1] = this.f1172y - i43;
            fVar4.f168a0 = 0;
            fVar4.f170b0 = 0;
            fVar4.I(i12);
            fVar4.K(i14);
            fVar4.J(i13);
            fVar4.H(iMax2);
            i15 = this.f1169v - i44;
            if (i15 < 0) {
                fVar4.f168a0 = 0;
            } else {
                fVar4.f168a0 = i15;
            }
            i16 = this.f1170w - i43;
            if (i16 < 0) {
                fVar4.f170b0 = 0;
            } else {
                fVar4.f170b0 = i16;
            }
            fVar4.f213w0 = iMax7;
            fVar4.f214x0 = iMax5;
            eVar2 = fVar4.f207q0;
            eVar2.getClass();
            nVar = fVar4.f210t0;
            size = fVar4.f254p0.size();
            iO2 = fVar.o();
            iL = fVar.l();
            zB = l.b(i9, 128);
            if (zB) {
                z = true;
            } else {
                z = true;
            }
            if (z) {
                i39 = 0;
                while (true) {
                    if (i39 < size) {
                        eVar6 = (e) fVar4.f254p0.get(i39);
                        iArr4 = eVar6.f196o0;
                        if (iArr4[0] == 3) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        if (iArr4[1] == 3) {
                            z23 = true;
                        } else {
                            z23 = false;
                        }
                        if (z22) {
                            z24 = false;
                        } else {
                            z24 = false;
                        }
                        if (!eVar6.v()) {
                        }
                        i17 = 1073741824;
                        z = false;
                    } else {
                        i17 = 1073741824;
                    }
                }
            } else {
                i17 = 1073741824;
            }
            z8 = ((mode != i17 && mode2 == i17) || zB) & z;
            if (z8) {
                iMin = Math.min(iArr[0], i41);
                iMin2 = Math.min(iArr[1], i42);
                if (mode == 1073741824) {
                    fVar4.K(iMin);
                    fVar4.f208r0.f2260b = true;
                }
                if (mode2 == 1073741824) {
                    fVar4.H(iMin2);
                    fVar4.f208r0.f2260b = true;
                }
                if (mode == 1073741824) {
                    z9 = z8;
                    nVar2 = nVar;
                    iO2 = iO2;
                    i18 = iL;
                    z17 = eVar.f2260b;
                    fVar3 = eVar.f2259a;
                    if (z17) {
                        while (r0.hasNext()) {
                            eVar7.i();
                            eVar7.f167a = false;
                            k kVar1116 = eVar7.f173d;
                            kVar1116.f2304e.f2276j = false;
                            kVar1116.f2306g = false;
                            kVar1116.n();
                            b2.m mVar1116 = eVar7.f175e;
                            mVar1116.f2304e.f2276j = false;
                            mVar1116.f2306g = false;
                            mVar1116.m();
                        }
                        i32 = 0;
                        fVar3.i();
                        fVar3.f167a = false;
                        k kVar1117 = fVar3.f173d;
                        kVar1117.f2304e.f2276j = false;
                        kVar1117.f2306g = false;
                        kVar1117.n();
                        b2.m mVar1117 = fVar3.f175e;
                        mVar1117.f2304e.f2276j = false;
                        mVar1117.f2306g = false;
                        mVar1117.m();
                        eVar.c();
                    } else {
                        i32 = 0;
                    }
                    eVar.b(eVar.f2262d);
                    fVar3.X = i32;
                    fVar3.Y = i32;
                    fVar3.f173d.f2307h.d(i32);
                    fVar3.f175e.f2307h.d(i32);
                    i33 = 1073741824;
                    if (mode == 1073741824) {
                        i34 = 1;
                        zQ2 = fVar4.Q(i32, zB) & true;
                        i19 = 1;
                    } else {
                        i34 = 1;
                        i19 = 0;
                        zQ2 = true;
                    }
                    if (mode2 == 1073741824) {
                        zQ = zQ2 & fVar4.Q(i34, zB);
                        i19++;
                    } else {
                        zQ = zQ2;
                    }
                } else {
                    z9 = z8;
                    nVar2 = nVar;
                    iO2 = iO2;
                    i18 = iL;
                    z17 = eVar.f2260b;
                    fVar3 = eVar.f2259a;
                    if (z17) {
                        while (r0.hasNext()) {
                            eVar7.i();
                            eVar7.f167a = false;
                            k kVar1118 = eVar7.f173d;
                            kVar1118.f2304e.f2276j = false;
                            kVar1118.f2306g = false;
                            kVar1118.n();
                            b2.m mVar1118 = eVar7.f175e;
                            mVar1118.f2304e.f2276j = false;
                            mVar1118.f2306g = false;
                            mVar1118.m();
                        }
                        i32 = 0;
                        fVar3.i();
                        fVar3.f167a = false;
                        k kVar1119 = fVar3.f173d;
                        kVar1119.f2304e.f2276j = false;
                        kVar1119.f2306g = false;
                        kVar1119.n();
                        b2.m mVar1119 = fVar3.f175e;
                        mVar1119.f2304e.f2276j = false;
                        mVar1119.f2306g = false;
                        mVar1119.m();
                        eVar.c();
                    } else {
                        i32 = 0;
                    }
                    eVar.b(eVar.f2262d);
                    fVar3.X = i32;
                    fVar3.Y = i32;
                    fVar3.f173d.f2307h.d(i32);
                    fVar3.f175e.f2307h.d(i32);
                    i33 = 1073741824;
                    if (mode == 1073741824) {
                        i34 = 1;
                        zQ2 = fVar4.Q(i32, zB) & true;
                        i19 = 1;
                    } else {
                        i34 = 1;
                        i19 = 0;
                        zQ2 = true;
                    }
                    if (mode2 == 1073741824) {
                        zQ = zQ2 & fVar4.Q(i34, zB);
                        i19++;
                    } else {
                        zQ = zQ2;
                    }
                }
                if (zQ) {
                    if (mode == i33) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    if (mode2 == i33) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    fVar4.L(z18, z19);
                }
            } else {
                z9 = z8;
                nVar2 = nVar;
                iO2 = iO2;
                i18 = iL;
                i19 = 0;
                zQ = false;
            }
            if (zQ) {
            }
            i20 = fVar4.C0;
            if (size > 0) {
                size3 = fVar4.f254p0.size();
                boolean zS10 = fVar4.S(64);
                nVar7 = fVar4.f210t0;
                while (i29 < size3) {
                    eVar5 = (e) fVar4.f254p0.get(i29);
                    if (!(eVar5 instanceof i)) {
                        iK = eVar5.k(0);
                        int iK13 = eVar5.k(1);
                        if (iK == 3) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        if (!z16) {
                            if (z16) {
                                eVar2.x(0, eVar5, nVar7);
                            }
                        } else if (z16) {
                            eVar2.x(0, eVar5, nVar7);
                        }
                    }
                }
                constraintLayout = (ConstraintLayout) nVar7.f2292g;
                childCount = constraintLayout.getChildCount();
                while (i30 < childCount) {
                    constraintLayout.getChildAt(i30);
                }
                arrayList = constraintLayout.f1167t;
                size4 = arrayList.size();
                if (size4 > 0) {
                    while (i31 < size4) {
                        ((b) arrayList.get(i31)).getClass();
                    }
                }
            }
            eVar2.B(fVar4);
            size2 = ((ArrayList) eVar2.f3639t).size();
            i21 = iO2;
            i22 = i18;
            if (size > 0) {
                eVar2.A(fVar4, 0, i21, i22);
            }
            if (size2 > 0) {
                iArr2 = fVar4.f196o0;
                if (iArr2[0] == 2) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (iArr2[1] == 2) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                iMax3 = Math.max(fVar.o(), ((a2.f) eVar2.f3641v).f168a0);
                iMax4 = Math.max(fVar.l(), ((a2.f) eVar2.f3641v).f170b0);
                i24 = 0;
                z12 = false;
                while (i24 < size2) {
                    eVar4 = (e) ((ArrayList) eVar2.f3639t).get(i24);
                    if (eVar4 instanceof h) {
                        nVar6 = nVar2;
                    } else {
                        iO5 = eVar4.o();
                        iL4 = eVar4.l();
                        nVar6 = nVar2;
                        boolean zX11 = z12 | eVar2.x(1, eVar4, nVar6);
                        iO6 = eVar4.o();
                        z14 = zX11;
                        iL5 = eVar4.l();
                        if (iO6 != iO5) {
                            eVar4.K(iO6);
                            if (z10) {
                                iMax3 = Math.max(iMax3, eVar4.j(4).e() + eVar4.p() + eVar4.T);
                            }
                            z14 = true;
                        }
                        if (iL5 != iL4) {
                            eVar4.H(iL5);
                            if (z11) {
                                iMax4 = Math.max(iMax4, eVar4.j(5).e() + eVar4.q() + eVar4.U);
                            }
                            z15 = true;
                        } else {
                            z15 = z14;
                        }
                        z12 = ((h) eVar4).f242x0 | z15;
                    }
                    i24++;
                    nVar2 = nVar6;
                    i20 = i20;
                }
                i23 = i20;
                nVar3 = nVar2;
                i25 = 0;
                while (true) {
                    if (i25 < 2) {
                        z13 = z12;
                        i26 = 0;
                        while (i26 < size2) {
                            eVar3 = (e) ((ArrayList) eVar2.f3639t).get(i26);
                            if (eVar3 instanceof a2.j) {
                                iO3 = eVar3.o();
                                iL2 = eVar3.l();
                                i28 = size2;
                                int i41112 = eVar3.Z;
                                zX = eVar2.x(i25 == 1 ? 2 : 1, eVar3, nVar3) | z13;
                                iO4 = eVar3.o();
                                nVar5 = nVar3;
                                iL3 = eVar3.l();
                                if (iO4 != iO3) {
                                    eVar3.K(iO4);
                                    if (!z10) {
                                    }
                                    zX = true;
                                }
                                if (iL3 != iL2) {
                                    eVar3.H(iL3);
                                    if (!z11) {
                                    }
                                    zX = true;
                                }
                                if (eVar3.D) {
                                    z13 = zX;
                                } else {
                                    z13 = zX;
                                }
                            } else {
                                iO3 = eVar3.o();
                                iL2 = eVar3.l();
                                i28 = size2;
                                int i41113 = eVar3.Z;
                                zX = eVar2.x(i25 == 1 ? 2 : 1, eVar3, nVar3) | z13;
                                iO4 = eVar3.o();
                                nVar5 = nVar3;
                                iL3 = eVar3.l();
                                if (iO4 != iO3) {
                                    eVar3.K(iO4);
                                    if (!z10) {
                                    }
                                    zX = true;
                                }
                                if (iL3 != iL2) {
                                    eVar3.H(iL3);
                                    if (!z11) {
                                    }
                                    zX = true;
                                }
                                if (eVar3.D) {
                                    z13 = zX;
                                } else {
                                    z13 = zX;
                                }
                            }
                            i26++;
                            size2 = i28;
                            nVar3 = nVar5;
                        }
                        nVar4 = nVar3;
                        i27 = size2;
                        if (z13) {
                            fVar2 = fVar;
                            break;
                        }
                        i25++;
                        eVar2.A(fVar, i25, i21, i22);
                        fVar4 = fVar;
                        size2 = i27;
                        nVar3 = nVar4;
                        z12 = false;
                    }
                }
                fVar2.C0 = i23;
                y1.d.f10711p = fVar2.S(512);
            }
            i23 = i20;
            fVar2 = fVar4;
            fVar2.C0 = i23;
            y1.d.f10711p = fVar2.S(512);
        }
        if (childCount2 != 0) {
        }
        iMax2 = 0;
        iO = fVar.o();
        eVar = fVar4.f208r0;
        i14 = iMax;
        if (i14 == iO) {
            eVar.f2261c = true;
        } else {
            eVar.f2261c = true;
        }
        fVar4.X = 0;
        fVar4.Y = 0;
        int i41114 = this.f1171x - i44;
        iArr = fVar4.B;
        iArr[0] = i41114;
        iArr[1] = this.f1172y - i43;
        fVar4.f168a0 = 0;
        fVar4.f170b0 = 0;
        fVar4.I(i12);
        fVar4.K(i14);
        fVar4.J(i13);
        fVar4.H(iMax2);
        i15 = this.f1169v - i44;
        if (i15 < 0) {
            fVar4.f168a0 = 0;
        } else {
            fVar4.f168a0 = i15;
        }
        i16 = this.f1170w - i43;
        if (i16 < 0) {
            fVar4.f170b0 = 0;
        } else {
            fVar4.f170b0 = i16;
        }
        fVar4.f213w0 = iMax7;
        fVar4.f214x0 = iMax5;
        eVar2 = fVar4.f207q0;
        eVar2.getClass();
        nVar = fVar4.f210t0;
        size = fVar4.f254p0.size();
        iO2 = fVar.o();
        iL = fVar.l();
        zB = l.b(i9, 128);
        if (zB) {
            z = true;
        } else {
            z = true;
        }
        if (z) {
            i39 = 0;
            while (true) {
                if (i39 < size) {
                    eVar6 = (e) fVar4.f254p0.get(i39);
                    iArr4 = eVar6.f196o0;
                    if (iArr4[0] == 3) {
                        z22 = true;
                    } else {
                        z22 = false;
                    }
                    if (iArr4[1] == 3) {
                        z23 = true;
                    } else {
                        z23 = false;
                    }
                    if (z22) {
                        z24 = false;
                    } else {
                        z24 = false;
                    }
                    if (!eVar6.v()) {
                    }
                    i17 = 1073741824;
                    z = false;
                } else {
                    i17 = 1073741824;
                }
            }
        } else {
            i17 = 1073741824;
        }
        z8 = ((mode != i17 && mode2 == i17) || zB) & z;
        if (z8) {
            iMin = Math.min(iArr[0], i41);
            iMin2 = Math.min(iArr[1], i42);
            if (mode == 1073741824) {
                fVar4.K(iMin);
                fVar4.f208r0.f2260b = true;
            }
            if (mode2 == 1073741824) {
                fVar4.H(iMin2);
                fVar4.f208r0.f2260b = true;
            }
            if (mode == 1073741824) {
                z9 = z8;
                nVar2 = nVar;
                iO2 = iO2;
                i18 = iL;
                z17 = eVar.f2260b;
                fVar3 = eVar.f2259a;
                if (z17) {
                    while (r0.hasNext()) {
                        eVar7.i();
                        eVar7.f167a = false;
                        k kVar11110 = eVar7.f173d;
                        kVar11110.f2304e.f2276j = false;
                        kVar11110.f2306g = false;
                        kVar11110.n();
                        b2.m mVar11110 = eVar7.f175e;
                        mVar11110.f2304e.f2276j = false;
                        mVar11110.f2306g = false;
                        mVar11110.m();
                    }
                    i32 = 0;
                    fVar3.i();
                    fVar3.f167a = false;
                    k kVar11111 = fVar3.f173d;
                    kVar11111.f2304e.f2276j = false;
                    kVar11111.f2306g = false;
                    kVar11111.n();
                    b2.m mVar11111 = fVar3.f175e;
                    mVar11111.f2304e.f2276j = false;
                    mVar11111.f2306g = false;
                    mVar11111.m();
                    eVar.c();
                } else {
                    i32 = 0;
                }
                eVar.b(eVar.f2262d);
                fVar3.X = i32;
                fVar3.Y = i32;
                fVar3.f173d.f2307h.d(i32);
                fVar3.f175e.f2307h.d(i32);
                i33 = 1073741824;
                if (mode == 1073741824) {
                    i34 = 1;
                    zQ2 = fVar4.Q(i32, zB) & true;
                    i19 = 1;
                } else {
                    i34 = 1;
                    i19 = 0;
                    zQ2 = true;
                }
                if (mode2 == 1073741824) {
                    zQ = zQ2 & fVar4.Q(i34, zB);
                    i19++;
                } else {
                    zQ = zQ2;
                }
            } else {
                z9 = z8;
                nVar2 = nVar;
                iO2 = iO2;
                i18 = iL;
                z17 = eVar.f2260b;
                fVar3 = eVar.f2259a;
                if (z17) {
                    while (r0.hasNext()) {
                        eVar7.i();
                        eVar7.f167a = false;
                        k kVar11112 = eVar7.f173d;
                        kVar11112.f2304e.f2276j = false;
                        kVar11112.f2306g = false;
                        kVar11112.n();
                        b2.m mVar11112 = eVar7.f175e;
                        mVar11112.f2304e.f2276j = false;
                        mVar11112.f2306g = false;
                        mVar11112.m();
                    }
                    i32 = 0;
                    fVar3.i();
                    fVar3.f167a = false;
                    k kVar11113 = fVar3.f173d;
                    kVar11113.f2304e.f2276j = false;
                    kVar11113.f2306g = false;
                    kVar11113.n();
                    b2.m mVar11113 = fVar3.f175e;
                    mVar11113.f2304e.f2276j = false;
                    mVar11113.f2306g = false;
                    mVar11113.m();
                    eVar.c();
                } else {
                    i32 = 0;
                }
                eVar.b(eVar.f2262d);
                fVar3.X = i32;
                fVar3.Y = i32;
                fVar3.f173d.f2307h.d(i32);
                fVar3.f175e.f2307h.d(i32);
                i33 = 1073741824;
                if (mode == 1073741824) {
                    i34 = 1;
                    zQ2 = fVar4.Q(i32, zB) & true;
                    i19 = 1;
                } else {
                    i34 = 1;
                    i19 = 0;
                    zQ2 = true;
                }
                if (mode2 == 1073741824) {
                    zQ = zQ2 & fVar4.Q(i34, zB);
                    i19++;
                } else {
                    zQ = zQ2;
                }
            }
            if (zQ) {
                if (mode == i33) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                if (mode2 == i33) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                fVar4.L(z18, z19);
            }
        } else {
            z9 = z8;
            nVar2 = nVar;
            iO2 = iO2;
            i18 = iL;
            i19 = 0;
            zQ = false;
        }
        if (zQ) {
        }
        i20 = fVar4.C0;
        if (size > 0) {
            size3 = fVar4.f254p0.size();
            boolean zS11 = fVar4.S(64);
            nVar7 = fVar4.f210t0;
            while (i29 < size3) {
                eVar5 = (e) fVar4.f254p0.get(i29);
                if (!(eVar5 instanceof i)) {
                    iK = eVar5.k(0);
                    int iK14 = eVar5.k(1);
                    if (iK == 3) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    if (!z16) {
                        if (z16) {
                            eVar2.x(0, eVar5, nVar7);
                        }
                    } else if (z16) {
                        eVar2.x(0, eVar5, nVar7);
                    }
                }
            }
            constraintLayout = (ConstraintLayout) nVar7.f2292g;
            childCount = constraintLayout.getChildCount();
            while (i30 < childCount) {
                constraintLayout.getChildAt(i30);
            }
            arrayList = constraintLayout.f1167t;
            size4 = arrayList.size();
            if (size4 > 0) {
                while (i31 < size4) {
                    ((b) arrayList.get(i31)).getClass();
                }
            }
        }
        eVar2.B(fVar4);
        size2 = ((ArrayList) eVar2.f3639t).size();
        i21 = iO2;
        i22 = i18;
        if (size > 0) {
            eVar2.A(fVar4, 0, i21, i22);
        }
        if (size2 > 0) {
            iArr2 = fVar4.f196o0;
            if (iArr2[0] == 2) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (iArr2[1] == 2) {
                z11 = true;
            } else {
                z11 = false;
            }
            iMax3 = Math.max(fVar.o(), ((a2.f) eVar2.f3641v).f168a0);
            iMax4 = Math.max(fVar.l(), ((a2.f) eVar2.f3641v).f170b0);
            i24 = 0;
            z12 = false;
            while (i24 < size2) {
                eVar4 = (e) ((ArrayList) eVar2.f3639t).get(i24);
                if (eVar4 instanceof h) {
                    nVar6 = nVar2;
                } else {
                    iO5 = eVar4.o();
                    iL4 = eVar4.l();
                    nVar6 = nVar2;
                    boolean zX12 = z12 | eVar2.x(1, eVar4, nVar6);
                    iO6 = eVar4.o();
                    z14 = zX12;
                    iL5 = eVar4.l();
                    if (iO6 != iO5) {
                        eVar4.K(iO6);
                        if (z10) {
                            iMax3 = Math.max(iMax3, eVar4.j(4).e() + eVar4.p() + eVar4.T);
                        }
                        z14 = true;
                    }
                    if (iL5 != iL4) {
                        eVar4.H(iL5);
                        if (z11) {
                            iMax4 = Math.max(iMax4, eVar4.j(5).e() + eVar4.q() + eVar4.U);
                        }
                        z15 = true;
                    } else {
                        z15 = z14;
                    }
                    z12 = ((h) eVar4).f242x0 | z15;
                }
                i24++;
                nVar2 = nVar6;
                i20 = i20;
            }
            i23 = i20;
            nVar3 = nVar2;
            i25 = 0;
            while (true) {
                if (i25 < 2) {
                    z13 = z12;
                    i26 = 0;
                    while (i26 < size2) {
                        eVar3 = (e) ((ArrayList) eVar2.f3639t).get(i26);
                        if (eVar3 instanceof a2.j) {
                            iO3 = eVar3.o();
                            iL2 = eVar3.l();
                            i28 = size2;
                            int i41115 = eVar3.Z;
                            zX = eVar2.x(i25 == 1 ? 2 : 1, eVar3, nVar3) | z13;
                            iO4 = eVar3.o();
                            nVar5 = nVar3;
                            iL3 = eVar3.l();
                            if (iO4 != iO3) {
                                eVar3.K(iO4);
                                if (!z10) {
                                }
                                zX = true;
                            }
                            if (iL3 != iL2) {
                                eVar3.H(iL3);
                                if (!z11) {
                                }
                                zX = true;
                            }
                            if (eVar3.D) {
                                z13 = zX;
                            } else {
                                z13 = zX;
                            }
                        } else {
                            iO3 = eVar3.o();
                            iL2 = eVar3.l();
                            i28 = size2;
                            int i41116 = eVar3.Z;
                            zX = eVar2.x(i25 == 1 ? 2 : 1, eVar3, nVar3) | z13;
                            iO4 = eVar3.o();
                            nVar5 = nVar3;
                            iL3 = eVar3.l();
                            if (iO4 != iO3) {
                                eVar3.K(iO4);
                                if (!z10) {
                                }
                                zX = true;
                            }
                            if (iL3 != iL2) {
                                eVar3.H(iL3);
                                if (!z11) {
                                }
                                zX = true;
                            }
                            if (eVar3.D) {
                                z13 = zX;
                            } else {
                                z13 = zX;
                            }
                        }
                        i26++;
                        size2 = i28;
                        nVar3 = nVar5;
                    }
                    nVar4 = nVar3;
                    i27 = size2;
                    if (z13) {
                        fVar2 = fVar;
                        break;
                    }
                    i25++;
                    eVar2.A(fVar, i25, i21, i22);
                    fVar4 = fVar;
                    size2 = i27;
                    nVar3 = nVar4;
                    z12 = false;
                }
            }
            fVar2.C0 = i23;
            y1.d.f10711p = fVar2.S(512);
        }
        i23 = i20;
        fVar2 = fVar4;
        fVar2.C0 = i23;
        y1.d.f10711p = fVar2.S(512);
        iMax2 = Math.max(0, this.f1170w);
        i13 = 2;
        iO = fVar.o();
        eVar = fVar4.f208r0;
        i14 = iMax;
        if (i14 == iO) {
            eVar.f2261c = true;
        } else {
            eVar.f2261c = true;
        }
        fVar4.X = 0;
        fVar4.Y = 0;
        int i41117 = this.f1171x - i44;
        iArr = fVar4.B;
        iArr[0] = i41117;
        iArr[1] = this.f1172y - i43;
        fVar4.f168a0 = 0;
        fVar4.f170b0 = 0;
        fVar4.I(i12);
        fVar4.K(i14);
        fVar4.J(i13);
        fVar4.H(iMax2);
        i15 = this.f1169v - i44;
        if (i15 < 0) {
            fVar4.f168a0 = 0;
        } else {
            fVar4.f168a0 = i15;
        }
        i16 = this.f1170w - i43;
        if (i16 < 0) {
            fVar4.f170b0 = 0;
        } else {
            fVar4.f170b0 = i16;
        }
        fVar4.f213w0 = iMax7;
        fVar4.f214x0 = iMax5;
        eVar2 = fVar4.f207q0;
        eVar2.getClass();
        nVar = fVar4.f210t0;
        size = fVar4.f254p0.size();
        iO2 = fVar.o();
        iL = fVar.l();
        zB = l.b(i9, 128);
        if (zB) {
            z = true;
        } else {
            z = true;
        }
        if (z) {
            i39 = 0;
            while (true) {
                if (i39 < size) {
                    eVar6 = (e) fVar4.f254p0.get(i39);
                    iArr4 = eVar6.f196o0;
                    if (iArr4[0] == 3) {
                        z22 = true;
                    } else {
                        z22 = false;
                    }
                    if (iArr4[1] == 3) {
                        z23 = true;
                    } else {
                        z23 = false;
                    }
                    if (z22) {
                        z24 = false;
                    } else {
                        z24 = false;
                    }
                    if (!eVar6.v()) {
                    }
                    i17 = 1073741824;
                    z = false;
                } else {
                    i17 = 1073741824;
                }
            }
        } else {
            i17 = 1073741824;
        }
        z8 = ((mode != i17 && mode2 == i17) || zB) & z;
        if (z8) {
            iMin = Math.min(iArr[0], i41);
            iMin2 = Math.min(iArr[1], i42);
            if (mode == 1073741824) {
                fVar4.K(iMin);
                fVar4.f208r0.f2260b = true;
            }
            if (mode2 == 1073741824) {
                fVar4.H(iMin2);
                fVar4.f208r0.f2260b = true;
            }
            if (mode == 1073741824) {
                z9 = z8;
                nVar2 = nVar;
                iO2 = iO2;
                i18 = iL;
                z17 = eVar.f2260b;
                fVar3 = eVar.f2259a;
                if (z17) {
                    while (r0.hasNext()) {
                        eVar7.i();
                        eVar7.f167a = false;
                        k kVar11114 = eVar7.f173d;
                        kVar11114.f2304e.f2276j = false;
                        kVar11114.f2306g = false;
                        kVar11114.n();
                        b2.m mVar11114 = eVar7.f175e;
                        mVar11114.f2304e.f2276j = false;
                        mVar11114.f2306g = false;
                        mVar11114.m();
                    }
                    i32 = 0;
                    fVar3.i();
                    fVar3.f167a = false;
                    k kVar11115 = fVar3.f173d;
                    kVar11115.f2304e.f2276j = false;
                    kVar11115.f2306g = false;
                    kVar11115.n();
                    b2.m mVar11115 = fVar3.f175e;
                    mVar11115.f2304e.f2276j = false;
                    mVar11115.f2306g = false;
                    mVar11115.m();
                    eVar.c();
                } else {
                    i32 = 0;
                }
                eVar.b(eVar.f2262d);
                fVar3.X = i32;
                fVar3.Y = i32;
                fVar3.f173d.f2307h.d(i32);
                fVar3.f175e.f2307h.d(i32);
                i33 = 1073741824;
                if (mode == 1073741824) {
                    i34 = 1;
                    zQ2 = fVar4.Q(i32, zB) & true;
                    i19 = 1;
                } else {
                    i34 = 1;
                    i19 = 0;
                    zQ2 = true;
                }
                if (mode2 == 1073741824) {
                    zQ = zQ2 & fVar4.Q(i34, zB);
                    i19++;
                } else {
                    zQ = zQ2;
                }
            } else {
                z9 = z8;
                nVar2 = nVar;
                iO2 = iO2;
                i18 = iL;
                z17 = eVar.f2260b;
                fVar3 = eVar.f2259a;
                if (z17) {
                    while (r0.hasNext()) {
                        eVar7.i();
                        eVar7.f167a = false;
                        k kVar11116 = eVar7.f173d;
                        kVar11116.f2304e.f2276j = false;
                        kVar11116.f2306g = false;
                        kVar11116.n();
                        b2.m mVar11116 = eVar7.f175e;
                        mVar11116.f2304e.f2276j = false;
                        mVar11116.f2306g = false;
                        mVar11116.m();
                    }
                    i32 = 0;
                    fVar3.i();
                    fVar3.f167a = false;
                    k kVar11117 = fVar3.f173d;
                    kVar11117.f2304e.f2276j = false;
                    kVar11117.f2306g = false;
                    kVar11117.n();
                    b2.m mVar11117 = fVar3.f175e;
                    mVar11117.f2304e.f2276j = false;
                    mVar11117.f2306g = false;
                    mVar11117.m();
                    eVar.c();
                } else {
                    i32 = 0;
                }
                eVar.b(eVar.f2262d);
                fVar3.X = i32;
                fVar3.Y = i32;
                fVar3.f173d.f2307h.d(i32);
                fVar3.f175e.f2307h.d(i32);
                i33 = 1073741824;
                if (mode == 1073741824) {
                    i34 = 1;
                    zQ2 = fVar4.Q(i32, zB) & true;
                    i19 = 1;
                } else {
                    i34 = 1;
                    i19 = 0;
                    zQ2 = true;
                }
                if (mode2 == 1073741824) {
                    zQ = zQ2 & fVar4.Q(i34, zB);
                    i19++;
                } else {
                    zQ = zQ2;
                }
            }
            if (zQ) {
                if (mode == i33) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                if (mode2 == i33) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                fVar4.L(z18, z19);
            }
        } else {
            z9 = z8;
            nVar2 = nVar;
            iO2 = iO2;
            i18 = iL;
            i19 = 0;
            zQ = false;
        }
        if (zQ) {
        }
        i20 = fVar4.C0;
        if (size > 0) {
            size3 = fVar4.f254p0.size();
            boolean zS12 = fVar4.S(64);
            nVar7 = fVar4.f210t0;
            while (i29 < size3) {
                eVar5 = (e) fVar4.f254p0.get(i29);
                if (!(eVar5 instanceof i)) {
                    iK = eVar5.k(0);
                    int iK15 = eVar5.k(1);
                    if (iK == 3) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    if (!z16) {
                        if (z16) {
                            eVar2.x(0, eVar5, nVar7);
                        }
                    } else if (z16) {
                        eVar2.x(0, eVar5, nVar7);
                    }
                }
            }
            constraintLayout = (ConstraintLayout) nVar7.f2292g;
            childCount = constraintLayout.getChildCount();
            while (i30 < childCount) {
                constraintLayout.getChildAt(i30);
            }
            arrayList = constraintLayout.f1167t;
            size4 = arrayList.size();
            if (size4 > 0) {
                while (i31 < size4) {
                    ((b) arrayList.get(i31)).getClass();
                }
            }
        }
        eVar2.B(fVar4);
        size2 = ((ArrayList) eVar2.f3639t).size();
        i21 = iO2;
        i22 = i18;
        if (size > 0) {
            eVar2.A(fVar4, 0, i21, i22);
        }
        if (size2 > 0) {
            iArr2 = fVar4.f196o0;
            if (iArr2[0] == 2) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (iArr2[1] == 2) {
                z11 = true;
            } else {
                z11 = false;
            }
            iMax3 = Math.max(fVar.o(), ((a2.f) eVar2.f3641v).f168a0);
            iMax4 = Math.max(fVar.l(), ((a2.f) eVar2.f3641v).f170b0);
            i24 = 0;
            z12 = false;
            while (i24 < size2) {
                eVar4 = (e) ((ArrayList) eVar2.f3639t).get(i24);
                if (eVar4 instanceof h) {
                    nVar6 = nVar2;
                } else {
                    iO5 = eVar4.o();
                    iL4 = eVar4.l();
                    nVar6 = nVar2;
                    boolean zX13 = z12 | eVar2.x(1, eVar4, nVar6);
                    iO6 = eVar4.o();
                    z14 = zX13;
                    iL5 = eVar4.l();
                    if (iO6 != iO5) {
                        eVar4.K(iO6);
                        if (z10) {
                            iMax3 = Math.max(iMax3, eVar4.j(4).e() + eVar4.p() + eVar4.T);
                        }
                        z14 = true;
                    }
                    if (iL5 != iL4) {
                        eVar4.H(iL5);
                        if (z11) {
                            iMax4 = Math.max(iMax4, eVar4.j(5).e() + eVar4.q() + eVar4.U);
                        }
                        z15 = true;
                    } else {
                        z15 = z14;
                    }
                    z12 = ((h) eVar4).f242x0 | z15;
                }
                i24++;
                nVar2 = nVar6;
                i20 = i20;
            }
            i23 = i20;
            nVar3 = nVar2;
            i25 = 0;
            while (true) {
                if (i25 < 2) {
                    z13 = z12;
                    i26 = 0;
                    while (i26 < size2) {
                        eVar3 = (e) ((ArrayList) eVar2.f3639t).get(i26);
                        if (eVar3 instanceof a2.j) {
                            iO3 = eVar3.o();
                            iL2 = eVar3.l();
                            i28 = size2;
                            int i41118 = eVar3.Z;
                            zX = eVar2.x(i25 == 1 ? 2 : 1, eVar3, nVar3) | z13;
                            iO4 = eVar3.o();
                            nVar5 = nVar3;
                            iL3 = eVar3.l();
                            if (iO4 != iO3) {
                                eVar3.K(iO4);
                                if (!z10) {
                                }
                                zX = true;
                            }
                            if (iL3 != iL2) {
                                eVar3.H(iL3);
                                if (!z11) {
                                }
                                zX = true;
                            }
                            if (eVar3.D) {
                                z13 = zX;
                            } else {
                                z13 = zX;
                            }
                        } else {
                            iO3 = eVar3.o();
                            iL2 = eVar3.l();
                            i28 = size2;
                            int i41119 = eVar3.Z;
                            zX = eVar2.x(i25 == 1 ? 2 : 1, eVar3, nVar3) | z13;
                            iO4 = eVar3.o();
                            nVar5 = nVar3;
                            iL3 = eVar3.l();
                            if (iO4 != iO3) {
                                eVar3.K(iO4);
                                if (!z10) {
                                }
                                zX = true;
                            }
                            if (iL3 != iL2) {
                                eVar3.H(iL3);
                                if (!z11) {
                                }
                                zX = true;
                            }
                            if (eVar3.D) {
                                z13 = zX;
                            } else {
                                z13 = zX;
                            }
                        }
                        i26++;
                        size2 = i28;
                        nVar3 = nVar5;
                    }
                    nVar4 = nVar3;
                    i27 = size2;
                    if (z13) {
                        fVar2 = fVar;
                        break;
                    }
                    i25++;
                    eVar2.A(fVar, i25, i21, i22);
                    fVar4 = fVar;
                    size2 = i27;
                    nVar3 = nVar4;
                    z12 = false;
                }
            }
            fVar2.C0 = i23;
            y1.d.f10711p = fVar2.S(512);
        }
        i23 = i20;
        fVar2 = fVar4;
        fVar2.C0 = i23;
        y1.d.f10711p = fVar2.S(512);
        iMax = Math.max(0, this.f1169v);
        i12 = 2;
        if (mode2 != Integer.MIN_VALUE) {
            if (childCount2 == 0) {
                iMax2 = i42;
            }
            i13 = 2;
            iO = fVar.o();
            eVar = fVar4.f208r0;
            i14 = iMax;
            if (i14 == iO) {
                eVar.f2261c = true;
            } else {
                eVar.f2261c = true;
            }
            fVar4.X = 0;
            fVar4.Y = 0;
            int i411110 = this.f1171x - i44;
            iArr = fVar4.B;
            iArr[0] = i411110;
            iArr[1] = this.f1172y - i43;
            fVar4.f168a0 = 0;
            fVar4.f170b0 = 0;
            fVar4.I(i12);
            fVar4.K(i14);
            fVar4.J(i13);
            fVar4.H(iMax2);
            i15 = this.f1169v - i44;
            if (i15 < 0) {
                fVar4.f168a0 = 0;
            } else {
                fVar4.f168a0 = i15;
            }
            i16 = this.f1170w - i43;
            if (i16 < 0) {
                fVar4.f170b0 = 0;
            } else {
                fVar4.f170b0 = i16;
            }
            fVar4.f213w0 = iMax7;
            fVar4.f214x0 = iMax5;
            eVar2 = fVar4.f207q0;
            eVar2.getClass();
            nVar = fVar4.f210t0;
            size = fVar4.f254p0.size();
            iO2 = fVar.o();
            iL = fVar.l();
            zB = l.b(i9, 128);
            if (zB) {
                z = true;
            } else {
                z = true;
            }
            if (z) {
                i39 = 0;
                while (true) {
                    if (i39 < size) {
                        eVar6 = (e) fVar4.f254p0.get(i39);
                        iArr4 = eVar6.f196o0;
                        if (iArr4[0] == 3) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        if (iArr4[1] == 3) {
                            z23 = true;
                        } else {
                            z23 = false;
                        }
                        if (z22) {
                            z24 = false;
                        } else {
                            z24 = false;
                        }
                        if (!eVar6.v()) {
                        }
                        i17 = 1073741824;
                        z = false;
                    } else {
                        i17 = 1073741824;
                    }
                }
            } else {
                i17 = 1073741824;
            }
            z8 = ((mode != i17 && mode2 == i17) || zB) & z;
            if (z8) {
                iMin = Math.min(iArr[0], i41);
                iMin2 = Math.min(iArr[1], i42);
                if (mode == 1073741824) {
                    fVar4.K(iMin);
                    fVar4.f208r0.f2260b = true;
                }
                if (mode2 == 1073741824) {
                    fVar4.H(iMin2);
                    fVar4.f208r0.f2260b = true;
                }
                if (mode == 1073741824) {
                    z9 = z8;
                    nVar2 = nVar;
                    iO2 = iO2;
                    i18 = iL;
                    z17 = eVar.f2260b;
                    fVar3 = eVar.f2259a;
                    if (z17) {
                        while (r0.hasNext()) {
                            eVar7.i();
                            eVar7.f167a = false;
                            k kVar11118 = eVar7.f173d;
                            kVar11118.f2304e.f2276j = false;
                            kVar11118.f2306g = false;
                            kVar11118.n();
                            b2.m mVar11118 = eVar7.f175e;
                            mVar11118.f2304e.f2276j = false;
                            mVar11118.f2306g = false;
                            mVar11118.m();
                        }
                        i32 = 0;
                        fVar3.i();
                        fVar3.f167a = false;
                        k kVar11119 = fVar3.f173d;
                        kVar11119.f2304e.f2276j = false;
                        kVar11119.f2306g = false;
                        kVar11119.n();
                        b2.m mVar11119 = fVar3.f175e;
                        mVar11119.f2304e.f2276j = false;
                        mVar11119.f2306g = false;
                        mVar11119.m();
                        eVar.c();
                    } else {
                        i32 = 0;
                    }
                    eVar.b(eVar.f2262d);
                    fVar3.X = i32;
                    fVar3.Y = i32;
                    fVar3.f173d.f2307h.d(i32);
                    fVar3.f175e.f2307h.d(i32);
                    i33 = 1073741824;
                    if (mode == 1073741824) {
                        i34 = 1;
                        zQ2 = fVar4.Q(i32, zB) & true;
                        i19 = 1;
                    } else {
                        i34 = 1;
                        i19 = 0;
                        zQ2 = true;
                    }
                    if (mode2 == 1073741824) {
                        zQ = zQ2 & fVar4.Q(i34, zB);
                        i19++;
                    } else {
                        zQ = zQ2;
                    }
                } else {
                    z9 = z8;
                    nVar2 = nVar;
                    iO2 = iO2;
                    i18 = iL;
                    z17 = eVar.f2260b;
                    fVar3 = eVar.f2259a;
                    if (z17) {
                        while (r0.hasNext()) {
                            eVar7.i();
                            eVar7.f167a = false;
                            k kVar111110 = eVar7.f173d;
                            kVar111110.f2304e.f2276j = false;
                            kVar111110.f2306g = false;
                            kVar111110.n();
                            b2.m mVar111110 = eVar7.f175e;
                            mVar111110.f2304e.f2276j = false;
                            mVar111110.f2306g = false;
                            mVar111110.m();
                        }
                        i32 = 0;
                        fVar3.i();
                        fVar3.f167a = false;
                        k kVar111111 = fVar3.f173d;
                        kVar111111.f2304e.f2276j = false;
                        kVar111111.f2306g = false;
                        kVar111111.n();
                        b2.m mVar111111 = fVar3.f175e;
                        mVar111111.f2304e.f2276j = false;
                        mVar111111.f2306g = false;
                        mVar111111.m();
                        eVar.c();
                    } else {
                        i32 = 0;
                    }
                    eVar.b(eVar.f2262d);
                    fVar3.X = i32;
                    fVar3.Y = i32;
                    fVar3.f173d.f2307h.d(i32);
                    fVar3.f175e.f2307h.d(i32);
                    i33 = 1073741824;
                    if (mode == 1073741824) {
                        i34 = 1;
                        zQ2 = fVar4.Q(i32, zB) & true;
                        i19 = 1;
                    } else {
                        i34 = 1;
                        i19 = 0;
                        zQ2 = true;
                    }
                    if (mode2 == 1073741824) {
                        zQ = zQ2 & fVar4.Q(i34, zB);
                        i19++;
                    } else {
                        zQ = zQ2;
                    }
                }
                if (zQ) {
                    if (mode == i33) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    if (mode2 == i33) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    fVar4.L(z18, z19);
                }
            } else {
                z9 = z8;
                nVar2 = nVar;
                iO2 = iO2;
                i18 = iL;
                i19 = 0;
                zQ = false;
            }
            if (zQ) {
            }
            i20 = fVar4.C0;
            if (size > 0) {
                size3 = fVar4.f254p0.size();
                boolean zS13 = fVar4.S(64);
                nVar7 = fVar4.f210t0;
                while (i29 < size3) {
                    eVar5 = (e) fVar4.f254p0.get(i29);
                    if (!(eVar5 instanceof i)) {
                        iK = eVar5.k(0);
                        int iK16 = eVar5.k(1);
                        if (iK == 3) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        if (!z16) {
                            if (z16) {
                                eVar2.x(0, eVar5, nVar7);
                            }
                        } else if (z16) {
                            eVar2.x(0, eVar5, nVar7);
                        }
                    }
                }
                constraintLayout = (ConstraintLayout) nVar7.f2292g;
                childCount = constraintLayout.getChildCount();
                while (i30 < childCount) {
                    constraintLayout.getChildAt(i30);
                }
                arrayList = constraintLayout.f1167t;
                size4 = arrayList.size();
                if (size4 > 0) {
                    while (i31 < size4) {
                        ((b) arrayList.get(i31)).getClass();
                    }
                }
            }
            eVar2.B(fVar4);
            size2 = ((ArrayList) eVar2.f3639t).size();
            i21 = iO2;
            i22 = i18;
            if (size > 0) {
                eVar2.A(fVar4, 0, i21, i22);
            }
            if (size2 > 0) {
                iArr2 = fVar4.f196o0;
                if (iArr2[0] == 2) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (iArr2[1] == 2) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                iMax3 = Math.max(fVar.o(), ((a2.f) eVar2.f3641v).f168a0);
                iMax4 = Math.max(fVar.l(), ((a2.f) eVar2.f3641v).f170b0);
                i24 = 0;
                z12 = false;
                while (i24 < size2) {
                    eVar4 = (e) ((ArrayList) eVar2.f3639t).get(i24);
                    if (eVar4 instanceof h) {
                        nVar6 = nVar2;
                    } else {
                        iO5 = eVar4.o();
                        iL4 = eVar4.l();
                        nVar6 = nVar2;
                        boolean zX14 = z12 | eVar2.x(1, eVar4, nVar6);
                        iO6 = eVar4.o();
                        z14 = zX14;
                        iL5 = eVar4.l();
                        if (iO6 != iO5) {
                            eVar4.K(iO6);
                            if (z10) {
                                iMax3 = Math.max(iMax3, eVar4.j(4).e() + eVar4.p() + eVar4.T);
                            }
                            z14 = true;
                        }
                        if (iL5 != iL4) {
                            eVar4.H(iL5);
                            if (z11) {
                                iMax4 = Math.max(iMax4, eVar4.j(5).e() + eVar4.q() + eVar4.U);
                            }
                            z15 = true;
                        } else {
                            z15 = z14;
                        }
                        z12 = ((h) eVar4).f242x0 | z15;
                    }
                    i24++;
                    nVar2 = nVar6;
                    i20 = i20;
                }
                i23 = i20;
                nVar3 = nVar2;
                i25 = 0;
                while (true) {
                    if (i25 < 2) {
                        z13 = z12;
                        i26 = 0;
                        while (i26 < size2) {
                            eVar3 = (e) ((ArrayList) eVar2.f3639t).get(i26);
                            if (eVar3 instanceof a2.j) {
                                iO3 = eVar3.o();
                                iL2 = eVar3.l();
                                i28 = size2;
                                int i411111 = eVar3.Z;
                                zX = eVar2.x(i25 == 1 ? 2 : 1, eVar3, nVar3) | z13;
                                iO4 = eVar3.o();
                                nVar5 = nVar3;
                                iL3 = eVar3.l();
                                if (iO4 != iO3) {
                                    eVar3.K(iO4);
                                    if (!z10) {
                                    }
                                    zX = true;
                                }
                                if (iL3 != iL2) {
                                    eVar3.H(iL3);
                                    if (!z11) {
                                    }
                                    zX = true;
                                }
                                if (eVar3.D) {
                                    z13 = zX;
                                } else {
                                    z13 = zX;
                                }
                            } else {
                                iO3 = eVar3.o();
                                iL2 = eVar3.l();
                                i28 = size2;
                                int i411112 = eVar3.Z;
                                zX = eVar2.x(i25 == 1 ? 2 : 1, eVar3, nVar3) | z13;
                                iO4 = eVar3.o();
                                nVar5 = nVar3;
                                iL3 = eVar3.l();
                                if (iO4 != iO3) {
                                    eVar3.K(iO4);
                                    if (!z10) {
                                    }
                                    zX = true;
                                }
                                if (iL3 != iL2) {
                                    eVar3.H(iL3);
                                    if (!z11) {
                                    }
                                    zX = true;
                                }
                                if (eVar3.D) {
                                    z13 = zX;
                                } else {
                                    z13 = zX;
                                }
                            }
                            i26++;
                            size2 = i28;
                            nVar3 = nVar5;
                        }
                        nVar4 = nVar3;
                        i27 = size2;
                        if (z13) {
                            fVar2 = fVar;
                            break;
                        }
                        i25++;
                        eVar2.A(fVar, i25, i21, i22);
                        fVar4 = fVar;
                        size2 = i27;
                        nVar3 = nVar4;
                        z12 = false;
                    }
                }
                fVar2.C0 = i23;
                y1.d.f10711p = fVar2.S(512);
            }
            i23 = i20;
            fVar2 = fVar4;
            fVar2.C0 = i23;
            y1.d.f10711p = fVar2.S(512);
        }
        if (mode2 != 0) {
            if (mode2 != 1073741824) {
                iMax2 = Math.min(this.f1172y - i43, i42);
                i13 = 1;
            }
            iO = fVar.o();
            eVar = fVar4.f208r0;
            i14 = iMax;
            if (i14 == iO) {
                eVar.f2261c = true;
            } else {
                eVar.f2261c = true;
            }
            fVar4.X = 0;
            fVar4.Y = 0;
            int i411113 = this.f1171x - i44;
            iArr = fVar4.B;
            iArr[0] = i411113;
            iArr[1] = this.f1172y - i43;
            fVar4.f168a0 = 0;
            fVar4.f170b0 = 0;
            fVar4.I(i12);
            fVar4.K(i14);
            fVar4.J(i13);
            fVar4.H(iMax2);
            i15 = this.f1169v - i44;
            if (i15 < 0) {
                fVar4.f168a0 = 0;
            } else {
                fVar4.f168a0 = i15;
            }
            i16 = this.f1170w - i43;
            if (i16 < 0) {
                fVar4.f170b0 = 0;
            } else {
                fVar4.f170b0 = i16;
            }
            fVar4.f213w0 = iMax7;
            fVar4.f214x0 = iMax5;
            eVar2 = fVar4.f207q0;
            eVar2.getClass();
            nVar = fVar4.f210t0;
            size = fVar4.f254p0.size();
            iO2 = fVar.o();
            iL = fVar.l();
            zB = l.b(i9, 128);
            if (zB) {
                z = true;
            } else {
                z = true;
            }
            if (z) {
                i39 = 0;
                while (true) {
                    if (i39 < size) {
                        eVar6 = (e) fVar4.f254p0.get(i39);
                        iArr4 = eVar6.f196o0;
                        if (iArr4[0] == 3) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        if (iArr4[1] == 3) {
                            z23 = true;
                        } else {
                            z23 = false;
                        }
                        if (z22) {
                            z24 = false;
                        } else {
                            z24 = false;
                        }
                        if (!eVar6.v()) {
                        }
                        i17 = 1073741824;
                        z = false;
                    } else {
                        i17 = 1073741824;
                    }
                }
            } else {
                i17 = 1073741824;
            }
            z8 = ((mode != i17 && mode2 == i17) || zB) & z;
            if (z8) {
                iMin = Math.min(iArr[0], i41);
                iMin2 = Math.min(iArr[1], i42);
                if (mode == 1073741824) {
                    fVar4.K(iMin);
                    fVar4.f208r0.f2260b = true;
                }
                if (mode2 == 1073741824) {
                    fVar4.H(iMin2);
                    fVar4.f208r0.f2260b = true;
                }
                if (mode == 1073741824) {
                    z9 = z8;
                    nVar2 = nVar;
                    iO2 = iO2;
                    i18 = iL;
                    z17 = eVar.f2260b;
                    fVar3 = eVar.f2259a;
                    if (z17) {
                        while (r0.hasNext()) {
                            eVar7.i();
                            eVar7.f167a = false;
                            k kVar111112 = eVar7.f173d;
                            kVar111112.f2304e.f2276j = false;
                            kVar111112.f2306g = false;
                            kVar111112.n();
                            b2.m mVar111112 = eVar7.f175e;
                            mVar111112.f2304e.f2276j = false;
                            mVar111112.f2306g = false;
                            mVar111112.m();
                        }
                        i32 = 0;
                        fVar3.i();
                        fVar3.f167a = false;
                        k kVar111113 = fVar3.f173d;
                        kVar111113.f2304e.f2276j = false;
                        kVar111113.f2306g = false;
                        kVar111113.n();
                        b2.m mVar111113 = fVar3.f175e;
                        mVar111113.f2304e.f2276j = false;
                        mVar111113.f2306g = false;
                        mVar111113.m();
                        eVar.c();
                    } else {
                        i32 = 0;
                    }
                    eVar.b(eVar.f2262d);
                    fVar3.X = i32;
                    fVar3.Y = i32;
                    fVar3.f173d.f2307h.d(i32);
                    fVar3.f175e.f2307h.d(i32);
                    i33 = 1073741824;
                    if (mode == 1073741824) {
                        i34 = 1;
                        zQ2 = fVar4.Q(i32, zB) & true;
                        i19 = 1;
                    } else {
                        i34 = 1;
                        i19 = 0;
                        zQ2 = true;
                    }
                    if (mode2 == 1073741824) {
                        zQ = zQ2 & fVar4.Q(i34, zB);
                        i19++;
                    } else {
                        zQ = zQ2;
                    }
                } else {
                    z9 = z8;
                    nVar2 = nVar;
                    iO2 = iO2;
                    i18 = iL;
                    z17 = eVar.f2260b;
                    fVar3 = eVar.f2259a;
                    if (z17) {
                        while (r0.hasNext()) {
                            eVar7.i();
                            eVar7.f167a = false;
                            k kVar111114 = eVar7.f173d;
                            kVar111114.f2304e.f2276j = false;
                            kVar111114.f2306g = false;
                            kVar111114.n();
                            b2.m mVar111114 = eVar7.f175e;
                            mVar111114.f2304e.f2276j = false;
                            mVar111114.f2306g = false;
                            mVar111114.m();
                        }
                        i32 = 0;
                        fVar3.i();
                        fVar3.f167a = false;
                        k kVar111115 = fVar3.f173d;
                        kVar111115.f2304e.f2276j = false;
                        kVar111115.f2306g = false;
                        kVar111115.n();
                        b2.m mVar111115 = fVar3.f175e;
                        mVar111115.f2304e.f2276j = false;
                        mVar111115.f2306g = false;
                        mVar111115.m();
                        eVar.c();
                    } else {
                        i32 = 0;
                    }
                    eVar.b(eVar.f2262d);
                    fVar3.X = i32;
                    fVar3.Y = i32;
                    fVar3.f173d.f2307h.d(i32);
                    fVar3.f175e.f2307h.d(i32);
                    i33 = 1073741824;
                    if (mode == 1073741824) {
                        i34 = 1;
                        zQ2 = fVar4.Q(i32, zB) & true;
                        i19 = 1;
                    } else {
                        i34 = 1;
                        i19 = 0;
                        zQ2 = true;
                    }
                    if (mode2 == 1073741824) {
                        zQ = zQ2 & fVar4.Q(i34, zB);
                        i19++;
                    } else {
                        zQ = zQ2;
                    }
                }
                if (zQ) {
                    if (mode == i33) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    if (mode2 == i33) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    fVar4.L(z18, z19);
                }
            } else {
                z9 = z8;
                nVar2 = nVar;
                iO2 = iO2;
                i18 = iL;
                i19 = 0;
                zQ = false;
            }
            if (zQ) {
            }
            i20 = fVar4.C0;
            if (size > 0) {
                size3 = fVar4.f254p0.size();
                boolean zS14 = fVar4.S(64);
                nVar7 = fVar4.f210t0;
                while (i29 < size3) {
                    eVar5 = (e) fVar4.f254p0.get(i29);
                    if (!(eVar5 instanceof i)) {
                        iK = eVar5.k(0);
                        int iK17 = eVar5.k(1);
                        if (iK == 3) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        if (!z16) {
                            if (z16) {
                                eVar2.x(0, eVar5, nVar7);
                            }
                        } else if (z16) {
                            eVar2.x(0, eVar5, nVar7);
                        }
                    }
                }
                constraintLayout = (ConstraintLayout) nVar7.f2292g;
                childCount = constraintLayout.getChildCount();
                while (i30 < childCount) {
                    constraintLayout.getChildAt(i30);
                }
                arrayList = constraintLayout.f1167t;
                size4 = arrayList.size();
                if (size4 > 0) {
                    while (i31 < size4) {
                        ((b) arrayList.get(i31)).getClass();
                    }
                }
            }
            eVar2.B(fVar4);
            size2 = ((ArrayList) eVar2.f3639t).size();
            i21 = iO2;
            i22 = i18;
            if (size > 0) {
                eVar2.A(fVar4, 0, i21, i22);
            }
            if (size2 > 0) {
                iArr2 = fVar4.f196o0;
                if (iArr2[0] == 2) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (iArr2[1] == 2) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                iMax3 = Math.max(fVar.o(), ((a2.f) eVar2.f3641v).f168a0);
                iMax4 = Math.max(fVar.l(), ((a2.f) eVar2.f3641v).f170b0);
                i24 = 0;
                z12 = false;
                while (i24 < size2) {
                    eVar4 = (e) ((ArrayList) eVar2.f3639t).get(i24);
                    if (eVar4 instanceof h) {
                        nVar6 = nVar2;
                    } else {
                        iO5 = eVar4.o();
                        iL4 = eVar4.l();
                        nVar6 = nVar2;
                        boolean zX15 = z12 | eVar2.x(1, eVar4, nVar6);
                        iO6 = eVar4.o();
                        z14 = zX15;
                        iL5 = eVar4.l();
                        if (iO6 != iO5) {
                            eVar4.K(iO6);
                            if (z10) {
                                iMax3 = Math.max(iMax3, eVar4.j(4).e() + eVar4.p() + eVar4.T);
                            }
                            z14 = true;
                        }
                        if (iL5 != iL4) {
                            eVar4.H(iL5);
                            if (z11) {
                                iMax4 = Math.max(iMax4, eVar4.j(5).e() + eVar4.q() + eVar4.U);
                            }
                            z15 = true;
                        } else {
                            z15 = z14;
                        }
                        z12 = ((h) eVar4).f242x0 | z15;
                    }
                    i24++;
                    nVar2 = nVar6;
                    i20 = i20;
                }
                i23 = i20;
                nVar3 = nVar2;
                i25 = 0;
                while (true) {
                    if (i25 < 2) {
                        z13 = z12;
                        i26 = 0;
                        while (i26 < size2) {
                            eVar3 = (e) ((ArrayList) eVar2.f3639t).get(i26);
                            if (eVar3 instanceof a2.j) {
                                iO3 = eVar3.o();
                                iL2 = eVar3.l();
                                i28 = size2;
                                int i411114 = eVar3.Z;
                                zX = eVar2.x(i25 == 1 ? 2 : 1, eVar3, nVar3) | z13;
                                iO4 = eVar3.o();
                                nVar5 = nVar3;
                                iL3 = eVar3.l();
                                if (iO4 != iO3) {
                                    eVar3.K(iO4);
                                    if (!z10) {
                                    }
                                    zX = true;
                                }
                                if (iL3 != iL2) {
                                    eVar3.H(iL3);
                                    if (!z11) {
                                    }
                                    zX = true;
                                }
                                if (eVar3.D) {
                                    z13 = zX;
                                } else {
                                    z13 = zX;
                                }
                            } else {
                                iO3 = eVar3.o();
                                iL2 = eVar3.l();
                                i28 = size2;
                                int i411115 = eVar3.Z;
                                zX = eVar2.x(i25 == 1 ? 2 : 1, eVar3, nVar3) | z13;
                                iO4 = eVar3.o();
                                nVar5 = nVar3;
                                iL3 = eVar3.l();
                                if (iO4 != iO3) {
                                    eVar3.K(iO4);
                                    if (!z10) {
                                    }
                                    zX = true;
                                }
                                if (iL3 != iL2) {
                                    eVar3.H(iL3);
                                    if (!z11) {
                                    }
                                    zX = true;
                                }
                                if (eVar3.D) {
                                    z13 = zX;
                                } else {
                                    z13 = zX;
                                }
                            }
                            i26++;
                            size2 = i28;
                            nVar3 = nVar5;
                        }
                        nVar4 = nVar3;
                        i27 = size2;
                        if (z13) {
                            fVar2 = fVar;
                            break;
                        }
                        i25++;
                        eVar2.A(fVar, i25, i21, i22);
                        fVar4 = fVar;
                        size2 = i27;
                        nVar3 = nVar4;
                        z12 = false;
                    }
                }
                fVar2.C0 = i23;
                y1.d.f10711p = fVar2.S(512);
            }
            i23 = i20;
            fVar2 = fVar4;
            fVar2.C0 = i23;
            y1.d.f10711p = fVar2.S(512);
        }
        if (childCount2 != 0) {
        }
        iMax2 = 0;
        iO = fVar.o();
        eVar = fVar4.f208r0;
        i14 = iMax;
        if (i14 == iO) {
            eVar.f2261c = true;
        } else {
            eVar.f2261c = true;
        }
        fVar4.X = 0;
        fVar4.Y = 0;
        int i411116 = this.f1171x - i44;
        iArr = fVar4.B;
        iArr[0] = i411116;
        iArr[1] = this.f1172y - i43;
        fVar4.f168a0 = 0;
        fVar4.f170b0 = 0;
        fVar4.I(i12);
        fVar4.K(i14);
        fVar4.J(i13);
        fVar4.H(iMax2);
        i15 = this.f1169v - i44;
        if (i15 < 0) {
            fVar4.f168a0 = 0;
        } else {
            fVar4.f168a0 = i15;
        }
        i16 = this.f1170w - i43;
        if (i16 < 0) {
            fVar4.f170b0 = 0;
        } else {
            fVar4.f170b0 = i16;
        }
        fVar4.f213w0 = iMax7;
        fVar4.f214x0 = iMax5;
        eVar2 = fVar4.f207q0;
        eVar2.getClass();
        nVar = fVar4.f210t0;
        size = fVar4.f254p0.size();
        iO2 = fVar.o();
        iL = fVar.l();
        zB = l.b(i9, 128);
        if (zB) {
            z = true;
        } else {
            z = true;
        }
        if (z) {
            i39 = 0;
            while (true) {
                if (i39 < size) {
                    eVar6 = (e) fVar4.f254p0.get(i39);
                    iArr4 = eVar6.f196o0;
                    if (iArr4[0] == 3) {
                        z22 = true;
                    } else {
                        z22 = false;
                    }
                    if (iArr4[1] == 3) {
                        z23 = true;
                    } else {
                        z23 = false;
                    }
                    if (z22) {
                        z24 = false;
                    } else {
                        z24 = false;
                    }
                    if (!eVar6.v()) {
                    }
                    i17 = 1073741824;
                    z = false;
                } else {
                    i17 = 1073741824;
                }
            }
        } else {
            i17 = 1073741824;
        }
        z8 = ((mode != i17 && mode2 == i17) || zB) & z;
        if (z8) {
            iMin = Math.min(iArr[0], i41);
            iMin2 = Math.min(iArr[1], i42);
            if (mode == 1073741824) {
                fVar4.K(iMin);
                fVar4.f208r0.f2260b = true;
            }
            if (mode2 == 1073741824) {
                fVar4.H(iMin2);
                fVar4.f208r0.f2260b = true;
            }
            if (mode == 1073741824) {
                z9 = z8;
                nVar2 = nVar;
                iO2 = iO2;
                i18 = iL;
                z17 = eVar.f2260b;
                fVar3 = eVar.f2259a;
                if (z17) {
                    while (r0.hasNext()) {
                        eVar7.i();
                        eVar7.f167a = false;
                        k kVar111116 = eVar7.f173d;
                        kVar111116.f2304e.f2276j = false;
                        kVar111116.f2306g = false;
                        kVar111116.n();
                        b2.m mVar111116 = eVar7.f175e;
                        mVar111116.f2304e.f2276j = false;
                        mVar111116.f2306g = false;
                        mVar111116.m();
                    }
                    i32 = 0;
                    fVar3.i();
                    fVar3.f167a = false;
                    k kVar111117 = fVar3.f173d;
                    kVar111117.f2304e.f2276j = false;
                    kVar111117.f2306g = false;
                    kVar111117.n();
                    b2.m mVar111117 = fVar3.f175e;
                    mVar111117.f2304e.f2276j = false;
                    mVar111117.f2306g = false;
                    mVar111117.m();
                    eVar.c();
                } else {
                    i32 = 0;
                }
                eVar.b(eVar.f2262d);
                fVar3.X = i32;
                fVar3.Y = i32;
                fVar3.f173d.f2307h.d(i32);
                fVar3.f175e.f2307h.d(i32);
                i33 = 1073741824;
                if (mode == 1073741824) {
                    i34 = 1;
                    zQ2 = fVar4.Q(i32, zB) & true;
                    i19 = 1;
                } else {
                    i34 = 1;
                    i19 = 0;
                    zQ2 = true;
                }
                if (mode2 == 1073741824) {
                    zQ = zQ2 & fVar4.Q(i34, zB);
                    i19++;
                } else {
                    zQ = zQ2;
                }
            } else {
                z9 = z8;
                nVar2 = nVar;
                iO2 = iO2;
                i18 = iL;
                z17 = eVar.f2260b;
                fVar3 = eVar.f2259a;
                if (z17) {
                    while (r0.hasNext()) {
                        eVar7.i();
                        eVar7.f167a = false;
                        k kVar111118 = eVar7.f173d;
                        kVar111118.f2304e.f2276j = false;
                        kVar111118.f2306g = false;
                        kVar111118.n();
                        b2.m mVar111118 = eVar7.f175e;
                        mVar111118.f2304e.f2276j = false;
                        mVar111118.f2306g = false;
                        mVar111118.m();
                    }
                    i32 = 0;
                    fVar3.i();
                    fVar3.f167a = false;
                    k kVar111119 = fVar3.f173d;
                    kVar111119.f2304e.f2276j = false;
                    kVar111119.f2306g = false;
                    kVar111119.n();
                    b2.m mVar111119 = fVar3.f175e;
                    mVar111119.f2304e.f2276j = false;
                    mVar111119.f2306g = false;
                    mVar111119.m();
                    eVar.c();
                } else {
                    i32 = 0;
                }
                eVar.b(eVar.f2262d);
                fVar3.X = i32;
                fVar3.Y = i32;
                fVar3.f173d.f2307h.d(i32);
                fVar3.f175e.f2307h.d(i32);
                i33 = 1073741824;
                if (mode == 1073741824) {
                    i34 = 1;
                    zQ2 = fVar4.Q(i32, zB) & true;
                    i19 = 1;
                } else {
                    i34 = 1;
                    i19 = 0;
                    zQ2 = true;
                }
                if (mode2 == 1073741824) {
                    zQ = zQ2 & fVar4.Q(i34, zB);
                    i19++;
                } else {
                    zQ = zQ2;
                }
            }
            if (zQ) {
                if (mode == i33) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                if (mode2 == i33) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                fVar4.L(z18, z19);
            }
        } else {
            z9 = z8;
            nVar2 = nVar;
            iO2 = iO2;
            i18 = iL;
            i19 = 0;
            zQ = false;
        }
        if (zQ) {
        }
        i20 = fVar4.C0;
        if (size > 0) {
            size3 = fVar4.f254p0.size();
            boolean zS15 = fVar4.S(64);
            nVar7 = fVar4.f210t0;
            while (i29 < size3) {
                eVar5 = (e) fVar4.f254p0.get(i29);
                if (!(eVar5 instanceof i)) {
                    iK = eVar5.k(0);
                    int iK18 = eVar5.k(1);
                    if (iK == 3) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    if (!z16) {
                        if (z16) {
                            eVar2.x(0, eVar5, nVar7);
                        }
                    } else if (z16) {
                        eVar2.x(0, eVar5, nVar7);
                    }
                }
            }
            constraintLayout = (ConstraintLayout) nVar7.f2292g;
            childCount = constraintLayout.getChildCount();
            while (i30 < childCount) {
                constraintLayout.getChildAt(i30);
            }
            arrayList = constraintLayout.f1167t;
            size4 = arrayList.size();
            if (size4 > 0) {
                while (i31 < size4) {
                    ((b) arrayList.get(i31)).getClass();
                }
            }
        }
        eVar2.B(fVar4);
        size2 = ((ArrayList) eVar2.f3639t).size();
        i21 = iO2;
        i22 = i18;
        if (size > 0) {
            eVar2.A(fVar4, 0, i21, i22);
        }
        if (size2 > 0) {
            iArr2 = fVar4.f196o0;
            if (iArr2[0] == 2) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (iArr2[1] == 2) {
                z11 = true;
            } else {
                z11 = false;
            }
            iMax3 = Math.max(fVar.o(), ((a2.f) eVar2.f3641v).f168a0);
            iMax4 = Math.max(fVar.l(), ((a2.f) eVar2.f3641v).f170b0);
            i24 = 0;
            z12 = false;
            while (i24 < size2) {
                eVar4 = (e) ((ArrayList) eVar2.f3639t).get(i24);
                if (eVar4 instanceof h) {
                    nVar6 = nVar2;
                } else {
                    iO5 = eVar4.o();
                    iL4 = eVar4.l();
                    nVar6 = nVar2;
                    boolean zX16 = z12 | eVar2.x(1, eVar4, nVar6);
                    iO6 = eVar4.o();
                    z14 = zX16;
                    iL5 = eVar4.l();
                    if (iO6 != iO5) {
                        eVar4.K(iO6);
                        if (z10) {
                            iMax3 = Math.max(iMax3, eVar4.j(4).e() + eVar4.p() + eVar4.T);
                        }
                        z14 = true;
                    }
                    if (iL5 != iL4) {
                        eVar4.H(iL5);
                        if (z11) {
                            iMax4 = Math.max(iMax4, eVar4.j(5).e() + eVar4.q() + eVar4.U);
                        }
                        z15 = true;
                    } else {
                        z15 = z14;
                    }
                    z12 = ((h) eVar4).f242x0 | z15;
                }
                i24++;
                nVar2 = nVar6;
                i20 = i20;
            }
            i23 = i20;
            nVar3 = nVar2;
            i25 = 0;
            while (true) {
                if (i25 < 2) {
                    z13 = z12;
                    i26 = 0;
                    while (i26 < size2) {
                        eVar3 = (e) ((ArrayList) eVar2.f3639t).get(i26);
                        if (eVar3 instanceof a2.j) {
                            iO3 = eVar3.o();
                            iL2 = eVar3.l();
                            i28 = size2;
                            int i411117 = eVar3.Z;
                            zX = eVar2.x(i25 == 1 ? 2 : 1, eVar3, nVar3) | z13;
                            iO4 = eVar3.o();
                            nVar5 = nVar3;
                            iL3 = eVar3.l();
                            if (iO4 != iO3) {
                                eVar3.K(iO4);
                                if (!z10) {
                                }
                                zX = true;
                            }
                            if (iL3 != iL2) {
                                eVar3.H(iL3);
                                if (!z11) {
                                }
                                zX = true;
                            }
                            if (eVar3.D) {
                                z13 = zX;
                            } else {
                                z13 = zX;
                            }
                        } else {
                            iO3 = eVar3.o();
                            iL2 = eVar3.l();
                            i28 = size2;
                            int i411118 = eVar3.Z;
                            zX = eVar2.x(i25 == 1 ? 2 : 1, eVar3, nVar3) | z13;
                            iO4 = eVar3.o();
                            nVar5 = nVar3;
                            iL3 = eVar3.l();
                            if (iO4 != iO3) {
                                eVar3.K(iO4);
                                if (!z10) {
                                }
                                zX = true;
                            }
                            if (iL3 != iL2) {
                                eVar3.H(iL3);
                                if (!z11) {
                                }
                                zX = true;
                            }
                            if (eVar3.D) {
                                z13 = zX;
                            } else {
                                z13 = zX;
                            }
                        }
                        i26++;
                        size2 = i28;
                        nVar3 = nVar5;
                    }
                    nVar4 = nVar3;
                    i27 = size2;
                    if (z13) {
                        fVar2 = fVar;
                        break;
                    }
                    i25++;
                    eVar2.A(fVar, i25, i21, i22);
                    fVar4 = fVar;
                    size2 = i27;
                    nVar3 = nVar4;
                    z12 = false;
                }
            }
            fVar2.C0 = i23;
            y1.d.f10711p = fVar2.S(512);
        }
        i23 = i20;
        fVar2 = fVar4;
        fVar2.C0 = i23;
        y1.d.f10711p = fVar2.S(512);
        iMax2 = Math.max(0, this.f1170w);
        i13 = 2;
        iO = fVar.o();
        eVar = fVar4.f208r0;
        i14 = iMax;
        if (i14 == iO) {
            eVar.f2261c = true;
        } else {
            eVar.f2261c = true;
        }
        fVar4.X = 0;
        fVar4.Y = 0;
        int i411119 = this.f1171x - i44;
        iArr = fVar4.B;
        iArr[0] = i411119;
        iArr[1] = this.f1172y - i43;
        fVar4.f168a0 = 0;
        fVar4.f170b0 = 0;
        fVar4.I(i12);
        fVar4.K(i14);
        fVar4.J(i13);
        fVar4.H(iMax2);
        i15 = this.f1169v - i44;
        if (i15 < 0) {
            fVar4.f168a0 = 0;
        } else {
            fVar4.f168a0 = i15;
        }
        i16 = this.f1170w - i43;
        if (i16 < 0) {
            fVar4.f170b0 = 0;
        } else {
            fVar4.f170b0 = i16;
        }
        fVar4.f213w0 = iMax7;
        fVar4.f214x0 = iMax5;
        eVar2 = fVar4.f207q0;
        eVar2.getClass();
        nVar = fVar4.f210t0;
        size = fVar4.f254p0.size();
        iO2 = fVar.o();
        iL = fVar.l();
        zB = l.b(i9, 128);
        if (zB) {
            z = true;
        } else {
            z = true;
        }
        if (z) {
            i39 = 0;
            while (true) {
                if (i39 < size) {
                    eVar6 = (e) fVar4.f254p0.get(i39);
                    iArr4 = eVar6.f196o0;
                    if (iArr4[0] == 3) {
                        z22 = true;
                    } else {
                        z22 = false;
                    }
                    if (iArr4[1] == 3) {
                        z23 = true;
                    } else {
                        z23 = false;
                    }
                    if (z22) {
                        z24 = false;
                    } else {
                        z24 = false;
                    }
                    if (!eVar6.v()) {
                    }
                    i17 = 1073741824;
                    z = false;
                } else {
                    i17 = 1073741824;
                }
            }
        } else {
            i17 = 1073741824;
        }
        z8 = ((mode != i17 && mode2 == i17) || zB) & z;
        if (z8) {
            iMin = Math.min(iArr[0], i41);
            iMin2 = Math.min(iArr[1], i42);
            if (mode == 1073741824) {
                fVar4.K(iMin);
                fVar4.f208r0.f2260b = true;
            }
            if (mode2 == 1073741824) {
                fVar4.H(iMin2);
                fVar4.f208r0.f2260b = true;
            }
            if (mode == 1073741824) {
                z9 = z8;
                nVar2 = nVar;
                iO2 = iO2;
                i18 = iL;
                z17 = eVar.f2260b;
                fVar3 = eVar.f2259a;
                if (z17) {
                    while (r0.hasNext()) {
                        eVar7.i();
                        eVar7.f167a = false;
                        k kVar1111110 = eVar7.f173d;
                        kVar1111110.f2304e.f2276j = false;
                        kVar1111110.f2306g = false;
                        kVar1111110.n();
                        b2.m mVar1111110 = eVar7.f175e;
                        mVar1111110.f2304e.f2276j = false;
                        mVar1111110.f2306g = false;
                        mVar1111110.m();
                    }
                    i32 = 0;
                    fVar3.i();
                    fVar3.f167a = false;
                    k kVar1111111 = fVar3.f173d;
                    kVar1111111.f2304e.f2276j = false;
                    kVar1111111.f2306g = false;
                    kVar1111111.n();
                    b2.m mVar1111111 = fVar3.f175e;
                    mVar1111111.f2304e.f2276j = false;
                    mVar1111111.f2306g = false;
                    mVar1111111.m();
                    eVar.c();
                } else {
                    i32 = 0;
                }
                eVar.b(eVar.f2262d);
                fVar3.X = i32;
                fVar3.Y = i32;
                fVar3.f173d.f2307h.d(i32);
                fVar3.f175e.f2307h.d(i32);
                i33 = 1073741824;
                if (mode == 1073741824) {
                    i34 = 1;
                    zQ2 = fVar4.Q(i32, zB) & true;
                    i19 = 1;
                } else {
                    i34 = 1;
                    i19 = 0;
                    zQ2 = true;
                }
                if (mode2 == 1073741824) {
                    zQ = zQ2 & fVar4.Q(i34, zB);
                    i19++;
                } else {
                    zQ = zQ2;
                }
            } else {
                z9 = z8;
                nVar2 = nVar;
                iO2 = iO2;
                i18 = iL;
                z17 = eVar.f2260b;
                fVar3 = eVar.f2259a;
                if (z17) {
                    while (r0.hasNext()) {
                        eVar7.i();
                        eVar7.f167a = false;
                        k kVar1111112 = eVar7.f173d;
                        kVar1111112.f2304e.f2276j = false;
                        kVar1111112.f2306g = false;
                        kVar1111112.n();
                        b2.m mVar1111112 = eVar7.f175e;
                        mVar1111112.f2304e.f2276j = false;
                        mVar1111112.f2306g = false;
                        mVar1111112.m();
                    }
                    i32 = 0;
                    fVar3.i();
                    fVar3.f167a = false;
                    k kVar1111113 = fVar3.f173d;
                    kVar1111113.f2304e.f2276j = false;
                    kVar1111113.f2306g = false;
                    kVar1111113.n();
                    b2.m mVar1111113 = fVar3.f175e;
                    mVar1111113.f2304e.f2276j = false;
                    mVar1111113.f2306g = false;
                    mVar1111113.m();
                    eVar.c();
                } else {
                    i32 = 0;
                }
                eVar.b(eVar.f2262d);
                fVar3.X = i32;
                fVar3.Y = i32;
                fVar3.f173d.f2307h.d(i32);
                fVar3.f175e.f2307h.d(i32);
                i33 = 1073741824;
                if (mode == 1073741824) {
                    i34 = 1;
                    zQ2 = fVar4.Q(i32, zB) & true;
                    i19 = 1;
                } else {
                    i34 = 1;
                    i19 = 0;
                    zQ2 = true;
                }
                if (mode2 == 1073741824) {
                    zQ = zQ2 & fVar4.Q(i34, zB);
                    i19++;
                } else {
                    zQ = zQ2;
                }
            }
            if (zQ) {
                if (mode == i33) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                if (mode2 == i33) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                fVar4.L(z18, z19);
            }
        } else {
            z9 = z8;
            nVar2 = nVar;
            iO2 = iO2;
            i18 = iL;
            i19 = 0;
            zQ = false;
        }
        if (zQ) {
        }
        i20 = fVar4.C0;
        if (size > 0) {
            size3 = fVar4.f254p0.size();
            boolean zS16 = fVar4.S(64);
            nVar7 = fVar4.f210t0;
            while (i29 < size3) {
                eVar5 = (e) fVar4.f254p0.get(i29);
                if (!(eVar5 instanceof i)) {
                    iK = eVar5.k(0);
                    int iK19 = eVar5.k(1);
                    if (iK == 3) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    if (!z16) {
                        if (z16) {
                            eVar2.x(0, eVar5, nVar7);
                        }
                    } else if (z16) {
                        eVar2.x(0, eVar5, nVar7);
                    }
                }
            }
            constraintLayout = (ConstraintLayout) nVar7.f2292g;
            childCount = constraintLayout.getChildCount();
            while (i30 < childCount) {
                constraintLayout.getChildAt(i30);
            }
            arrayList = constraintLayout.f1167t;
            size4 = arrayList.size();
            if (size4 > 0) {
                while (i31 < size4) {
                    ((b) arrayList.get(i31)).getClass();
                }
            }
        }
        eVar2.B(fVar4);
        size2 = ((ArrayList) eVar2.f3639t).size();
        i21 = iO2;
        i22 = i18;
        if (size > 0) {
            eVar2.A(fVar4, 0, i21, i22);
        }
        if (size2 > 0) {
            iArr2 = fVar4.f196o0;
            if (iArr2[0] == 2) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (iArr2[1] == 2) {
                z11 = true;
            } else {
                z11 = false;
            }
            iMax3 = Math.max(fVar.o(), ((a2.f) eVar2.f3641v).f168a0);
            iMax4 = Math.max(fVar.l(), ((a2.f) eVar2.f3641v).f170b0);
            i24 = 0;
            z12 = false;
            while (i24 < size2) {
                eVar4 = (e) ((ArrayList) eVar2.f3639t).get(i24);
                if (eVar4 instanceof h) {
                    nVar6 = nVar2;
                } else {
                    iO5 = eVar4.o();
                    iL4 = eVar4.l();
                    nVar6 = nVar2;
                    boolean zX17 = z12 | eVar2.x(1, eVar4, nVar6);
                    iO6 = eVar4.o();
                    z14 = zX17;
                    iL5 = eVar4.l();
                    if (iO6 != iO5) {
                        eVar4.K(iO6);
                        if (z10) {
                            iMax3 = Math.max(iMax3, eVar4.j(4).e() + eVar4.p() + eVar4.T);
                        }
                        z14 = true;
                    }
                    if (iL5 != iL4) {
                        eVar4.H(iL5);
                        if (z11) {
                            iMax4 = Math.max(iMax4, eVar4.j(5).e() + eVar4.q() + eVar4.U);
                        }
                        z15 = true;
                    } else {
                        z15 = z14;
                    }
                    z12 = ((h) eVar4).f242x0 | z15;
                }
                i24++;
                nVar2 = nVar6;
                i20 = i20;
            }
            i23 = i20;
            nVar3 = nVar2;
            i25 = 0;
            while (true) {
                if (i25 < 2) {
                    z13 = z12;
                    i26 = 0;
                    while (i26 < size2) {
                        eVar3 = (e) ((ArrayList) eVar2.f3639t).get(i26);
                        if (eVar3 instanceof a2.j) {
                            iO3 = eVar3.o();
                            iL2 = eVar3.l();
                            i28 = size2;
                            int i4111110 = eVar3.Z;
                            zX = eVar2.x(i25 == 1 ? 2 : 1, eVar3, nVar3) | z13;
                            iO4 = eVar3.o();
                            nVar5 = nVar3;
                            iL3 = eVar3.l();
                            if (iO4 != iO3) {
                                eVar3.K(iO4);
                                if (!z10) {
                                }
                                zX = true;
                            }
                            if (iL3 != iL2) {
                                eVar3.H(iL3);
                                if (!z11) {
                                }
                                zX = true;
                            }
                            if (eVar3.D) {
                                z13 = zX;
                            } else {
                                z13 = zX;
                            }
                        } else {
                            iO3 = eVar3.o();
                            iL2 = eVar3.l();
                            i28 = size2;
                            int i4111111 = eVar3.Z;
                            zX = eVar2.x(i25 == 1 ? 2 : 1, eVar3, nVar3) | z13;
                            iO4 = eVar3.o();
                            nVar5 = nVar3;
                            iL3 = eVar3.l();
                            if (iO4 != iO3) {
                                eVar3.K(iO4);
                                if (!z10) {
                                }
                                zX = true;
                            }
                            if (iL3 != iL2) {
                                eVar3.H(iL3);
                                if (!z11) {
                                }
                                zX = true;
                            }
                            if (eVar3.D) {
                                z13 = zX;
                            } else {
                                z13 = zX;
                            }
                        }
                        i26++;
                        size2 = i28;
                        nVar3 = nVar5;
                    }
                    nVar4 = nVar3;
                    i27 = size2;
                    if (z13) {
                        fVar2 = fVar;
                        break;
                    }
                    i25++;
                    eVar2.A(fVar, i25, i21, i22);
                    fVar4 = fVar;
                    size2 = i27;
                    nVar3 = nVar4;
                    z12 = false;
                }
            }
            fVar2.C0 = i23;
            y1.d.f10711p = fVar2.S(512);
        }
        i23 = i20;
        fVar2 = fVar4;
        fVar2.C0 = i23;
        y1.d.f10711p = fVar2.S(512);
    }

    public final void k(String str, Integer num) {
        if ((str instanceof String) && (num instanceof Integer)) {
            if (this.E == null) {
                this.E = new HashMap();
            }
            int iIndexOf = str.indexOf("/");
            if (iIndexOf != -1) {
                str = str.substring(iIndexOf + 1);
            }
            this.E.put(str, Integer.valueOf(num.intValue()));
        }
    }

    public final void l(e eVar, d dVar, SparseArray sparseArray, int i9, int i10) {
        View view = (View) this.f1166s.get(i9);
        e eVar2 = (e) sparseArray.get(i9);
        if (eVar2 == null || view == null || !(view.getLayoutParams() instanceof d)) {
            return;
        }
        dVar.f3831b0 = true;
        if (i10 == 6) {
            d dVar2 = (d) view.getLayoutParams();
            dVar2.f3831b0 = true;
            dVar2.f3857o0.D = true;
        }
        eVar.j(6).b(eVar2.j(i10), dVar.C, dVar.B, true);
        eVar.D = true;
        eVar.j(3).j();
        eVar.j(5).j();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i9, int i10, int i11, int i12) {
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            d dVar = (d) childAt.getLayoutParams();
            e eVar = dVar.f3857o0;
            if (childAt.getVisibility() != 8 || dVar.f3833c0 || dVar.f3835d0 || zIsInEditMode) {
                int iP = eVar.p();
                int iQ = eVar.q();
                childAt.layout(iP, iQ, eVar.o() + iP, eVar.l() + iQ);
            }
        }
        ArrayList arrayList = this.f1167t;
        int size = arrayList.size();
        if (size > 0) {
            for (int i14 = 0; i14 < size; i14++) {
                ((b) arrayList.get(i14)).getClass();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:195:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:196:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:199:0x03be  */
    /* JADX WARN: Code duplicated, block: B:275:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:98:0x01a1  */
    @Override // android.view.View
    public void onMeasure(int i9, int i10) {
        boolean z;
        int i11;
        int i12;
        e eVar;
        int i13;
        int i14;
        int i15;
        e eVar2;
        int i16;
        int i17;
        int i18;
        e eVar3;
        int i19;
        int i20;
        int i21;
        int i22;
        e eVar4;
        int i23;
        int i24;
        int i25;
        int i26;
        d dVar;
        e eVar5;
        int i27;
        int i28;
        e eVar6;
        d dVar2;
        int i29;
        int i30;
        e eVar7;
        float f9;
        int i31;
        int i32;
        float fAbs;
        int i33;
        ArrayList arrayList;
        e eVar8;
        ConstraintLayout constraintLayout = this;
        if (constraintLayout.H == i9) {
            int i34 = constraintLayout.I;
        }
        int i35 = 0;
        if (!constraintLayout.z) {
            int childCount = getChildCount();
            for (int i36 = 0; i36 < childCount; i36++) {
                if (constraintLayout.getChildAt(i36).isLayoutRequested()) {
                    constraintLayout.z = true;
                    break;
                }
            }
        }
        constraintLayout.H = i9;
        constraintLayout.I = i10;
        boolean z8 = (getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection();
        a2.f fVar = constraintLayout.f1168u;
        fVar.f211u0 = z8;
        if (constraintLayout.z) {
            constraintLayout.z = false;
            int childCount2 = getChildCount();
            int i37 = 0;
            while (true) {
                if (i37 >= childCount2) {
                    z = false;
                    break;
                } else {
                    if (constraintLayout.getChildAt(i37).isLayoutRequested()) {
                        z = true;
                        break;
                    }
                    i37++;
                }
            }
            if (z) {
                boolean zIsInEditMode = isInEditMode();
                int childCount3 = getChildCount();
                for (int i38 = 0; i38 < childCount3; i38++) {
                    e eVarG = constraintLayout.g(constraintLayout.getChildAt(i38));
                    if (eVarG != null) {
                        eVarG.A();
                    }
                }
                Object obj = null;
                if (zIsInEditMode) {
                    for (int i39 = 0; i39 < childCount3; i39++) {
                        View childAt = constraintLayout.getChildAt(i39);
                        try {
                            String resourceName = getResources().getResourceName(childAt.getId());
                            constraintLayout.k(resourceName, Integer.valueOf(childAt.getId()));
                            int iIndexOf = resourceName.indexOf(47);
                            if (iIndexOf != -1) {
                                resourceName = resourceName.substring(iIndexOf + 1);
                            }
                            int id = childAt.getId();
                            if (id != 0) {
                                View viewFindViewById = (View) constraintLayout.f1166s.get(id);
                                if (viewFindViewById == null && (viewFindViewById = constraintLayout.findViewById(id)) != null && viewFindViewById != constraintLayout && viewFindViewById.getParent() == constraintLayout) {
                                    constraintLayout.onViewAdded(viewFindViewById);
                                }
                                eVar8 = viewFindViewById == constraintLayout ? fVar : viewFindViewById == null ? null : ((d) viewFindViewById.getLayoutParams()).f3857o0;
                            }
                            eVar8.f180g0 = resourceName;
                        } catch (Resources.NotFoundException unused) {
                        }
                    }
                }
                if (constraintLayout.D != -1) {
                    for (int i40 = 0; i40 < childCount3; i40++) {
                        constraintLayout.getChildAt(i40).getId();
                    }
                }
                m mVar = constraintLayout.B;
                if (mVar != null) {
                    mVar.a(constraintLayout);
                }
                fVar.f254p0.clear();
                ArrayList arrayList2 = constraintLayout.f1167t;
                int size = arrayList2.size();
                if (size > 0) {
                    int i41 = 0;
                    while (i41 < size) {
                        b bVar = (b) arrayList2.get(i41);
                        if (bVar.isInEditMode()) {
                            bVar.setIds(bVar.f3824w);
                        }
                        a2.k kVar = bVar.f3823v;
                        if (kVar == null) {
                            arrayList = arrayList2;
                        } else {
                            kVar.f252q0 = i35;
                            Arrays.fill(kVar.f251p0, obj);
                            int i42 = 0;
                            while (i42 < bVar.f3821t) {
                                int i43 = bVar.f3820s[i42];
                                View view = (View) constraintLayout.f1166s.get(i43);
                                if (view == null) {
                                    Integer numValueOf = Integer.valueOf(i43);
                                    HashMap map = bVar.f3826y;
                                    String str = (String) map.get(numValueOf);
                                    int iF = bVar.f(constraintLayout, str);
                                    if (iF != 0) {
                                        bVar.f3820s[i42] = iF;
                                        map.put(Integer.valueOf(iF), str);
                                        view = (View) constraintLayout.f1166s.get(iF);
                                    }
                                }
                                if (view != null) {
                                    a2.k kVar2 = bVar.f3823v;
                                    e eVarG2 = constraintLayout.g(view);
                                    kVar2.getClass();
                                    if (eVarG2 != kVar2 && eVarG2 != null) {
                                        int i44 = kVar2.f252q0 + 1;
                                        e[] eVarArr = kVar2.f251p0;
                                        if (i44 > eVarArr.length) {
                                            kVar2.f251p0 = (e[]) Arrays.copyOf(eVarArr, eVarArr.length * 2);
                                        }
                                        e[] eVarArr2 = kVar2.f251p0;
                                        int i45 = kVar2.f252q0;
                                        eVarArr2[i45] = eVarG2;
                                        kVar2.f252q0 = i45 + 1;
                                    }
                                }
                                i42++;
                                arrayList2 = arrayList2;
                            }
                            arrayList = arrayList2;
                            bVar.f3823v.a();
                        }
                        i41++;
                        arrayList2 = arrayList;
                        obj = null;
                        i35 = 0;
                    }
                }
                for (int i46 = 0; i46 < childCount3; i46++) {
                    constraintLayout.getChildAt(i46);
                }
                SparseArray sparseArray = constraintLayout.F;
                sparseArray.clear();
                sparseArray.put(0, fVar);
                sparseArray.put(getId(), fVar);
                for (int i47 = 0; i47 < childCount3; i47++) {
                    View childAt2 = constraintLayout.getChildAt(i47);
                    sparseArray.put(childAt2.getId(), constraintLayout.g(childAt2));
                }
                int i48 = 0;
                while (i48 < childCount3) {
                    View childAt3 = constraintLayout.getChildAt(i48);
                    e eVarG3 = constraintLayout.g(childAt3);
                    if (eVarG3 == null) {
                        i11 = childCount3;
                    } else {
                        d dVar3 = (d) childAt3.getLayoutParams();
                        fVar.f254p0.add(eVarG3);
                        e eVar9 = eVarG3.S;
                        if (eVar9 != null) {
                            ((a2.m) eVar9).f254p0.remove(eVarG3);
                            eVarG3.A();
                        }
                        eVarG3.S = fVar;
                        dVar3.a();
                        eVarG3.f178f0 = childAt3.getVisibility();
                        eVarG3.f176e0 = childAt3;
                        if (childAt3 instanceof b) {
                            ((b) childAt3).h(eVarG3, fVar.f211u0);
                        }
                        if (dVar3.f3833c0) {
                            i iVar = (i) eVarG3;
                            int i49 = dVar3.f3851l0;
                            int i50 = dVar3.f3853m0;
                            float f10 = dVar3.f3855n0;
                            if (f10 != -1.0f) {
                                if (f10 > -1.0f) {
                                    iVar.f245p0 = f10;
                                    iVar.f246q0 = -1;
                                    iVar.f247r0 = -1;
                                }
                            } else if (i49 != -1) {
                                if (i49 > -1) {
                                    iVar.f245p0 = -1.0f;
                                    iVar.f246q0 = i49;
                                    iVar.f247r0 = -1;
                                }
                            } else if (i50 != -1 && i50 > -1) {
                                iVar.f245p0 = -1.0f;
                                iVar.f246q0 = -1;
                                iVar.f247r0 = i50;
                            }
                            i11 = childCount3;
                        } else {
                            int i51 = dVar3.f3837e0;
                            int i52 = dVar3.f3839f0;
                            int i53 = dVar3.f3841g0;
                            int i54 = dVar3.f3843h0;
                            int i55 = dVar3.f3845i0;
                            i11 = childCount3;
                            int i56 = dVar3.f3847j0;
                            float f11 = dVar3.f3849k0;
                            int i57 = dVar3.f3856o;
                            if (i57 != -1) {
                                e eVar10 = (e) sparseArray.get(i57);
                                if (eVar10 != null) {
                                    float f12 = dVar3.f3859q;
                                    eVarG3.t(7, eVar10, 7, dVar3.f3858p, 0);
                                    eVarG3.C = f12;
                                }
                                dVar = dVar3;
                                eVar7 = eVarG3;
                                i27 = 2;
                            } else {
                                if (i51 != -1) {
                                    eVar = (e) sparseArray.get(i51);
                                    if (eVar != null) {
                                        i13 = ((ViewGroup.MarginLayoutParams) dVar3).leftMargin;
                                        i15 = 2;
                                        i14 = 2;
                                        eVarG3.t(i14, eVar, i15, i13, i55);
                                    }
                                    i12 = -1;
                                } else {
                                    i12 = -1;
                                    if (i52 != -1) {
                                        eVar = (e) sparseArray.get(i52);
                                        if (eVar != null) {
                                            i13 = ((ViewGroup.MarginLayoutParams) dVar3).leftMargin;
                                            i14 = 2;
                                            i15 = 4;
                                            eVarG3.t(i14, eVar, i15, i13, i55);
                                        }
                                        i12 = -1;
                                    }
                                }
                                if (i53 != i12) {
                                    eVar2 = (e) sparseArray.get(i53);
                                    if (eVar2 != null) {
                                        i16 = ((ViewGroup.MarginLayoutParams) dVar3).rightMargin;
                                        i18 = 4;
                                        i17 = 2;
                                        eVarG3.t(i18, eVar2, i17, i16, i56);
                                    }
                                } else if (i54 != i12 && (eVar2 = (e) sparseArray.get(i54)) != null) {
                                    i16 = ((ViewGroup.MarginLayoutParams) dVar3).rightMargin;
                                    i17 = 4;
                                    i18 = 4;
                                    eVarG3.t(i18, eVar2, i17, i16, i56);
                                }
                                int i58 = dVar3.f3842h;
                                if (i58 != -1) {
                                    eVar3 = (e) sparseArray.get(i58);
                                    if (eVar3 != null) {
                                        i19 = ((ViewGroup.MarginLayoutParams) dVar3).topMargin;
                                        i20 = dVar3.f3865w;
                                        i22 = 3;
                                        i21 = 3;
                                        eVarG3.t(i21, eVar3, i22, i19, i20);
                                    }
                                } else {
                                    int i59 = dVar3.f3844i;
                                    if (i59 != -1 && (eVar3 = (e) sparseArray.get(i59)) != null) {
                                        i19 = ((ViewGroup.MarginLayoutParams) dVar3).topMargin;
                                        i20 = dVar3.f3865w;
                                        i21 = 3;
                                        i22 = 5;
                                        eVarG3.t(i21, eVar3, i22, i19, i20);
                                    }
                                }
                                int i60 = dVar3.f3846j;
                                if (i60 != -1) {
                                    eVar4 = (e) sparseArray.get(i60);
                                    if (eVar4 != null) {
                                        i23 = ((ViewGroup.MarginLayoutParams) dVar3).bottomMargin;
                                        i24 = dVar3.f3867y;
                                        i26 = 5;
                                        i25 = 3;
                                        eVarG3.t(i26, eVar4, i25, i23, i24);
                                    }
                                } else {
                                    int i61 = dVar3.f3848k;
                                    if (i61 != -1 && (eVar4 = (e) sparseArray.get(i61)) != null) {
                                        i23 = ((ViewGroup.MarginLayoutParams) dVar3).bottomMargin;
                                        i24 = dVar3.f3867y;
                                        i25 = 5;
                                        i26 = 5;
                                        eVarG3.t(i26, eVar4, i25, i23, i24);
                                    }
                                }
                                int i62 = dVar3.f3850l;
                                if (i62 != -1) {
                                    i30 = 6;
                                    eVar6 = eVarG3;
                                    dVar2 = dVar3;
                                    dVar = dVar3;
                                    i28 = i62;
                                    eVar5 = eVarG3;
                                    i27 = 2;
                                } else {
                                    dVar = dVar3;
                                    eVar5 = eVarG3;
                                    i27 = 2;
                                    i28 = dVar.f3852m;
                                    if (i28 != -1) {
                                        eVar6 = eVar5;
                                        dVar2 = dVar;
                                        i30 = 3;
                                    } else {
                                        i28 = dVar.f3854n;
                                        if (i28 != -1) {
                                            this = this;
                                            eVar6 = eVar5;
                                            dVar2 = dVar;
                                            sparseArray = sparseArray;
                                            i29 = 5;
                                            this.l(eVar6, dVar2, sparseArray, i28, i29);
                                        }
                                    }
                                    if (f11 >= 0.0f) {
                                        eVar7 = eVar5;
                                        eVar7.f172c0 = f11;
                                    } else {
                                        eVar7 = eVar5;
                                    }
                                    f9 = dVar.E;
                                    if (f9 >= 0.0f) {
                                        eVar7.f174d0 = f9;
                                    }
                                }
                                i29 = i30;
                                this.l(eVar6, dVar2, sparseArray, i28, i29);
                                if (f11 >= 0.0f) {
                                    eVar7 = eVar5;
                                    eVar7.f172c0 = f11;
                                } else {
                                    eVar7 = eVar5;
                                }
                                f9 = dVar.E;
                                if (f9 >= 0.0f) {
                                    eVar7.f174d0 = f9;
                                }
                            }
                            if (zIsInEditMode && ((i33 = dVar.S) != -1 || dVar.T != -1)) {
                                int i63 = dVar.T;
                                eVar7.X = i33;
                                eVar7.Y = i63;
                            }
                            if (dVar.Z) {
                                eVar7.I(1);
                                eVar7.K(((ViewGroup.MarginLayoutParams) dVar).width);
                                if (((ViewGroup.MarginLayoutParams) dVar).width == -2) {
                                    eVar7.I(i27);
                                }
                            } else if (((ViewGroup.MarginLayoutParams) dVar).width == -1) {
                                if (dVar.V) {
                                    eVar7.I(3);
                                } else {
                                    eVar7.I(4);
                                }
                                eVar7.j(2).f164g = ((ViewGroup.MarginLayoutParams) dVar).leftMargin;
                                eVar7.j(4).f164g = ((ViewGroup.MarginLayoutParams) dVar).rightMargin;
                            } else {
                                eVar7.I(3);
                                eVar7.K(0);
                            }
                            if (dVar.f3829a0) {
                                eVar7.J(1);
                                eVar7.H(((ViewGroup.MarginLayoutParams) dVar).height);
                                if (((ViewGroup.MarginLayoutParams) dVar).height == -2) {
                                    eVar7.J(i27);
                                }
                            } else if (((ViewGroup.MarginLayoutParams) dVar).height == -1) {
                                if (dVar.W) {
                                    eVar7.J(3);
                                } else {
                                    eVar7.J(4);
                                }
                                eVar7.j(3).f164g = ((ViewGroup.MarginLayoutParams) dVar).topMargin;
                                eVar7.j(5).f164g = ((ViewGroup.MarginLayoutParams) dVar).bottomMargin;
                            } else {
                                eVar7.J(3);
                                eVar7.H(0);
                            }
                            String str2 = dVar.F;
                            if (str2 == null || str2.length() == 0) {
                                eVar7.V = 0.0f;
                            } else {
                                int length = str2.length();
                                int iIndexOf2 = str2.indexOf(44);
                                if (iIndexOf2 <= 0 || iIndexOf2 >= length - 1) {
                                    i31 = 0;
                                    i32 = -1;
                                } else {
                                    String strSubstring = str2.substring(0, iIndexOf2);
                                    i32 = strSubstring.equalsIgnoreCase("W") ? 0 : strSubstring.equalsIgnoreCase("H") ? 1 : -1;
                                    i31 = iIndexOf2 + 1;
                                }
                                int iIndexOf3 = str2.indexOf(58);
                                if (iIndexOf3 < 0 || iIndexOf3 >= length - 1) {
                                    String strSubstring2 = str2.substring(i31);
                                    if (strSubstring2.length() > 0) {
                                        try {
                                            fAbs = Float.parseFloat(strSubstring2);
                                        } catch (NumberFormatException unused2) {
                                            fAbs = 0.0f;
                                        }
                                    } else {
                                        fAbs = 0.0f;
                                    }
                                } else {
                                    String strSubstring3 = str2.substring(i31, iIndexOf3);
                                    String strSubstring4 = str2.substring(iIndexOf3 + 1);
                                    if (strSubstring3.length() <= 0 || strSubstring4.length() <= 0) {
                                        fAbs = 0.0f;
                                    } else {
                                        try {
                                            float f13 = Float.parseFloat(strSubstring3);
                                            float f14 = Float.parseFloat(strSubstring4);
                                            if (f13 <= 0.0f || f14 <= 0.0f) {
                                                fAbs = 0.0f;
                                            } else {
                                                fAbs = i32 == 1 ? Math.abs(f14 / f13) : Math.abs(f13 / f14);
                                            }
                                        } catch (NumberFormatException unused3) {
                                        }
                                    }
                                }
                                if (fAbs > 0.0f) {
                                    eVar7.V = fAbs;
                                    eVar7.W = i32;
                                }
                            }
                            float f15 = dVar.G;
                            float[] fArr = eVar7.f186j0;
                            fArr[0] = f15;
                            fArr[1] = dVar.H;
                            eVar7.f182h0 = dVar.I;
                            eVar7.f184i0 = dVar.J;
                            int i64 = dVar.Y;
                            if (i64 >= 0 && i64 <= 3) {
                                eVar7.f197p = i64;
                            }
                            int i65 = dVar.K;
                            int i66 = dVar.M;
                            int i67 = dVar.O;
                            float f16 = dVar.Q;
                            eVar7.f198q = i65;
                            eVar7.f201t = i66;
                            if (i67 == Integer.MAX_VALUE) {
                                i67 = 0;
                            }
                            eVar7.f202u = i67;
                            eVar7.f203v = f16;
                            if (f16 > 0.0f && f16 < 1.0f && i65 == 0) {
                                eVar7.f198q = i27;
                            }
                            int i68 = dVar.L;
                            int i69 = dVar.N;
                            int i70 = dVar.P;
                            float f17 = dVar.R;
                            eVar7.f199r = i68;
                            eVar7.f204w = i69;
                            if (i70 == Integer.MAX_VALUE) {
                                i70 = 0;
                            }
                            eVar7.f205x = i70;
                            eVar7.f206y = f17;
                            if (f17 > 0.0f && f17 < 1.0f && i68 == 0) {
                                eVar7.f199r = i27;
                            }
                        }
                    }
                    i48++;
                    constraintLayout = this;
                    childCount3 = i11;
                }
            }
            if (z) {
                fVar.f207q0.B(fVar);
            }
        }
        j(fVar, this.A, i9, i10);
        int iO = fVar.o();
        int iL = fVar.l();
        boolean z9 = fVar.D0;
        boolean z10 = fVar.E0;
        n nVar = this.G;
        int i71 = nVar.f2289d;
        int iResolveSizeAndState = View.resolveSizeAndState(iO + nVar.f2288c, i9, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(iL + i71, i10, 0) & 16777215;
        int iMin = Math.min(this.f1171x, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(this.f1172y, iResolveSizeAndState2);
        if (z9) {
            iMin |= 16777216;
        }
        if (z10) {
            iMin2 |= 16777216;
        }
        setMeasuredDimension(iMin, iMin2);
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        e eVarG = g(view);
        if ((view instanceof Guideline) && !(eVarG instanceof i)) {
            d dVar = (d) view.getLayoutParams();
            i iVar = new i();
            dVar.f3857o0 = iVar;
            dVar.f3833c0 = true;
            iVar.O(dVar.U);
        }
        if (view instanceof b) {
            b bVar = (b) view;
            bVar.i();
            ((d) view.getLayoutParams()).f3835d0 = true;
            ArrayList arrayList = this.f1167t;
            if (!arrayList.contains(bVar)) {
                arrayList.add(bVar);
            }
        }
        this.f1166s.put(view.getId(), view);
        this.z = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f1166s.remove(view.getId());
        e eVarG = g(view);
        this.f1168u.f254p0.remove(eVarG);
        eVarG.A();
        this.f1167t.remove(view);
        this.z = true;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.z = true;
        super.requestLayout();
    }

    public void setConstraintSet(m mVar) {
        this.B = mVar;
    }

    @Override // android.view.View
    public void setId(int i9) {
        int id = getId();
        SparseArray sparseArray = this.f1166s;
        sparseArray.remove(id);
        super.setId(i9);
        sparseArray.put(getId(), this);
    }

    public void setMaxHeight(int i9) {
        if (i9 == this.f1172y) {
            return;
        }
        this.f1172y = i9;
        requestLayout();
    }

    public void setMaxWidth(int i9) {
        if (i9 == this.f1171x) {
            return;
        }
        this.f1171x = i9;
        requestLayout();
    }

    public void setMinHeight(int i9) {
        if (i9 == this.f1170w) {
            return;
        }
        this.f1170w = i9;
        requestLayout();
    }

    public void setMinWidth(int i9) {
        if (i9 == this.f1169v) {
            return;
        }
        this.f1169v = i9;
        requestLayout();
    }

    public void setOnConstraintsChanged(d2.n nVar) {
        f fVar = this.C;
        if (fVar != null) {
            fVar.getClass();
        }
    }

    public void setOptimizationLevel(int i9) {
        this.A = i9;
        a2.f fVar = this.f1168u;
        fVar.C0 = i9;
        y1.d.f10711p = fVar.S(512);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f1166s = new SparseArray();
        this.f1167t = new ArrayList(4);
        this.f1168u = new a2.f();
        this.f1169v = 0;
        this.f1170w = 0;
        this.f1171x = Integer.MAX_VALUE;
        this.f1172y = Integer.MAX_VALUE;
        this.z = true;
        this.A = 257;
        this.B = null;
        this.C = null;
        this.D = -1;
        this.E = new HashMap();
        this.F = new SparseArray();
        this.G = new n(this, this);
        this.H = 0;
        this.I = 0;
        h(attributeSet, i9);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        d dVar = new d(layoutParams);
        dVar.f3828a = -1;
        dVar.f3830b = -1;
        dVar.f3832c = -1.0f;
        dVar.f3834d = -1;
        dVar.f3836e = -1;
        dVar.f3838f = -1;
        dVar.f3840g = -1;
        dVar.f3842h = -1;
        dVar.f3844i = -1;
        dVar.f3846j = -1;
        dVar.f3848k = -1;
        dVar.f3850l = -1;
        dVar.f3852m = -1;
        dVar.f3854n = -1;
        dVar.f3856o = -1;
        dVar.f3858p = 0;
        dVar.f3859q = 0.0f;
        dVar.f3860r = -1;
        dVar.f3861s = -1;
        dVar.f3862t = -1;
        dVar.f3863u = -1;
        dVar.f3864v = Integer.MIN_VALUE;
        dVar.f3865w = Integer.MIN_VALUE;
        dVar.f3866x = Integer.MIN_VALUE;
        dVar.f3867y = Integer.MIN_VALUE;
        dVar.z = Integer.MIN_VALUE;
        dVar.A = Integer.MIN_VALUE;
        dVar.B = Integer.MIN_VALUE;
        dVar.C = 0;
        dVar.D = 0.5f;
        dVar.E = 0.5f;
        dVar.F = null;
        dVar.G = -1.0f;
        dVar.H = -1.0f;
        dVar.I = 0;
        dVar.J = 0;
        dVar.K = 0;
        dVar.L = 0;
        dVar.M = 0;
        dVar.N = 0;
        dVar.O = 0;
        dVar.P = 0;
        dVar.Q = 1.0f;
        dVar.R = 1.0f;
        dVar.S = -1;
        dVar.T = -1;
        dVar.U = -1;
        dVar.V = false;
        dVar.W = false;
        dVar.X = null;
        dVar.Y = 0;
        dVar.Z = true;
        dVar.f3829a0 = true;
        dVar.f3831b0 = false;
        dVar.f3833c0 = false;
        dVar.f3835d0 = false;
        dVar.f3837e0 = -1;
        dVar.f3839f0 = -1;
        dVar.f3841g0 = -1;
        dVar.f3843h0 = -1;
        dVar.f3845i0 = Integer.MIN_VALUE;
        dVar.f3847j0 = Integer.MIN_VALUE;
        dVar.f3849k0 = 0.5f;
        dVar.f3857o0 = new e();
        return dVar;
    }
}
