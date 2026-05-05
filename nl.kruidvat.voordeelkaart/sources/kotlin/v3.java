package kotlin;

import com.adyen.threeds2.R;
import f70.b2;
import f70.k;
import f70.o0;
import f70.p0;
import f70.q0;
import h5.PointerInputChange;
import h5.c;
import h5.h0;
import kotlin.C2560j1;
import kotlin.C2589q0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import l30.j0;
import l30.v;
import o3.r0;
import u4.e;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: LongPressTextDragObserver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0080@¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001c\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0082@¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u001c\u0010\u0007\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0082@¢\u0006\u0004\b\u0007\u0010\u0005¨\u0006\b"}, d2 = {"Lh5/h0;", "Lc3/g4;", "observer", "Ll30/j0;", "g", "(Lh5/h0;Lc3/g4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "m", "h", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class v3 {

    /* JADX INFO: compiled from: LongPressTextDragObserver.kt */
    @f(c = "androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDownAndDragGesturesWithObserver$2", f = "LongPressTextDragObserver.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Lf70/b2;", "<anonymous>", "(Lf70/o0;)Lf70/b2;"}, k = 3, mv = {2, 0, 0})
    static final class a extends m implements p<o0, Continuation<? super b2>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f12072a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f12073b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ h0 f12074c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ g4 f12075d;

        /* JADX INFO: renamed from: c3.v3$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LongPressTextDragObserver.kt */
        @f(c = "androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDownAndDragGesturesWithObserver$2$1", f = "LongPressTextDragObserver.kt", l = {R.styleable.AppCompatTheme_dropdownListPreferredItemHeight}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
        static final class C0188a extends m implements p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f12076a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h0 f12077b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ g4 f12078c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0188a(h0 h0Var, g4 g4Var, Continuation<? super C0188a> continuation) {
                super(2, continuation);
                this.f12077b = h0Var;
                this.f12078c = g4Var;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new C0188a(this.f12077b, this.f12078c, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((C0188a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f12076a;
                if (i11 == 0) {
                    v.b(obj);
                    h0 h0Var = this.f12077b;
                    g4 g4Var = this.f12078c;
                    this.f12076a = 1;
                    if (v3.m(h0Var, g4Var, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    v.b(obj);
                }
                return j0.f45804a;
            }
        }

        /* JADX INFO: compiled from: LongPressTextDragObserver.kt */
        @f(c = "androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDownAndDragGesturesWithObserver$2$2", f = "LongPressTextDragObserver.kt", l = {68}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
        static final class b extends m implements p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f12079a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h0 f12080b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ g4 f12081c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(h0 h0Var, g4 g4Var, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f12080b = h0Var;
                this.f12081c = g4Var;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new b(this.f12080b, this.f12081c, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f12079a;
                if (i11 == 0) {
                    v.b(obj);
                    h0 h0Var = this.f12080b;
                    g4 g4Var = this.f12081c;
                    this.f12079a = 1;
                    if (v3.h(h0Var, g4Var, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    v.b(obj);
                }
                return j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(h0 h0Var, g4 g4Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f12074c = h0Var;
            this.f12075d = g4Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f12074c, this.f12075d, continuation);
            aVar.f12073b = obj;
            return aVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super b2> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f12072a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            o0 o0Var = (o0) this.f12073b;
            q0 q0Var = q0.UNDISPATCHED;
            k.d(o0Var, null, q0Var, new C0188a(this.f12074c, this.f12075d, null), 1, null);
            return k.d(o0Var, null, q0Var, new b(this.f12074c, this.f12075d, null), 1, null);
        }
    }

    /* JADX INFO: compiled from: LongPressTextDragObserver.kt */
    @f(c = "androidx.compose.foundation.text.LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2", f = "LongPressTextDragObserver.kt", l = {R.styleable.AppCompatTheme_listMenuViewStyle, R.styleable.AppCompatTheme_listPreferredItemHeightSmall}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh5/c;", "Ll30/j0;", "<anonymous>", "(Lh5/c;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.coroutines.jvm.internal.k implements p<c, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f12082b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f12083c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private /* synthetic */ Object f12084d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ g4 f12085e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(g4 g4Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f12085e = g4Var;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(c cVar, Continuation<? super j0> continuation) {
            return ((b) create(cVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f12085e, continuation);
            bVar.f12084d = obj;
            return bVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x005d, code lost:
        
            if (r14 != r0) goto L18;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x005d -> B:18:0x0060). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                r13 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r13.f12083c
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L2c
                if (r1 == r3) goto L23
                if (r1 != r2) goto L1b
                java.lang.Object r1 = r13.f12082b
                h5.z r1 = (h5.PointerInputChange) r1
                java.lang.Object r4 = r13.f12084d
                h5.c r4 = (h5.c) r4
                l30.v.b(r14)
                r7 = r13
                goto L60
            L1b:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r0)
                throw r14
            L23:
                java.lang.Object r1 = r13.f12084d
                h5.c r1 = (h5.c) r1
                l30.v.b(r14)
                r7 = r13
                goto L45
            L2c:
                l30.v.b(r14)
                java.lang.Object r14 = r13.f12084d
                r4 = r14
                h5.c r4 = (h5.c) r4
                r13.f12084d = r4
                r13.f12083c = r3
                r5 = 0
                r6 = 0
                r8 = 2
                r9 = 0
                r7 = r13
                java.lang.Object r14 = kotlin.C2517a3.f(r4, r5, r6, r7, r8, r9)
                if (r14 != r0) goto L44
                goto L5f
            L44:
                r1 = r4
            L45:
                h5.z r14 = (h5.PointerInputChange) r14
                c3.g4 r4 = r7.f12085e
                long r5 = r14.getPosition()
                r4.l(r5)
                r4 = r1
                r1 = r14
            L52:
                r7.f12084d = r4
                r7.f12082b = r1
                r7.f12083c = r2
                r14 = 0
                java.lang.Object r14 = h5.c.R(r4, r14, r13, r3, r14)
                if (r14 != r0) goto L60
            L5f:
                return r0
            L60:
                h5.n r14 = (h5.n) r14
                java.util.List r14 = r14.c()
                int r5 = r14.size()
                r6 = 0
            L6b:
                if (r6 >= r5) goto L8b
                java.lang.Object r8 = r14.get(r6)
                h5.z r8 = (h5.PointerInputChange) r8
                long r9 = r8.getId()
                long r11 = r1.getId()
                boolean r9 = h5.y.b(r9, r11)
                if (r9 == 0) goto L88
                boolean r8 = r8.getPressed()
                if (r8 == 0) goto L88
                goto L52
            L88:
                int r6 = r6 + 1
                goto L6b
            L8b:
                c3.g4 r14 = r7.f12085e
                r14.n()
                l30.j0 r14 = l30.j0.f45804a
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: c3.v3.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final Object g(h0 h0Var, g4 g4Var, Continuation<? super j0> continuation) {
        Object objF = p0.f(new a(h0Var, g4Var, null), continuation);
        return objF == q30.b.f() ? objF : j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object h(h0 h0Var, final g4 g4Var, Continuation<? super j0> continuation) {
        Object objL = C2589q0.l(h0Var, new l() { // from class: c3.r3
            @Override // z30.l
            public final Object invoke(Object obj) {
                return v3.i(g4Var, (e) obj);
            }
        }, new z30.a() { // from class: c3.s3
            @Override // z30.a
            public final Object invoke() {
                return v3.j(g4Var);
            }
        }, new z30.a() { // from class: c3.t3
            @Override // z30.a
            public final Object invoke() {
                return v3.k(g4Var);
            }
        }, new p() { // from class: c3.u3
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return v3.l(g4Var, (PointerInputChange) obj, (e) obj2);
            }
        }, continuation);
        return objL == q30.b.f() ? objL : j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(g4 g4Var, e eVar) {
        g4Var.m(eVar.getPackedValue(), r0.INSTANCE.l());
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j(g4 g4Var) {
        g4Var.k();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k(g4 g4Var) {
        g4Var.onCancel();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(g4 g4Var, PointerInputChange pointerInputChange, e eVar) {
        g4Var.o(eVar.getPackedValue());
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object m(h0 h0Var, g4 g4Var, Continuation<? super j0> continuation) {
        Object objD = C2560j1.d(h0Var, new b(g4Var, null), continuation);
        return objD == q30.b.f() ? objD : j0.f45804a;
    }
}
