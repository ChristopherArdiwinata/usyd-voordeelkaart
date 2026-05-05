package n2;

import android.view.KeyEvent;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.adyen.threeds2.R;
import f70.b2;
import kotlin.C2517a3;
import kotlin.InterfaceC2626z1;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import n2.m0;

/* JADX INFO: compiled from: Clickable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0001;B\u007f\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0010\u001a\u00020\n\u0012\u0006\u0010\u0011\u001a\u00020\n\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ}\u0010\u001c\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u001f\u001a\u00020\u0004*\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!H\u0014¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!H\u0014¢\u0006\u0004\b%\u0010$J\u000f\u0010&\u001a\u00020\u0004H\u0014¢\u0006\u0004\b&\u0010\u0018J\u000f\u0010'\u001a\u00020\u0004H\u0016¢\u0006\u0004\b'\u0010\u0018R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u001e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010+R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001a\u00107\u001a\b\u0012\u0004\u0012\u000204038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u000208038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00106¨\u0006<"}, d2 = {"Ln2/m0;", "Ln5/h;", "Ln2/d;", "Lkotlin/Function0;", "Ll30/j0;", "onClick", "", "onLongClickLabel", "onLongClick", "onDoubleClick", "", "hapticFeedbackEnabled", "Lr2/m;", "interactionSource", "Ln2/t1;", "indicationNodeFactory", "useLocalIndication", "enabled", "onClickLabel", "Lu5/l;", "role", "<init>", "(Lz30/a;Ljava/lang/String;Lz30/a;Lz30/a;ZLr2/m;Ln2/t1;ZZLjava/lang/String;Lu5/l;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "U3", "()V", "Lh5/v0;", "s3", "()Lh5/v0;", "W3", "(Lz30/a;Ljava/lang/String;Lz30/a;Lz30/a;Lr2/m;Ln2/t1;ZZLjava/lang/String;Lu5/l;)V", "Lu5/i0;", "q3", "(Lu5/i0;)V", "Lf5/b;", "event", "G3", "(Landroid/view/KeyEvent;)Z", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21756q, "F3", "K2", "a2", "Ljava/lang/String;", "b2", "Lz30/a;", "c2", "d2", "Z", "T3", "()Z", "V3", "(Z)V", "Lf2/m0;", "Lf70/b2;", "e2", "Lf2/m0;", "longKeyPressJobs", "Ln2/m0$a;", "f2", "doubleKeyClickStates", "a", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class m0 extends n2.d implements n5.h {

    /* JADX INFO: renamed from: a2, reason: collision with root package name and from kotlin metadata */
    private String onLongClickLabel;

    /* JADX INFO: renamed from: b2, reason: collision with root package name and from kotlin metadata */
    private z30.a<l30.j0> onLongClick;

    /* JADX INFO: renamed from: c2, reason: collision with root package name and from kotlin metadata */
    private z30.a<l30.j0> onDoubleClick;

    /* JADX INFO: renamed from: d2, reason: collision with root package name and from kotlin metadata */
    private boolean hapticFeedbackEnabled;

    /* JADX INFO: renamed from: e2, reason: collision with root package name and from kotlin metadata */
    private final f2.m0<f70.b2> longKeyPressJobs;

    /* JADX INFO: renamed from: f2, reason: collision with root package name and from kotlin metadata */
    private final f2.m0<a> doubleKeyClickStates;

    /* JADX INFO: compiled from: Clickable.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\"\u0010\u000f\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u000b\u001a\u0004\b\u0006\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Ln2/m0$a;", "", "Lf70/b2;", "job", "<init>", "(Lf70/b2;)V", "a", "Lf70/b2;", "b", "()Lf70/b2;", "", "Z", "()Z", "c", "(Z)V", "doubleTapMinTimeMillisElapsed", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final f70.b2 job;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private boolean doubleTapMinTimeMillisElapsed;

        public a(f70.b2 b2Var) {
            this.job = b2Var;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getDoubleTapMinTimeMillisElapsed() {
            return this.doubleTapMinTimeMillisElapsed;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final f70.b2 getJob() {
            return this.job;
        }

        public final void c(boolean z11) {
            this.doubleTapMinTimeMillisElapsed = z11;
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements PointerInputEventHandler {

        /* JADX INFO: compiled from: Clickable.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.CombinedClickableNode$createPointerInputNodeIfNeeded$1$3", f = "Clickable.kt", l = {1047}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lp2/z1;", "Lu4/e;", "offset", "Ll30/j0;", "<anonymous>", "(Lp2/z1;Lu4/e;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.q<InterfaceC2626z1, u4.e, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f50713a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f50714b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ long f50715c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ m0 f50716d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(m0 m0Var, Continuation<? super a> continuation) {
                super(3, continuation);
                this.f50716d = m0Var;
            }

            public final Object c(InterfaceC2626z1 interfaceC2626z1, long j11, Continuation<? super l30.j0> continuation) {
                a aVar = new a(this.f50716d, continuation);
                aVar.f50714b = interfaceC2626z1;
                aVar.f50715c = j11;
                return aVar.invokeSuspend(l30.j0.f45804a);
            }

            @Override // z30.q
            public /* bridge */ /* synthetic */ Object invoke(InterfaceC2626z1 interfaceC2626z1, u4.e eVar, Continuation<? super l30.j0> continuation) {
                return c(interfaceC2626z1, eVar.getPackedValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f50713a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    InterfaceC2626z1 interfaceC2626z1 = (InterfaceC2626z1) this.f50714b;
                    long j11 = this.f50715c;
                    if (this.f50716d.getEnabled()) {
                        m0 m0Var = this.f50716d;
                        this.f50713a = 1;
                        if (m0Var.z3(interfaceC2626z1, j11, this) == objF) {
                            return objF;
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

        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 d(m0 m0Var, u4.e eVar) {
            z30.a aVar = m0Var.onDoubleClick;
            if (aVar != null) {
                aVar.invoke();
            }
            return l30.j0.f45804a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 e(m0 m0Var, u4.e eVar) {
            z30.a aVar = m0Var.onLongClick;
            if (aVar != null) {
                aVar.invoke();
            }
            if (m0Var.getHapticFeedbackEnabled()) {
                ((c5.a) n5.i.a(m0Var, androidx.compose.ui.platform.c1.l())).a(c5.b.INSTANCE.f());
            }
            return l30.j0.f45804a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 f(m0 m0Var, u4.e eVar) {
            if (m0Var.getEnabled()) {
                m0Var.y3().invoke();
            }
            return l30.j0.f45804a;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(h5.h0 h0Var, Continuation<? super l30.j0> continuation) {
            z30.l lVar;
            z30.l lVar2;
            if (!m0.this.getEnabled() || m0.this.onDoubleClick == null) {
                lVar = null;
            } else {
                final m0 m0Var = m0.this;
                lVar = new z30.l() { // from class: n2.n0
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return m0.b.d(m0Var, (u4.e) obj);
                    }
                };
            }
            if (!m0.this.getEnabled() || m0.this.onLongClick == null) {
                lVar2 = null;
            } else {
                final m0 m0Var2 = m0.this;
                lVar2 = new z30.l() { // from class: n2.o0
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return m0.b.e(m0Var2, (u4.e) obj);
                    }
                };
            }
            a aVar = new a(m0.this, null);
            final m0 m0Var3 = m0.this;
            Object objJ = C2517a3.j(h0Var, lVar, lVar2, aVar, new z30.l() { // from class: n2.p0
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return m0.b.f(m0Var3, (u4.e) obj);
                }
            }, continuation);
            return objJ == q30.b.f() ? objJ : l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.CombinedClickableNode$onClickKeyDownEvent$1", f = "Clickable.kt", l = {1138}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f50717a;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return m0.this.new c(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f50717a;
            if (i11 == 0) {
                l30.v.b(obj);
                long jC = ((androidx.compose.ui.platform.h3) n5.i.a(m0.this, androidx.compose.ui.platform.c1.u())).c();
                this.f50717a = 1;
                if (f70.y0.b(jC, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            z30.a aVar = m0.this.onLongClick;
            if (aVar != null) {
                aVar.invoke();
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.CombinedClickableNode$onClickKeyUpEvent$2", f = "Clickable.kt", l = {1194, 1198}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f50719a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f50720b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f50721c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f50723e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(long j11, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f50723e = j11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return m0.this.new d(this.f50723e, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0060, code lost:
        
            if (f70.y0.b(r4 - r6, r10) == r0) goto L18;
         */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r10.f50721c
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                l30.v.b(r11)
                goto L63
            L12:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L1a:
                long r4 = r10.f50720b
                long r6 = r10.f50719a
                l30.v.b(r11)
                goto L46
            L22:
                l30.v.b(r11)
                n2.m0 r11 = n2.m0.this
                z3.l3 r1 = androidx.compose.ui.platform.c1.u()
                java.lang.Object r11 = n5.i.a(r11, r1)
                androidx.compose.ui.platform.h3 r11 = (androidx.compose.ui.platform.h3) r11
                long r6 = r11.b()
                long r4 = r11.a()
                r10.f50719a = r6
                r10.f50720b = r4
                r10.f50721c = r3
                java.lang.Object r11 = f70.y0.b(r6, r10)
                if (r11 != r0) goto L46
                goto L62
            L46:
                n2.m0 r11 = n2.m0.this
                f2.m0 r11 = n2.m0.P3(r11)
                long r8 = r10.f50723e
                java.lang.Object r11 = r11.b(r8)
                n2.m0$a r11 = (n2.m0.a) r11
                if (r11 == 0) goto L59
                r11.c(r3)
            L59:
                long r4 = r4 - r6
                r10.f50721c = r2
                java.lang.Object r11 = f70.y0.b(r4, r10)
                if (r11 != r0) goto L63
            L62:
                return r0
            L63:
                n2.m0 r11 = n2.m0.this
                z30.a r11 = r11.y3()
                r11.invoke()
                l30.j0 r11 = l30.j0.f45804a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: n2.m0.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public /* synthetic */ m0(z30.a aVar, String str, z30.a aVar2, z30.a aVar3, boolean z11, r2.m mVar, t1 t1Var, boolean z12, boolean z13, String str2, u5.l lVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, str, aVar2, aVar3, z11, mVar, t1Var, z12, z13, str2, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean S3(m0 m0Var) {
        z30.a<l30.j0> aVar = m0Var.onLongClick;
        if (aVar == null) {
            return true;
        }
        aVar.invoke();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void U3() {
        /*
            r24 = this;
            r0 = r24
            f2.m0<f70.b2> r1 = r0.longKeyPressJobs
            java.lang.Object[] r2 = r1.values
            long[] r3 = r1.metadata
            int r4 = r3.length
            int r4 = r4 + (-2)
            r9 = 7
            r10 = 0
            r13 = 1
            r14 = 8
            r15 = 0
            if (r4 < 0) goto L4d
            r5 = r15
            r16 = 128(0x80, double:6.3E-322)
            r18 = 255(0xff, double:1.26E-321)
        L18:
            r7 = r3[r5]
            r20 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r11 = ~r7
            long r11 = r11 << r9
            long r11 = r11 & r7
            long r11 = r11 & r20
            int r6 = (r11 > r20 ? 1 : (r11 == r20 ? 0 : -1))
            if (r6 == 0) goto L48
            int r6 = r5 - r4
            int r6 = ~r6
            int r6 = r6 >>> 31
            int r6 = 8 - r6
            r11 = r15
        L30:
            if (r11 >= r6) goto L46
            long r22 = r7 & r18
            int r12 = (r22 > r16 ? 1 : (r22 == r16 ? 0 : -1))
            if (r12 >= 0) goto L42
            int r12 = r5 << 3
            int r12 = r12 + r11
            r12 = r2[r12]
            f70.b2 r12 = (f70.b2) r12
            f70.b2.a.a(r12, r10, r13, r10)
        L42:
            long r7 = r7 >> r14
            int r11 = r11 + 1
            goto L30
        L46:
            if (r6 != r14) goto L56
        L48:
            if (r5 == r4) goto L56
            int r5 = r5 + 1
            goto L18
        L4d:
            r16 = 128(0x80, double:6.3E-322)
            r18 = 255(0xff, double:1.26E-321)
            r20 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
        L56:
            r1.g()
            f2.m0<n2.m0$a> r1 = r0.doubleKeyClickStates
            java.lang.Object[] r2 = r1.values
            long[] r3 = r1.metadata
            int r4 = r3.length
            int r4 = r4 + (-2)
            if (r4 < 0) goto L99
            r5 = r15
        L65:
            r6 = r3[r5]
            long r11 = ~r6
            long r11 = r11 << r9
            long r11 = r11 & r6
            long r11 = r11 & r20
            int r8 = (r11 > r20 ? 1 : (r11 == r20 ? 0 : -1))
            if (r8 == 0) goto L94
            int r8 = r5 - r4
            int r8 = ~r8
            int r8 = r8 >>> 31
            int r8 = 8 - r8
            r11 = r15
        L78:
            if (r11 >= r8) goto L92
            long r22 = r6 & r18
            int r12 = (r22 > r16 ? 1 : (r22 == r16 ? 0 : -1))
            if (r12 >= 0) goto L8e
            int r12 = r5 << 3
            int r12 = r12 + r11
            r12 = r2[r12]
            n2.m0$a r12 = (n2.m0.a) r12
            f70.b2 r12 = r12.getJob()
            f70.b2.a.a(r12, r10, r13, r10)
        L8e:
            long r6 = r6 >> r14
            int r11 = r11 + 1
            goto L78
        L92:
            if (r8 != r14) goto L99
        L94:
            if (r5 == r4) goto L99
            int r5 = r5 + 1
            goto L65
        L99:
            r1.g()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: n2.m0.U3():void");
    }

    @Override // n2.d
    protected void F3() {
        U3();
    }

    @Override // n2.d
    protected boolean G3(KeyEvent event) {
        boolean z11;
        long jA = f5.d.a(event);
        if (this.onLongClick == null || this.longKeyPressJobs.b(jA) != null) {
            z11 = false;
        } else {
            this.longKeyPressJobs.q(jA, f70.k.d(y2(), null, null, new c(null), 3, null));
            z11 = true;
        }
        a aVarB = this.doubleKeyClickStates.b(jA);
        if (aVarB != null) {
            if (aVarB.getJob().e()) {
                b2.a.a(aVarB.getJob(), null, 1, null);
                if (!aVarB.getDoubleTapMinTimeMillisElapsed()) {
                    y3().invoke();
                    this.doubleKeyClickStates.n(jA);
                    return z11;
                }
            } else {
                this.doubleKeyClickStates.n(jA);
            }
        }
        return z11;
    }

    @Override // n2.d
    protected boolean H3(KeyEvent event) {
        z30.a<l30.j0> aVar;
        long jA = f5.d.a(event);
        boolean z11 = false;
        if (this.longKeyPressJobs.b(jA) != null) {
            f70.b2 b2VarB = this.longKeyPressJobs.b(jA);
            if (b2VarB != null) {
                if (b2VarB.e()) {
                    b2.a.a(b2VarB, null, 1, null);
                } else {
                    z11 = true;
                }
            }
            this.longKeyPressJobs.n(jA);
        }
        if (this.onDoubleClick != null) {
            if (this.doubleKeyClickStates.b(jA) != null) {
                if (!z11 && (aVar = this.onDoubleClick) != null) {
                    aVar.invoke();
                }
                this.doubleKeyClickStates.n(jA);
            } else if (!z11) {
                this.doubleKeyClickStates.q(jA, new a(f70.k.d(y2(), null, null, new d(jA, null), 3, null)));
            }
        } else if (!z11) {
            y3().invoke();
        }
        return true;
    }

    @Override // o4.m.c
    public void K2() {
        super.K2();
        U3();
    }

    /* JADX INFO: renamed from: T3, reason: from getter */
    public final boolean getHapticFeedbackEnabled() {
        return this.hapticFeedbackEnabled;
    }

    public final void V3(boolean z11) {
        this.hapticFeedbackEnabled = z11;
    }

    public final void W3(z30.a<l30.j0> onClick, String onLongClickLabel, z30.a<l30.j0> onLongClick, z30.a<l30.j0> onDoubleClick, r2.m interactionSource, t1 indicationNodeFactory, boolean useLocalIndication, boolean enabled, String onClickLabel, u5.l role) {
        boolean z11;
        if (!kotlin.jvm.internal.s.e(this.onLongClickLabel, onLongClickLabel)) {
            this.onLongClickLabel = onLongClickLabel;
            n5.b2.b(this);
        }
        if ((this.onLongClick == null) != (onLongClick == null)) {
            u3();
            n5.b2.b(this);
            z11 = true;
        } else {
            z11 = false;
        }
        this.onLongClick = onLongClick;
        if ((this.onDoubleClick == null) != (onDoubleClick == null)) {
            z11 = true;
        }
        this.onDoubleClick = onDoubleClick;
        boolean z12 = getEnabled() == enabled ? z11 : true;
        N3(interactionSource, indicationNodeFactory, useLocalIndication, enabled, onClickLabel, role, onClick);
        if (z12) {
            L3();
        }
    }

    @Override // n2.d
    public void q3(u5.i0 i0Var) {
        if (this.onLongClick != null) {
            u5.g0.C(i0Var, this.onLongClickLabel, new z30.a() { // from class: n2.l0
                @Override // z30.a
                public final Object invoke() {
                    return Boolean.valueOf(m0.S3(this.f50696a));
                }
            });
        }
    }

    @Override // n2.d
    public h5.v0 s3() {
        return h5.t0.a(new b());
    }

    private m0(z30.a<l30.j0> aVar, String str, z30.a<l30.j0> aVar2, z30.a<l30.j0> aVar3, boolean z11, r2.m mVar, t1 t1Var, boolean z12, boolean z13, String str2, u5.l lVar) {
        super(mVar, t1Var, z12, z13, str2, lVar, aVar, null);
        this.onLongClickLabel = str;
        this.onLongClick = aVar2;
        this.onDoubleClick = aVar3;
        this.hapticFeedbackEnabled = z11;
        this.longKeyPressJobs = f2.x.a();
        this.doubleKeyClickStates = f2.x.a();
    }
}
