package w3;

import android.view.KeyEvent;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import h5.PointerInputChange;
import kotlin.C2517a3;
import kotlin.C2560j1;
import kotlin.C3804c0;
import kotlin.C3812d1;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3304fd;
import kotlin.InterfaceC3805c1;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import n5.g;
import o4.m;
import w3.m0;

/* JADX INFO: compiled from: BasicTooltip.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001au\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001aM\u0010\u0013\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u00112\u0006\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\b\u001a\u00020\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a[\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u00112\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a#\u0010\u001a\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a3\u0010\u001e\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001aA\u0010 \u001a\u00020\u0007*\u00020\u00072\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\n2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u0011H\u0002¢\u0006\u0004\b \u0010!\u001a\u0015\u0010#\u001a\b\u0012\u0004\u0012\u00020\n0\"H\u0003¢\u0006\u0004\b#\u0010$¨\u0006%"}, d2 = {"Landroidx/compose/ui/window/u;", "positionProvider", "Lkotlin/Function0;", "Ll30/j0;", "tooltip", "Lv3/fd;", "state", "Lo4/m;", "modifier", "onDismissRequest", "", "focusable", "enableUserInput", "hasAction", "content", "i", "(Landroidx/compose/ui/window/u;Lz30/p;Lv3/fd;Lo4/m;Lz30/a;ZZZLz30/p;Lz3/q;II)V", "Lz3/i2;", "forceKeyboardFocusable", "o", "(ZLv3/fd;Lz3/i2;ZLo4/m;Lz30/p;Lz3/q;II)V", "Lf70/o0;", "scope", "l", "(Landroidx/compose/ui/window/u;Lv3/fd;Lz30/a;Lf70/o0;ZLz3/i2;Lz30/p;Lz3/q;I)V", "enabled", "t", "(Lo4/m;ZLv3/fd;)Lo4/m;", "", "label", "q", "(Lo4/m;Ljava/lang/String;ZLv3/fd;Lf70/o0;)Lo4/m;", "u", "(Lo4/m;ZLv3/fd;Lf70/o0;ZLz3/i2;)Lo4/m;", "Lz3/t5;", "w", "(Lz3/q;I)Lz3/t5;", "material3"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m0 {

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"w3/m0$a", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements InterfaceC3805c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3304fd f82604a;

        public a(InterfaceC3304fd interfaceC3304fd) {
            this.f82604a = interfaceC3304fd;
        }

        @Override // kotlin.InterfaceC3805c1
        public void d() {
            this.f82604a.b();
        }
    }

    /* JADX INFO: compiled from: BasicTooltip.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material3.internal.BasicTooltipKt$TooltipPopup$1$1$1", f = "BasicTooltip.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f82605a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3304fd f82606b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(InterfaceC3304fd interfaceC3304fd, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f82606b = interfaceC3304fd;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f82606b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f82605a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            this.f82606b.dismiss();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: BasicTooltip.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c implements z30.p<InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f82607a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.p<InterfaceC3901q, Integer, l30.j0> f82608b;

        /* JADX WARN: Multi-variable type inference failed */
        c(String str, z30.p<? super InterfaceC3901q, ? super Integer, l30.j0> pVar) {
            this.f82607a = str;
            this.f82608b = pVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 c(String str, u5.i0 i0Var) {
            u5.g0.k0(i0Var, u5.i.INSTANCE.a());
            u5.g0.l0(i0Var, str);
            return l30.j0.f45804a;
        }

        public final void b(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(-1287705660, i11, -1, "androidx.compose.material3.internal.TooltipPopup.<anonymous> (BasicTooltip.kt:186)");
            }
            m.Companion companion = o4.m.INSTANCE;
            boolean zX = interfaceC3901q.X(this.f82607a);
            final String str = this.f82607a;
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: w3.n0
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return m0.c.c(str, (u5.i0) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            o4.m mVarD = u5.w.d(companion, false, (z30.l) objE, 1, null);
            z30.p<InterfaceC3901q, Integer, l30.j0> pVar = this.f82608b;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(o4.e.INSTANCE.o(), false);
            int iA = C3873m.a(interfaceC3901q, 0);
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarD);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            z30.p<n5.g, Integer, l30.j0> pVarC = companion2.c();
            if (interfaceC3901qC.getInserting() || !kotlin.jvm.internal.s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                interfaceC3901qC.w(Integer.valueOf(iA));
                interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
            }
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.y yVar = t2.y.f70889a;
            pVar.invoke(interfaceC3901q, 0);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            b(interfaceC3901q, num.intValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: BasicTooltip.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material3.internal.BasicTooltipKt$anchorSemantics$1$1$1", f = "BasicTooltip.kt", l = {282}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f82609a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3304fd f82610b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(InterfaceC3304fd interfaceC3304fd, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f82610b = interfaceC3304fd;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new d(this.f82610b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f82609a;
            if (i11 == 0) {
                l30.v.b(obj);
                InterfaceC3304fd interfaceC3304fd = this.f82610b;
                this.f82609a = 1;
                if (InterfaceC3304fd.c(interfaceC3304fd, null, this, 1, null) == objF) {
                    return objF;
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

    /* JADX INFO: compiled from: BasicTooltip.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3304fd f82611a;

        /* JADX INFO: compiled from: BasicTooltip.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$1$1", f = "BasicTooltip.kt", l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_RE_CONSENT_EXPIRED}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f82612a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f82613b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ h5.h0 f82614c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ InterfaceC3304fd f82615d;

            /* JADX INFO: renamed from: w3.m0$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: BasicTooltip.kt */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$1$1$1", f = "BasicTooltip.kt", l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED, 216, 238}, m = "invokeSuspend")
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh5/c;", "Ll30/j0;", "<anonymous>", "(Lh5/c;)V"}, k = 3, mv = {2, 0, 0})
            static final class C1229a extends kotlin.coroutines.jvm.internal.k implements z30.p<h5.c, Continuation<? super l30.j0>, Object> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                Object f82616b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                Object f82617c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                long f82618d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                int f82619e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                private /* synthetic */ Object f82620f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                final /* synthetic */ f70.o0 f82621g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                final /* synthetic */ InterfaceC3304fd f82622h;

                /* JADX INFO: renamed from: w3.m0$e$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: BasicTooltip.kt */
                @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$1$1$1$1", f = "BasicTooltip.kt", l = {217}, m = "invokeSuspend")
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh5/c;", "Lh5/z;", "<anonymous>", "(Lh5/c;)Lh5/z;"}, k = 3, mv = {2, 0, 0})
                static final class C1230a extends kotlin.coroutines.jvm.internal.k implements z30.p<h5.c, Continuation<? super PointerInputChange>, Object> {

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    int f82623b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    private /* synthetic */ Object f82624c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    final /* synthetic */ h5.p f82625d;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C1230a(h5.p pVar, Continuation<? super C1230a> continuation) {
                        super(2, continuation);
                        this.f82625d = pVar;
                    }

                    @Override // z30.p
                    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                    public final Object invoke(h5.c cVar, Continuation<? super PointerInputChange> continuation) {
                        return ((C1230a) create(cVar, continuation)).invokeSuspend(l30.j0.f45804a);
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                        C1230a c1230a = new C1230a(this.f82625d, continuation);
                        c1230a.f82624c = obj;
                        return c1230a;
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        Object objF = q30.b.f();
                        int i11 = this.f82623b;
                        if (i11 != 0) {
                            if (i11 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            l30.v.b(obj);
                            return obj;
                        }
                        l30.v.b(obj);
                        h5.c cVar = (h5.c) this.f82624c;
                        h5.p pVar = this.f82625d;
                        this.f82623b = 1;
                        Object objS = C2517a3.s(cVar, pVar, this);
                        return objS == objF ? objF : objS;
                    }
                }

                /* JADX INFO: renamed from: w3.m0$e$a$a$b */
                /* JADX INFO: compiled from: BasicTooltip.kt */
                @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$1$1$1$3", f = "BasicTooltip.kt", l = {224, 227, 227}, m = "invokeSuspend")
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
                static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    Object f82626a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    int f82627b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    final /* synthetic */ i70.b0<Boolean> f82628c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    final /* synthetic */ InterfaceC3304fd f82629d;

                    /* JADX INFO: renamed from: w3.m0$e$a$a$b$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: BasicTooltip.kt */
                    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$1$1$1$3$1", f = "BasicTooltip.kt", l = {}, m = "invokeSuspend")
                    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "isLongPressed", "Ll30/j0;", "<anonymous>", "(Z)V"}, k = 3, mv = {2, 0, 0})
                    static final class C1231a extends kotlin.coroutines.jvm.internal.m implements z30.p<Boolean, Continuation<? super l30.j0>, Object> {

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        int f82630a;

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        /* synthetic */ boolean f82631b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        final /* synthetic */ InterfaceC3304fd f82632c;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        C1231a(InterfaceC3304fd interfaceC3304fd, Continuation<? super C1231a> continuation) {
                            super(2, continuation);
                            this.f82632c = interfaceC3304fd;
                        }

                        @Override // kotlin.coroutines.jvm.internal.a
                        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                            C1231a c1231a = new C1231a(this.f82632c, continuation);
                            c1231a.f82631b = ((Boolean) obj).booleanValue();
                            return c1231a;
                        }

                        @Override // z30.p
                        public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super l30.j0> continuation) {
                            return invoke(bool.booleanValue(), continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.a
                        public final Object invokeSuspend(Object obj) {
                            q30.b.f();
                            if (this.f82630a != 0) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            l30.v.b(obj);
                            if (!this.f82631b) {
                                this.f82632c.dismiss();
                            }
                            return l30.j0.f45804a;
                        }

                        public final Object invoke(boolean z11, Continuation<? super l30.j0> continuation) {
                            return ((C1231a) create(Boolean.valueOf(z11), continuation)).invokeSuspend(l30.j0.f45804a);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    b(i70.b0<Boolean> b0Var, InterfaceC3304fd interfaceC3304fd, Continuation<? super b> continuation) {
                        super(2, continuation);
                        this.f82628c = b0Var;
                        this.f82629d = interfaceC3304fd;
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                        return new b(this.f82628c, this.f82629d, continuation);
                    }

                    @Override // z30.p
                    public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
                        return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:22:0x005c, code lost:
                    
                        if (i70.i.j(r7, r1, r6) == r0) goto L30;
                     */
                    @Override // kotlin.coroutines.jvm.internal.a
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
                        /*
                            r6 = this;
                            java.lang.Object r0 = q30.b.f()
                            int r1 = r6.f82627b
                            r2 = 0
                            r3 = 3
                            r4 = 2
                            r5 = 1
                            if (r1 == 0) goto L2c
                            if (r1 == r5) goto L26
                            if (r1 == r4) goto L22
                            if (r1 == r3) goto L1a
                            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                            r7.<init>(r0)
                            throw r7
                        L1a:
                            java.lang.Object r0 = r6.f82626a
                            java.lang.Throwable r0 = (java.lang.Throwable) r0
                            l30.v.b(r7)
                            goto L7f
                        L22:
                            l30.v.b(r7)
                            goto L5f
                        L26:
                            l30.v.b(r7)     // Catch: java.lang.Throwable -> L2a
                            goto L45
                        L2a:
                            r7 = move-exception
                            goto L62
                        L2c:
                            l30.v.b(r7)
                            i70.b0<java.lang.Boolean> r7 = r6.f82628c     // Catch: java.lang.Throwable -> L2a
                            java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.b.a(r5)     // Catch: java.lang.Throwable -> L2a
                            r7.a(r1)     // Catch: java.lang.Throwable -> L2a
                            v3.fd r7 = r6.f82629d     // Catch: java.lang.Throwable -> L2a
                            n2.b2 r1 = n2.b2.PreventUserInput     // Catch: java.lang.Throwable -> L2a
                            r6.f82627b = r5     // Catch: java.lang.Throwable -> L2a
                            java.lang.Object r7 = r7.d(r1, r6)     // Catch: java.lang.Throwable -> L2a
                            if (r7 != r0) goto L45
                            goto L7d
                        L45:
                            v3.fd r7 = r6.f82629d
                            boolean r7 = r7.isVisible()
                            if (r7 == 0) goto L5f
                            i70.b0<java.lang.Boolean> r7 = r6.f82628c
                            w3.m0$e$a$a$b$a r1 = new w3.m0$e$a$a$b$a
                            v3.fd r3 = r6.f82629d
                            r1.<init>(r3, r2)
                            r6.f82627b = r4
                            java.lang.Object r7 = i70.i.j(r7, r1, r6)
                            if (r7 != r0) goto L5f
                            goto L7d
                        L5f:
                            l30.j0 r7 = l30.j0.f45804a
                            return r7
                        L62:
                            v3.fd r1 = r6.f82629d
                            boolean r1 = r1.isVisible()
                            if (r1 == 0) goto L80
                            i70.b0<java.lang.Boolean> r1 = r6.f82628c
                            w3.m0$e$a$a$b$a r4 = new w3.m0$e$a$a$b$a
                            v3.fd r5 = r6.f82629d
                            r4.<init>(r5, r2)
                            r6.f82626a = r7
                            r6.f82627b = r3
                            java.lang.Object r1 = i70.i.j(r1, r4, r6)
                            if (r1 != r0) goto L7e
                        L7d:
                            return r0
                        L7e:
                            r0 = r7
                        L7f:
                            r7 = r0
                        L80:
                            throw r7
                        */
                        throw new UnsupportedOperationException("Method not decompiled: w3.m0.e.a.C1229a.b.invokeSuspend(java.lang.Object):java.lang.Object");
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C1229a(f70.o0 o0Var, InterfaceC3304fd interfaceC3304fd, Continuation<? super C1229a> continuation) {
                    super(2, continuation);
                    this.f82621g = o0Var;
                    this.f82622h = interfaceC3304fd;
                }

                @Override // z30.p
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public final Object invoke(h5.c cVar, Continuation<? super l30.j0> continuation) {
                    return ((C1229a) create(cVar, continuation)).invokeSuspend(l30.j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                    C1229a c1229a = new C1229a(this.f82621g, this.f82622h, continuation);
                    c1229a.f82620f = obj;
                    return c1229a;
                }

                /* JADX WARN: Code restructure failed: missing block: B:35:0x00e0, code lost:
                
                    if (r0 == r6) goto L36;
                 */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v0 */
                /* JADX WARN: Type inference failed for: r1v1, types: [i70.a0] */
                /* JADX WARN: Type inference failed for: r1v7 */
                @Override // kotlin.coroutines.jvm.internal.a
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r18) throws java.lang.Throwable {
                    /*
                        Method dump skipped, instruction units count: 246
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: w3.m0.e.a.C1229a.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(h5.h0 h0Var, InterfaceC3304fd interfaceC3304fd, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f82614c = h0Var;
                this.f82615d = interfaceC3304fd;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f82614c, this.f82615d, continuation);
                aVar.f82613b = obj;
                return aVar;
            }

            @Override // z30.p
            public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f82612a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    f70.o0 o0Var = (f70.o0) this.f82613b;
                    h5.h0 h0Var = this.f82614c;
                    C1229a c1229a = new C1229a(o0Var, this.f82615d, null);
                    this.f82612a = 1;
                    if (C2560j1.d(h0Var, c1229a, this) == objF) {
                        return objF;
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

        e(InterfaceC3304fd interfaceC3304fd) {
            this.f82611a = interfaceC3304fd;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(h5.h0 h0Var, Continuation<? super l30.j0> continuation) {
            Object objF = f70.p0.f(new a(h0Var, this.f82611a, null), continuation);
            return objF == q30.b.f() ? objF : l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: BasicTooltip.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class f implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3304fd f82633a;

        /* JADX INFO: compiled from: BasicTooltip.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$2$1", f = "BasicTooltip.kt", l = {249}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f82634a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f82635b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ h5.h0 f82636c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ InterfaceC3304fd f82637d;

            /* JADX INFO: renamed from: w3.m0$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: BasicTooltip.kt */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$2$1$1", f = "BasicTooltip.kt", l = {253}, m = "invokeSuspend")
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh5/c;", "Ll30/j0;", "<anonymous>", "(Lh5/c;)V"}, k = 3, mv = {2, 0, 0})
            static final class C1232a extends kotlin.coroutines.jvm.internal.k implements z30.p<h5.c, Continuation<? super l30.j0>, Object> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                Object f82638b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                int f82639c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                private /* synthetic */ Object f82640d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ f70.o0 f82641e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                final /* synthetic */ InterfaceC3304fd f82642f;

                /* JADX INFO: renamed from: w3.m0$f$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: BasicTooltip.kt */
                @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$2$1$1$1", f = "BasicTooltip.kt", l = {258}, m = "invokeSuspend")
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
                static final class C1233a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    int f82643a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final /* synthetic */ InterfaceC3304fd f82644b;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C1233a(InterfaceC3304fd interfaceC3304fd, Continuation<? super C1233a> continuation) {
                        super(2, continuation);
                        this.f82644b = interfaceC3304fd;
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                        return new C1233a(this.f82644b, continuation);
                    }

                    @Override // z30.p
                    public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
                        return ((C1233a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        Object objF = q30.b.f();
                        int i11 = this.f82643a;
                        if (i11 == 0) {
                            l30.v.b(obj);
                            InterfaceC3304fd interfaceC3304fd = this.f82644b;
                            n2.b2 b2Var = n2.b2.UserInput;
                            this.f82643a = 1;
                            if (interfaceC3304fd.d(b2Var, this) == objF) {
                                return objF;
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

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C1232a(f70.o0 o0Var, InterfaceC3304fd interfaceC3304fd, Continuation<? super C1232a> continuation) {
                    super(2, continuation);
                    this.f82641e = o0Var;
                    this.f82642f = interfaceC3304fd;
                }

                @Override // z30.p
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public final Object invoke(h5.c cVar, Continuation<? super l30.j0> continuation) {
                    return ((C1232a) create(cVar, continuation)).invokeSuspend(l30.j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                    C1232a c1232a = new C1232a(this.f82641e, this.f82642f, continuation);
                    c1232a.f82640d = obj;
                    return c1232a;
                }

                /* JADX WARN: Removed duplicated region for block: B:11:0x0035 A[RETURN] */
                /* JADX WARN: Removed duplicated region for block: B:14:0x0053  */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0033 -> B:12:0x0036). Please report as a decompilation issue!!! */
                /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                    jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
                    	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                    	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                    	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                    */
                @Override // kotlin.coroutines.jvm.internal.a
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                    /*
                        r12 = this;
                        java.lang.Object r0 = q30.b.f()
                        int r1 = r12.f82639c
                        r2 = 1
                        if (r1 == 0) goto L1f
                        if (r1 != r2) goto L17
                        java.lang.Object r1 = r12.f82638b
                        h5.p r1 = (h5.p) r1
                        java.lang.Object r3 = r12.f82640d
                        h5.c r3 = (h5.c) r3
                        l30.v.b(r13)
                        goto L36
                    L17:
                        java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r13.<init>(r0)
                        throw r13
                    L1f:
                        l30.v.b(r13)
                        java.lang.Object r13 = r12.f82640d
                        h5.c r13 = (h5.c) r13
                        h5.p r1 = h5.p.Main
                        r3 = r13
                    L29:
                        r12.f82640d = r3
                        r12.f82638b = r1
                        r12.f82639c = r2
                        java.lang.Object r13 = r3.r0(r1, r12)
                        if (r13 != r0) goto L36
                        return r0
                    L36:
                        h5.n r13 = (h5.n) r13
                        java.util.List r4 = r13.c()
                        r5 = 0
                        java.lang.Object r4 = r4.get(r5)
                        h5.z r4 = (h5.PointerInputChange) r4
                        int r4 = r4.getType()
                        h5.m0$a r5 = h5.m0.INSTANCE
                        int r5 = r5.b()
                        boolean r4 = h5.m0.i(r4, r5)
                        if (r4 == 0) goto L29
                        int r13 = r13.getType()
                        h5.q$a r4 = h5.q.INSTANCE
                        int r5 = r4.a()
                        boolean r5 = h5.q.i(r13, r5)
                        if (r5 == 0) goto L75
                        f70.o0 r6 = r12.f82641e
                        w3.m0$f$a$a$a r9 = new w3.m0$f$a$a$a
                        v3.fd r13 = r12.f82642f
                        r4 = 0
                        r9.<init>(r13, r4)
                        r10 = 3
                        r11 = 0
                        r7 = 0
                        r8 = 0
                        f70.i.d(r6, r7, r8, r9, r10, r11)
                        goto L29
                    L75:
                        int r4 = r4.b()
                        boolean r13 = h5.q.i(r13, r4)
                        if (r13 == 0) goto L29
                        v3.fd r13 = r12.f82642f
                        r13.dismiss()
                        goto L29
                    */
                    throw new UnsupportedOperationException("Method not decompiled: w3.m0.f.a.C1232a.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(h5.h0 h0Var, InterfaceC3304fd interfaceC3304fd, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f82636c = h0Var;
                this.f82637d = interfaceC3304fd;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f82636c, this.f82637d, continuation);
                aVar.f82635b = obj;
                return aVar;
            }

            @Override // z30.p
            public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f82634a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    f70.o0 o0Var = (f70.o0) this.f82635b;
                    h5.h0 h0Var = this.f82636c;
                    C1232a c1232a = new C1232a(o0Var, this.f82637d, null);
                    this.f82634a = 1;
                    if (h0Var.f0(c1232a, this) == objF) {
                        return objF;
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

        f(InterfaceC3304fd interfaceC3304fd) {
            this.f82633a = interfaceC3304fd;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(h5.h0 h0Var, Continuation<? super l30.j0> continuation) {
            Object objF = f70.p0.f(new a(h0Var, this.f82633a, null), continuation);
            return objF == q30.b.f() ? objF : l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: BasicTooltip.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material3.internal.BasicTooltipKt$keyboardBehavior$1$1", f = "BasicTooltip.kt", l = {301}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class g extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f82645a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t4.k0 f82646b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3304fd f82647c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(t4.k0 k0Var, InterfaceC3304fd interfaceC3304fd, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f82646b = k0Var;
            this.f82647c = interfaceC3304fd;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new g(this.f82646b, this.f82647c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((g) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f82645a;
            if (i11 == 0) {
                l30.v.b(obj);
                if (this.f82646b.a()) {
                    InterfaceC3304fd interfaceC3304fd = this.f82647c;
                    n2.b2 b2Var = n2.b2.PreventUserInput;
                    this.f82645a = 1;
                    if (interfaceC3304fd.d(b2Var, this) == objF) {
                        return objF;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            if (this.f82647c.isVisible() && !this.f82646b.a()) {
                this.f82647c.dismiss();
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: BasicTooltip.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class h implements z30.l<f5.b, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3304fd f82648a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f82649b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f82650c;

        h(InterfaceC3304fd interfaceC3304fd, InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
            this.f82648a = interfaceC3304fd;
            this.f82649b = interfaceC3848i2;
            this.f82650c = z11;
        }

        public final Boolean a(KeyEvent keyEvent) {
            if (!this.f82648a.isVisible()) {
                this.f82649b.setValue(Boolean.FALSE);
            }
            if (!this.f82650c || !f5.c.e(f5.d.b(keyEvent), f5.c.INSTANCE.a()) || !f5.a.G(f5.d.a(keyEvent), f5.a.INSTANCE.A()) || !this.f82648a.isVisible()) {
                return Boolean.FALSE;
            }
            InterfaceC3848i2<Boolean> interfaceC3848i2 = this.f82649b;
            Boolean bool = Boolean.TRUE;
            interfaceC3848i2.setValue(bool);
            return bool;
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Boolean invoke(f5.b bVar) {
            return a(bVar.getNativeKeyEvent());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:183:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void i(final androidx.compose.ui.window.u r23, final z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r24, kotlin.InterfaceC3304fd r25, o4.m r26, z30.a<l30.j0> r27, boolean r28, boolean r29, boolean r30, final z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r31, kotlin.InterfaceC3901q r32, final int r33, final int r34) {
        /*
            Method dump skipped, instruction units count: 777
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w3.m0.i(androidx.compose.ui.window.u, z30.p, v3.fd, o4.m, z30.a, boolean, boolean, boolean, z30.p, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3805c1 j(InterfaceC3304fd interfaceC3304fd, C3812d1 c3812d1) {
        return new a(interfaceC3304fd);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 k(androidx.compose.ui.window.u uVar, z30.p pVar, InterfaceC3304fd interfaceC3304fd, o4.m mVar, z30.a aVar, boolean z11, boolean z12, boolean z13, z30.p pVar2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        i(uVar, pVar, interfaceC3304fd, mVar, aVar, z11, z12, z13, pVar2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    private static final void l(final androidx.compose.ui.window.u uVar, final InterfaceC3304fd interfaceC3304fd, final z30.a<l30.j0> aVar, final f70.o0 o0Var, final boolean z11, final InterfaceC3848i2<Boolean> interfaceC3848i2, final z30.p<? super InterfaceC3901q, ? super Integer, l30.j0> pVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1413720282);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.X(uVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= (i11 & 64) == 0 ? interfaceC3901qJ.X(interfaceC3304fd) : interfaceC3901qJ.G(interfaceC3304fd) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(aVar) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= interfaceC3901qJ.G(o0Var) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i12 |= interfaceC3901qJ.b(z11) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i12 |= interfaceC3901qJ.X(interfaceC3848i2) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((1572864 & i11) == 0) {
            i12 |= interfaceC3901qJ.G(pVar) ? 1048576 : 524288;
        }
        if (interfaceC3901qJ.q((599187 & i12) != 599186, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1413720282, i12, -1, "androidx.compose.material3.internal.TooltipPopup (BasicTooltip.kt:169)");
            }
            String strA = o0.f82663a.a(interfaceC3901qJ, 6);
            boolean zG = ((i12 & 896) == 256) | ((i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32 || ((i12 & 64) != 0 && interfaceC3901qJ.G(interfaceC3304fd))) | interfaceC3901qJ.G(o0Var) | ((458752 & i12) == 131072);
            Object objE = interfaceC3901qJ.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: w3.g0
                    @Override // z30.a
                    public final Object invoke() {
                        return m0.n(aVar, interfaceC3304fd, o0Var, interfaceC3848i2);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            androidx.compose.ui.window.c.a(uVar, (z30.a) objE, new androidx.compose.ui.window.v(z11, false, false, false, 14, (DefaultConstructorMarker) null), h4.m.e(-1287705660, true, new c(strA, pVar), interfaceC3901qJ, 54), interfaceC3901qJ, (i12 & 14) | 3072, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: w3.h0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return m0.m(uVar, interfaceC3304fd, aVar, o0Var, z11, interfaceC3848i2, pVar, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m(androidx.compose.ui.window.u uVar, InterfaceC3304fd interfaceC3304fd, z30.a aVar, f70.o0 o0Var, boolean z11, InterfaceC3848i2 interfaceC3848i2, z30.p pVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        l(uVar, interfaceC3304fd, aVar, o0Var, z11, interfaceC3848i2, pVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 n(z30.a aVar, InterfaceC3304fd interfaceC3304fd, f70.o0 o0Var, InterfaceC3848i2 interfaceC3848i2) {
        if (aVar != null) {
            aVar.invoke();
        } else if (interfaceC3304fd.isVisible()) {
            f70.k.d(o0Var, null, null, new b(interfaceC3304fd, null), 3, null);
            interfaceC3848i2.setValue(Boolean.FALSE);
        }
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0191  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void o(final boolean r14, final kotlin.InterfaceC3304fd r15, final kotlin.InterfaceC3848i2<java.lang.Boolean> r16, final boolean r17, o4.m r18, final z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r19, kotlin.InterfaceC3901q r20, final int r21, final int r22) {
        /*
            Method dump skipped, instruction units count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w3.m0.o(boolean, v3.fd, z3.i2, boolean, o4.m, z30.p, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p(boolean z11, InterfaceC3304fd interfaceC3304fd, InterfaceC3848i2 interfaceC3848i2, boolean z12, o4.m mVar, z30.p pVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        o(z11, interfaceC3304fd, interfaceC3848i2, z12, mVar, pVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    private static final o4.m q(o4.m mVar, final String str, boolean z11, final InterfaceC3304fd interfaceC3304fd, final f70.o0 o0Var) {
        return z11 ? q0.e(mVar, new z30.l() { // from class: w3.k0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return m0.r(str, o0Var, interfaceC3304fd, (u5.i0) obj);
            }
        }) : mVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r(String str, final f70.o0 o0Var, final InterfaceC3304fd interfaceC3304fd, u5.i0 i0Var) {
        u5.g0.C(i0Var, str, new z30.a() { // from class: w3.l0
            @Override // z30.a
            public final Object invoke() {
                return Boolean.valueOf(m0.s(o0Var, interfaceC3304fd));
            }
        });
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean s(f70.o0 o0Var, InterfaceC3304fd interfaceC3304fd) {
        f70.k.d(o0Var, null, null, new d(interfaceC3304fd, null), 3, null);
        return true;
    }

    private static final o4.m t(o4.m mVar, boolean z11, InterfaceC3304fd interfaceC3304fd) {
        return z11 ? h5.t0.c(h5.t0.c(mVar, interfaceC3304fd, new e(interfaceC3304fd)), interfaceC3304fd, new f(interfaceC3304fd)) : mVar;
    }

    private static final o4.m u(o4.m mVar, boolean z11, final InterfaceC3304fd interfaceC3304fd, final f70.o0 o0Var, boolean z12, InterfaceC3848i2<Boolean> interfaceC3848i2) {
        if (z11) {
            return f5.f.b(t4.e.a(mVar, new z30.l() { // from class: w3.j0
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return m0.v(o0Var, interfaceC3304fd, (t4.k0) obj);
                }
            }), new h(interfaceC3304fd, interfaceC3848i2, z12));
        }
        interfaceC3848i2.setValue(Boolean.FALSE);
        return mVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 v(f70.o0 o0Var, InterfaceC3304fd interfaceC3304fd, t4.k0 k0Var) {
        f70.k.d(o0Var, null, null, new g(k0Var, interfaceC3304fd, null), 3, null);
        return l30.j0.f45804a;
    }

    private static final InterfaceC3928t5<Boolean> w(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(1960751094, i11, -1, "androidx.compose.material3.internal.rememberTouchExplorationOrSwitchAccessServiceState (BasicTooltip.kt:456)");
        }
        InterfaceC3928t5<Boolean> interfaceC3928t5N = w3.h.n(true, true, false, interfaceC3901q, 438, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return interfaceC3928t5N;
    }
}
