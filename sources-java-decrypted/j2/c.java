package j2;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import com.nezukosamp.game.R;
import java.io.IOException;
import java.lang.reflect.Array;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f5629a = new ThreadLocal();

    public static ColorStateList a(Resources resources, XmlResourceParser xmlResourceParser, Resources.Theme theme) {
        int next;
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlResourceParser);
        do {
            next = xmlResourceParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return b(resources, xmlResourceParser, attributeSetAsAttributeSet, theme);
        }
        throw new XmlPullParserException("No start tag found");
    }

    /* JADX WARN: Code duplicated, block: B:32:0x008d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v9 */
    public static ColorStateList b(Resources resources, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth;
        int color;
        int iA;
        float f9;
        TypedValue typedValue;
        resources = resources;
        attributeSet = attributeSet;
        theme = theme;
        String name = xmlResourceParser.getName();
        if (!name.equals("selector")) {
            throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": invalid color state list tag " + name);
        }
        ?? r8 = 1;
        int depth2 = xmlResourceParser.getDepth() + 1;
        Object[] objArr = new int[20][];
        int[] iArr = new int[20];
        int i9 = 0;
        int i10 = 0;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == r8 || ((depth = xmlResourceParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlResourceParser.getName().equals("item")) {
                int[] iArr2 = g2.a.f4625a;
                TypedArray typedArrayObtainAttributes = theme == null ? resources.obtainAttributes(attributeSet, iArr2) : theme.obtainStyledAttributes(attributeSet, iArr2, i9, i9);
                int resourceId = typedArrayObtainAttributes.getResourceId(i9, -1);
                if (resourceId != -1) {
                    ThreadLocal threadLocal = f5629a;
                    TypedValue typedValue2 = (TypedValue) threadLocal.get();
                    if (typedValue2 == null) {
                        typedValue = new TypedValue();
                        threadLocal.set(typedValue);
                    } else {
                        typedValue = typedValue2;
                    }
                    resources.getValue(resourceId, typedValue, (boolean) r8);
                    int i11 = typedValue.type;
                    if (i11 < 28 || i11 > 31) {
                        try {
                            color = a(resources, resources.getXml(resourceId), theme).getDefaultColor();
                        } catch (Exception unused) {
                            color = typedArrayObtainAttributes.getColor(i9, -65281);
                        }
                    } else {
                        color = typedArrayObtainAttributes.getColor(i9, -65281);
                    }
                } else {
                    color = typedArrayObtainAttributes.getColor(i9, -65281);
                }
                float f10 = typedArrayObtainAttributes.hasValue(r8) ? typedArrayObtainAttributes.getFloat(r8, 1.0f) : typedArrayObtainAttributes.hasValue(3) ? typedArrayObtainAttributes.getFloat(3, 1.0f) : 1.0f;
                float f11 = (Build.VERSION.SDK_INT < 31 || !typedArrayObtainAttributes.hasValue(2)) ? typedArrayObtainAttributes.getFloat(4, -1.0f) : typedArrayObtainAttributes.getFloat(2, -1.0f);
                typedArrayObtainAttributes.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr3 = new int[attributeCount];
                int i12 = 0;
                for (int i13 = 0; i13 < attributeCount; i13++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i13);
                    if (attributeNameResource != 16843173 && attributeNameResource != 16843551 && attributeNameResource != R.attr.alpha && attributeNameResource != R.attr.lStar) {
                        int i14 = i12 + 1;
                        if (!attributeSet.getAttributeBooleanValue(i13, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr3[i12] = attributeNameResource;
                        i12 = i14;
                    }
                }
                int[] iArrTrimStateSet = StateSet.trimStateSet(iArr3, i12);
                boolean z = f11 >= 0.0f && f11 <= 100.0f;
                if (f10 != 1.0f || z) {
                    int iG = a6.b.g((int) ((Color.alpha(color) * f10) + 0.5f), 0, 255);
                    if (z) {
                        a aVarA = a.a(color);
                        q qVar = q.f5655k;
                        float f12 = aVarA.f5620b;
                        if (f12 < 1.0d || Math.round(f11) <= 0.0d || Math.round(f11) >= 100.0d) {
                            depth2 = depth2;
                        } else {
                            float f13 = aVarA.f5619a;
                            float fMin = f13 < 0.0f ? 0.0f : Math.min(360.0f, f13);
                            float f14 = f12;
                            a aVar = null;
                            boolean z8 = true;
                            float f15 = 0.0f;
                            while (true) {
                                if (Math.abs(f15 - f12) < 0.4f) {
                                    depth2 = depth2;
                                    if (aVar != null) {
                                        iA = aVar.c(qVar);
                                        break;
                                    }
                                    break;
                                }
                                float f16 = 1000.0f;
                                float f17 = 1000.0f;
                                float f18 = 0.0f;
                                float f19 = 100.0f;
                                a aVar2 = null;
                                while (true) {
                                    if (Math.abs(f18 - f19) <= 0.01f) {
                                        depth2 = depth2;
                                        fMin = fMin;
                                        break;
                                    }
                                    float f20 = ((f19 - f18) / 2.0f) + f18;
                                    int iC = a.b(f20, f14, fMin).c(q.f5655k);
                                    float fB = b.b(Color.red(iC));
                                    float fB2 = b.b(Color.green(iC));
                                    float fB3 = b.b(Color.blue(iC));
                                    float[] fArr = b.f5628d[1];
                                    float f21 = ((fB3 * fArr[2]) + ((fB2 * fArr[1]) + (fB * fArr[0]))) / 100.0f;
                                    float fCbrt = f21 <= 0.008856452f ? f21 * 903.2963f : (((float) Math.cbrt(f21)) * 116.0f) - 16.0f;
                                    float fAbs = Math.abs(f11 - fCbrt);
                                    if (fAbs < 0.2f) {
                                        a aVarA2 = a.a(iC);
                                        a aVarB = a.b(aVarA2.f5621c, aVarA2.f5620b, fMin);
                                        f9 = f20;
                                        float f22 = aVarA2.f5622d - aVarB.f5622d;
                                        fMin = fMin;
                                        float f23 = aVarA2.f5623e - aVarB.f5623e;
                                        float f24 = aVarA2.f5624f - aVarB.f5624f;
                                        float fPow = (float) (Math.pow(Math.sqrt((f24 * f24) + (f23 * f23) + (f22 * f22)), 0.63d) * 1.41d);
                                        if (fPow <= 1.0f) {
                                            aVar2 = aVarA2;
                                            f17 = fPow;
                                            f16 = fAbs;
                                        }
                                    } else {
                                        f9 = f20;
                                        fMin = fMin;
                                    }
                                    if (f16 == 0.0f && f17 == 0.0f) {
                                        break;
                                    }
                                    if (fCbrt < f11) {
                                        f18 = f9;
                                    } else {
                                        f19 = f9;
                                    }
                                    depth2 = depth2;
                                    fMin = fMin;
                                }
                                a aVar3 = aVar2;
                                if (!z8) {
                                    if (aVar3 == null) {
                                        f12 = f14;
                                    } else {
                                        aVar = aVar3;
                                        f15 = f14;
                                    }
                                    f14 = ((f12 - f15) / 2.0f) + f15;
                                } else {
                                    if (aVar3 != null) {
                                        iA = aVar3.c(qVar);
                                        break;
                                    }
                                    f14 = ((f12 - f15) / 2.0f) + f15;
                                    z8 = false;
                                }
                            }
                            color = iA;
                        }
                        iA = b.a(f11);
                        color = iA;
                    } else {
                        depth2 = depth2;
                    }
                    color = (16777215 & color) | (iG << 24);
                } else {
                    depth2 = depth2;
                }
                int i15 = i10 + 1;
                if (i15 > iArr.length) {
                    int[] iArr4 = new int[i10 <= 4 ? 8 : i10 * 2];
                    System.arraycopy(iArr, 0, iArr4, 0, i10);
                    iArr = iArr4;
                }
                iArr[i10] = color;
                if (i15 > objArr.length) {
                    Object[] objArr2 = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i10 > 4 ? i10 * 2 : 8);
                    System.arraycopy(objArr, 0, objArr2, 0, i10);
                    objArr = objArr2;
                }
                objArr[i10] = iArrTrimStateSet;
                objArr = (int[][]) objArr;
                i10 = i15;
                depth2 = depth2;
                r8 = 1;
                i9 = 0;
            } else {
                depth2 = depth2;
                r8 = 1;
                i9 = 0;
            }
        }
        int[] iArr5 = new int[i10];
        int[][] iArr6 = new int[i10][];
        System.arraycopy(iArr, 0, iArr5, 0, i10);
        System.arraycopy(objArr, 0, iArr6, 0, i10);
        return new ColorStateList(iArr6, iArr5);
    }
}
