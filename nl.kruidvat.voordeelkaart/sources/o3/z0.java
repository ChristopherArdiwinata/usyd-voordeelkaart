package o3;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.adyen.threeds2.R;
import h5.PointerInputChange;
import kotlin.C2560j1;
import kotlin.C2589q0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.g4;
import o3.z0;

/* JADX INFO: compiled from: SelectionGestures.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a'\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a$\u0010\f\u001a\u00020\u0003*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0080@¢\u0006\u0004\b\f\u0010\r\u001a$\u0010\u0012\u001a\u00020\u0003*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0080@¢\u0006\u0004\b\u0012\u0010\u0013\u001a,\u0010\u0016\u001a\u00020\u0003*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b\u0016\u0010\u0017\u001a,\u0010\u001b\u001a\u00020\u0003*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0010H\u0080@¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0014\u0010\u001d\u001a\u00020\u0010*\u00020\u000eH\u0082@¢\u0006\u0004\b\u001d\u0010\u001e\u001a'\u0010$\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lo4/m;", "Lkotlin/Function1;", "", "Ll30/j0;", "updateTouchMode", "r", "(Lo4/m;Lz30/l;)Lo4/m;", "Lh5/h0;", "Lo3/t;", "mouseSelectionObserver", "Lc3/g4;", "textDragObserver", "i", "(Lh5/h0;Lo3/t;Lc3/g4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lh5/c;", "observer", "Lh5/n;", "downEvent", "n", "(Lh5/c;Lc3/g4;Lh5/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "clicks", "p", "(Lh5/c;Lc3/g4;Lh5/n;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lo3/o;", "clicksCounter", "down", "k", "(Lh5/c;Lo3/t;Lo3/o;Lh5/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h", "(Lh5/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/platform/h3;", "viewConfiguration", "Lh5/z;", "change1", "change2", "j", "(Landroidx/compose/ui/platform/h3;Lh5/z;Lh5/z;)Z", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class z0 {

    /* JADX INFO: compiled from: SelectionGestures.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt", f = "SelectionGestures.kt", l = {340}, m = "awaitDown", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f55967a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f55968b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f55969c;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f55968b = obj;
            this.f55969c |= Integer.MIN_VALUE;
            return z0.h(null, this);
        }
    }

    /* JADX INFO: compiled from: SelectionGestures.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$awaitSelectionGestures$2", f = "SelectionGestures.kt", l = {111, R.styleable.AppCompatTheme_windowActionModeOverlay, R.styleable.AppCompatTheme_windowFixedWidthMajor, R.styleable.AppCompatTheme_windowMinWidthMajor}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh5/c;", "Ll30/j0;", "<anonymous>", "(Lh5/c;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.coroutines.jvm.internal.k implements z30.p<h5.c, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f55970b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f55971c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ o f55972d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ t f55973e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ g4 f55974f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(o oVar, t tVar, g4 g4Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f55972d = oVar;
            this.f55973e = tVar;
            this.f55974f = g4Var;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(h5.c cVar, Continuation<? super l30.j0> continuation) {
            return ((b) create(cVar, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f55972d, this.f55973e, this.f55974f, continuation);
            bVar.f55971c = obj;
            return bVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x007c, code lost:
        
            if (o3.z0.k(r1, r2, r3, r13, r12) == r0) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0093, code lost:
        
            if (o3.z0.n(r1, r2, r13, r12) == r0) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00a6, code lost:
        
            if (o3.z0.p(r1, r3, r13, r4, r12) == r0) goto L37;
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
                int r1 = r12.f55970b
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L2a
                if (r1 == r5) goto L22
                if (r1 == r4) goto L1d
                if (r1 == r3) goto L1d
                if (r1 != r2) goto L15
                goto L1d
            L15:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r0)
                throw r13
            L1d:
                l30.v.b(r13)
                goto La9
            L22:
                java.lang.Object r1 = r12.f55971c
                h5.c r1 = (h5.c) r1
                l30.v.b(r13)
                goto L3d
            L2a:
                l30.v.b(r13)
                java.lang.Object r13 = r12.f55971c
                r1 = r13
                h5.c r1 = (h5.c) r1
                r12.f55971c = r1
                r12.f55970b = r5
                java.lang.Object r13 = o3.z0.e(r1, r12)
                if (r13 != r0) goto L3d
                goto La8
            L3d:
                h5.n r13 = (h5.n) r13
                o3.o r6 = r12.f55972d
                r6.d(r13)
                boolean r6 = o3.b1.a(r13)
                r7 = 0
                if (r6 == 0) goto L7f
                int r8 = r13.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_BUTTONS java.lang.String()
                boolean r8 = h5.r.e(r8)
                if (r8 == 0) goto L7f
                java.util.List r8 = r13.c()
                int r9 = r8.size()
                r10 = 0
            L5e:
                if (r10 >= r9) goto L70
                java.lang.Object r11 = r8.get(r10)
                h5.z r11 = (h5.PointerInputChange) r11
                boolean r11 = r11.p()
                if (r11 == 0) goto L6d
                goto L7f
            L6d:
                int r10 = r10 + 1
                goto L5e
            L70:
                o3.t r2 = r12.f55973e
                o3.o r3 = r12.f55972d
                r12.f55971c = r7
                r12.f55970b = r4
                java.lang.Object r13 = o3.z0.k(r1, r2, r3, r13, r12)
                if (r13 != r0) goto La9
                goto La8
            L7f:
                if (r6 != 0) goto La9
                o3.o r4 = r12.f55972d
                int r4 = r4.a()
                if (r4 != r5) goto L96
                c3.g4 r2 = r12.f55974f
                r12.f55971c = r7
                r12.f55970b = r3
                java.lang.Object r13 = o3.z0.n(r1, r2, r13, r12)
                if (r13 != r0) goto La9
                goto La8
            L96:
                c3.g4 r3 = r12.f55974f
                o3.o r4 = r12.f55972d
                int r4 = r4.a()
                r12.f55971c = r7
                r12.f55970b = r2
                java.lang.Object r13 = o3.z0.g(r1, r3, r13, r4, r12)
                if (r13 != r0) goto La9
            La8:
                return r0
            La9:
                l30.j0 r13 = l30.j0.f45804a
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: o3.z0.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: SelectionGestures.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt", f = "SelectionGestures.kt", l = {267, 294}, m = "mouseSelection", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f55975a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f55976b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f55977c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f55978d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f55979e;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f55978d = obj;
            this.f55979e |= Integer.MIN_VALUE;
            return z0.k(null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: SelectionGestures.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt", f = "SelectionGestures.kt", l = {141, 145}, m = "touchSelectionFirstPress", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f55980a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f55981b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f55982c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f55983d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f55984e;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f55983d = obj;
            this.f55984e |= Integer.MIN_VALUE;
            return z0.n(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: SelectionGestures.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt", f = "SelectionGestures.kt", l = {193, 232}, m = "touchSelectionSubsequentPress", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f55985a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f55986b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f55987c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f55988d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f55989e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f55990f;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f55989e = obj;
            this.f55990f |= Integer.MIN_VALUE;
            return z0.p(null, null, null, 0, this);
        }
    }

    /* JADX INFO: compiled from: SelectionGestures.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelectionSubsequentPress$downResolution$1", f = "SelectionGestures.kt", l = {195}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh5/c;", "Lo3/q;", "<anonymous>", "(Lh5/c;)Lo3/q;"}, k = 3, mv = {2, 0, 0})
    static final class f extends kotlin.coroutines.jvm.internal.k implements z30.p<h5.c, Continuation<? super q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f55991b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f55992c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f55993d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.m0 f55994e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(long j11, kotlin.jvm.internal.m0 m0Var, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f55993d = j11;
            this.f55994e = m0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 m(kotlin.jvm.internal.m0 m0Var, PointerInputChange pointerInputChange, u4.e eVar) {
            pointerInputChange.a();
            m0Var.f45122a = eVar.getPackedValue();
            return l30.j0.f45804a;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            f fVar = new f(this.f55993d, this.f55994e, continuation);
            fVar.f55992c = obj;
            return fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            h5.c cVar;
            Object objF = q30.b.f();
            int i11 = this.f55991b;
            if (i11 == 0) {
                l30.v.b(obj);
                h5.c cVar2 = (h5.c) this.f55992c;
                long j11 = this.f55993d;
                final kotlin.jvm.internal.m0 m0Var = this.f55994e;
                z30.p pVar = new z30.p() { // from class: o3.a1
                    @Override // z30.p
                    public final Object invoke(Object obj2, Object obj3) {
                        return z0.f.m(m0Var, (PointerInputChange) obj2, (u4.e) obj3);
                    }
                };
                this.f55992c = cVar2;
                this.f55991b = 1;
                Object objJ = C2589q0.j(cVar2, j11, pVar, this);
                if (objJ == objF) {
                    return objF;
                }
                cVar = cVar2;
                obj = objJ;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cVar = (h5.c) this.f55992c;
                l30.v.b(obj);
            }
            if (((PointerInputChange) obj) != null && (this.f55994e.f45122a & 9223372034707292159L) != 9205357640488583168L) {
                return q.Drag;
            }
            PointerInputChange pointerInputChange = (PointerInputChange) kotlin.collections.u.s0(cVar.f1().c());
            if (!h5.o.d(pointerInputChange)) {
                return q.Cancel;
            }
            pointerInputChange.a();
            return q.Up;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(h5.c cVar, Continuation<? super q> continuation) {
            return ((f) create(cVar, continuation)).invokeSuspend(l30.j0.f45804a);
        }
    }

    /* JADX INFO: compiled from: SelectionGestures.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class g implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.l<Boolean, l30.j0> f55995a;

        /* JADX INFO: compiled from: SelectionGestures.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$updateSelectionTouchMode$1$1", f = "SelectionGestures.kt", l = {R.styleable.AppCompatTheme_ratingBarStyleSmall}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh5/c;", "Ll30/j0;", "<anonymous>", "(Lh5/c;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends kotlin.coroutines.jvm.internal.k implements z30.p<h5.c, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f55996b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private /* synthetic */ Object f55997c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ z30.l<Boolean, l30.j0> f55998d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(z30.l<? super Boolean, l30.j0> lVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f55998d = lVar;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(h5.c cVar, Continuation<? super l30.j0> continuation) {
                return ((a) create(cVar, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f55998d, continuation);
                aVar.f55997c = obj;
                return aVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x002f A[RETURN] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002d -> B:12:0x0030). Please report as a decompilation issue!!! */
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
            public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                /*
                    r4 = this;
                    java.lang.Object r0 = q30.b.f()
                    int r1 = r4.f55996b
                    r2 = 1
                    if (r1 == 0) goto L1b
                    if (r1 != r2) goto L13
                    java.lang.Object r1 = r4.f55997c
                    h5.c r1 = (h5.c) r1
                    l30.v.b(r5)
                    goto L30
                L13:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r0)
                    throw r5
                L1b:
                    l30.v.b(r5)
                    java.lang.Object r5 = r4.f55997c
                    h5.c r5 = (h5.c) r5
                    r1 = r5
                L23:
                    h5.p r5 = h5.p.Initial
                    r4.f55997c = r1
                    r4.f55996b = r2
                    java.lang.Object r5 = r1.r0(r5, r4)
                    if (r5 != r0) goto L30
                    return r0
                L30:
                    h5.n r5 = (h5.n) r5
                    z30.l<java.lang.Boolean, l30.j0> r3 = r4.f55998d
                    boolean r5 = o3.b1.a(r5)
                    r5 = r5 ^ r2
                    java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.b.a(r5)
                    r3.invoke(r5)
                    goto L23
                */
                throw new UnsupportedOperationException("Method not decompiled: o3.z0.g.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        g(z30.l<? super Boolean, l30.j0> lVar) {
            this.f55995a = lVar;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(h5.h0 h0Var, Continuation<? super l30.j0> continuation) {
            Object objF0 = h0Var.f0(new a(this.f55995a, null), continuation);
            return objF0 == q30.b.f() ? objF0 : l30.j0.f45804a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0044 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0042 -> B:18:0x0045). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object h(h5.c r7, kotlin.coroutines.Continuation<? super h5.n> r8) {
        /*
            boolean r0 = r8 instanceof o3.z0.a
            if (r0 == 0) goto L13
            r0 = r8
            o3.z0$a r0 = (o3.z0.a) r0
            int r1 = r0.f55969c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f55969c = r1
            goto L18
        L13:
            o3.z0$a r0 = new o3.z0$a
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f55968b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f55969c
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r7 = r0.f55967a
            h5.c r7 = (h5.c) r7
            l30.v.b(r8)
            goto L45
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            l30.v.b(r8)
        L38:
            h5.p r8 = h5.p.Main
            r0.f55967a = r7
            r0.f55969c = r3
            java.lang.Object r8 = r7.r0(r8, r0)
            if (r8 != r1) goto L45
            return r1
        L45:
            h5.n r8 = (h5.n) r8
            java.util.List r2 = r8.c()
            int r4 = r2.size()
            r5 = 0
        L50:
            if (r5 >= r4) goto L62
            java.lang.Object r6 = r2.get(r5)
            h5.z r6 = (h5.PointerInputChange) r6
            boolean r6 = h5.o.a(r6)
            if (r6 != 0) goto L5f
            goto L38
        L5f:
            int r5 = r5 + 1
            goto L50
        L62:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: o3.z0.h(h5.c, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Object i(h5.h0 h0Var, t tVar, g4 g4Var, Continuation<? super l30.j0> continuation) {
        Object objD = C2560j1.d(h0Var, new b(new o(h0Var.getViewConfiguration()), tVar, g4Var, null), continuation);
        return objD == q30.b.f() ? objD : l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean j(androidx.compose.ui.platform.h3 h3Var, PointerInputChange pointerInputChange, PointerInputChange pointerInputChange2) {
        return u4.e.k(u4.e.p(pointerInputChange.getPosition(), pointerInputChange2.getPosition())) < C2589q0.v(h3Var, pointerInputChange.getType());
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0097 A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:20:0x004e, B:31:0x008f, B:33:0x0097, B:35:0x00a5, B:37:0x00b1, B:28:0x0075), top: B:69:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0131 A[Catch: all -> 0x003a, TryCatch #1 {all -> 0x003a, blocks: (B:13:0x0035, B:54:0x0117, B:56:0x011f, B:58:0x0123, B:60:0x0131, B:62:0x013d, B:50:0x00ea), top: B:69:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object k(h5.c r9, final o3.t r10, o3.o r11, h5.n r12, kotlin.coroutines.Continuation<? super l30.j0> r13) {
        /*
            Method dump skipped, instruction units count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o3.z0.k(h5.c, o3.t, o3.o, h5.n, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l(t tVar, PointerInputChange pointerInputChange) {
        if (tVar.d(pointerInputChange.getPosition())) {
            pointerInputChange.a();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m(t tVar, r0 r0Var, kotlin.jvm.internal.j0 j0Var, PointerInputChange pointerInputChange) {
        if (tVar.a(pointerInputChange.getPosition(), r0Var)) {
            pointerInputChange.a();
            j0Var.f45117a = true;
        }
        return l30.j0.f45804a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a5, code lost:
    
        if (r11 == r1) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object n(h5.c r8, final kotlin.g4 r9, h5.n r10, kotlin.coroutines.Continuation<? super l30.j0> r11) {
        /*
            Method dump skipped, instruction units count: 223
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o3.z0.n(h5.c, c3.g4, h5.n, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o(g4 g4Var, PointerInputChange pointerInputChange) {
        g4Var.o(h5.o.g(pointerInputChange));
        pointerInputChange.a();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00e1, code lost:
    
        if (r14 == r1) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object p(h5.c r10, final kotlin.g4 r11, h5.n r12, int r13, kotlin.coroutines.Continuation<? super l30.j0> r14) {
        /*
            Method dump skipped, instruction units count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o3.z0.p(h5.c, c3.g4, h5.n, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q(g4 g4Var, PointerInputChange pointerInputChange) {
        g4Var.o(h5.o.g(pointerInputChange));
        pointerInputChange.a();
        return l30.j0.f45804a;
    }

    public static final o4.m r(o4.m mVar, z30.l<? super Boolean, l30.j0> lVar) {
        return h5.t0.c(mVar, 8675309, new g(lVar));
    }
}
