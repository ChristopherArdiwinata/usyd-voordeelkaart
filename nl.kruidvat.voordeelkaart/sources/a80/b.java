package a80;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import h5.PointerInputChange;
import h5.h0;
import java.util.Iterator;
import java.util.List;
import kotlin.C2560j1;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;

/* JADX INFO: compiled from: DetectZoomableGestures.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u001aØ\u0001\u0010\u0013\u001a\u00020\u000b*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00020\u00052$\u0010\f\u001a \u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00012\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u000f2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u000f2\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u000fH\u0080@¢\u0006\u0004\b\u0013\u0010\u0014\u001a²\u0001\u0010\u0016\u001a\u00020\u000b*\u00020\u00152\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00020\u00052$\u0010\f\u001a \u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u000f2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u000f2\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u000fH\u0082@¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u0018*\u00020\u0015H\u0082@¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u0018*\u00020\u0015H\u0082@¢\u0006\u0004\b\u001b\u0010\u001a\u001a\u0014\u0010\u001c\u001a\u00020\u000b*\u00020\u0015H\u0082@¢\u0006\u0004\b\u001c\u0010\u001a\u001a\u001e\u0010\u001f\u001a\u0004\u0018\u00010\u001d*\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001dH\u0082@¢\u0006\u0004\b\u001f\u0010 \u001a\u0013\u0010!\u001a\u00020\u000b*\u00020\u0018H\u0002¢\u0006\u0004\b!\u0010\"\"\u0018\u0010%\u001a\u00020\u0002*\u00020\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$\"\u0018\u0010'\u001a\u00020\u0002*\u00020\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b&\u0010$¨\u0006("}, d2 = {"Lh5/h0;", "Lkotlin/Function0;", "", "cancelIfZoomCanceled", "enableOneFingerZoom", "Lkotlin/Function2;", "Lu4/e;", "", "canConsumeGesture", "Lkotlin/Function4;", "", "Ll30/j0;", "onGesture", "onGestureStart", "onGestureEnd", "Lkotlin/Function1;", "onTap", "onDoubleTap", "onLongPress", "k", "(Lh5/h0;Lz30/a;Lz30/a;Lz30/p;Lz30/r;Lz30/a;Lz30/a;Lz30/l;Lz30/l;Lz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lh5/c;", "j", "(Lh5/c;Lz30/a;Lz30/a;Lz30/p;Lz30/r;Lz30/l;Lz30/l;Lz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lh5/n;", "g", "(Lh5/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "h", "Lh5/z;", "firstUp", "f", "(Lh5/c;Lh5/z;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "(Lh5/n;)V", "m", "(Lh5/n;)Z", "isPressed", "l", "isPointerReducedToOne", "zoomable"}, k = 2, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: compiled from: DetectZoomableGestures.kt */
    @kotlin.coroutines.jvm.internal.f(c = "net.engawapg.lib.zoomable.DetectZoomableGesturesKt", f = "DetectZoomableGestures.kt", l = {170}, m = "awaitEvent", v = 2)
    @Metadata(k = 3, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f1050a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f1051b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f1052c;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f1051b = obj;
            this.f1052c |= Integer.MIN_VALUE;
            return b.e(null, this);
        }
    }

    /* JADX INFO: renamed from: a80.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DetectZoomableGestures.kt */
    @kotlin.coroutines.jvm.internal.f(c = "net.engawapg.lib.zoomable.DetectZoomableGesturesKt$awaitSecondDown$2", f = "DetectZoomableGestures.kt", l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_TC_STRING_EXPIRED}, m = "invokeSuspend", v = 2)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh5/c;", "Lh5/z;", "<anonymous>", "(Lh5/c;)Lh5/z;"}, k = 3, mv = {2, 3, 0})
    static final class C0006b extends kotlin.coroutines.jvm.internal.k implements z30.p<h5.c, Continuation<? super PointerInputChange>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f1053b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f1054c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f1055d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private /* synthetic */ Object f1056e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ PointerInputChange f1057f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0006b(PointerInputChange pointerInputChange, Continuation<? super C0006b> continuation) {
            super(2, continuation);
            this.f1057f = pointerInputChange;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(h5.c cVar, Continuation<? super PointerInputChange> continuation) {
            return ((C0006b) create(cVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            C0006b c0006b = new C0006b(this.f1057f, continuation);
            c0006b.f1056e = obj;
            return c0006b;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x004f A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:14:0x005a A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x004d -> B:12:0x0050). Please report as a decompilation issue!!! */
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
                java.lang.Object r0 = r12.f1056e
                h5.c r0 = (h5.c) r0
                java.lang.Object r1 = q30.b.f()
                int r2 = r12.f1055d
                r3 = 1
                if (r2 == 0) goto L23
                if (r2 != r3) goto L1b
                long r4 = r12.f1054c
                java.lang.Object r2 = r12.f1053b
                h5.z r2 = (h5.PointerInputChange) r2
                l30.v.b(r13)
                r10 = r4
                r4 = r0
                goto L50
            L1b:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r0)
                throw r13
            L23:
                l30.v.b(r13)
                h5.z r13 = r12.f1057f
                long r4 = r13.getUptimeMillis()
                androidx.compose.ui.platform.h3 r13 = r0.getViewConfiguration()
                long r6 = r13.b()
                long r4 = r4 + r6
                r13 = 0
                r10 = r4
                r4 = r0
            L38:
                r12.f1056e = r4
                java.lang.Object r13 = kotlin.coroutines.jvm.internal.l.a(r13)
                r12.f1053b = r13
                r12.f1054c = r10
                r12.f1055d = r3
                r5 = 0
                r6 = 0
                r8 = 3
                r9 = 0
                r7 = r12
                java.lang.Object r13 = kotlin.C2517a3.f(r4, r5, r6, r7, r8, r9)
                if (r13 != r1) goto L50
                return r1
            L50:
                h5.z r13 = (h5.PointerInputChange) r13
                long r5 = r13.getUptimeMillis()
                int r0 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
                if (r0 < 0) goto L38
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: a80.b.C0006b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: DetectZoomableGestures.kt */
    @kotlin.coroutines.jvm.internal.f(c = "net.engawapg.lib.zoomable.DetectZoomableGesturesKt", f = "DetectZoomableGestures.kt", l = {149, 162}, m = "awaitTouchSlop", v = 2)
    @Metadata(k = 3, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f1058a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f1059b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f1060c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f1061d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f1062e;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f1061d = obj;
            this.f1062e |= Integer.MIN_VALUE;
            return b.g(null, this);
        }
    }

    /* JADX INFO: compiled from: DetectZoomableGestures.kt */
    @kotlin.coroutines.jvm.internal.f(c = "net.engawapg.lib.zoomable.DetectZoomableGesturesKt", f = "DetectZoomableGestures.kt", l = {180}, m = "consumeAllEventsUntilReleased", v = 2)
    @Metadata(k = 3, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f1063a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f1064b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f1065c;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f1064b = obj;
            this.f1065c |= Integer.MIN_VALUE;
            return b.h(null, this);
        }
    }

    /* JADX INFO: compiled from: DetectZoomableGestures.kt */
    @kotlin.coroutines.jvm.internal.f(c = "net.engawapg.lib.zoomable.DetectZoomableGesturesKt", f = "DetectZoomableGestures.kt", l = {R.styleable.AppCompatTheme_listChoiceIndicatorSingleAnimated, R.styleable.AppCompatTheme_listPreferredItemHeightLarge, R.styleable.AppCompatTheme_spinnerStyle, R.styleable.AppCompatTheme_toolbarNavigationButtonStyle, R.styleable.AppCompatTheme_windowActionModeOverlay, 142}, m = "detectGesture", v = 2)
    @Metadata(k = 3, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f1066a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f1067b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f1068c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f1069d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f1070e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f1071f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f1072g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Object f1073h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Object f1074i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f1075j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f1076k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        long f1077l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        long f1078m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f1079n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        float f1080o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        /* synthetic */ Object f1081p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f1082q;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f1081p = obj;
            this.f1082q |= Integer.MIN_VALUE;
            return b.j(null, null, null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: DetectZoomableGestures.kt */
    @kotlin.coroutines.jvm.internal.f(c = "net.engawapg.lib.zoomable.DetectZoomableGesturesKt$detectGesture$event$1", f = "DetectZoomableGestures.kt", l = {76}, m = "invokeSuspend", v = 2)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh5/c;", "Lh5/n;", "<anonymous>", "(Lh5/c;)Lh5/n;"}, k = 3, mv = {2, 3, 0})
    static final class f extends kotlin.coroutines.jvm.internal.k implements z30.p<h5.c, Continuation<? super h5.n>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f1083b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f1084c;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(h5.c cVar, Continuation<? super h5.n> continuation) {
            return ((f) create(cVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            f fVar = new f(continuation);
            fVar.f1084c = obj;
            return fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            h5.c cVar = (h5.c) this.f1084c;
            Object objF = q30.b.f();
            int i11 = this.f1083b;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                return obj;
            }
            l30.v.b(obj);
            this.f1084c = kotlin.coroutines.jvm.internal.l.a(cVar);
            this.f1083b = 1;
            Object objG = b.g(cVar, this);
            return objG == objF ? objF : objG;
        }
    }

    /* JADX INFO: compiled from: DetectZoomableGestures.kt */
    @kotlin.coroutines.jvm.internal.f(c = "net.engawapg.lib.zoomable.DetectZoomableGesturesKt$detectZoomableGestures$4", f = "DetectZoomableGestures.kt", l = {R.styleable.AppCompatTheme_buttonStyleSmall, R.styleable.AppCompatTheme_colorButtonNormal}, m = "invokeSuspend", v = 2)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh5/c;", "Ll30/j0;", "<anonymous>", "(Lh5/c;)V"}, k = 3, mv = {2, 3, 0})
    static final class g extends kotlin.coroutines.jvm.internal.k implements z30.p<h5.c, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f1085b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f1086c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private /* synthetic */ Object f1087d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.l<u4.e, j0> f1088e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ z30.l<u4.e, j0> f1089f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ z30.l<u4.e, j0> f1090g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ z30.a<Boolean> f1091h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f1092i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ z30.a<Boolean> f1093j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ z30.p<u4.e, Float, Boolean> f1094k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ z30.r<u4.e, u4.e, Float, Long, j0> f1095l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f1096m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        g(z30.l<? super u4.e, j0> lVar, z30.l<? super u4.e, j0> lVar2, z30.l<? super u4.e, j0> lVar3, z30.a<Boolean> aVar, z30.a<j0> aVar2, z30.a<Boolean> aVar3, z30.p<? super u4.e, ? super Float, Boolean> pVar, z30.r<? super u4.e, ? super u4.e, ? super Float, ? super Long, j0> rVar, z30.a<j0> aVar4, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f1088e = lVar;
            this.f1089f = lVar2;
            this.f1090g = lVar3;
            this.f1091h = aVar;
            this.f1092i = aVar2;
            this.f1093j = aVar3;
            this.f1094k = pVar;
            this.f1095l = rVar;
            this.f1096m = aVar4;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(h5.c cVar, Continuation<? super j0> continuation) {
            return ((g) create(cVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            g gVar = new g(this.f1088e, this.f1089f, this.f1090g, this.f1091h, this.f1092i, this.f1093j, this.f1094k, this.f1095l, this.f1096m, continuation);
            gVar.f1087d = obj;
            return gVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0085, code lost:
        
            if (r13 == r0) goto L24;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = r12.f1087d
                r1 = r0
                h5.c r1 = (h5.c) r1
                java.lang.Object r0 = q30.b.f()
                int r2 = r12.f1086c
                r7 = 2
                r3 = 1
                if (r2 == 0) goto L2a
                if (r2 == r3) goto L25
                if (r2 != r7) goto L1d
                java.lang.Object r0 = r12.f1085b
                h5.z r0 = (h5.PointerInputChange) r0
                l30.v.b(r13)
                r4 = r12
                goto L88
            L1d:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r0)
                throw r13
            L25:
                l30.v.b(r13)
                r4 = r12
                goto L3d
            L2a:
                l30.v.b(r13)
                r12.f1087d = r1
                r12.f1086c = r3
                r2 = 0
                r3 = 0
                r5 = 2
                r6 = 0
                r4 = r12
                java.lang.Object r13 = kotlin.C2517a3.f(r1, r2, r3, r4, r5, r6)
                if (r13 != r0) goto L3d
                goto L87
            L3d:
                h5.z r13 = (h5.PointerInputChange) r13
                z30.l<u4.e, l30.j0> r2 = r4.f1088e
                if (r2 != 0) goto L59
                z30.l<u4.e, l30.j0> r2 = r4.f1089f
                if (r2 != 0) goto L59
                z30.l<u4.e, l30.j0> r2 = r4.f1090g
                if (r2 != 0) goto L59
                z30.a<java.lang.Boolean> r2 = r4.f1091h
                java.lang.Object r2 = r2.invoke()
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r2 = r2.booleanValue()
                if (r2 == 0) goto L5c
            L59:
                r13.a()
            L5c:
                z30.a<l30.j0> r2 = r4.f1092i
                r2.invoke()
                z30.a<java.lang.Boolean> r2 = r4.f1093j
                z30.a<java.lang.Boolean> r3 = r4.f1091h
                r9 = r4
                z30.p<u4.e, java.lang.Float, java.lang.Boolean> r4 = r9.f1094k
                z30.r<u4.e, u4.e, java.lang.Float, java.lang.Long, l30.j0> r5 = r9.f1095l
                z30.l<u4.e, l30.j0> r6 = r9.f1088e
                r8 = r7
                z30.l<u4.e, l30.j0> r7 = r9.f1089f
                r10 = r8
                z30.l<u4.e, l30.j0> r8 = r9.f1090g
                java.lang.Object r11 = kotlin.coroutines.jvm.internal.l.a(r1)
                r9.f1087d = r11
                java.lang.Object r13 = kotlin.coroutines.jvm.internal.l.a(r13)
                r9.f1085b = r13
                r9.f1086c = r10
                java.lang.Object r13 = a80.b.d(r1, r2, r3, r4, r5, r6, r7, r8, r9)
                r4 = r9
                if (r13 != r0) goto L88
            L87:
                return r0
            L88:
                z30.a<l30.j0> r13 = r4.f1096m
                r13.invoke()
                l30.j0 r13 = l30.j0.f45804a
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: a80.b.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object e(h5.c r4, kotlin.coroutines.Continuation<? super h5.n> r5) {
        /*
            boolean r0 = r5 instanceof a80.b.a
            if (r0 == 0) goto L13
            r0 = r5
            a80.b$a r0 = (a80.b.a) r0
            int r1 = r0.f1052c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1052c = r1
            goto L18
        L13:
            a80.b$a r0 = new a80.b$a
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f1051b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f1052c
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.f1050a
            h5.c r4 = (h5.c) r4
            l30.v.b(r5)
            goto L49
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            l30.v.b(r5)
            h5.p r5 = h5.p.Main
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r4)
            r0.f1050a = r2
            r0.f1052c = r3
            java.lang.Object r5 = r4.r0(r5, r0)
            if (r5 != r1) goto L49
            return r1
        L49:
            h5.n r5 = (h5.n) r5
            java.util.List r4 = r5.c()
            int r0 = r4.size()
            r1 = 0
        L54:
            if (r1 >= r0) goto L67
            java.lang.Object r2 = r4.get(r1)
            h5.z r2 = (h5.PointerInputChange) r2
            boolean r2 = r2.p()
            if (r2 == 0) goto L64
            r4 = 0
            return r4
        L64:
            int r1 = r1 + 1
            goto L54
        L67:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: a80.b.e(h5.c, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final Object f(h5.c cVar, PointerInputChange pointerInputChange, Continuation<? super PointerInputChange> continuation) {
        return cVar.g2(cVar.getViewConfiguration().a(), new C0006b(pointerInputChange, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00d1, code lost:
    
        if (r13 == r1) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00d1 -> B:13:0x0039). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object g(h5.c r12, kotlin.coroutines.Continuation<? super h5.n> r13) {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a80.b.g(h5.c, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0042 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0040 -> B:18:0x0043). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object h(h5.c r7, kotlin.coroutines.Continuation<? super l30.j0> r8) {
        /*
            boolean r0 = r8 instanceof a80.b.d
            if (r0 == 0) goto L13
            r0 = r8
            a80.b$d r0 = (a80.b.d) r0
            int r1 = r0.f1065c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1065c = r1
            goto L18
        L13:
            a80.b$d r0 = new a80.b$d
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f1064b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f1065c
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r7 = r0.f1063a
            h5.c r7 = (h5.c) r7
            l30.v.b(r8)
            goto L43
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            l30.v.b(r8)
        L38:
            r0.f1063a = r7
            r0.f1065c = r3
            java.lang.Object r8 = e(r7, r0)
            if (r8 != r1) goto L43
            return r1
        L43:
            h5.n r8 = (h5.n) r8
            if (r8 != 0) goto L4a
            l30.j0 r7 = l30.j0.f45804a
            return r7
        L4a:
            java.util.List r2 = r8.c()
            int r4 = r2.size()
            r5 = 0
        L53:
            if (r5 >= r4) goto L61
            java.lang.Object r6 = r2.get(r5)
            h5.z r6 = (h5.PointerInputChange) r6
            r6.a()
            int r5 = r5 + 1
            goto L53
        L61:
            boolean r8 = m(r8)
            if (r8 != 0) goto L38
            l30.j0 r7 = l30.j0.f45804a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: a80.b.h(h5.c, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final void i(h5.n nVar) {
        List<PointerInputChange> listC = nVar.c();
        int size = listC.size();
        for (int i11 = 0; i11 < size; i11++) {
            PointerInputChange pointerInputChange = listC.get(i11);
            if (h5.o.j(pointerInputChange)) {
                pointerInputChange.a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0505, code lost:
    
        if (h(r1, r2) != r3) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01ec, code lost:
    
        if (u4.e.j(r14, u4.e.INSTANCE.c()) == false) goto L55;
     */
    /* JADX WARN: Path cross not found for [B:55:0x01ee, B:56:0x01f0], limit reached: 173 */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01bd A[Catch: PointerEventTimeoutCancellationException -> 0x01c0, TRY_LEAVE, TryCatch #7 {PointerEventTimeoutCancellationException -> 0x01c0, blocks: (B:42:0x01b9, B:44:0x01bd), top: B:174:0x01b9 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x031c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:130:0x0489 -> B:131:0x0495). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x0285 -> B:70:0x028b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object j(h5.c r24, z30.a<java.lang.Boolean> r25, z30.a<java.lang.Boolean> r26, z30.p<? super u4.e, ? super java.lang.Float, java.lang.Boolean> r27, z30.r<? super u4.e, ? super u4.e, ? super java.lang.Float, ? super java.lang.Long, l30.j0> r28, z30.l<? super u4.e, l30.j0> r29, z30.l<? super u4.e, l30.j0> r30, z30.l<? super u4.e, l30.j0> r31, kotlin.coroutines.Continuation<? super l30.j0> r32) {
        /*
            Method dump skipped, instruction units count: 1310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a80.b.j(h5.c, z30.a, z30.a, z30.p, z30.r, z30.l, z30.l, z30.l, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Object k(h0 h0Var, z30.a<Boolean> aVar, z30.a<Boolean> aVar2, z30.p<? super u4.e, ? super Float, Boolean> pVar, z30.r<? super u4.e, ? super u4.e, ? super Float, ? super Long, j0> rVar, z30.a<j0> aVar3, z30.a<j0> aVar4, z30.l<? super u4.e, j0> lVar, z30.l<? super u4.e, j0> lVar2, z30.l<? super u4.e, j0> lVar3, Continuation<? super j0> continuation) {
        Object objD = C2560j1.d(h0Var, new g(lVar, lVar2, lVar3, aVar2, aVar3, aVar, pVar, rVar, aVar4, null), continuation);
        return objD == q30.b.f() ? objD : j0.f45804a;
    }

    private static final boolean l(h5.n nVar) {
        int i11;
        int i12;
        List<PointerInputChange> listC = nVar.c();
        if (listC == null || !listC.isEmpty()) {
            Iterator<T> it = listC.iterator();
            i11 = 0;
            while (it.hasNext()) {
                if (((PointerInputChange) it.next()).getPreviousPressed() && (i11 = i11 + 1) < 0) {
                    kotlin.collections.u.w();
                }
            }
        } else {
            i11 = 0;
        }
        if (i11 > 1) {
            List<PointerInputChange> listC2 = nVar.c();
            if (listC2 == null || !listC2.isEmpty()) {
                Iterator<T> it2 = listC2.iterator();
                i12 = 0;
                while (it2.hasNext()) {
                    if (((PointerInputChange) it2.next()).getPressed() && (i12 = i12 + 1) < 0) {
                        kotlin.collections.u.w();
                    }
                }
            } else {
                i12 = 0;
            }
            if (i12 == 1) {
                return true;
            }
        }
        return false;
    }

    private static final boolean m(h5.n nVar) {
        List<PointerInputChange> listC = nVar.c();
        int size = listC.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (listC.get(i11).getPressed()) {
                return true;
            }
        }
        return false;
    }
}
