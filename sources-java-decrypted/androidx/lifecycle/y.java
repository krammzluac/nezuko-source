package androidx.lifecycle;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f1614a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f1615b = new HashMap();

    public static void a(Constructor constructor, Object obj) {
        try {
            Object objNewInstance = constructor.newInstance(obj);
            v4.d.l(objNewInstance, "{\n            constructo…tance(`object`)\n        }");
            a2.a.x(objNewInstance);
            throw null;
        } catch (IllegalAccessException e9) {
            throw new RuntimeException(e9);
        } catch (InstantiationException e10) {
            throw new RuntimeException(e10);
        } catch (InvocationTargetException e11) {
            throw new RuntimeException(e11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0105 A[PHI: r1
      0x0105: PHI (r1v6 java.util.List) = (r1v4 java.util.List), (r1v4 java.util.List), (r1v13 java.util.List) binds: [B:50:0x00e3, B:52:0x00e9, B:56:0x00f7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:59:0x0111  */
    /* JADX WARN: Code duplicated, block: B:61:0x0115  */
    /* JADX WARN: Code duplicated, block: B:84:0x013a A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public static int b(Class cls) {
        Constructor declaredConstructor;
        Class superclass;
        Class<?>[] interfaces;
        int length;
        Class<?> cls2;
        HashMap map = f1614a;
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int i9 = 1;
        if (cls.getCanonicalName() != null) {
            List arrayList = null;
            try {
                Package r8 = cls.getPackage();
                String canonicalName = cls.getCanonicalName();
                String name = r8 != null ? r8.getName() : "";
                v4.d.l(name, "fullPackage");
                if (name.length() != 0) {
                    v4.d.l(canonicalName, "name");
                    canonicalName = canonicalName.substring(name.length() + 1);
                    v4.d.l(canonicalName, "this as java.lang.String).substring(startIndex)");
                }
                v4.d.l(canonicalName, "if (fullPackage.isEmpty(…g(fullPackage.length + 1)");
                String strConcat = r7.i.Q0(canonicalName, ".", "_").concat("_LifecycleAdapter");
                if (name.length() != 0) {
                    strConcat = name + '.' + strConcat;
                }
                declaredConstructor = Class.forName(strConcat).getDeclaredConstructor(cls);
                if (!declaredConstructor.isAccessible()) {
                    declaredConstructor.setAccessible(true);
                }
            } catch (ClassNotFoundException unused) {
                declaredConstructor = null;
            } catch (NoSuchMethodException e9) {
                throw new RuntimeException(e9);
            }
            HashMap map2 = f1615b;
            if (declaredConstructor != null) {
                arrayList = v4.d.T(declaredConstructor);
            } else {
                e eVar = e.f1546c;
                HashMap map3 = eVar.f1548b;
                Boolean bool = (Boolean) map3.get(cls);
                if (bool == null) {
                    try {
                        Method[] declaredMethods = cls.getDeclaredMethods();
                        for (Method method : declaredMethods) {
                            if (((c0) method.getAnnotation(c0.class)) != null) {
                                eVar.a(cls, declaredMethods);
                            }
                        }
                        map3.put(cls, Boolean.FALSE);
                        superclass = cls.getSuperclass();
                        if (superclass == null) {
                            interfaces = cls.getInterfaces();
                            v4.d.l(interfaces, "klass.interfaces");
                            length = interfaces.length;
                            for (int i10 = 0; i10 < length; i10++) {
                                cls2 = interfaces[i10];
                                if (cls2 == null) {
                                }
                            }
                            if (arrayList != null) {
                            }
                        } else {
                            interfaces = cls.getInterfaces();
                            v4.d.l(interfaces, "klass.interfaces");
                            length = interfaces.length;
                            while (i10 < length) {
                                cls2 = interfaces[i10];
                                if (cls2 == null) {
                                }
                            }
                            if (arrayList != null) {
                            }
                        }
                    } catch (NoClassDefFoundError e10) {
                        throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e10);
                    }
                } else if (!bool.booleanValue()) {
                    superclass = cls.getSuperclass();
                    if (superclass == null && u.class.isAssignableFrom(superclass)) {
                        v4.d.l(superclass, "superclass");
                        if (b(superclass) != 1) {
                            Object obj = map2.get(superclass);
                            v4.d.j(obj);
                            arrayList = new ArrayList((Collection) obj);
                            interfaces = cls.getInterfaces();
                            v4.d.l(interfaces, "klass.interfaces");
                            length = interfaces.length;
                            while (i10 < length) {
                                cls2 = interfaces[i10];
                                if (cls2 == null) {
                                }
                            }
                            if (arrayList != null) {
                            }
                        }
                    } else {
                        interfaces = cls.getInterfaces();
                        v4.d.l(interfaces, "klass.interfaces");
                        length = interfaces.length;
                        while (i10 < length) {
                            cls2 = interfaces[i10];
                            if (cls2 == null && u.class.isAssignableFrom(cls2)) {
                                v4.d.l(cls2, "intrface");
                                if (b(cls2) != 1) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    Object obj2 = map2.get(cls2);
                                    v4.d.j(obj2);
                                    arrayList.addAll((Collection) obj2);
                                }
                            }
                        }
                        if (arrayList != null) {
                        }
                    }
                }
            }
            map2.put(cls, arrayList);
            i9 = 2;
        }
        map.put(cls, Integer.valueOf(i9));
        return i9;
    }
}
