package com.nezukosamp.game.ui.widgets.nezukomenu;

import c0.d0;
import c0.m;
import i7.c;
import i7.f;
import j7.i;
import u.w;
import v4.d;
import y6.l;

/* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.ComposableSingletons$NezukoComponentsKt$lambda-3$1, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public final class ComposableSingletons$NezukoComponentsKt$lambda3$1 extends i implements f {
    public static final ComposableSingletons$NezukoComponentsKt$lambda3$1 INSTANCE = new ComposableSingletons$NezukoComponentsKt$lambda3$1();

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.ComposableSingletons$NezukoComponentsKt$lambda-3$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends i implements c {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1);
        }

        @Override // i7.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Boolean) obj).booleanValue());
            return l.f10897a;
        }

        public final void invoke(boolean z) {
        }
    }

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.ComposableSingletons$NezukoComponentsKt$lambda-3$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends i implements c {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(1);
        }

        @Override // i7.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Number) obj).floatValue());
            return l.f10897a;
        }

        public final void invoke(float f9) {
        }
    }

    public ComposableSingletons$NezukoComponentsKt$lambda3$1() {
        super(3);
    }

    @Override // i7.f
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((w) obj, (m) obj2, ((Number) obj3).intValue());
        return l.f10897a;
    }

    public final void invoke(w wVar, m mVar, int i9) {
        d.m(wVar, "$this$SectionCard");
        if ((i9 & 81) == 16) {
            d0 d0Var = (d0) mVar;
            if (d0Var.x()) {
                d0Var.P();
                return;
            }
        }
        NezukoComponentsKt.ToggleItem("Sample Toggle", "Toggle description", true, AnonymousClass1.INSTANCE, mVar, 3510);
        NezukoComponentsKt.PrecisionSliderItem("Position X", 350.0f, new o7.a(0.0f, 1920.0f), 1.0f, "px", false, AnonymousClass2.INSTANCE, null, mVar, 1600566, 160);
    }
}
