package l0;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class d extends c {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final c f6163l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f6164m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(int i9, m mVar, i7.c cVar, i7.c cVar2, c cVar3) {
        super(i9, mVar, cVar, cVar2);
        v4.d.m(mVar, "invalid");
        v4.d.m(cVar3, "parent");
        this.f6163l = cVar3;
        cVar3.j(this);
    }

    @Override // l0.c, l0.i
    public final void c() {
        if (this.f6186c) {
            return;
        }
        super.c();
        if (this.f6164m) {
            return;
        }
        this.f6164m = true;
        this.f6163l.k(this);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // l0.c
    public final q4.a t() {
        Set set;
        c cVar = this.f6163l;
        if (cVar.f6161k || cVar.f6186c) {
            return new j();
        }
        Set set2 = this.f6157g;
        int i9 = this.f6185b;
        HashMap mapC = set2 != null ? o.c(cVar, this, cVar.e()) : null;
        synchronized (o.f6211b) {
            try {
                o.d(this);
                if (set2 == null || set2.size() == 0) {
                    a();
                } else {
                    q4.a aVarV = v(this.f6163l.d(), mapC, this.f6163l.e());
                    if (!v4.d.c(aVarV, k.f6195n)) {
                        return aVarV;
                    }
                    Set setU = this.f6163l.u();
                    if (setU == null) {
                        set = setU;
                        HashSet hashSet = new HashSet();
                        this.f6163l.y(hashSet);
                        set = hashSet;
                    }
                    set = setU;
                    set.addAll(set2);
                }
                if (this.f6163l.d() < i9) {
                    this.f6163l.s();
                }
                c cVar2 = this.f6163l;
                cVar2.q(cVar2.e().d(i9).b(this.f6158h));
                this.f6163l.w(i9);
                c cVar3 = this.f6163l;
                int i10 = this.f6187d;
                this.f6187d = -1;
                if (i10 >= 0) {
                    int[] iArr = cVar3.f6159i;
                    v4.d.m(iArr, "<this>");
                    int length = iArr.length;
                    int[] iArrCopyOf = Arrays.copyOf(iArr, length + 1);
                    iArrCopyOf[length] = i10;
                    cVar3.f6159i = iArrCopyOf;
                } else {
                    cVar3.getClass();
                }
                this.f6163l.x(this.f6158h);
                c cVar4 = this.f6163l;
                int[] iArr2 = this.f6159i;
                cVar4.getClass();
                v4.d.m(iArr2, "handles");
                if (iArr2.length != 0) {
                    int[] iArr3 = cVar4.f6159i;
                    if (iArr3.length == 0) {
                        cVar4.f6159i = iArr2;
                    } else {
                        int length2 = iArr3.length;
                        int length3 = iArr2.length;
                        int[] iArrCopyOf2 = Arrays.copyOf(iArr3, length2 + length3);
                        System.arraycopy(iArr2, 0, iArrCopyOf2, length2, length3);
                        v4.d.l(iArrCopyOf2, "result");
                        cVar4.f6159i = iArrCopyOf2;
                    }
                }
                this.f6161k = true;
                if (!this.f6164m) {
                    this.f6164m = true;
                    this.f6163l.k(this);
                }
                return k.f6195n;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
