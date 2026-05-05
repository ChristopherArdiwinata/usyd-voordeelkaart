package m3;

import androidx.compose.ui.platform.r2;
import c6.ImeOptions;
import c6.TextFieldValue;
import com.adyen.threeds2.R;
import f70.b2;
import java.util.List;
import kotlin.InterfaceC2371a0;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import m3.k1;
import v4.k3;
import x5.TextLayoutResult;

/* JADX INFO: compiled from: LegacyPlatformTextInputServiceAdapter.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u00020\u00062\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJM\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0018\u0010\u0010\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00060\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0003J!\u0010\u0019\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJK\u0010(\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010&\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020\u001bH\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0006H\u0016¢\u0006\u0004\b*\u0010\u0003R\u0018\u0010-\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010,R\u0018\u0010/\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010.R\u001e\u00102\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u00101R\u001c\u00105\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b3\u00104¨\u00066"}, d2 = {"Lm3/c;", "Lm3/k1;", "<init>", "()V", "Lkotlin/Function1;", "Lm3/p1;", "Ll30/j0;", "initializeRequest", "r", "(Lz30/l;)V", "Lc6/t0;", "value", "Lc6/u;", "imeOptions", "", "Lc6/j;", "onEditCommand", "Lc6/t;", "onImeActionPerformed", "c", "(Lc6/t0;Lc6/u;Lz30/l;Lz30/l;)V", "a", "d", "oldValue", "newValue", "f", "(Lc6/t0;Lc6/t0;)V", "Lu4/g;", "rect", "b", "(Lu4/g;)V", "textFieldValue", "Lc6/i0;", "offsetMapping", "Lx5/s3;", "textLayoutResult", "Lv4/k3;", "textFieldToRootTransform", "innerTextFieldBounds", "decorationBoxBounds", "h", "(Lc6/t0;Lc6/i0;Lx5/s3;Lz30/l;Lu4/g;Lu4/g;)V", "k", "Lf70/b2;", "Lf70/b2;", "job", "Lm3/p1;", "currentRequest", "Li70/a0;", "Li70/a0;", "backingStylusHandwritingTrigger", "q", "()Li70/a0;", "stylusHandwritingTrigger", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c extends k1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private b2 job;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private p1 currentRequest;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private i70.a0<l30.j0> backingStylusHandwritingTrigger;

    /* JADX INFO: compiled from: LegacyPlatformTextInputServiceAdapter.android.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2", f = "LegacyPlatformTextInputServiceAdapter.android.kt", l = {R.styleable.AppCompatTheme_windowMinWidthMinor}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/r2;", "", "<anonymous>", "(Landroidx/compose/ui/platform/r2;)Ljava/lang/Void;"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<r2, Continuation<?>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f49017a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f49018b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.l<p1, l30.j0> f49019c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ c f49020d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ k1.a f49021e;

        /* JADX INFO: renamed from: m3.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LegacyPlatformTextInputServiceAdapter.android.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1", f = "LegacyPlatformTextInputServiceAdapter.android.kt", l = {149}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "", "<anonymous>", "(Lf70/o0;)Ljava/lang/Void;"}, k = 3, mv = {2, 0, 0})
        static final class C0720a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<?>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f49022a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f49023b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ r2 f49024c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ z30.l<p1, l30.j0> f49025d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ c f49026e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ k1.a f49027f;

            /* JADX INFO: renamed from: m3.c$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: LegacyPlatformTextInputServiceAdapter.android.kt */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1", f = "LegacyPlatformTextInputServiceAdapter.android.kt", l = {140, 141}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
            static final class C0721a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f49028a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ c f49029b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ c1 f49030c;

                /* JADX INFO: renamed from: m3.c$a$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: LegacyPlatformTextInputServiceAdapter.android.kt */
                @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
                static final class C0722a<T> implements i70.h {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final /* synthetic */ c1 f49031a;

                    C0722a(c1 c1Var) {
                        this.f49031a = c1Var;
                    }

                    @Override // i70.h
                    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                    public final Object emit(l30.j0 j0Var, Continuation<? super l30.j0> continuation) {
                        this.f49031a.a();
                        return l30.j0.f45804a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0721a(c cVar, c1 c1Var, Continuation<? super C0721a> continuation) {
                    super(2, continuation);
                    this.f49029b = cVar;
                    this.f49030c = c1Var;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final l30.j0 l(long j11) {
                    return l30.j0.f45804a;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                    return new C0721a(this.f49029b, this.f49030c, continuation);
                }

                @Override // z30.p
                public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
                    return ((C0721a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
                }

                /* JADX WARN: Code restructure failed: missing block: B:16:0x0044, code lost:
                
                    if (r5.collect(r1, r4) == r0) goto L17;
                 */
                @Override // kotlin.coroutines.jvm.internal.a
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                    /*
                        r4 = this;
                        java.lang.Object r0 = q30.b.f()
                        int r1 = r4.f49028a
                        r2 = 2
                        r3 = 1
                        if (r1 == 0) goto L1e
                        if (r1 == r3) goto L1a
                        if (r1 == r2) goto L16
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r0)
                        throw r5
                    L16:
                        l30.v.b(r5)
                        goto L47
                    L1a:
                        l30.v.b(r5)
                        goto L2f
                    L1e:
                        l30.v.b(r5)
                        m3.b r5 = new m3.b
                        r5.<init>()
                        r4.f49028a = r3
                        java.lang.Object r5 = kotlin.C3791a2.b(r5, r4)
                        if (r5 != r0) goto L2f
                        goto L46
                    L2f:
                        m3.c r5 = r4.f49029b
                        i70.a0 r5 = m3.c.n(r5)
                        if (r5 == 0) goto L4d
                        m3.c$a$a$a$a r1 = new m3.c$a$a$a$a
                        m3.c1 r3 = r4.f49030c
                        r1.<init>(r3)
                        r4.f49028a = r2
                        java.lang.Object r5 = r5.collect(r1, r4)
                        if (r5 != r0) goto L47
                    L46:
                        return r0
                    L47:
                        kotlin.KotlinNothingValueException r5 = new kotlin.KotlinNothingValueException
                        r5.<init>()
                        throw r5
                    L4d:
                        l30.j0 r5 = l30.j0.f45804a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: m3.c.a.C0720a.C0721a.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }

            /* JADX INFO: renamed from: m3.c$a$a$b */
            /* JADX INFO: compiled from: LegacyPlatformTextInputServiceAdapter.android.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final /* synthetic */ class b extends kotlin.jvm.internal.p implements z30.l<k3, l30.j0> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ k1.a f49032b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(k1.a aVar) {
                    super(1, s.a.class, "localToScreen", "startInput$localToScreen(Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode;[F)V", 0);
                    this.f49032b = aVar;
                }

                @Override // z30.l
                public /* bridge */ /* synthetic */ l30.j0 invoke(k3 k3Var) {
                    m(k3Var.getValues());
                    return l30.j0.f45804a;
                }

                public final void m(float[] fArr) {
                    c.t(this.f49032b, fArr);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0720a(r2 r2Var, z30.l<? super p1, l30.j0> lVar, c cVar, k1.a aVar, Continuation<? super C0720a> continuation) {
                super(2, continuation);
                this.f49024c = r2Var;
                this.f49025d = lVar;
                this.f49026e = cVar;
                this.f49027f = aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                C0720a c0720a = new C0720a(this.f49024c, this.f49025d, this.f49026e, this.f49027f, continuation);
                c0720a.f49023b = obj;
                return c0720a;
            }

            @Override // z30.p
            public final Object invoke(f70.o0 o0Var, Continuation<?> continuation) {
                return ((C0720a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f49022a;
                try {
                    if (i11 == 0) {
                        l30.v.b(obj);
                        f70.o0 o0Var = (f70.o0) this.f49023b;
                        c1 c1VarInvoke = l1.c().invoke(this.f49024c.getView());
                        p1 p1Var = new p1(this.f49024c.getView(), new b(this.f49027f), c1VarInvoke);
                        if (k3.d.a()) {
                            f70.k.d(o0Var, null, null, new C0721a(this.f49026e, c1VarInvoke, null), 3, null);
                        }
                        z30.l<p1, l30.j0> lVar = this.f49025d;
                        if (lVar != null) {
                            lVar.invoke(p1Var);
                        }
                        this.f49026e.currentRequest = p1Var;
                        r2 r2Var = this.f49024c;
                        this.f49022a = 1;
                        if (r2Var.a(p1Var, this) == objF) {
                            return objF;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        l30.v.b(obj);
                    }
                    throw new KotlinNothingValueException();
                } catch (Throwable th2) {
                    this.f49026e.currentRequest = null;
                    throw th2;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(z30.l<? super p1, l30.j0> lVar, c cVar, k1.a aVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f49019c = lVar;
            this.f49020d = cVar;
            this.f49021e = aVar;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r2 r2Var, Continuation<?> continuation) {
            return ((a) create(r2Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f49019c, this.f49020d, this.f49021e, continuation);
            aVar.f49018b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f49017a;
            if (i11 == 0) {
                l30.v.b(obj);
                C0720a c0720a = new C0720a((r2) this.f49018b, this.f49019c, this.f49020d, this.f49021e, null);
                this.f49017a = 1;
                if (f70.p0.f(c0720a, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final i70.a0<l30.j0> q() {
        i70.a0<l30.j0> a0Var = this.backingStylusHandwritingTrigger;
        if (a0Var != null) {
            return a0Var;
        }
        if (!k3.d.a()) {
            return null;
        }
        i70.a0<l30.j0> a0VarB = i70.h0.b(1, 0, h70.a.DROP_LATEST, 2, null);
        this.backingStylusHandwritingTrigger = a0VarB;
        return a0VarB;
    }

    private final void r(z30.l<? super p1, l30.j0> initializeRequest) {
        k1.a textInputModifierNode = getTextInputModifierNode();
        if (textInputModifierNode == null) {
            return;
        }
        this.job = textInputModifierNode.V0(new a(initializeRequest, this, textInputModifierNode, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s(TextFieldValue textFieldValue, c cVar, ImeOptions imeOptions, z30.l lVar, z30.l lVar2, p1 p1Var) {
        p1Var.q(textFieldValue, cVar.getTextInputModifierNode(), imeOptions, lVar, lVar2);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(k1.a aVar, float[] fArr) {
        InterfaceC2371a0 interfaceC2371a0K0 = aVar.K0();
        if (interfaceC2371a0K0 != null) {
            if (!interfaceC2371a0K0.d()) {
                interfaceC2371a0K0 = null;
            }
            if (interfaceC2371a0K0 == null) {
                return;
            }
            interfaceC2371a0K0.h0(fArr);
        }
    }

    @Override // c6.m0
    public void a() {
        r(null);
    }

    @Override // c6.m0
    public void b(u4.g rect) {
        p1 p1Var = this.currentRequest;
        if (p1Var != null) {
            p1Var.m(rect);
        }
    }

    @Override // c6.m0
    public void c(final TextFieldValue value, final ImeOptions imeOptions, final z30.l<? super List<? extends c6.j>, l30.j0> onEditCommand, final z30.l<? super c6.t, l30.j0> onImeActionPerformed) {
        r(new z30.l() { // from class: m3.a
            @Override // z30.l
            public final Object invoke(Object obj) {
                return c.s(value, this, imeOptions, onEditCommand, onImeActionPerformed, (p1) obj);
            }
        });
    }

    @Override // c6.m0
    public void d() {
        b2 b2Var = this.job;
        if (b2Var != null) {
            b2.a.a(b2Var, null, 1, null);
        }
        this.job = null;
        i70.a0<l30.j0> a0VarQ = q();
        if (a0VarQ != null) {
            a0VarQ.h();
        }
    }

    @Override // c6.m0
    public void f(TextFieldValue oldValue, TextFieldValue newValue) {
        p1 p1Var = this.currentRequest;
        if (p1Var != null) {
            p1Var.r(oldValue, newValue);
        }
    }

    @Override // c6.m0
    public void h(TextFieldValue textFieldValue, c6.i0 offsetMapping, TextLayoutResult textLayoutResult, z30.l<? super k3, l30.j0> textFieldToRootTransform, u4.g innerTextFieldBounds, u4.g decorationBoxBounds) {
        p1 p1Var = this.currentRequest;
        if (p1Var != null) {
            p1Var.s(textFieldValue, offsetMapping, textLayoutResult, innerTextFieldBounds, decorationBoxBounds);
        }
    }

    @Override // m3.k1
    public void k() {
        i70.a0<l30.j0> a0VarQ = q();
        if (a0VarQ != null) {
            a0VarQ.a(l30.j0.f45804a);
        }
    }
}
