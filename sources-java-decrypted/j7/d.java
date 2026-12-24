package j7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class d implements p7.b, c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map f5704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LinkedHashMap f5705c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f5706a;

    static {
        int i9 = 0;
        List listU = v4.d.U(i7.a.class, i7.c.class, i7.e.class, i7.f.class, i7.g.class, i7.h.class, j0.a.class, j0.a.class, j0.a.class, j0.a.class, j0.a.class, j0.a.class, i7.b.class, j0.a.class, j0.a.class, j0.a.class, j0.a.class, j0.a.class, j0.a.class, j0.a.class, j0.a.class, j0.a.class, i7.d.class);
        ArrayList arrayList = new ArrayList(r7.e.y0(listU));
        for (Object obj : listU) {
            int i10 = i9 + 1;
            if (i9 < 0) {
                v4.d.p0();
                throw null;
            }
            arrayList.add(new y6.e((Class) obj, Integer.valueOf(i9)));
            i9 = i10;
        }
        f5704b = z6.k.M(arrayList);
        HashMap map = new HashMap();
        map.put("boolean", "kotlin.Boolean");
        map.put("char", "kotlin.Char");
        map.put("byte", "kotlin.Byte");
        map.put("short", "kotlin.Short");
        map.put("int", "kotlin.Int");
        map.put("float", "kotlin.Float");
        map.put("long", "kotlin.Long");
        map.put("double", "kotlin.Double");
        HashMap map2 = new HashMap();
        map2.put("java.lang.Boolean", "kotlin.Boolean");
        map2.put("java.lang.Character", "kotlin.Char");
        map2.put("java.lang.Byte", "kotlin.Byte");
        map2.put("java.lang.Short", "kotlin.Short");
        map2.put("java.lang.Integer", "kotlin.Int");
        map2.put("java.lang.Float", "kotlin.Float");
        map2.put("java.lang.Long", "kotlin.Long");
        map2.put("java.lang.Double", "kotlin.Double");
        HashMap map3 = new HashMap();
        map3.put("java.lang.Object", "kotlin.Any");
        map3.put("java.lang.String", "kotlin.String");
        map3.put("java.lang.CharSequence", "kotlin.CharSequence");
        map3.put("java.lang.Throwable", "kotlin.Throwable");
        map3.put("java.lang.Cloneable", "kotlin.Cloneable");
        map3.put("java.lang.Number", "kotlin.Number");
        map3.put("java.lang.Comparable", "kotlin.Comparable");
        map3.put("java.lang.Enum", "kotlin.Enum");
        map3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        map3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        map3.put("java.util.Iterator", "kotlin.collections.Iterator");
        map3.put("java.util.Collection", "kotlin.collections.Collection");
        map3.put("java.util.List", "kotlin.collections.List");
        map3.put("java.util.Set", "kotlin.collections.Set");
        map3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        map3.put("java.util.Map", "kotlin.collections.Map");
        map3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        map3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        map3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        map3.putAll(map);
        map3.putAll(map2);
        Collection<String> collectionValues = map.values();
        v4.d.l(collectionValues, "primitiveFqNames.values");
        for (String str : collectionValues) {
            StringBuilder sb = new StringBuilder("kotlin.jvm.internal.");
            v4.d.l(str, "kotlinName");
            sb.append(r7.i.Y0(str));
            sb.append("CompanionObject");
            map3.put(sb.toString(), str.concat(".Companion"));
        }
        for (Map.Entry entry : f5704b.entrySet()) {
            Class cls = (Class) entry.getKey();
            int iIntValue = ((Number) entry.getValue()).intValue();
            map3.put(cls.getName(), "kotlin.Function" + iIntValue);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(c6.s(map3.size()));
        for (Map.Entry entry2 : map3.entrySet()) {
            linkedHashMap.put(entry2.getKey(), r7.i.Y0((String) entry2.getValue()));
        }
        f5705c = linkedHashMap;
    }

    public d(Class cls) {
        v4.d.m(cls, "jClass");
        this.f5706a = cls;
    }

    @Override // j7.c
    public final Class a() {
        return this.f5706a;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof d) && v4.d.c(v4.d.J(this), v4.d.J((p7.b) obj));
    }

    public final int hashCode() {
        return v4.d.J(this).hashCode();
    }

    public final String toString() {
        return this.f5706a.toString() + " (Kotlin reflection is not available)";
    }
}
