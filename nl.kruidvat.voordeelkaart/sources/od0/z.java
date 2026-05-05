package od0;

import android.content.Context;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import b3.RoundedCornerShape;
import com.adyen.threeds2.R;
import com.modiface.mfemakeupkit.widgets.MFEBeforeAfterMakeupView;
import com.modiface.mfemakeupkit.widgets.MFEMakeupView;
import com.ovolab.asw.consumer2.network.model.modiface.ModiFaceProduct;
import kotlin.C3480r9;
import kotlin.C3494s8;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3827f2;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import o4.e;
import o4.m;

/* JADX INFO: compiled from: ModifaceEngineComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a7\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u0014²\u0006\u000e\u0010\f\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\u000e\u001a\u0004\u0018\u00010\r8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0012\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u0013\u001a\u00020\u000b8\nX\u008a\u0084\u0002"}, d2 = {"Lo4/m;", "modifier", "Ltc0/c;", "modifaceUseCase", "", "imageUrl", "Lcom/ovolab/asw/consumer2/network/model/modiface/ModiFaceProduct;", "currentModifaceProduct", "Ll30/j0;", "h", "(Lo4/m;Ltc0/c;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/modiface/ModiFaceProduct;Lz3/q;II)V", "", "isEngineReady", "Lcom/modiface/mfemakeupkit/widgets/MFEBeforeAfterMakeupView;", "splitMakeupView", "Lcom/modiface/mfemakeupkit/widgets/MFEMakeupView;", "mainMakeupView", "", "sliderPosition", "isInteracting", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class z {

    /* JADX INFO: compiled from: ModifaceEngineComposable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.productdetail.ModifaceEngineComposableKt$ModifaceEngineComposable$1$1", f = "ModifaceEngineComposable.kt", l = {R.styleable.AppCompatTheme_listChoiceBackgroundIndicator}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f57866a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f57867b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f57868c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f57869d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f57870e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ ModiFaceProduct f57871f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f57872g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ tc0.c f57873h;

        /* JADX INFO: renamed from: od0.z$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ModifaceEngineComposable.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.productdetail.ModifaceEngineComposableKt$ModifaceEngineComposable$1$1$1$1$1", f = "ModifaceEngineComposable.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
        static final class C0893a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f57874a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ tc0.c f57875b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f57876c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0893a(tc0.c cVar, String str, Continuation<? super C0893a> continuation) {
                super(2, continuation);
                this.f57875b = cVar;
                this.f57876c = str;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                return new C0893a(this.f57875b, this.f57876c, continuation);
            }

            @Override // z30.p
            public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
                return ((C0893a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                q30.b.f();
                if (this.f57874a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                this.f57875b.getModiFaceManager().m(this.f57876c);
                return l30.j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(ModiFaceProduct modiFaceProduct, InterfaceC3848i2<Boolean> interfaceC3848i2, tc0.c cVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f57871f = modiFaceProduct;
            this.f57872g = interfaceC3848i2;
            this.f57873h = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f57871f, this.f57872g, this.f57873h, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            ModiFaceProduct modiFaceProduct;
            Object objF = q30.b.f();
            int i11 = this.f57870e;
            if (i11 == 0) {
                l30.v.b(obj);
                if (z.i(this.f57872g) && (modiFaceProduct = this.f57871f) != null) {
                    tc0.c cVar = this.f57873h;
                    String shadeArray = modiFaceProduct.getShadeArray();
                    if (shadeArray != null) {
                        f70.k2 k2VarC = f70.e1.c();
                        C0893a c0893a = new C0893a(cVar, shadeArray, null);
                        this.f57866a = kotlin.coroutines.jvm.internal.l.a(modiFaceProduct);
                        this.f57867b = kotlin.coroutines.jvm.internal.l.a(shadeArray);
                        this.f57868c = 0;
                        this.f57869d = 0;
                        this.f57870e = 1;
                        if (f70.i.g(k2VarC, c0893a, this) == objF) {
                            return objF;
                        }
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ModifaceEngineComposable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.productdetail.ModifaceEngineComposableKt$ModifaceEngineComposable$2$1", f = "ModifaceEngineComposable.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f57877a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f57878b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<MFEBeforeAfterMakeupView> f57879c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ tc0.c f57880d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3827f2 f57881e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(InterfaceC3848i2<Boolean> interfaceC3848i2, InterfaceC3848i2<MFEBeforeAfterMakeupView> interfaceC3848i22, tc0.c cVar, InterfaceC3827f2 interfaceC3827f2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f57878b = interfaceC3848i2;
            this.f57879c = interfaceC3848i22;
            this.f57880d = cVar;
            this.f57881e = interfaceC3827f2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f57878b, this.f57879c, this.f57880d, this.f57881e, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            MFEBeforeAfterMakeupView mFEBeforeAfterMakeupViewU;
            q30.b.f();
            if (this.f57877a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (z.i(this.f57878b) && (mFEBeforeAfterMakeupViewU = z.u(this.f57879c)) != null) {
                this.f57880d.getModiFaceManager().x(mFEBeforeAfterMakeupViewU, z.j(this.f57881e));
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void h(o4.m r34, final tc0.c r35, java.lang.String r36, final com.ovolab.asw.consumer2.network.model.modiface.ModiFaceProduct r37, kotlin.InterfaceC3901q r38, final int r39, final int r40) {
        /*
            Method dump skipped, instruction units count: 820
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: od0.z.h(o4.m, tc0.c, java.lang.String, com.ovolab.asw.consumer2.network.model.modiface.ModiFaceProduct, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float j(InterfaceC3827f2 interfaceC3827f2) {
        return interfaceC3827f2.a();
    }

    private static final void k(InterfaceC3827f2 interfaceC3827f2, float f11) {
        interfaceC3827f2.J(f11);
    }

    private static final boolean l(InterfaceC3928t5<Boolean> interfaceC3928t5) {
        return interfaceC3928t5.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConstraintLayout m(InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22, Context context) {
        kotlin.jvm.internal.s.i(context, "context");
        me0.q qVarC = me0.q.c(LayoutInflater.from(context));
        kotlin.jvm.internal.s.h(qVarC, "inflate(...)");
        x(interfaceC3848i2, qVarC.f49798b);
        v(interfaceC3848i22, qVarC.f49799c);
        return qVarC.getRoot();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 n(InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22, tc0.c cVar, String str, final InterfaceC3848i2 interfaceC3848i23, ConstraintLayout it) {
        MFEBeforeAfterMakeupView mFEBeforeAfterMakeupViewU;
        kotlin.jvm.internal.s.i(it, "it");
        MFEMakeupView mFEMakeupViewW = w(interfaceC3848i2);
        if (mFEMakeupViewW != null && (mFEBeforeAfterMakeupViewU = u(interfaceC3848i22)) != null) {
            mFEBeforeAfterMakeupViewU.setBeforeViewVisible(true);
            cVar.getModiFaceManager().s(mFEBeforeAfterMakeupViewU, false, MFEBeforeAfterMakeupView.BeforeViewSide.LEFT);
            oe0.d.p(cVar.getModiFaceManager(), nl.kruidvat.customer.app.core.c.INSTANCE.p(str), mFEMakeupViewW, mFEBeforeAfterMakeupViewU, null, new z30.a() { // from class: od0.y
                @Override // z30.a
                public final Object invoke() {
                    return z.o(interfaceC3848i23);
                }
            }, 8, null);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o(InterfaceC3848i2 interfaceC3848i2) {
        t(interfaceC3848i2, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p(InterfaceC3827f2 interfaceC3827f2, float f11) {
        k(interfaceC3827f2, f11);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q(o4.m mVar, final InterfaceC3928t5 interfaceC3928t5, t2.x xVar, C3494s8 it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(it, "it");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(714817263, i11, -1, "nl.kruidvat.customer.app.ui.productdetail.ModifaceEngineComposable.<anonymous>.<anonymous>.<anonymous> (ModifaceEngineComposable.kt:126)");
            }
            float fJ = l6.i.j(42);
            o4.m mVarD = t2.x3.d(t2.x3.w(mVar, l(interfaceC3928t5) ? fJ : l6.i.j(0)), 0.0f, 1, null);
            boolean zX = interfaceC3901q.X(interfaceC3928t5);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: od0.x
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return z.r(interfaceC3928t5, (x4.f) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            t2.s.b(s4.k.b(mVarD, (z30.l) objE), interfaceC3901q, 0);
            RoundedCornerShape roundedCornerShapeF = b3.g.f();
            long jC = l(interfaceC3928t5) ? ce0.a.c() : v4.r1.INSTANCE.g();
            m.Companion companion = o4.m.INSTANCE;
            float f11 = 16;
            o4.m mVarR = t2.x3.r(t2.e3.r(companion, 0.0f, 0.0f, 0.0f, l6.i.j(f11), 7, null), fJ);
            e.Companion companion2 = o4.e.INSTANCE;
            o4.m mVarJ = xVar.j(mVarR, companion2.b());
            g gVar = g.f57299a;
            C3480r9.c(mVarJ, roundedCornerShapeF, jC, 0L, 0.0f, 0.0f, null, gVar.f(), interfaceC3901q, 12582912, R.styleable.AppCompatTheme_windowFixedHeightMajor);
            float f12 = 2;
            C3480r9.c(xVar.j(t2.x3.r(t2.e3.r(companion, 0.0f, 0.0f, 0.0f, l6.i.j(f11), 7, null), l6.i.j(fJ - l6.i.j(f12))), companion2.b()), b3.g.f(), ce0.a.c(), 0L, 0.0f, 0.0f, n2.y.a(l6.i.j(f12), ce0.a.i()), gVar.e(), interfaceC3901q, 14156160, 56);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r(InterfaceC3928t5 interfaceC3928t5, x4.f drawBehind) {
        kotlin.jvm.internal.s.i(drawBehind, "$this$drawBehind");
        if (l(interfaceC3928t5)) {
            long jI = v4.r1.INSTANCE.i();
            float f11 = 2;
            float fO1 = drawBehind.O1(l6.i.j(f11));
            int iC = v4.h4.INSTANCE.c();
            x4.f.c0(drawBehind, jI, u4.e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawBehind.a() >> 32)) / f11)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L)), u4.e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawBehind.a() >> 32)) / f11)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawBehind.a() & 4294967295L)))) & 4294967295L)), fO1, iC, null, 0.0f, null, 0, 480, null);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s(o4.m mVar, tc0.c cVar, String str, ModiFaceProduct modiFaceProduct, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        h(mVar, cVar, str, modiFaceProduct, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    private static final void t(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MFEBeforeAfterMakeupView u(InterfaceC3848i2<MFEBeforeAfterMakeupView> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void v(InterfaceC3848i2<MFEBeforeAfterMakeupView> interfaceC3848i2, MFEBeforeAfterMakeupView mFEBeforeAfterMakeupView) {
        interfaceC3848i2.setValue(mFEBeforeAfterMakeupView);
    }

    private static final MFEMakeupView w(InterfaceC3848i2<MFEMakeupView> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void x(InterfaceC3848i2<MFEMakeupView> interfaceC3848i2, MFEMakeupView mFEMakeupView) {
        interfaceC3848i2.setValue(mFEMakeupView);
    }
}
