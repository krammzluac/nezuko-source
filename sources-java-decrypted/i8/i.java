package i8;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i implements InvocationHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f5250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f5251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f5252c;

    public i(ArrayList arrayList) {
        this.f5252c = arrayList;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        v4.d.m(obj, "proxy");
        v4.d.m(method, "method");
        if (objArr == null) {
            objArr = new Object[0];
        }
        String name = method.getName();
        Class<?> returnType = method.getReturnType();
        if (v4.d.c(name, "supports") && v4.d.c(Boolean.TYPE, returnType)) {
            return Boolean.TRUE;
        }
        if (v4.d.c(name, "unsupported") && v4.d.c(Void.TYPE, returnType)) {
            this.f5250a = true;
            return null;
        }
        boolean zC = v4.d.c(name, "protocols");
        List list = this.f5252c;
        if (zC && objArr.length == 0) {
            return list;
        }
        if ((v4.d.c(name, "selectProtocol") || v4.d.c(name, "select")) && v4.d.c(String.class, returnType) && objArr.length == 1) {
            Object obj2 = objArr[0];
            if (obj2 instanceof List) {
                if (obj2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<*>");
                }
                List list2 = (List) obj2;
                int size = list2.size();
                if (size >= 0) {
                    int i9 = 0;
                    while (true) {
                        Object obj3 = list2.get(i9);
                        if (obj3 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        String str = (String) obj3;
                        if (list.contains(str)) {
                            this.f5251b = str;
                            return str;
                        }
                        if (i9 != size) {
                            i9++;
                        }
                    }
                }
                String str2 = (String) list.get(0);
                this.f5251b = str2;
                return str2;
            }
        }
        if ((!v4.d.c(name, "protocolSelected") && !v4.d.c(name, "selected")) || objArr.length != 1) {
            return method.invoke(this, Arrays.copyOf(objArr, objArr.length));
        }
        Object obj4 = objArr[0];
        if (obj4 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        this.f5251b = (String) obj4;
        return null;
    }
}
