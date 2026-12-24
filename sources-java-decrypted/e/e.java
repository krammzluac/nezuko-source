package e;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import i8.l;
import j.u2;
import org.xmlpull.v1.XmlPullParserException;
import z3.q;

/* JADX INFO: loaded from: classes.dex */
public final class e extends j implements l2.e {
    public b H;
    public l I;
    public int J;
    public int K;
    public boolean L;

    public e(b bVar, Resources resources) {
        this.f4085w = 255;
        this.f4087y = -1;
        this.J = -1;
        this.K = -1;
        d(new b(bVar, this, resources));
        onStateChange(getState());
        jumpToCurrentState();
    }

    public static e e(Context context, Resources.Theme theme, Resources resources, AttributeSet attributeSet, XmlResourceParser xmlResourceParser) throws Throwable {
        int depth;
        int next;
        int next2;
        Context context2 = context;
        Resources.Theme theme2 = theme;
        Resources resources2 = resources;
        String name = xmlResourceParser.getName();
        if (!name.equals("animated-selector")) {
            throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": invalid animated-selector tag " + name);
        }
        e eVar = new e(null, null);
        TypedArray typedArrayT = s4.h.T(resources2, theme2, attributeSet, f.c.f4293a);
        int i9 = 1;
        eVar.setVisible(typedArrayT.getBoolean(1, true), true);
        b bVar = eVar.H;
        bVar.f4059d |= f.b.b(typedArrayT);
        int i10 = 2;
        bVar.f4064i = typedArrayT.getBoolean(2, bVar.f4064i);
        int i11 = 3;
        bVar.f4067l = typedArrayT.getBoolean(3, bVar.f4067l);
        bVar.f4080y = typedArrayT.getInt(4, bVar.f4080y);
        bVar.z = typedArrayT.getInt(5, bVar.z);
        boolean z = false;
        eVar.setDither(typedArrayT.getBoolean(0, bVar.f4078w));
        g gVar = eVar.f4081s;
        if (resources2 != null) {
            gVar.f4057b = resources2;
            int i12 = resources.getDisplayMetrics().densityDpi;
            if (i12 == 0) {
                i12 = 160;
            }
            int i13 = gVar.f4058c;
            gVar.f4058c = i12;
            if (i13 != i12) {
                gVar.f4068m = false;
                gVar.f4065j = false;
            }
        } else {
            gVar.getClass();
        }
        typedArrayT.recycle();
        int depth2 = xmlResourceParser.getDepth() + 1;
        while (true) {
            int next3 = xmlResourceParser.next();
            if (next3 == i9 || ((depth = xmlResourceParser.getDepth()) < depth2 && next3 == i11)) {
                break;
            }
            if (next3 == i10 && depth <= depth2) {
                if (xmlResourceParser.getName().equals("item")) {
                    TypedArray typedArrayT2 = s4.h.T(resources2, theme2, attributeSet, f.c.f4294b);
                    int resourceId = typedArrayT2.getResourceId(z ? 1 : 0, z ? 1 : 0);
                    int resourceId2 = typedArrayT2.getResourceId(i9, -1);
                    Drawable drawableF = resourceId2 > 0 ? u2.d().f(context2, resourceId2) : null;
                    typedArrayT2.recycle();
                    int attributeCount = attributeSet.getAttributeCount();
                    int[] iArr = new int[attributeCount];
                    int i14 = 0;
                    for (int i15 = 0; i15 < attributeCount; i15++) {
                        int attributeNameResource = attributeSet.getAttributeNameResource(i15);
                        if (attributeNameResource != 0 && attributeNameResource != 16842960 && attributeNameResource != 16843161) {
                            int i16 = i14 + 1;
                            if (!attributeSet.getAttributeBooleanValue(i15, z)) {
                                attributeNameResource = -attributeNameResource;
                            }
                            iArr[i14] = attributeNameResource;
                            i14 = i16;
                        }
                    }
                    int[] iArrTrimStateSet = StateSet.trimStateSet(iArr, i14);
                    if (drawableF == null) {
                        do {
                            next2 = xmlResourceParser.next();
                        } while (next2 == 4);
                        if (next2 != 2) {
                            throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
                        }
                        if (xmlResourceParser.getName().equals("vector")) {
                            drawableF = new q();
                            drawableF.inflate(resources2, xmlResourceParser, attributeSet, theme2);
                        } else {
                            drawableF = f.b.a(resources2, xmlResourceParser, attributeSet, theme2);
                        }
                    }
                    if (drawableF == null) {
                        throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
                    }
                    b bVar2 = eVar.H;
                    int iA = bVar2.a(drawableF);
                    bVar2.H[iA] = iArrTrimStateSet;
                    bVar2.J.g(iA, Integer.valueOf(resourceId));
                } else {
                    if (xmlResourceParser.getName().equals("transition")) {
                        TypedArray typedArrayT3 = s4.h.T(resources2, theme2, attributeSet, f.c.f4295c);
                        int resourceId3 = typedArrayT3.getResourceId(2, -1);
                        int resourceId4 = typedArrayT3.getResourceId(1, -1);
                        int resourceId5 = typedArrayT3.getResourceId(z ? 1 : 0, -1);
                        Drawable drawableF2 = resourceId5 > 0 ? u2.d().f(context2, resourceId5) : null;
                        boolean z8 = typedArrayT3.getBoolean(3, z);
                        typedArrayT3.recycle();
                        if (drawableF2 == null) {
                            do {
                                next = xmlResourceParser.next();
                            } while (next == 4);
                            if (next != 2) {
                                throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
                            }
                            if (xmlResourceParser.getName().equals("animated-vector")) {
                                drawableF2 = new z3.f(context2);
                                drawableF2.inflate(resources2, xmlResourceParser, attributeSet, theme2);
                            } else {
                                drawableF2 = f.b.a(resources2, xmlResourceParser, attributeSet, theme2);
                            }
                        }
                        if (drawableF2 == null) {
                            throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
                        }
                        if (resourceId3 == -1 || resourceId4 == -1) {
                            throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": <transition> tag requires 'fromId' & 'toId' attributes");
                        }
                        b bVar3 = eVar.H;
                        int iA2 = bVar3.a(drawableF2);
                        long j5 = resourceId3;
                        long j9 = resourceId4;
                        long j10 = (j5 << 32) | j9;
                        long j11 = z8 ? 8589934592L : 0L;
                        long j12 = iA2;
                        bVar3.I.a(j10, Long.valueOf(j12 | j11));
                        if (z8) {
                            bVar3.I.a((j9 << 32) | j5, Long.valueOf(j12 | 4294967296L | j11));
                        }
                        context2 = context;
                        theme2 = theme;
                        resources2 = resources;
                        i9 = 1;
                        z = false;
                    } else {
                        context2 = context;
                        theme2 = theme;
                        resources2 = resources;
                    }
                    i10 = 2;
                    i11 = 3;
                }
                i9 = 1;
                i10 = 2;
                i11 = 3;
            }
        }
        eVar.onStateChange(eVar.getState());
        return eVar;
    }

    @Override // e.h
    public final void d(b bVar) {
        this.f4081s = bVar;
        int i9 = this.f4087y;
        if (i9 >= 0) {
            Drawable drawableD = bVar.d(i9);
            this.f4083u = drawableD;
            if (drawableD != null) {
                b(drawableD);
            }
        }
        this.f4084v = null;
        this.F = bVar;
        this.H = bVar;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return true;
    }

    @Override // e.h, android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        super.jumpToCurrentState();
        l lVar = this.I;
        if (lVar != null) {
            lVar.G();
            this.I = null;
            c(this.J);
            this.J = -1;
            this.K = -1;
        }
    }

    @Override // e.j, e.h, android.graphics.drawable.Drawable
    public final Drawable mutate() {
        if (!this.L) {
            super.mutate();
            b bVar = this.H;
            bVar.I = bVar.I.clone();
            bVar.J = bVar.J.clone();
            this.L = true;
        }
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0069  */
    /* JADX WARN: Code duplicated, block: B:35:0x006e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0080  */
    /* JADX WARN: Code duplicated, block: B:38:0x0082  */
    /* JADX WARN: Code duplicated, block: B:62:0x0122  */
    /* JADX WARN: Code duplicated, block: B:64:0x0128  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // e.j, android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        b bVar;
        int iIntValue;
        int iIntValue2;
        l aVar;
        b bVar2 = this.H;
        int[][] iArr2 = bVar2.H;
        int i9 = bVar2.f4063h;
        boolean z = false;
        z = false;
        int i10 = 0;
        while (true) {
            if (i10 >= i9) {
                i10 = -1;
                break;
            }
            if (StateSet.stateSetMatches(iArr2[i10], iArr)) {
                break;
            }
            i10++;
        }
        if (i10 < 0) {
            int[] iArr3 = StateSet.WILD_CARD;
            int[][] iArr4 = bVar2.H;
            int i11 = bVar2.f4063h;
            i10 = 0;
            while (true) {
                if (i10 >= i11) {
                    i10 = -1;
                    break;
                }
                if (StateSet.stateSetMatches(iArr4[i10], iArr3)) {
                    break;
                }
                i10++;
            }
        }
        int i12 = this.f4087y;
        if (i10 != i12) {
            l lVar = this.I;
            int i13 = 1;
            if (lVar == null) {
                this.I = null;
                this.K = -1;
                this.J = -1;
                bVar = this.H;
                if (i12 < 0) {
                    bVar.getClass();
                    iIntValue = 0;
                } else {
                    iIntValue = ((Integer) bVar.J.e(i12, 0)).intValue();
                }
                if (i10 < 0) {
                    iIntValue2 = 0;
                } else {
                    iIntValue2 = ((Integer) bVar.J.e(i10, 0)).intValue();
                }
                if (iIntValue2 == 0 && iIntValue != 0) {
                    int i14 = b.K;
                    long j5 = ((long) iIntValue2) | (((long) iIntValue) << 32);
                    int iLongValue = (int) ((Long) bVar.I.e(j5, -1L)).longValue();
                    if (iLongValue >= 0) {
                        boolean z8 = (((Long) bVar.I.e(j5, -1L)).longValue() & 8589934592L) != 0;
                        c(iLongValue);
                        Drawable drawable = this.f4083u;
                        if (drawable instanceof AnimationDrawable) {
                            aVar = new c((AnimationDrawable) drawable, (((Long) bVar.I.e(j5, -1L)).longValue() & 4294967296L) != 0, z8);
                        } else if (drawable instanceof z3.f) {
                            aVar = new a((z3.f) drawable, i13);
                        } else if (drawable instanceof Animatable) {
                            aVar = new a((Animatable) drawable, false ? 1 : 0);
                        } else if (c(i10)) {
                            z = true;
                        }
                        aVar.F();
                        this.I = aVar;
                        this.K = i12;
                        this.J = i10;
                        z = true;
                    } else if (c(i10)) {
                        z = true;
                    }
                } else if (c(i10)) {
                    z = true;
                }
            } else {
                if (i10 != this.J) {
                    if (i10 == this.K && lVar.b()) {
                        lVar.C();
                        this.J = this.K;
                        this.K = i10;
                    } else {
                        i12 = this.J;
                        lVar.G();
                        this.I = null;
                        this.K = -1;
                        this.J = -1;
                        bVar = this.H;
                        if (i12 < 0) {
                            bVar.getClass();
                            iIntValue = 0;
                        } else {
                            iIntValue = ((Integer) bVar.J.e(i12, 0)).intValue();
                        }
                        if (i10 < 0) {
                            iIntValue2 = 0;
                        } else {
                            iIntValue2 = ((Integer) bVar.J.e(i10, 0)).intValue();
                        }
                        if (iIntValue2 == 0) {
                            if (c(i10)) {
                            }
                        } else if (c(i10)) {
                        }
                    }
                }
                z = true;
            }
        }
        Drawable drawable2 = this.f4083u;
        return drawable2 != null ? z | (drawable2.setState(iArr) ? 1 : 0) : z;
    }

    @Override // e.h, android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z8) {
        boolean visible = super.setVisible(z, z8);
        l lVar = this.I;
        if (lVar != null && (visible || z8)) {
            if (z) {
                lVar.F();
            } else {
                jumpToCurrentState();
            }
        }
        return visible;
    }
}
