package com.nezukosamp.game.ui.widgets.nezukomenu;

import b1.w;
import e7.e;
import e7.i;
import i7.c;
import i7.f;
import j7.v;
import s.e0;
import s.t0;
import s.u2;
import s.w2;
import s.x0;
import v4.d;
import w4.c6;
import y6.l;

/* JADX INFO: loaded from: classes.dex */
@e(c = "com.nezukosamp.game.ui.widgets.nezukomenu.NezukoComponentsKt$NezukoCustomSlider$2$1$1", f = "NezukoComponents.kt", l = {342}, m = "invokeSuspend")
public final class NezukoComponentsKt$NezukoCustomSlider$2$1$1 extends i implements i7.e {
    final /* synthetic */ boolean $isDecimal;
    final /* synthetic */ c $onDragStateChange;
    final /* synthetic */ c $onValueChange;
    final /* synthetic */ o7.b $range;
    final /* synthetic */ float $rangeLength;
    final /* synthetic */ float $step;
    final /* synthetic */ float $widthPx;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.NezukoComponentsKt$NezukoCustomSlider$2$1$1$1, reason: invalid class name */
    @e(c = "com.nezukosamp.game.ui.widgets.nezukomenu.NezukoComponentsKt$NezukoCustomSlider$2$1$1$1", f = "NezukoComponents.kt", l = {346}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements f {
        final /* synthetic */ c $onDragStateChange;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(c cVar, c7.e eVar) {
            super(3, eVar);
            this.$onDragStateChange = cVar;
        }

        @Override // i7.f
        public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return m41invoked4ec7I((t0) obj, ((r0.c) obj2).f7787a, (c7.e) obj3);
        }

        /* JADX INFO: renamed from: invoke-d-4ec7I, reason: not valid java name */
        public final Object m41invoked4ec7I(t0 t0Var, long j5, c7.e eVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$onDragStateChange, eVar);
            anonymousClass1.L$0 = t0Var;
            return anonymousClass1.invokeSuspend(l.f10897a);
        }

        @Override // e7.a
        public final Object invokeSuspend(Object obj) {
            d7.a aVar = d7.a.f4017s;
            int i9 = this.label;
            try {
                if (i9 == 0) {
                    c6.w(obj);
                    t0 t0Var = (t0) this.L$0;
                    this.$onDragStateChange.invoke(Boolean.TRUE);
                    this.label = 1;
                    if (((x0) t0Var).a(this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c6.w(obj);
                }
                this.$onDragStateChange.invoke(Boolean.FALSE);
                return l.f10897a;
            } catch (Throwable th) {
                this.$onDragStateChange.invoke(Boolean.FALSE);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.NezukoComponentsKt$NezukoCustomSlider$2$1$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends j7.i implements c {
        final /* synthetic */ boolean $isDecimal;
        final /* synthetic */ c $onValueChange;
        final /* synthetic */ o7.b $range;
        final /* synthetic */ float $rangeLength;
        final /* synthetic */ float $step;
        final /* synthetic */ float $widthPx;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(float f9, o7.b bVar, float f10, boolean z, float f11, c cVar) {
            super(1);
            this.$widthPx = f9;
            this.$range = bVar;
            this.$rangeLength = f10;
            this.$isDecimal = z;
            this.$step = f11;
            this.$onValueChange = cVar;
        }

        @Override // i7.c
        public /* synthetic */ Object invoke(Object obj) {
            m42invokek4lQ0M(((r0.c) obj).f7787a);
            return l.f10897a;
        }

        /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
        public final void m42invokek4lQ0M(long j5) {
            float fT = (d.t(r0.c.c(j5) / this.$widthPx, 0.0f, 1.0f) * this.$rangeLength) + Float.valueOf(((o7.a) this.$range).f6867a).floatValue();
            this.$onValueChange.invoke(Float.valueOf(d.t(this.$isDecimal ? ((float) Math.rint(fT / this.$step)) * this.$step : (float) Math.rint(fT), Float.valueOf(((o7.a) this.$range).f6867a).floatValue(), Float.valueOf(((o7.a) this.$range).f6868b).floatValue())));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NezukoComponentsKt$NezukoCustomSlider$2$1$1(c cVar, float f9, o7.b bVar, float f10, boolean z, float f11, c cVar2, c7.e eVar) {
        super(2, eVar);
        this.$onDragStateChange = cVar;
        this.$widthPx = f9;
        this.$range = bVar;
        this.$rangeLength = f10;
        this.$isDecimal = z;
        this.$step = f11;
        this.$onValueChange = cVar2;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        NezukoComponentsKt$NezukoCustomSlider$2$1$1 nezukoComponentsKt$NezukoCustomSlider$2$1$1 = new NezukoComponentsKt$NezukoCustomSlider$2$1$1(this.$onDragStateChange, this.$widthPx, this.$range, this.$rangeLength, this.$isDecimal, this.$step, this.$onValueChange, eVar);
        nezukoComponentsKt$NezukoCustomSlider$2$1$1.L$0 = obj;
        return nezukoComponentsKt$NezukoCustomSlider$2$1$1;
    }

    @Override // i7.e
    public final Object invoke(w wVar, c7.e eVar) {
        return ((NezukoComponentsKt$NezukoCustomSlider$2$1$1) create(wVar, eVar)).invokeSuspend(l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.label;
        l lVar = l.f10897a;
        if (i9 == 0) {
            c6.w(obj);
            w wVar = (w) this.L$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$onDragStateChange, null);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$widthPx, this.$range, this.$rangeLength, this.$isDecimal, this.$step, this.$onValueChange);
            this.label = 1;
            e0 e0Var = w2.f8300a;
            Object objH = v.h(new u2(wVar, null, null, null, anonymousClass2, anonymousClass1), this);
            if (objH != aVar) {
                objH = lVar;
            }
            if (objH == aVar) {
                return aVar;
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6.w(obj);
        }
        return lVar;
    }
}
