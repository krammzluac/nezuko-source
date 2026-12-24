package k3;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import java.io.IOException;
import java.io.Serializable;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ThreadLocal f5948c = new ThreadLocal();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o0 f5950b;

    public b0(Context context, o0 o0Var) {
        v4.d.m(context, "context");
        v4.d.m(o0Var, "navigatorProvider");
        this.f5949a = context;
        this.f5950b = o0Var;
    }

    /* JADX WARN: Code duplicated, block: B:186:0x0351  */
    /* JADX WARN: Code duplicated, block: B:188:0x035b  */
    /* JADX WARN: Code duplicated, block: B:190:0x036c  */
    /* JADX WARN: Code duplicated, block: B:192:0x0378  */
    /* JADX WARN: Code duplicated, block: B:193:0x037c  */
    /* JADX WARN: Code duplicated, block: B:195:0x0384  */
    /* JADX WARN: Code duplicated, block: B:197:0x0388  */
    /* JADX WARN: Code duplicated, block: B:198:0x0392  */
    /* JADX WARN: Code duplicated, block: B:200:0x0396  */
    /* JADX WARN: Code duplicated, block: B:201:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:203:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:204:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a9  */
    /* JADX WARN: Instruction removed from duplicated block: B:204:0x03ae, please report this as an issue */
    public static g c(TypedArray typedArray, Resources resources, int i9) throws XmlPullParserException {
        TypedValue typedValue;
        k0 k0Var;
        k0 k0VarB;
        e0 e0Var;
        e0 e0Var2;
        boolean z;
        Object objC;
        k0 j0Var;
        Class<?> componentType;
        Class<?> componentType2;
        float f9;
        int dimension;
        int i10;
        boolean z8 = typedArray.getBoolean(3, false);
        ThreadLocal threadLocal = f5948c;
        TypedValue typedValue2 = (TypedValue) threadLocal.get();
        if (typedValue2 == null) {
            typedValue2 = new TypedValue();
            threadLocal.set(typedValue2);
        }
        String string = typedArray.getString(2);
        e0 e0Var3 = k0.f5992c;
        e0 e0Var4 = k0.f5997h;
        e0 e0Var5 = k0.f6001l;
        e0 e0Var6 = k0.f5999j;
        e0 e0Var7 = k0.f5995f;
        e0 e0Var8 = k0.f5993d;
        e0 e0Var9 = k0.f5994e;
        e0 e0Var10 = k0.f6000k;
        e0 e0Var11 = k0.f5998i;
        e0 e0Var12 = k0.f5996g;
        e0 e0Var13 = k0.f5991b;
        if (string != null) {
            String resourcePackageName = resources.getResourcePackageName(i9);
            typedValue = typedValue2;
            if (v4.d.c(e0Var13.b(), string)) {
                k0VarB = e0Var13;
            } else if (v4.d.c(e0Var8.b(), string)) {
                k0Var = e0Var4;
                k0VarB = e0Var8;
            } else if (v4.d.c(e0Var9.b(), string)) {
                k0Var = e0Var4;
                k0VarB = e0Var9;
            } else if (v4.d.c(e0Var7.b(), string)) {
                k0Var = e0Var4;
                k0VarB = e0Var7;
            } else if (v4.d.c(e0Var11.b(), string)) {
                k0Var = e0Var4;
                k0VarB = e0Var11;
            } else if (v4.d.c(e0Var6.b(), string)) {
                k0Var = e0Var4;
                k0VarB = e0Var6;
            } else if (v4.d.c(e0Var10.b(), string)) {
                k0Var = e0Var4;
                k0VarB = e0Var10;
            } else if (v4.d.c(e0Var5.b(), string)) {
                k0Var = e0Var4;
                k0VarB = e0Var5;
            } else if (v4.d.c(e0Var12.b(), string)) {
                k0VarB = e0Var12;
            } else if (v4.d.c(e0Var4.b(), string)) {
                k0VarB = e0Var4;
                k0Var = k0VarB;
            } else if (v4.d.c(e0Var3.b(), string)) {
                k0VarB = e0Var3;
            } else if (string.length() == 0) {
                k0Var = e0Var4;
                k0VarB = e0Var10;
            } else {
                try {
                    k0Var = e0Var4;
                    String strConcat = (!r7.i.U0(string, ".", false) || resourcePackageName == null) ? string : resourcePackageName.concat(string);
                    if (string.endsWith("[]")) {
                        strConcat = strConcat.substring(0, strConcat.length() - 2);
                        v4.d.l(strConcat, "this as java.lang.String…ing(startIndex, endIndex)");
                        Class<?> cls = Class.forName(strConcat);
                        if (!Parcelable.class.isAssignableFrom(cls)) {
                            if (Serializable.class.isAssignableFrom(cls)) {
                                k0VarB = new i0(cls);
                            }
                            throw new IllegalArgumentException(strConcat + " is not Serializable or Parcelable.");
                        }
                        k0VarB = new g0(cls);
                    } else {
                        Class<?> cls2 = Class.forName(strConcat);
                        if (Parcelable.class.isAssignableFrom(cls2)) {
                            k0VarB = new h0(cls2);
                        } else {
                            if (!Enum.class.isAssignableFrom(cls2)) {
                                if (Serializable.class.isAssignableFrom(cls2)) {
                                    k0VarB = new j0(cls2);
                                }
                                throw new IllegalArgumentException(strConcat + " is not Serializable or Parcelable.");
                            }
                            k0VarB = new f0(cls2);
                        }
                    }
                } catch (ClassNotFoundException e9) {
                    throw new RuntimeException(e9);
                }
            }
            k0Var = e0Var4;
        } else {
            typedValue = typedValue2;
            k0Var = e0Var4;
            k0VarB = null;
        }
        TypedValue typedValue3 = typedValue;
        if (typedArray.getValue(1, typedValue3)) {
            e0Var = e0Var6;
            e0Var2 = e0Var7;
            if (k0VarB == e0Var3) {
                int i11 = typedValue3.resourceId;
                if (i11 != 0) {
                    i10 = i11;
                } else {
                    if (typedValue3.type != 16 || typedValue3.data != 0) {
                        throw new XmlPullParserException("unsupported value '" + ((Object) typedValue3.string) + "' for " + k0VarB.b() + ". Must be a reference to a resource.");
                    }
                    i10 = 0;
                }
                objC = Integer.valueOf(i10);
            } else {
                int i12 = typedValue3.resourceId;
                if (i12 == 0) {
                    z = true;
                    if (k0VarB == e0Var10) {
                        objC = typedArray.getString(1);
                    } else {
                        int i13 = typedValue3.type;
                        if (i13 != 3) {
                            if (i13 != 4) {
                                if (i13 == 5) {
                                    k0VarB = v1.s.b(typedValue3, k0VarB, e0Var13, string, "dimension");
                                    dimension = (int) typedValue3.getDimension(resources.getDisplayMetrics());
                                } else if (i13 == 18) {
                                    k0VarB = v1.s.b(typedValue3, k0VarB, e0Var11, string, "boolean");
                                    objC = Boolean.valueOf(typedValue3.data != 0);
                                } else {
                                    if (i13 < 16 || i13 > 31) {
                                        throw new XmlPullParserException("unsupported argument type " + typedValue3.type);
                                    }
                                    if (k0VarB == e0Var12) {
                                        k0VarB = v1.s.b(typedValue3, k0VarB, e0Var12, string, "float");
                                        f9 = typedValue3.data;
                                    } else {
                                        k0VarB = v1.s.b(typedValue3, k0VarB, e0Var13, string, "integer");
                                        dimension = typedValue3.data;
                                    }
                                }
                                objC = Integer.valueOf(dimension);
                            } else {
                                k0VarB = v1.s.b(typedValue3, k0VarB, e0Var12, string, "float");
                                f9 = typedValue3.getFloat();
                            }
                            objC = Float.valueOf(f9);
                        } else {
                            String string2 = typedValue3.string.toString();
                            if (k0VarB == null) {
                                v4.d.m(string2, "value");
                                try {
                                    try {
                                        try {
                                            try {
                                                e0Var13.c(string2);
                                                k0VarB = e0Var13;
                                            } catch (IllegalArgumentException unused) {
                                                k0VarB = e0Var10;
                                            }
                                        } catch (IllegalArgumentException unused2) {
                                            e0Var9.c(string2);
                                            k0VarB = e0Var9;
                                        }
                                    } catch (IllegalArgumentException unused3) {
                                        e0Var11.c(string2);
                                        k0VarB = e0Var11;
                                    }
                                } catch (IllegalArgumentException unused4) {
                                    e0Var12.c(string2);
                                    k0VarB = e0Var12;
                                }
                            }
                            objC = k0VarB.c(string2);
                        }
                    }
                } else {
                    if (k0VarB != null) {
                        throw new XmlPullParserException("unsupported value '" + ((Object) typedValue3.string) + "' for " + k0VarB.b() + ". You must use a \"" + e0Var3.b() + "\" type to reference other resources.");
                    }
                    objC = Integer.valueOf(i12);
                    k0VarB = e0Var3;
                }
            }
            z = true;
        } else {
            e0Var = e0Var6;
            e0Var2 = e0Var7;
            z = true;
            objC = null;
        }
        if (objC == null) {
            objC = null;
            z = false;
        }
        k0 k0Var2 = k0VarB != null ? k0VarB : null;
        if (k0Var2 != null) {
            j0Var = k0Var2;
        } else if (objC instanceof Integer) {
            j0Var = e0Var13;
        } else if (objC instanceof int[]) {
            j0Var = e0Var8;
        } else if (objC instanceof Long) {
            j0Var = e0Var9;
        } else if (objC instanceof long[]) {
            j0Var = e0Var2;
        } else if (objC instanceof Float) {
            j0Var = e0Var12;
        } else if (objC instanceof float[]) {
            j0Var = k0Var;
        } else if (objC instanceof Boolean) {
            j0Var = e0Var11;
        } else if (objC instanceof boolean[]) {
            j0Var = e0Var;
        } else if ((objC instanceof String) || objC == null) {
            j0Var = e0Var10;
        } else if ((objC instanceof Object[]) && (((Object[]) objC) instanceof String[])) {
            j0Var = e0Var5;
        } else if (objC.getClass().isArray()) {
            Class<?> componentType3 = objC.getClass().getComponentType();
            v4.d.j(componentType3);
            if (Parcelable.class.isAssignableFrom(componentType3)) {
                Class<?> componentType4 = objC.getClass().getComponentType();
                if (componentType4 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.Class<android.os.Parcelable>");
                }
                j0Var = new g0(componentType4);
            } else if (objC.getClass().isArray()) {
                componentType = objC.getClass().getComponentType();
                v4.d.j(componentType);
                if (Serializable.class.isAssignableFrom(componentType)) {
                    componentType2 = objC.getClass().getComponentType();
                    if (componentType2 != null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.Class<java.io.Serializable>");
                    }
                    j0Var = new i0(componentType2);
                } else if (objC instanceof Parcelable) {
                    j0Var = new h0(objC.getClass());
                } else if (objC instanceof Enum) {
                    j0Var = new f0(objC.getClass());
                } else {
                    if (objC instanceof Serializable) {
                        throw new IllegalArgumentException("Object of type " + objC.getClass().getName() + " is not supported for navigation arguments.");
                    }
                    j0Var = new j0(objC.getClass());
                }
            } else if (objC instanceof Parcelable) {
                j0Var = new h0(objC.getClass());
            } else if (objC instanceof Enum) {
                j0Var = new f0(objC.getClass());
            } else {
                if (objC instanceof Serializable) {
                    throw new IllegalArgumentException("Object of type " + objC.getClass().getName() + " is not supported for navigation arguments.");
                }
                j0Var = new j0(objC.getClass());
            }
        } else if (objC.getClass().isArray()) {
            componentType = objC.getClass().getComponentType();
            v4.d.j(componentType);
            if (Serializable.class.isAssignableFrom(componentType)) {
                componentType2 = objC.getClass().getComponentType();
                if (componentType2 != null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.Class<java.io.Serializable>");
                }
                j0Var = new i0(componentType2);
            } else if (objC instanceof Parcelable) {
                j0Var = new h0(objC.getClass());
            } else if (objC instanceof Enum) {
                j0Var = new f0(objC.getClass());
            } else {
                if (objC instanceof Serializable) {
                    throw new IllegalArgumentException("Object of type " + objC.getClass().getName() + " is not supported for navigation arguments.");
                }
                j0Var = new j0(objC.getClass());
            }
        } else if (objC instanceof Parcelable) {
            j0Var = new h0(objC.getClass());
        } else if (objC instanceof Enum) {
            j0Var = new f0(objC.getClass());
        } else {
            if (objC instanceof Serializable) {
                throw new IllegalArgumentException("Object of type " + objC.getClass().getName() + " is not supported for navigation arguments.");
            }
            j0Var = new j0(objC.getClass());
        }
        return new g(j0Var, z8, objC, z);
    }

    public final w a(Resources resources, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, int i9) throws XmlPullParserException, IOException {
        int depth;
        String strQ0;
        String strQ1;
        int depth2;
        b0 b0Var;
        b0 b0Var2 = this;
        int i10 = i9;
        String name = xmlResourceParser.getName();
        v4.d.l(name, "parser.name");
        w wVarA = b0Var2.f5950b.b(name).a();
        Context context = b0Var2.f5949a;
        wVarA.h(context, attributeSet);
        int i11 = 1;
        int depth3 = xmlResourceParser.getDepth() + 1;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == i11 || ((depth = xmlResourceParser.getDepth()) < depth3 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth3) {
                String name2 = xmlResourceParser.getName();
                boolean zC = v4.d.c("argument", name2);
                int[] iArr = l3.a.f6331b;
                if (zC) {
                    TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, iArr);
                    v4.d.l(typedArrayObtainAttributes, "res.obtainAttributes(att… R.styleable.NavArgument)");
                    String string = typedArrayObtainAttributes.getString(0);
                    if (string == null) {
                        throw new XmlPullParserException("Arguments must have a name");
                    }
                    wVarA.f6067y.put(string, c(typedArrayObtainAttributes, resources, i10));
                    typedArrayObtainAttributes.recycle();
                } else if (v4.d.c("deepLink", name2)) {
                    TypedArray typedArrayObtainAttributes2 = resources.obtainAttributes(attributeSet, l3.a.f6332c);
                    v4.d.l(typedArrayObtainAttributes2, "res.obtainAttributes(att… R.styleable.NavDeepLink)");
                    String string2 = typedArrayObtainAttributes2.getString(3);
                    String string3 = typedArrayObtainAttributes2.getString(i11);
                    String string4 = typedArrayObtainAttributes2.getString(2);
                    if ((string2 == null || string2.length() == 0) && ((string3 == null || string3.length() == 0) && (string4 == null || string4.length() == 0))) {
                        throw new XmlPullParserException("Every <deepLink> must include at least one of app:uri, app:action, or app:mimeType");
                    }
                    String strQ2 = null;
                    if (string2 != null) {
                        String packageName = context.getPackageName();
                        v4.d.l(packageName, "context.packageName");
                        strQ0 = r7.i.Q0(string2, "${applicationId}", packageName);
                    } else {
                        strQ0 = null;
                    }
                    if (string3 == null || string3.length() == 0) {
                        strQ1 = null;
                    } else {
                        String packageName2 = context.getPackageName();
                        v4.d.l(packageName2, "context.packageName");
                        strQ1 = r7.i.Q0(string3, "${applicationId}", packageName2);
                        if (strQ1.length() <= 0) {
                            throw new IllegalArgumentException("The NavDeepLink cannot have an empty action.".toString());
                        }
                    }
                    if (string4 != null) {
                        String packageName3 = context.getPackageName();
                        v4.d.l(packageName3, "context.packageName");
                        strQ2 = r7.i.Q0(string4, "${applicationId}", packageName3);
                    }
                    wVarA.b(new u(strQ0, strQ1, strQ2));
                    typedArrayObtainAttributes2.recycle();
                } else if (v4.d.c("action", name2)) {
                    TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l3.a.f6330a, 0, 0);
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
                    f fVar = new f(typedArrayObtainStyledAttributes.getResourceId(i11, 0));
                    fVar.f5970b = new c0(typedArrayObtainStyledAttributes.getBoolean(4, false), typedArrayObtainStyledAttributes.getBoolean(10, false), typedArrayObtainStyledAttributes.getResourceId(7, -1), typedArrayObtainStyledAttributes.getBoolean(8, false), typedArrayObtainStyledAttributes.getBoolean(9, false), typedArrayObtainStyledAttributes.getResourceId(2, -1), typedArrayObtainStyledAttributes.getResourceId(3, -1), typedArrayObtainStyledAttributes.getResourceId(5, -1), typedArrayObtainStyledAttributes.getResourceId(6, -1));
                    Bundle bundle = new Bundle();
                    Context context2 = context;
                    int i12 = 1;
                    int depth4 = xmlResourceParser.getDepth() + 1;
                    int i13 = depth3;
                    while (true) {
                        int next2 = xmlResourceParser.next();
                        if (next2 == i12 || ((depth2 = xmlResourceParser.getDepth()) < depth4 && next2 == 3)) {
                            break;
                        }
                        if (next2 == 2 && depth2 <= depth4) {
                            if (v4.d.c("argument", xmlResourceParser.getName())) {
                                TypedArray typedArrayObtainAttributes3 = resources.obtainAttributes(attributeSet, iArr);
                                v4.d.l(typedArrayObtainAttributes3, "res.obtainAttributes(att… R.styleable.NavArgument)");
                                String string5 = typedArrayObtainAttributes3.getString(0);
                                if (string5 == null) {
                                    throw new XmlPullParserException("Arguments must have a name");
                                }
                                g gVarC = c(typedArrayObtainAttributes3, resources, i10);
                                boolean z = gVarC.f5975c;
                                if (z && z) {
                                    gVarC.f5973a.d(bundle, string5, gVarC.f5976d);
                                }
                                typedArrayObtainAttributes3.recycle();
                            }
                            i12 = 1;
                            i10 = i9;
                        } else {
                            i12 = 1;
                        }
                    }
                    if (!bundle.isEmpty()) {
                        fVar.f5971c = bundle;
                    }
                    if (!(!(wVarA instanceof a))) {
                        throw new UnsupportedOperationException("Cannot add action " + resourceId + " to " + wVarA + " as it does not support actions, indicating that it is a terminal destination in your navigation graph and will never trigger actions.");
                    }
                    if (resourceId == 0) {
                        throw new IllegalArgumentException("Cannot have an action with actionId 0".toString());
                    }
                    wVarA.f6066x.g(resourceId, fVar);
                    typedArrayObtainStyledAttributes.recycle();
                    i11 = 1;
                    b0Var2 = this;
                    i10 = i9;
                    context = context2;
                    depth3 = i13;
                } else {
                    Context context3 = context;
                    int i14 = depth3;
                    if (v4.d.c("include", name2) && (wVarA instanceof y)) {
                        TypedArray typedArrayObtainAttributes4 = resources.obtainAttributes(attributeSet, q0.f6036c);
                        v4.d.l(typedArrayObtainAttributes4, "res.obtainAttributes(att…n.R.styleable.NavInclude)");
                        b0Var = this;
                        ((y) wVarA).n(b0Var.b(typedArrayObtainAttributes4.getResourceId(0, 0)));
                        typedArrayObtainAttributes4.recycle();
                    } else {
                        b0Var = this;
                        if (wVarA instanceof y) {
                            ((y) wVarA).n(a(resources, xmlResourceParser, attributeSet, i9));
                        }
                    }
                    i10 = i9;
                    b0Var2 = b0Var;
                    context = context3;
                    depth3 = i14;
                    i11 = 1;
                }
            }
        }
        return wVarA;
    }

    public final y b(int i9) {
        int next;
        Resources resources = this.f5949a.getResources();
        XmlResourceParser xml = resources.getXml(i9);
        v4.d.l(xml, "res.getXml(graphResId)");
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            try {
                try {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } catch (Exception e9) {
                    throw new RuntimeException("Exception inflating " + resources.getResourceName(i9) + " line " + xml.getLineNumber(), e9);
                }
            } catch (Throwable th) {
                xml.close();
                throw th;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        v4.d.l(attributeSetAsAttributeSet, "attrs");
        w wVarA = a(resources, xml, attributeSetAsAttributeSet, i9);
        if (wVarA instanceof y) {
            y yVar = (y) wVarA;
            xml.close();
            return yVar;
        }
        throw new IllegalArgumentException(("Root element <" + name + "> did not inflate into a NavGraph").toString());
    }
}
