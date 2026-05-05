package kotlin;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.adyen.threeds2.R;
import f70.k;
import f70.o0;
import h5.h0;
import h5.t0;
import kotlin.C2517a3;
import kotlin.C3804c0;
import kotlin.C3812d1;
import kotlin.C3833g1;
import kotlin.C3837g5;
import kotlin.C3886n5;
import kotlin.InterfaceC2626z1;
import kotlin.InterfaceC3805c1;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.i5;
import l30.j0;
import l30.v;
import o4.m;
import p30.i;
import r2.j;
import r2.m;
import r2.o;
import u4.e;
import z30.l;
import z30.p;
import z30.q;

/* JADX INFO: compiled from: TextFieldPressGestureFilter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a;\u0010\t\u001a\u00020\u0000*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lo4/m;", "Lr2/m;", "interactionSource", "", "enabled", "Lkotlin/Function1;", "Lu4/e;", "Ll30/j0;", "onTap", "c", "(Lo4/m;Lr2/m;ZLz30/l;)Lo4/m;", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i5 {

    /* JADX INFO: compiled from: TextFieldPressGestureFilter.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ o0 f11736a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<o.b> f11737b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ m f11738c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<l<e, j0>> f11739d;

        /* JADX INFO: renamed from: c3.i5$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TextFieldPressGestureFilter.kt */
        @f(c = "androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1", f = "TextFieldPressGestureFilter.kt", l = {R.styleable.AppCompatTheme_dropdownListPreferredItemHeight}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lp2/z1;", "Lu4/e;", "it", "Ll30/j0;", "<anonymous>", "(Lp2/z1;Lu4/e;)V"}, k = 3, mv = {2, 0, 0})
        static final class C0183a extends kotlin.coroutines.jvm.internal.m implements q<InterfaceC2626z1, e, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f11740a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f11741b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ long f11742c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ o0 f11743d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ InterfaceC3848i2<o.b> f11744e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ m f11745f;

            /* JADX INFO: renamed from: c3.i5$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TextFieldPressGestureFilter.kt */
            @f(c = "androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$1", f = "TextFieldPressGestureFilter.kt", l = {R.styleable.AppCompatTheme_controlBackground, 64}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
            static final class C0184a extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                Object f11746a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f11747b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ InterfaceC3848i2<o.b> f11748c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ long f11749d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ m f11750e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0184a(InterfaceC3848i2<o.b> interfaceC3848i2, long j11, m mVar, Continuation<? super C0184a> continuation) {
                    super(2, continuation);
                    this.f11748c = interfaceC3848i2;
                    this.f11749d = j11;
                    this.f11750e = mVar;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                    return new C0184a(this.f11748c, this.f11749d, this.f11750e, continuation);
                }

                @Override // z30.p
                public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                    return ((C0184a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
                }

                /* JADX WARN: Removed duplicated region for block: B:22:0x005a  */
                @Override // kotlin.coroutines.jvm.internal.a
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                    /*
                        r7 = this;
                        java.lang.Object r0 = q30.b.f()
                        int r1 = r7.f11747b
                        r2 = 0
                        r3 = 2
                        r4 = 1
                        if (r1 == 0) goto L27
                        if (r1 == r4) goto L1f
                        if (r1 != r3) goto L17
                        java.lang.Object r0 = r7.f11746a
                        r2.o$b r0 = (r2.o.b) r0
                        l30.v.b(r8)
                        goto L66
                    L17:
                        java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r8.<init>(r0)
                        throw r8
                    L1f:
                        java.lang.Object r1 = r7.f11746a
                        z3.i2 r1 = (kotlin.InterfaceC3848i2) r1
                        l30.v.b(r8)
                        goto L4b
                    L27:
                        l30.v.b(r8)
                        z3.i2<r2.o$b> r8 = r7.f11748c
                        java.lang.Object r8 = r8.getValue()
                        r2.o$b r8 = (r2.o.b) r8
                        if (r8 == 0) goto L4f
                        r2.m r1 = r7.f11750e
                        z3.i2<r2.o$b> r5 = r7.f11748c
                        r2.o$a r6 = new r2.o$a
                        r6.<init>(r8)
                        if (r1 == 0) goto L4c
                        r7.f11746a = r5
                        r7.f11747b = r4
                        java.lang.Object r8 = r1.a(r6, r7)
                        if (r8 != r0) goto L4a
                        goto L64
                    L4a:
                        r1 = r5
                    L4b:
                        r5 = r1
                    L4c:
                        r5.setValue(r2)
                    L4f:
                        r2.o$b r8 = new r2.o$b
                        long r4 = r7.f11749d
                        r8.<init>(r4, r2)
                        r2.m r1 = r7.f11750e
                        if (r1 == 0) goto L67
                        r7.f11746a = r8
                        r7.f11747b = r3
                        java.lang.Object r1 = r1.a(r8, r7)
                        if (r1 != r0) goto L65
                    L64:
                        return r0
                    L65:
                        r0 = r8
                    L66:
                        r8 = r0
                    L67:
                        z3.i2<r2.o$b> r0 = r7.f11748c
                        r0.setValue(r8)
                        l30.j0 r8 = l30.j0.f45804a
                        return r8
                    */
                    throw new UnsupportedOperationException("Method not decompiled: c3.i5.a.C0183a.C0184a.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }

            /* JADX INFO: renamed from: c3.i5$a$a$b */
            /* JADX INFO: compiled from: TextFieldPressGestureFilter.kt */
            @f(c = "androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$2", f = "TextFieldPressGestureFilter.kt", l = {76}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
            static final class b extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                Object f11751a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f11752b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ InterfaceC3848i2<o.b> f11753c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ boolean f11754d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ m f11755e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(InterfaceC3848i2<o.b> interfaceC3848i2, boolean z11, m mVar, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.f11753c = interfaceC3848i2;
                    this.f11754d = z11;
                    this.f11755e = mVar;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                    return new b(this.f11753c, this.f11754d, this.f11755e, continuation);
                }

                @Override // z30.p
                public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                    return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    InterfaceC3848i2<o.b> interfaceC3848i2;
                    InterfaceC3848i2<o.b> interfaceC3848i22;
                    Object objF = q30.b.f();
                    int i11 = this.f11752b;
                    if (i11 == 0) {
                        v.b(obj);
                        o.b value = this.f11753c.getValue();
                        if (value != null) {
                            boolean z11 = this.f11754d;
                            m mVar = this.f11755e;
                            interfaceC3848i2 = this.f11753c;
                            j cVar = z11 ? new o.c(value) : new o.a(value);
                            if (mVar != null) {
                                this.f11751a = interfaceC3848i2;
                                this.f11752b = 1;
                                if (mVar.a(cVar, this) == objF) {
                                    return objF;
                                }
                                interfaceC3848i22 = interfaceC3848i2;
                            }
                            interfaceC3848i2.setValue(null);
                        }
                        return j0.f45804a;
                    }
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC3848i22 = (InterfaceC3848i2) this.f11751a;
                    v.b(obj);
                    interfaceC3848i2 = interfaceC3848i22;
                    interfaceC3848i2.setValue(null);
                    return j0.f45804a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0183a(o0 o0Var, InterfaceC3848i2<o.b> interfaceC3848i2, m mVar, Continuation<? super C0183a> continuation) {
                super(3, continuation);
                this.f11743d = o0Var;
                this.f11744e = interfaceC3848i2;
                this.f11745f = mVar;
            }

            public final Object c(InterfaceC2626z1 interfaceC2626z1, long j11, Continuation<? super j0> continuation) {
                C0183a c0183a = new C0183a(this.f11743d, this.f11744e, this.f11745f, continuation);
                c0183a.f11741b = interfaceC2626z1;
                c0183a.f11742c = j11;
                return c0183a.invokeSuspend(j0.f45804a);
            }

            @Override // z30.q
            public /* bridge */ /* synthetic */ Object invoke(InterfaceC2626z1 interfaceC2626z1, e eVar, Continuation<? super j0> continuation) {
                return c(interfaceC2626z1, eVar.getPackedValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f11740a;
                if (i11 == 0) {
                    v.b(obj);
                    InterfaceC2626z1 interfaceC2626z1 = (InterfaceC2626z1) this.f11741b;
                    k.d(this.f11743d, null, null, new C0184a(this.f11744e, this.f11742c, this.f11745f, null), 3, null);
                    this.f11740a = 1;
                    obj = interfaceC2626z1.U0(this);
                    if (obj == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    v.b(obj);
                }
                k.d(this.f11743d, null, null, new b(this.f11744e, ((Boolean) obj).booleanValue(), this.f11745f, null), 3, null);
                return j0.f45804a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(o0 o0Var, InterfaceC3848i2<o.b> interfaceC3848i2, m mVar, InterfaceC3928t5<? extends l<? super e, j0>> interfaceC3928t5) {
            this.f11736a = o0Var;
            this.f11737b = interfaceC3848i2;
            this.f11738c = mVar;
            this.f11739d = interfaceC3928t5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 b(InterfaceC3928t5 interfaceC3928t5, e eVar) {
            ((l) interfaceC3928t5.getValue()).invoke(eVar);
            return j0.f45804a;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(h0 h0Var, Continuation<? super j0> continuation) {
            C0183a c0183a = new C0183a(this.f11736a, this.f11737b, this.f11738c, null);
            final InterfaceC3928t5<l<e, j0>> interfaceC3928t5 = this.f11739d;
            Object objI = C2517a3.i(h0Var, c0183a, new l() { // from class: c3.h5
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return i5.a.b(interfaceC3928t5, (e) obj);
                }
            }, continuation);
            return objI == q30.b.f() ? objI : j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"c3/i5$b", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements InterfaceC3805c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f11756a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f11757b;

        public b(InterfaceC3848i2 interfaceC3848i2, m mVar) {
            this.f11756a = interfaceC3848i2;
            this.f11757b = mVar;
        }

        @Override // kotlin.InterfaceC3805c1
        public void d() {
            o.b bVar = (o.b) this.f11756a.getValue();
            if (bVar != null) {
                o.a aVar = new o.a(bVar);
                m mVar = this.f11757b;
                if (mVar != null) {
                    mVar.b(aVar);
                }
                this.f11756a.setValue(null);
            }
        }
    }

    public static final o4.m c(o4.m mVar, final m mVar2, boolean z11, final l<? super e, j0> lVar) {
        return z11 ? o4.k.c(mVar, null, new q() { // from class: c3.f5
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return i5.d(lVar, mVar2, (o4.m) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
            }
        }, 1, null) : mVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o4.m d(l lVar, final m mVar, o4.m mVar2, InterfaceC3901q interfaceC3901q, int i11) {
        interfaceC3901q.Y(-102778667);
        if (C3804c0.m()) {
            C3804c0.q(-102778667, i11, -1, "androidx.compose.foundation.text.tapPressTextFieldModifier.<anonymous> (TextFieldPressGestureFilter.kt:40)");
        }
        Object objE = interfaceC3901q.E();
        InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
        if (objE == companion.a()) {
            objE = C3833g1.j(i.f60821a, interfaceC3901q);
            interfaceC3901q.w(objE);
        }
        o0 o0Var = (o0) objE;
        Object objE2 = interfaceC3901q.E();
        if (objE2 == companion.a()) {
            objE2 = C3886n5.e(null, null, 2, null);
            interfaceC3901q.w(objE2);
        }
        final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE2;
        InterfaceC3928t5 interfaceC3928t5P = C3837g5.p(lVar, interfaceC3901q, 0);
        boolean zX = interfaceC3901q.X(mVar);
        Object objE3 = interfaceC3901q.E();
        if (zX || objE3 == companion.a()) {
            objE3 = new l() { // from class: c3.g5
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return i5.e(interfaceC3848i2, mVar, (C3812d1) obj);
                }
            };
            interfaceC3901q.w(objE3);
        }
        C3833g1.c(mVar, (l) objE3, interfaceC3901q, 0);
        m.Companion companion2 = o4.m.INSTANCE;
        boolean zG = interfaceC3901q.G(o0Var) | interfaceC3901q.X(mVar) | interfaceC3901q.X(interfaceC3928t5P);
        Object objE4 = interfaceC3901q.E();
        if (zG || objE4 == companion.a()) {
            objE4 = new a(o0Var, interfaceC3848i2, mVar, interfaceC3928t5P);
            interfaceC3901q.w(objE4);
        }
        o4.m mVarC = t0.c(companion2, mVar, (PointerInputEventHandler) objE4);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return mVarC;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3805c1 e(InterfaceC3848i2 interfaceC3848i2, r2.m mVar, C3812d1 c3812d1) {
        return new b(interfaceC3848i2, mVar);
    }
}
