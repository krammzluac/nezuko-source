package d0;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.util.Xml;
import com.google.android.gms.internal.measurement.r4;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParserException;
import z6.k;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f3793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f3794c;

    public b() {
        this.f3793b = new Object[16];
        this.f3794c = new Object[16];
    }

    public static b a(Resources resources, int i9, Resources.Theme theme) {
        int next;
        float f9;
        float f10;
        float f11;
        int i10;
        Shader radialGradient;
        Shader.TileMode tileMode;
        Shader.TileMode tileMode2;
        XmlResourceParser xml = resources.getXml(i9);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.getClass();
        if (!name.equals("gradient")) {
            if (name.equals("selector")) {
                ColorStateList colorStateListB = j2.c.b(resources, xml, attributeSetAsAttributeSet, theme);
                return new b(null, colorStateListB, colorStateListB.getDefaultColor());
            }
            throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
        }
        String name2 = xml.getName();
        if (!name2.equals("gradient")) {
            throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
        }
        TypedArray typedArrayT = s4.h.T(resources, theme, attributeSetAsAttributeSet, g2.a.f4628d);
        float f12 = !s4.h.M(xml, "startX") ? 0.0f : typedArrayT.getFloat(8, 0.0f);
        float f13 = !s4.h.M(xml, "startY") ? 0.0f : typedArrayT.getFloat(9, 0.0f);
        float f14 = !s4.h.M(xml, "endX") ? 0.0f : typedArrayT.getFloat(10, 0.0f);
        float f15 = !s4.h.M(xml, "endY") ? 0.0f : typedArrayT.getFloat(11, 0.0f);
        float f16 = !s4.h.M(xml, "centerX") ? 0.0f : typedArrayT.getFloat(3, 0.0f);
        float f17 = !s4.h.M(xml, "centerY") ? 0.0f : typedArrayT.getFloat(4, 0.0f);
        int i11 = !s4.h.M(xml, "type") ? 0 : typedArrayT.getInt(2, 0);
        int color = !s4.h.M(xml, "startColor") ? 0 : typedArrayT.getColor(0, 0);
        boolean zM = s4.h.M(xml, "centerColor");
        int color2 = !s4.h.M(xml, "centerColor") ? 0 : typedArrayT.getColor(7, 0);
        int color3 = !s4.h.M(xml, "endColor") ? 0 : typedArrayT.getColor(1, 0);
        int i12 = !s4.h.M(xml, "tileMode") ? 0 : typedArrayT.getInt(6, 0);
        float f18 = !s4.h.M(xml, "gradientRadius") ? 0.0f : typedArrayT.getFloat(5, 0.0f);
        typedArrayT.recycle();
        int depth = xml.getDepth() + 1;
        float f19 = f18;
        ArrayList arrayList = new ArrayList(20);
        float f20 = f15;
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next2 = xml.next();
            f9 = f14;
            if (next2 == 1) {
                f10 = f13;
                break;
            }
            int depth2 = xml.getDepth();
            f10 = f13;
            if (depth2 < depth && next2 == 3) {
                break;
            }
            if (next2 == 2 && depth2 <= depth && xml.getName().equals("item")) {
                TypedArray typedArrayT2 = s4.h.T(resources, theme, attributeSetAsAttributeSet, g2.a.f4629e);
                boolean zHasValue = typedArrayT2.hasValue(0);
                boolean zHasValue2 = typedArrayT2.hasValue(1);
                if (!zHasValue || !zHasValue2) {
                    throw new XmlPullParserException(xml.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
                }
                int color4 = typedArrayT2.getColor(0, 0);
                float f21 = typedArrayT2.getFloat(1, 0.0f);
                typedArrayT2.recycle();
                arrayList2.add(Integer.valueOf(color4));
                arrayList.add(Float.valueOf(f21));
            }
            f14 = f9;
            f13 = f10;
        }
        r4 r4Var = arrayList2.size() > 0 ? new r4(arrayList2, arrayList) : null;
        if (r4Var == null) {
            r4Var = zM ? new r4(color, color2, color3) : new r4(color, color3);
        }
        if (i11 == 1) {
            float f22 = f16;
            i10 = 0;
            if (f19 <= 0.0f) {
                f11 = f17;
                throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
            }
            int[] iArr = (int[]) r4Var.f3123t;
            float[] fArr = (float[]) r4Var.f3124u;
            if (i12 == 1) {
                f11 = f17;
                tileMode = Shader.TileMode.REPEAT;
            } else if (i12 != 2) {
                f11 = f17;
                tileMode = Shader.TileMode.CLAMP;
            } else {
                f11 = f17;
                tileMode = Shader.TileMode.MIRROR;
            }
            radialGradient = new RadialGradient(f22, f11, f19, iArr, fArr, tileMode);
        } else if (i11 != 2) {
            int[] iArr2 = (int[]) r4Var.f3123t;
            float[] fArr2 = (float[]) r4Var.f3124u;
            if (i12 != 1) {
                tileMode2 = i12 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
            } else {
                tileMode2 = Shader.TileMode.REPEAT;
            }
            i10 = 0;
            radialGradient = new LinearGradient(f12, f10, f9, f20, iArr2, fArr2, tileMode2);
        } else {
            i10 = 0;
            radialGradient = new SweepGradient(f16, f17, (int[]) r4Var.f3123t, (float[]) r4Var.f3124u);
        }
        return new b(radialGradient, null, i10);
    }

    public final int b(Object obj) {
        int iIdentityHashCode = System.identityHashCode(obj);
        int i9 = this.f3792a - 1;
        int i10 = 0;
        while (i10 <= i9) {
            int i11 = (i10 + i9) >>> 1;
            Object obj2 = ((Object[]) this.f3793b)[i11];
            int iIdentityHashCode2 = System.identityHashCode(obj2);
            if (iIdentityHashCode2 < iIdentityHashCode) {
                i10 = i11 + 1;
            } else {
                if (iIdentityHashCode2 <= iIdentityHashCode) {
                    if (obj == obj2) {
                        return i11;
                    }
                    for (int i12 = i11 - 1; -1 < i12; i12--) {
                        Object obj3 = ((Object[]) this.f3793b)[i12];
                        if (obj3 == obj) {
                            return i12;
                        }
                        if (System.identityHashCode(obj3) != iIdentityHashCode) {
                            break;
                        }
                    }
                    int i13 = i11 + 1;
                    int i14 = this.f3792a;
                    while (i13 < i14) {
                        Object obj4 = ((Object[]) this.f3793b)[i13];
                        if (obj4 == obj) {
                            return i13;
                        }
                        i13++;
                        if (System.identityHashCode(obj4) != iIdentityHashCode) {
                            return -i13;
                        }
                    }
                    return -(this.f3792a + 1);
                }
                i9 = i11 - 1;
            }
        }
        return -(i10 + 1);
    }

    public final Object c(Object obj) {
        v4.d.m(obj, "key");
        int iB = b(obj);
        if (iB >= 0) {
            return ((Object[]) this.f3794c)[iB];
        }
        return null;
    }

    public final boolean d() {
        if (((Shader) this.f3793b) == null) {
            Object obj = this.f3794c;
            if (((ColorStateList) obj) != null && ((ColorStateList) obj).isStateful()) {
                return true;
            }
        }
        return false;
    }

    public final boolean e(int[] iArr) {
        if (d()) {
            ColorStateList colorStateList = (ColorStateList) this.f3794c;
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (colorForState != this.f3792a) {
                this.f3792a = colorForState;
                return true;
            }
        }
        return false;
    }

    public final void f(Object obj, Object obj2) {
        v4.d.m(obj, "key");
        int iB = b(obj);
        if (iB >= 0) {
            ((Object[]) this.f3794c)[iB] = obj2;
            return;
        }
        int i9 = -(iB + 1);
        int i10 = this.f3792a;
        Object[] objArr = (Object[]) this.f3793b;
        boolean z = i10 == objArr.length;
        Object[] objArr2 = z ? new Object[i10 * 2] : objArr;
        int i11 = i9 + 1;
        k.D(i11, i9, i10, objArr, objArr2);
        if (z) {
            k.F((Object[]) this.f3793b, objArr2, 0, i9, 6);
        }
        objArr2[i9] = obj;
        this.f3793b = objArr2;
        Object[] objArr3 = z ? new Object[this.f3792a * 2] : (Object[]) this.f3794c;
        k.D(i11, i9, this.f3792a, (Object[]) this.f3794c, objArr3);
        if (z) {
            k.F((Object[]) this.f3794c, objArr3, 0, i9, 6);
        }
        objArr3[i9] = obj2;
        this.f3794c = objArr3;
        this.f3792a++;
    }

    public b(Shader shader, ColorStateList colorStateList, int i9) {
        this.f3793b = shader;
        this.f3794c = colorStateList;
        this.f3792a = i9;
    }
}
