package n2;

import com.adyen.threeds2.R;
import h5.q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import o4.m;

/* JADX INFO: compiled from: Hoverable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u0006J'\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\fJ\u000f\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Ln2/g1;", "Ln5/w1;", "Lo4/m$c;", "Lr2/m;", "interactionSource", "<init>", "(Lr2/m;)V", "Ll30/j0;", "b3", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c3", "d3", "()V", "e3", "Lh5/n;", "pointerEvent", "Lh5/p;", "pass", "Ll6/s;", "bounds", "h0", "(Lh5/n;Lh5/p;J)V", "E1", "J2", "p", "Lr2/m;", "Lr2/h;", "q", "Lr2/h;", "hoverInteraction", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class g1 extends m.c implements n5.w1 {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private r2.m interactionSource;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private r2.h hoverInteraction;

    /* JADX INFO: compiled from: Hoverable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.HoverableNode", f = "Hoverable.kt", l = {106}, m = "emitEnter", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f50608a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f50609b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f50611d;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f50609b = obj;
            this.f50611d |= Integer.MIN_VALUE;
            return g1.this.b3(this);
        }
    }

    /* JADX INFO: compiled from: Hoverable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.HoverableNode", f = "Hoverable.kt", l = {R.styleable.AppCompatTheme_tooltipForegroundColor}, m = "emitExit", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f50612a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f50614c;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f50612a = obj;
            this.f50614c |= Integer.MIN_VALUE;
            return g1.this.c3(this);
        }
    }

    /* JADX INFO: compiled from: Hoverable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.HoverableNode$onPointerEvent$1", f = "Hoverable.kt", l = {R.styleable.AppCompatTheme_popupMenuStyle}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f50615a;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return g1.this.new c(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f50615a;
            if (i11 == 0) {
                l30.v.b(obj);
                g1 g1Var = g1.this;
                this.f50615a = 1;
                if (g1Var.b3(this) == objF) {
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

    /* JADX INFO: compiled from: Hoverable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.HoverableNode$onPointerEvent$2", f = "Hoverable.kt", l = {R.styleable.AppCompatTheme_popupWindowStyle}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f50617a;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return g1.this.new d(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f50617a;
            if (i11 == 0) {
                l30.v.b(obj);
                g1 g1Var = g1.this;
                this.f50617a = 1;
                if (g1Var.c3(this) == objF) {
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

    public g1(r2.m mVar) {
        this.interactionSource = mVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b3(kotlin.coroutines.Continuation<? super l30.j0> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof n2.g1.a
            if (r0 == 0) goto L13
            r0 = r5
            n2.g1$a r0 = (n2.g1.a) r0
            int r1 = r0.f50611d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f50611d = r1
            goto L18
        L13:
            n2.g1$a r0 = new n2.g1$a
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f50609b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f50611d
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r0 = r0.f50608a
            r2.h r0 = (r2.h) r0
            l30.v.b(r5)
            goto L4f
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L35:
            l30.v.b(r5)
            r2.h r5 = r4.hoverInteraction
            if (r5 != 0) goto L51
            r2.h r5 = new r2.h
            r5.<init>()
            r2.m r2 = r4.interactionSource
            r0.f50608a = r5
            r0.f50611d = r3
            java.lang.Object r0 = r2.a(r5, r0)
            if (r0 != r1) goto L4e
            return r1
        L4e:
            r0 = r5
        L4f:
            r4.hoverInteraction = r0
        L51:
            l30.j0 r5 = l30.j0.f45804a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: n2.g1.b3(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c3(kotlin.coroutines.Continuation<? super l30.j0> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof n2.g1.b
            if (r0 == 0) goto L13
            r0 = r5
            n2.g1$b r0 = (n2.g1.b) r0
            int r1 = r0.f50614c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f50614c = r1
            goto L18
        L13:
            n2.g1$b r0 = new n2.g1$b
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f50612a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f50614c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            l30.v.b(r5)
            goto L48
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            l30.v.b(r5)
            r2.h r5 = r4.hoverInteraction
            if (r5 == 0) goto L4b
            r2.i r2 = new r2.i
            r2.<init>(r5)
            r2.m r5 = r4.interactionSource
            r0.f50614c = r3
            java.lang.Object r5 = r5.a(r2, r0)
            if (r5 != r1) goto L48
            return r1
        L48:
            r5 = 0
            r4.hoverInteraction = r5
        L4b:
            l30.j0 r5 = l30.j0.f45804a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: n2.g1.c3(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void d3() {
        r2.h hVar = this.hoverInteraction;
        if (hVar != null) {
            this.interactionSource.b(new r2.i(hVar));
            this.hoverInteraction = null;
        }
    }

    @Override // n5.w1
    public void E1() {
        d3();
    }

    @Override // o4.m.c
    public void J2() {
        d3();
    }

    public final void e3(r2.m interactionSource) {
        if (kotlin.jvm.internal.s.e(this.interactionSource, interactionSource)) {
            return;
        }
        d3();
        this.interactionSource = interactionSource;
    }

    @Override // n5.w1
    public void h0(h5.n pointerEvent, h5.p pass, long bounds) {
        if (pass == h5.p.Main) {
            int type = pointerEvent.getType();
            q.Companion companion = h5.q.INSTANCE;
            if (h5.q.i(type, companion.a())) {
                f70.k.d(y2(), null, null, new c(null), 3, null);
            } else if (h5.q.i(type, companion.b())) {
                f70.k.d(y2(), null, null, new d(null), 3, null);
            }
        }
    }
}
