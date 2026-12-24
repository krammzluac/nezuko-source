package a0;

import android.content.SharedPreferences;
import android.graphics.Rect;
import android.os.Build;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.KeyEvent;
import c0.j1;
import com.google.android.gms.internal.measurement.r4;
import g1.i0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import w4.x4;

/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f22a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f23b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f24c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f25d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f26e;

    public a0(j1 j1Var, boolean z) {
        this.f22a = z;
        this.f23b = j1Var;
        this.f24c = i8.d.a();
        this.f25d = new ArrayList();
    }

    public static boolean a(Editable editable, KeyEvent keyEvent, boolean z) {
        androidx.emoji2.text.b0[] b0VarArr;
        if (!KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (b0VarArr = (androidx.emoji2.text.b0[]) editable.getSpans(selectionStart, selectionEnd, androidx.emoji2.text.b0.class)) != null && b0VarArr.length > 0) {
            for (androidx.emoji2.text.b0 b0Var : b0VarArr) {
                int spanStart = editable.getSpanStart(b0Var);
                int spanEnd = editable.getSpanEnd(b0Var);
                if ((z && spanStart == selectionStart) || ((!z && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0031  */
    /* JADX WARN: Code duplicated, block: B:25:0x007b  */
    public final boolean b(CharSequence charSequence, int i9, int i10, androidx.emoji2.text.a0 a0Var) {
        boolean zA;
        if ((a0Var.f1214c & 3) == 0) {
            androidx.emoji2.text.i iVar = (androidx.emoji2.text.i) this.f25d;
            b3.a aVarC = a0Var.c();
            int iA = aVarC.a(8);
            short s6 = iA != 0 ? aVarC.f2311b.getShort(iA + aVarC.f2310a) : (short) 0;
            androidx.emoji2.text.e eVar = (androidx.emoji2.text.e) iVar;
            eVar.getClass();
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 23 || s6 <= i11) {
                ThreadLocal threadLocal = androidx.emoji2.text.e.f1222b;
                if (threadLocal.get() == null) {
                    threadLocal.set(new StringBuilder());
                }
                StringBuilder sb = (StringBuilder) threadLocal.get();
                sb.setLength(0);
                while (i9 < i10) {
                    sb.append(charSequence.charAt(i9));
                    i9++;
                }
                TextPaint textPaint = eVar.f1223a;
                String string = sb.toString();
                ThreadLocal threadLocal2 = k2.e.f5902a;
                if (Build.VERSION.SDK_INT >= 23) {
                    zA = k2.d.a(textPaint, string);
                } else {
                    int length = string.length();
                    if (length == 1 && Character.isWhitespace(string.charAt(0))) {
                        zA = true;
                    } else {
                        float fMeasureText = textPaint.measureText("\udfffd");
                        float fMeasureText2 = textPaint.measureText("m");
                        float fMeasureText3 = textPaint.measureText(string);
                        float fMeasureText4 = 0.0f;
                        if (fMeasureText3 != 0.0f) {
                            if (string.codePointCount(0, string.length()) > 1) {
                                if (fMeasureText3 <= fMeasureText2 * 2.0f) {
                                    int i12 = 0;
                                    while (i12 < length) {
                                        int iCharCount = Character.charCount(string.codePointAt(i12)) + i12;
                                        fMeasureText4 += textPaint.measureText(string, i12, iCharCount);
                                        i12 = iCharCount;
                                    }
                                    if (fMeasureText3 >= fMeasureText4) {
                                    }
                                }
                                zA = false;
                            }
                            if (fMeasureText3 != fMeasureText) {
                                zA = true;
                            } else {
                                ThreadLocal threadLocal3 = k2.e.f5902a;
                                q2.c cVar = (q2.c) threadLocal3.get();
                                if (cVar == null) {
                                    cVar = new q2.c(new Rect(), new Rect());
                                    threadLocal3.set(cVar);
                                } else {
                                    ((Rect) cVar.f7429a).setEmpty();
                                    ((Rect) cVar.f7430b).setEmpty();
                                }
                                Rect rect = (Rect) cVar.f7429a;
                                textPaint.getTextBounds("\udfffd", 0, 2, rect);
                                Object obj = cVar.f7430b;
                                textPaint.getTextBounds(string, 0, length, (Rect) obj);
                                zA = !rect.equals(obj);
                            }
                        } else {
                            zA = false;
                        }
                    }
                }
            } else {
                zA = false;
            }
            int i13 = a0Var.f1214c & 4;
            a0Var.f1214c = zA ? i13 | 2 : i13 | 1;
        }
        return (a0Var.f1214c & 3) == 2;
    }

    public final Object c(CharSequence charSequence, int i9, int i10, int i11, boolean z, androidx.emoji2.text.q qVar) {
        char c9;
        androidx.emoji2.text.s sVar = new androidx.emoji2.text.s((androidx.emoji2.text.x) ((h.h) this.f24c).f4735c, this.f22a, (int[]) this.f26e);
        int i12 = i9;
        int iCodePointAt = Character.codePointAt(charSequence, i9);
        int i13 = 0;
        boolean zB = true;
        int iCharCount = i12;
        while (iCharCount < i10 && i13 < i11 && zB) {
            SparseArray sparseArray = sVar.f1249c.f1269a;
            androidx.emoji2.text.x xVar = sparseArray == null ? null : (androidx.emoji2.text.x) sparseArray.get(iCodePointAt);
            if (sVar.f1247a == 2) {
                if (xVar != null) {
                    sVar.f1249c = xVar;
                    sVar.f1252f++;
                } else {
                    if (iCodePointAt != 65038) {
                        if (iCodePointAt != 65039) {
                            androidx.emoji2.text.x xVar2 = sVar.f1249c;
                            if (xVar2.f1270b != null) {
                                if (sVar.f1252f == 1) {
                                    if (sVar.b()) {
                                        xVar2 = sVar.f1249c;
                                    }
                                }
                                sVar.f1250d = xVar2;
                                sVar.a();
                                c9 = 3;
                            }
                        }
                    }
                    sVar.a();
                    c9 = 1;
                }
                c9 = 2;
            } else if (xVar == null) {
                sVar.a();
                c9 = 1;
            } else {
                sVar.f1247a = 2;
                sVar.f1249c = xVar;
                sVar.f1252f = 1;
                c9 = 2;
            }
            sVar.f1251e = iCodePointAt;
            if (c9 == 1) {
                iCharCount = Character.charCount(Character.codePointAt(charSequence, i12)) + i12;
                if (iCharCount < i10) {
                    iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                }
            } else if (c9 == 2) {
                int iCharCount2 = Character.charCount(iCodePointAt) + iCharCount;
                if (iCharCount2 < i10) {
                    iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
                }
                iCharCount = iCharCount2;
            } else if (c9 == 3) {
                if (z || !b(charSequence, i12, iCharCount, sVar.f1250d.f1270b)) {
                    zB = qVar.b(charSequence, i12, iCharCount, sVar.f1250d.f1270b);
                    i13++;
                }
            }
            i12 = iCharCount;
        }
        if (sVar.f1247a == 2 && sVar.f1249c.f1270b != null && ((sVar.f1252f > 1 || sVar.b()) && i13 < i11 && zB && (z || !b(charSequence, i12, iCharCount, sVar.f1249c.f1270b)))) {
            qVar.b(charSequence, i12, iCharCount, sVar.f1249c.f1270b);
        }
        return qVar.a();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0068 A[Catch: all -> 0x0035, TRY_ENTER, TryCatch #0 {all -> 0x0035, blocks: (B:6:0x0010, B:8:0x001e, B:10:0x002b, B:24:0x0053, B:25:0x0060, B:28:0x0068, B:30:0x0070, B:32:0x0076, B:34:0x0097, B:35:0x00aa, B:38:0x00c1, B:40:0x00cd, B:43:0x00d7, B:44:0x00db, B:46:0x00e1, B:48:0x00f9, B:15:0x0038, B:16:0x003c, B:18:0x0042, B:20:0x004c), top: B:56:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c1 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:6:0x0010, B:8:0x001e, B:10:0x002b, B:24:0x0053, B:25:0x0060, B:28:0x0068, B:30:0x0070, B:32:0x0076, B:34:0x0097, B:35:0x00aa, B:38:0x00c1, B:40:0x00cd, B:43:0x00d7, B:44:0x00db, B:46:0x00e1, B:48:0x00f9, B:15:0x0038, B:16:0x003c, B:18:0x0042, B:20:0x004c), top: B:56:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00d7 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:6:0x0010, B:8:0x001e, B:10:0x002b, B:24:0x0053, B:25:0x0060, B:28:0x0068, B:30:0x0070, B:32:0x0076, B:34:0x0097, B:35:0x00aa, B:38:0x00c1, B:40:0x00cd, B:43:0x00d7, B:44:0x00db, B:46:0x00e1, B:48:0x00f9, B:15:0x0038, B:16:0x003c, B:18:0x0042, B:20:0x004c), top: B:56:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00e1 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:6:0x0010, B:8:0x001e, B:10:0x002b, B:24:0x0053, B:25:0x0060, B:28:0x0068, B:30:0x0070, B:32:0x0076, B:34:0x0097, B:35:0x00aa, B:38:0x00c1, B:40:0x00cd, B:43:0x00d7, B:44:0x00db, B:46:0x00e1, B:48:0x00f9, B:15:0x0038, B:16:0x003c, B:18:0x0042, B:20:0x004c), top: B:56:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00aa A[EDGE_INSN: B:58:0x00aa->B:35:0x00aa BREAK  A[LOOP:0: B:25:0x0060->B:62:0x0060], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0060 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x00f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00db A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    public final int d(b1.t tVar, b1.y yVar, boolean z) {
        boolean z8;
        Iterator it;
        boolean zHasNext;
        Object obj;
        Collection<b1.q> collectionValues;
        int i9;
        b1.q qVar;
        v4.d.m(yVar, "positionCalculator");
        if (this.f22a) {
            return 0;
        }
        try {
            this.f22a = true;
            b1.d dVarA = ((b1.s) this.f25d).a(tVar, yVar);
            Object obj2 = dVarA.f2161t;
            Collection collectionValues2 = ((Map) obj2).values();
            if (!(collectionValues2 instanceof Collection) || !collectionValues2.isEmpty()) {
                Iterator it2 = collectionValues2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        b1.q qVar2 = (b1.q) it2.next();
                        if (qVar2.f2217d || qVar2.f2220g) {
                            z8 = false;
                        }
                    }
                    it = ((Map) obj2).values().iterator();
                    while (true) {
                        zHasNext = it.hasNext();
                        obj = this.f24c;
                        if (zHasNext) {
                            break;
                        }
                        qVar = (b1.q) it.next();
                        if (!z8 || s4.h.j(qVar)) {
                            ((i0) this.f23b).n(qVar.f2216c, (g1.s) this.f26e, i8.d.x(qVar.f2221h, 1), true);
                            if (!((g1.s) this.f26e).isEmpty()) {
                                ((r4) obj).c(qVar.f2214a, (g1.s) this.f26e);
                                ((g1.s) this.f26e).clear();
                            }
                        }
                    }
                    ((b1.h) ((r4) obj).f3124u).f();
                    boolean zE = ((r4) obj).e(dVarA, z);
                    if (dVarA.f2160s) {
                        collectionValues = ((Map) obj2).values();
                        if ((collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                            for (b1.q qVar3 : collectionValues) {
                                v4.d.m(qVar3, "<this>");
                                if (!(!r0.c.a(s4.h.W(qVar3, true), r0.c.f7783b)) && qVar3.b()) {
                                    i9 = 2;
                                    int i10 = i9 | (zE ? 1 : 0);
                                    this.f22a = false;
                                    return i10;
                                }
                            }
                        }
                    }
                    i9 = 0;
                    int i11 = i9 | (zE ? 1 : 0);
                    this.f22a = false;
                    return i11;
                }
            }
            z8 = true;
            it = ((Map) obj2).values().iterator();
            while (true) {
                zHasNext = it.hasNext();
                obj = this.f24c;
                if (zHasNext) {
                    break;
                    break;
                }
                qVar = (b1.q) it.next();
                if (!z8) {
                }
                ((i0) this.f23b).n(qVar.f2216c, (g1.s) this.f26e, i8.d.x(qVar.f2221h, 1), true);
                if (!((g1.s) this.f26e).isEmpty()) {
                    ((r4) obj).c(qVar.f2214a, (g1.s) this.f26e);
                    ((g1.s) this.f26e).clear();
                }
            }
            ((b1.h) ((r4) obj).f3124u).f();
            boolean zE2 = ((r4) obj).e(dVarA, z);
            if (dVarA.f2160s) {
                collectionValues = ((Map) obj2).values();
                if (collectionValues instanceof Collection) {
                    while (r0.hasNext()) {
                        v4.d.m(qVar3, "<this>");
                        if (!(!r0.c.a(s4.h.W(qVar3, true), r0.c.f7783b))) {
                        }
                    }
                } else {
                    while (r0.hasNext()) {
                        v4.d.m(qVar3, "<this>");
                        if (!(!r0.c.a(s4.h.W(qVar3, true), r0.c.f7783b))) {
                        }
                    }
                }
                int i12 = i9 | (zE2 ? 1 : 0);
                this.f22a = false;
                return i12;
            }
            i9 = 0;
            int i13 = i9 | (zE2 ? 1 : 0);
            this.f22a = false;
            return i13;
        } catch (Throwable th) {
            this.f22a = false;
            throw th;
        }
    }

    public final void e() {
        if (this.f22a) {
            return;
        }
        ((b1.s) this.f25d).f2229a.clear();
        r4 r4Var = (r4) this.f24c;
        ((b1.h) r4Var.f3124u).c();
        ((b1.h) r4Var.f3124u).f2197a.g();
    }

    public final String f() {
        if (!this.f22a) {
            this.f22a = true;
            this.f25d = ((x4) this.f26e).x().getString((String) this.f23b, null);
        }
        return (String) this.f25d;
    }

    public final void g(String str) {
        SharedPreferences.Editor editorEdit = ((x4) this.f26e).x().edit();
        editorEdit.putString((String) this.f23b, str);
        editorEdit.apply();
        this.f25d = str;
    }

    public a0(i0 i0Var) {
        v4.d.m(i0Var, "root");
        this.f23b = i0Var;
        this.f24c = new r4(i0Var.P.f4608b);
        this.f25d = new b1.s(0);
        this.f26e = new g1.s();
    }

    public a0(h.h hVar, v1.u uVar, androidx.emoji2.text.e eVar, Set set) {
        this.f23b = uVar;
        this.f24c = hVar;
        this.f25d = eVar;
        this.f22a = false;
        this.f26e = null;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            c(str, 0, str.length(), 1, true, new androidx.emoji2.text.r(0, str));
        }
    }

    public a0(x4 x4Var, String str) {
        this.f26e = x4Var;
        q4.a.r(str);
        this.f23b = str;
        this.f24c = null;
    }
}
