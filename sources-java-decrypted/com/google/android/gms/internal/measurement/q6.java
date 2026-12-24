package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class q6 extends o6 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Class f3107c = Collections.unmodifiableList(Collections.emptyList()).getClass();

    /* JADX WARN: Code duplicated, block: B:30:0x0091 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:33:0x0098  */
    @Override // com.google.android.gms.internal.measurement.o6
    public final void a(long j5, Object obj, Object obj2) {
        List list;
        List list2;
        int size;
        List listC;
        List list3 = (List) y7.r(j5, obj2);
        int size2 = list3.size();
        List list4 = (List) y7.r(j5, obj);
        if (!list4.isEmpty()) {
            if (!f3107c.isAssignableFrom(list4.getClass())) {
                if (list4 instanceof v7) {
                    n6 n6Var = new n6(list4.size() + size2);
                    n6Var.addAll((v7) list4);
                    list = n6Var;
                } else if ((list4 instanceof j7) && (list4 instanceof k6)) {
                    k6 k6Var = (k6) list4;
                    if (!((k5) k6Var).f2985s) {
                        list2 = list4;
                        list2 = list4;
                        list2 = list4;
                        listC = k6Var.c(list4.size() + size2);
                    }
                }
                list2 = list4;
                list2 = list4;
                list2 = list4;
                list2 = list4;
                list2 = list4;
                list2 = list4;
                size = list2.size();
                int size3 = list3.size();
                if (size > 0 && size3 > 0) {
                    list2.addAll(list3);
                }
                if (size > 0) {
                    list3 = list2;
                }
                y7.d(j5, obj, list3);
            }
            ArrayList arrayList = new ArrayList(list4.size() + size2);
            arrayList.addAll(list4);
            list = arrayList;
            y7.d(j5, obj, list);
            list2 = list;
            list2 = list4;
            list2 = list4;
            list2 = list4;
            list2 = list4;
            list2 = list4;
            list2 = list4;
            size = list2.size();
            int size4 = list3.size();
            if (size > 0) {
                list2.addAll(list3);
            }
            if (size > 0) {
                list3 = list2;
            }
            y7.d(j5, obj, list3);
        }
        if (list4 instanceof p6) {
            listC = new n6(size2);
        } else {
            listC = ((list4 instanceof j7) && (list4 instanceof k6)) ? ((k6) list4).c(size2) : new ArrayList(size2);
        }
        y7.d(j5, obj, listC);
        list2 = listC;
        list2 = list4;
        list2 = list4;
        list2 = list4;
        list2 = list4;
        list2 = list4;
        list2 = list4;
        size = list2.size();
        int size5 = list3.size();
        if (size > 0) {
            list2.addAll(list3);
        }
        if (size > 0) {
            list3 = list2;
        }
        y7.d(j5, obj, list3);
    }

    @Override // com.google.android.gms.internal.measurement.o6
    public final void b(long j5, Object obj) {
        Object objUnmodifiableList;
        List list = (List) y7.r(j5, obj);
        if (list instanceof p6) {
            objUnmodifiableList = ((p6) list).a();
        } else {
            if (f3107c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof j7) && (list instanceof k6)) {
                k5 k5Var = (k5) ((k6) list);
                boolean z = k5Var.f2985s;
                if (z && z) {
                    k5Var.f2985s = false;
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        y7.d(j5, obj, objUnmodifiableList);
    }
}
