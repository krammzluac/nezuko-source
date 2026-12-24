package com.google.android.gms.internal.measurement;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class d7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f2798a;

    static {
        char[] cArr = new char[80];
        f2798a = cArr;
        Arrays.fill(cArr, ' ');
    }

    public static void a(int i9, StringBuilder sb) {
        while (i9 > 0) {
            int i10 = 80;
            if (i9 <= 80) {
                i10 = i9;
            }
            sb.append(f2798a, 0, i10);
            i9 -= i10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:103:0x0200  */
    /* JADX WARN: Code duplicated, block: B:123:0x00e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x00e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x00e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x00e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x00e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x00e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x00e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x00e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0158  */
    /* JADX WARN: Code duplicated, block: B:60:0x016a  */
    /* JADX WARN: Code duplicated, block: B:62:0x0172  */
    /* JADX WARN: Code duplicated, block: B:64:0x0176  */
    /* JADX WARN: Code duplicated, block: B:67:0x0181  */
    /* JADX WARN: Code duplicated, block: B:69:0x0185  */
    /* JADX WARN: Code duplicated, block: B:72:0x0190  */
    /* JADX WARN: Code duplicated, block: B:74:0x0194  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:82:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:84:0x01be  */
    /* JADX WARN: Code duplicated, block: B:86:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:88:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:91:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:93:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:96:0x01e3  */
    public static void b(c7 c7Var, StringBuilder sb, int i9) {
        int i10;
        Method method;
        Method method2;
        Object objH;
        Object obj;
        Method method3;
        String strSubstring;
        Object objH2;
        Method method4;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = c7Var.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i11 = 0;
        while (true) {
            i10 = 3;
            if (i11 >= length) {
                break;
            }
            Method method5 = declaredMethods[i11];
            if (!Modifier.isStatic(method5.getModifiers()) && method5.getName().length() >= 3) {
                if (method5.getName().startsWith("set")) {
                    hashSet.add(method5.getName());
                } else if (Modifier.isPublic(method5.getModifiers()) && method5.getParameterTypes().length == 0) {
                    if (method5.getName().startsWith("has")) {
                        map.put(method5.getName(), method5);
                    } else if (method5.getName().startsWith("get")) {
                        treeMap.put(method5.getName(), method5);
                    }
                }
            }
            i11++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring2 = ((String) entry.getKey()).substring(i10);
            if (!strSubstring2.endsWith("List") || strSubstring2.endsWith("OrBuilderList") || strSubstring2.equals("List") || (method4 = (Method) entry.getValue()) == null || !method4.getReturnType().equals(List.class)) {
                if (strSubstring2.endsWith("Map") && !strSubstring2.equals("Map") && (method3 = (Method) entry.getValue()) != null && method3.getReturnType().equals(Map.class) && !method3.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method3.getModifiers())) {
                    strSubstring = strSubstring2.substring(0, strSubstring2.length() - 3);
                    objH2 = c6.h(c7Var, method3, new Object[0]);
                } else if (hashSet.contains("set".concat(strSubstring2))) {
                    if (strSubstring2.endsWith("Bytes")) {
                        if (!treeMap.containsKey("get" + strSubstring2.substring(0, strSubstring2.length() - 5))) {
                            method = (Method) entry.getValue();
                            method2 = (Method) map.get("has".concat(strSubstring2));
                            if (method != null) {
                                objH = c6.h(c7Var, method, new Object[0]);
                                if (method2 == null) {
                                    if (objH instanceof Boolean) {
                                        if (!((Boolean) objH).booleanValue()) {
                                            c(sb, i9, strSubstring2, objH);
                                        }
                                    } else if (objH instanceof Integer) {
                                        if (((Integer) objH).intValue() == 0) {
                                            c(sb, i9, strSubstring2, objH);
                                        }
                                    } else if (objH instanceof Float) {
                                        if (Float.floatToRawIntBits(((Float) objH).floatValue()) == 0) {
                                            c(sb, i9, strSubstring2, objH);
                                        }
                                    } else if (objH instanceof Double) {
                                        if (objH instanceof String) {
                                            obj = "";
                                        } else if (objH instanceof p5) {
                                            obj = p5.f3091t;
                                        } else if (objH instanceof c7) {
                                            if (objH == ((c6) ((c6) ((c7) objH)).g(6))) {
                                                c(sb, i9, strSubstring2, objH);
                                            }
                                        } else if ((objH instanceof Enum) || ((Enum) objH).ordinal() != 0) {
                                            c(sb, i9, strSubstring2, objH);
                                        }
                                        if (!objH.equals(obj)) {
                                            c(sb, i9, strSubstring2, objH);
                                        }
                                    } else if (Double.doubleToRawLongBits(((Double) objH).doubleValue()) == 0) {
                                        c(sb, i9, strSubstring2, objH);
                                    }
                                } else if (((Boolean) c6.h(c7Var, method2, new Object[0])).booleanValue()) {
                                    c(sb, i9, strSubstring2, objH);
                                }
                            }
                        }
                    } else {
                        method = (Method) entry.getValue();
                        method2 = (Method) map.get("has".concat(strSubstring2));
                        if (method != null) {
                            objH = c6.h(c7Var, method, new Object[0]);
                            if (method2 == null) {
                                if (objH instanceof Boolean) {
                                    if (!((Boolean) objH).booleanValue()) {
                                        c(sb, i9, strSubstring2, objH);
                                    }
                                } else if (objH instanceof Integer) {
                                    if (((Integer) objH).intValue() == 0) {
                                        c(sb, i9, strSubstring2, objH);
                                    }
                                } else if (objH instanceof Float) {
                                    if (Float.floatToRawIntBits(((Float) objH).floatValue()) == 0) {
                                        c(sb, i9, strSubstring2, objH);
                                    }
                                } else if (objH instanceof Double) {
                                    if (objH instanceof String) {
                                        obj = "";
                                    } else if (objH instanceof p5) {
                                        obj = p5.f3091t;
                                    } else if (objH instanceof c7) {
                                        if (objH == ((c6) ((c6) ((c7) objH)).g(6))) {
                                            c(sb, i9, strSubstring2, objH);
                                        }
                                    } else if (objH instanceof Enum) {
                                        c(sb, i9, strSubstring2, objH);
                                    } else {
                                        c(sb, i9, strSubstring2, objH);
                                    }
                                    if (!objH.equals(obj)) {
                                        c(sb, i9, strSubstring2, objH);
                                    }
                                } else if (Double.doubleToRawLongBits(((Double) objH).doubleValue()) == 0) {
                                    c(sb, i9, strSubstring2, objH);
                                }
                            } else if (((Boolean) c6.h(c7Var, method2, new Object[0])).booleanValue()) {
                                c(sb, i9, strSubstring2, objH);
                            }
                        }
                    }
                }
                i10 = 3;
            } else {
                strSubstring = strSubstring2.substring(0, strSubstring2.length() - 4);
                objH2 = c6.h(c7Var, method4, new Object[0]);
            }
            c(sb, i9, strSubstring, objH2);
            i10 = 3;
        }
        t7 t7Var = ((c6) c7Var).zzb;
        if (t7Var != null) {
            for (int i12 = 0; i12 < t7Var.f3154a; i12++) {
                c(sb, i9, String.valueOf(t7Var.f3155b[i12] >>> 3), t7Var.f3156c[i12]);
            }
        }
    }

    public static void c(StringBuilder sb, int i9, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                c(sb, i9, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                c(sb, i9, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        a(i9, sb);
        if (!str.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Character.toLowerCase(str.charAt(0)));
            for (int i10 = 1; i10 < str.length(); i10++) {
                char cCharAt = str.charAt(i10);
                if (Character.isUpperCase(cCharAt)) {
                    sb2.append("_");
                }
                sb2.append(Character.toLowerCase(cCharAt));
            }
            str = sb2.toString();
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            q5 q5Var = p5.f3091t;
            sb.append(z5.t(new q5(((String) obj).getBytes(e6.f2811a))));
            sb.append('\"');
            return;
        }
        if (obj instanceof p5) {
            sb.append(": \"");
            sb.append(z5.t((p5) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof c6) {
            sb.append(" {");
            b((c6) obj, sb, i9 + 2);
            sb.append("\n");
            a(i9, sb);
            sb.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb.append(": ");
            sb.append(obj);
            return;
        }
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i11 = i9 + 2;
        c(sb, i11, "key", entry.getKey());
        c(sb, i11, "value", entry.getValue());
        sb.append("\n");
        a(i9, sb);
        sb.append("}");
    }
}
