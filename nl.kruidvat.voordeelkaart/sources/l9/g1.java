package l9;

import com.adyen.threeds2.R;
import f70.b2;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SingleRunner.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \f2\u00020\u0001:\u0003\u000f\u0012\fB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J8\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u001c\u0010\u000b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bH\u0086@¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Ll9/g1;", "", "", "cancelPreviousInEqualPriority", "<init>", "(Z)V", "", "priority", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "block", "b", "(ILz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ll9/g1$c;", "a", "Ll9/g1$c;", "holder", "c", "paging-common"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final c holder;

    /* JADX INFO: compiled from: SingleRunner.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, d2 = {"Ll9/g1$a;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "Ll9/g1;", "runner", "<init>", "(Ll9/g1;)V", "a", "Ll9/g1;", "()Ll9/g1;", "paging-common"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a extends CancellationException {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final g1 runner;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(g1 runner) {
            super("Cancelled isolated runner");
            kotlin.jvm.internal.s.i(runner, "runner");
            this.runner = runner;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final g1 getRunner() {
            return this.runner;
        }
    }

    /* JADX INFO: compiled from: SingleRunner.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Ll9/g1$c;", "", "Ll9/g1;", "singleRunner", "", "cancelPreviousInEqualPriority", "<init>", "(Ll9/g1;Z)V", "", "priority", "Lf70/b2;", "job", "b", "(ILf70/b2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ll30/j0;", "a", "(Lf70/b2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ll9/g1;", "Z", "Lo70/a;", "c", "Lo70/a;", "mutex", "d", "Lf70/b2;", "previous", "e", "I", "previousPriority", "paging-common"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final g1 singleRunner;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final boolean cancelPreviousInEqualPriority;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final o70.a mutex;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private b2 previous;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private int previousPriority;

        /* JADX INFO: compiled from: SingleRunner.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.SingleRunner$Holder", f = "SingleRunner.kt", l = {R.styleable.AppCompatTheme_windowFixedHeightMajor}, m = "onFinish", v = 1)
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a extends kotlin.coroutines.jvm.internal.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f46626a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f46627b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ Object f46628c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            int f46630e;

            a(Continuation<? super a> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f46628c = obj;
                this.f46630e |= Integer.MIN_VALUE;
                return c.this.a(null, this);
            }
        }

        /* JADX INFO: compiled from: SingleRunner.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.SingleRunner$Holder", f = "SingleRunner.kt", l = {R.styleable.AppCompatTheme_windowFixedHeightMajor, R.styleable.AppCompatTheme_radioButtonStyle}, m = "tryEnqueue", v = 1)
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class b extends kotlin.coroutines.jvm.internal.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f46631a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f46632b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Object f46633c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            /* synthetic */ Object f46634d;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            int f46636f;

            b(Continuation<? super b> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f46634d = obj;
                this.f46636f |= Integer.MIN_VALUE;
                return c.this.b(0, null, this);
            }
        }

        public c(g1 singleRunner, boolean z11) {
            kotlin.jvm.internal.s.i(singleRunner, "singleRunner");
            this.singleRunner = singleRunner;
            this.cancelPreviousInEqualPriority = z11;
            this.mutex = o70.g.b(false, 1, null);
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object a(f70.b2 r6, kotlin.coroutines.Continuation<? super l30.j0> r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof l9.g1.c.a
                if (r0 == 0) goto L13
                r0 = r7
                l9.g1$c$a r0 = (l9.g1.c.a) r0
                int r1 = r0.f46630e
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f46630e = r1
                goto L18
            L13:
                l9.g1$c$a r0 = new l9.g1$c$a
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.f46628c
                java.lang.Object r1 = q30.b.f()
                int r2 = r0.f46630e
                r3 = 1
                r4 = 0
                if (r2 == 0) goto L3c
                if (r2 != r3) goto L34
                java.lang.Object r6 = r0.f46627b
                o70.a r6 = (o70.a) r6
                java.lang.Object r0 = r0.f46626a
                f70.b2 r0 = (f70.b2) r0
                l30.v.b(r7)
                r7 = r6
                r6 = r0
                goto L4e
            L34:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L3c:
                l30.v.b(r7)
                o70.a r7 = r5.mutex
                r0.f46626a = r6
                r0.f46627b = r7
                r0.f46630e = r3
                java.lang.Object r0 = r7.g(r4, r0)
                if (r0 != r1) goto L4e
                return r1
            L4e:
                f70.b2 r0 = r5.previous     // Catch: java.lang.Throwable -> L55
                if (r6 != r0) goto L57
                r5.previous = r4     // Catch: java.lang.Throwable -> L55
                goto L57
            L55:
                r6 = move-exception
                goto L5f
            L57:
                l30.j0 r6 = l30.j0.f45804a     // Catch: java.lang.Throwable -> L55
                r7.k(r4)
                l30.j0 r6 = l30.j0.f45804a
                return r6
            L5f:
                r7.k(r4)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: l9.g1.c.a(f70.b2, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v9 */
        /* JADX WARN: Type inference failed for: r10v0, types: [f70.b2, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r10v1, types: [o70.a] */
        /* JADX WARN: Type inference failed for: r10v14 */
        /* JADX WARN: Type inference failed for: r10v15 */
        /* JADX WARN: Type inference failed for: r10v4, types: [o70.a] */
        /* JADX WARN: Type inference failed for: r2v2 */
        /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r2v4, types: [f70.b2] */
        /* JADX WARN: Type inference failed for: r2v5 */
        /* JADX WARN: Type inference failed for: r2v8 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object b(int r9, f70.b2 r10, kotlin.coroutines.Continuation<? super java.lang.Boolean> r11) {
            /*
                r8 = this;
                boolean r0 = r11 instanceof l9.g1.c.b
                if (r0 == 0) goto L13
                r0 = r11
                l9.g1$c$b r0 = (l9.g1.c.b) r0
                int r1 = r0.f46636f
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f46636f = r1
                goto L18
            L13:
                l9.g1$c$b r0 = new l9.g1$c$b
                r0.<init>(r11)
            L18:
                java.lang.Object r11 = r0.f46634d
                java.lang.Object r1 = q30.b.f()
                int r2 = r0.f46636f
                r3 = 2
                r4 = 1
                r5 = 0
                if (r2 == 0) goto L50
                if (r2 == r4) goto L42
                if (r2 != r3) goto L3a
                int r9 = r0.f46631a
                java.lang.Object r10 = r0.f46633c
                o70.a r10 = (o70.a) r10
                java.lang.Object r0 = r0.f46632b
                f70.b2 r0 = (f70.b2) r0
                l30.v.b(r11)     // Catch: java.lang.Throwable -> L37
                goto L9b
            L37:
                r9 = move-exception
                goto La8
            L3a:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L42:
                int r9 = r0.f46631a
                java.lang.Object r10 = r0.f46633c
                o70.a r10 = (o70.a) r10
                java.lang.Object r2 = r0.f46632b
                f70.b2 r2 = (f70.b2) r2
                l30.v.b(r11)
                goto L66
            L50:
                l30.v.b(r11)
                o70.a r11 = r8.mutex
                r0.f46632b = r10
                r0.f46633c = r11
                r0.f46631a = r9
                r0.f46636f = r4
                java.lang.Object r2 = r11.g(r5, r0)
                if (r2 != r1) goto L64
                goto L99
            L64:
                r2 = r10
                r10 = r11
            L66:
                f70.b2 r11 = r8.previous     // Catch: java.lang.Throwable -> L37
                if (r11 == 0) goto L7d
                boolean r6 = r11.e()     // Catch: java.lang.Throwable -> L37
                if (r6 == 0) goto L7d
                int r6 = r8.previousPriority     // Catch: java.lang.Throwable -> L37
                if (r6 < r9) goto L7d
                if (r6 != r9) goto L7b
                boolean r6 = r8.cancelPreviousInEqualPriority     // Catch: java.lang.Throwable -> L37
                if (r6 == 0) goto L7b
                goto L7d
            L7b:
                r4 = 0
                goto La0
            L7d:
                if (r11 == 0) goto L89
                l9.g1$a r6 = new l9.g1$a     // Catch: java.lang.Throwable -> L37
                l9.g1 r7 = r8.singleRunner     // Catch: java.lang.Throwable -> L37
                r6.<init>(r7)     // Catch: java.lang.Throwable -> L37
                r11.k(r6)     // Catch: java.lang.Throwable -> L37
            L89:
                if (r11 == 0) goto L9c
                r0.f46632b = r2     // Catch: java.lang.Throwable -> L37
                r0.f46633c = r10     // Catch: java.lang.Throwable -> L37
                r0.f46631a = r9     // Catch: java.lang.Throwable -> L37
                r0.f46636f = r3     // Catch: java.lang.Throwable -> L37
                java.lang.Object r11 = r11.X0(r0)     // Catch: java.lang.Throwable -> L37
                if (r11 != r1) goto L9a
            L99:
                return r1
            L9a:
                r0 = r2
            L9b:
                r2 = r0
            L9c:
                r8.previous = r2     // Catch: java.lang.Throwable -> L37
                r8.previousPriority = r9     // Catch: java.lang.Throwable -> L37
            La0:
                java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.b.a(r4)     // Catch: java.lang.Throwable -> L37
                r10.k(r5)
                return r9
            La8:
                r10.k(r5)
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: l9.g1.c.b(int, f70.b2, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: SingleRunner.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.SingleRunner", f = "SingleRunner.kt", l = {R.styleable.AppCompatTheme_buttonBarNeutralButtonStyle}, m = "runInIsolation", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f46637a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f46639c;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f46637a = obj;
            this.f46639c |= Integer.MIN_VALUE;
            return g1.this.b(0, null, this);
        }
    }

    /* JADX INFO: compiled from: SingleRunner.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.SingleRunner$runInIsolation$2", f = "SingleRunner.kt", l = {R.styleable.AppCompatTheme_checkboxStyle, R.styleable.AppCompatTheme_colorBackgroundFloating, R.styleable.AppCompatTheme_colorControlActivated, R.styleable.AppCompatTheme_colorControlActivated}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f46640a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f46641b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f46643d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.l<Continuation<? super l30.j0>, Object> f46644e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(int i11, z30.l<? super Continuation<? super l30.j0>, ? extends Object> lVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f46643d = i11;
            this.f46644e = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            e eVar = g1.this.new e(this.f46643d, this.f46644e, continuation);
            eVar.f46641b = obj;
            return eVar;
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x008b, code lost:
        
            if (r9.a(r1, r8) != r0) goto L37;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [f70.b2] */
        /* JADX WARN: Type inference failed for: r1v14 */
        /* JADX WARN: Type inference failed for: r1v15 */
        /* JADX WARN: Type inference failed for: r1v9, types: [f70.b2] */
        /* JADX WARN: Type inference failed for: r3v2, types: [l9.g1$c] */
        /* JADX WARN: Type inference failed for: r9v15, types: [l9.g1$c] */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Throwable {
            /*
                r8 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r8.f46640a
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L3c
                if (r1 == r5) goto L34
                if (r1 == r4) goto L2a
                if (r1 == r3) goto L25
                if (r1 == r2) goto L1c
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L1c:
                java.lang.Object r0 = r8.f46641b
                java.lang.Throwable r0 = (java.lang.Throwable) r0
                l30.v.b(r9)
                goto La0
            L25:
                l30.v.b(r9)
                goto La1
            L2a:
                java.lang.Object r1 = r8.f46641b
                f70.b2 r1 = (f70.b2) r1
                l30.v.b(r9)     // Catch: java.lang.Throwable -> L32
                goto L7c
            L32:
                r9 = move-exception
                goto L8e
            L34:
                java.lang.Object r1 = r8.f46641b
                f70.b2 r1 = (f70.b2) r1
                l30.v.b(r9)
                goto L67
            L3c:
                l30.v.b(r9)
                java.lang.Object r9 = r8.f46641b
                f70.o0 r9 = (f70.o0) r9
                p30.h r9 = r9.getCoroutineContext()
                f70.b2$b r1 = f70.b2.INSTANCE
                p30.h$b r9 = r9.get(r1)
                if (r9 == 0) goto La4
                f70.b2 r9 = (f70.b2) r9
                l9.g1 r1 = l9.g1.this
                l9.g1$c r1 = l9.g1.a(r1)
                int r6 = r8.f46643d
                r8.f46641b = r9
                r8.f46640a = r5
                java.lang.Object r1 = r1.b(r6, r9, r8)
                if (r1 != r0) goto L64
                goto L9e
            L64:
                r7 = r1
                r1 = r9
                r9 = r7
            L67:
                java.lang.Boolean r9 = (java.lang.Boolean) r9
                boolean r9 = r9.booleanValue()
                if (r9 == 0) goto La1
                z30.l<kotlin.coroutines.Continuation<? super l30.j0>, java.lang.Object> r9 = r8.f46644e     // Catch: java.lang.Throwable -> L32
                r8.f46641b = r1     // Catch: java.lang.Throwable -> L32
                r8.f46640a = r4     // Catch: java.lang.Throwable -> L32
                java.lang.Object r9 = r9.invoke(r8)     // Catch: java.lang.Throwable -> L32
                if (r9 != r0) goto L7c
                goto L9e
            L7c:
                l9.g1 r9 = l9.g1.this
                l9.g1$c r9 = l9.g1.a(r9)
                r2 = 0
                r8.f46641b = r2
                r8.f46640a = r3
                java.lang.Object r9 = r9.a(r1, r8)
                if (r9 != r0) goto La1
                goto L9e
            L8e:
                l9.g1 r3 = l9.g1.this
                l9.g1$c r3 = l9.g1.a(r3)
                r8.f46641b = r9
                r8.f46640a = r2
                java.lang.Object r1 = r3.a(r1, r8)
                if (r1 != r0) goto L9f
            L9e:
                return r0
            L9f:
                r0 = r9
            La0:
                throw r0
            La1:
                l30.j0 r9 = l30.j0.f45804a
                return r9
            La4:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "Internal error. coroutineScope should've created a job."
                r9.<init>(r0)
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: l9.g1.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public g1(boolean z11) {
        this.holder = new c(this, z11);
    }

    public static /* synthetic */ Object c(g1 g1Var, int i11, z30.l lVar, Continuation continuation, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 0;
        }
        return g1Var.b(i11, lVar, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(int r5, z30.l<? super kotlin.coroutines.Continuation<? super l30.j0>, ? extends java.lang.Object> r6, kotlin.coroutines.Continuation<? super l30.j0> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof l9.g1.d
            if (r0 == 0) goto L13
            r0 = r7
            l9.g1$d r0 = (l9.g1.d) r0
            int r1 = r0.f46639c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f46639c = r1
            goto L18
        L13:
            l9.g1$d r0 = new l9.g1$d
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f46637a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f46639c
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            l30.v.b(r7)     // Catch: l9.g1.a -> L29
            goto L4b
        L29:
            r5 = move-exception
            goto L45
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            l30.v.b(r7)
            l9.g1$e r7 = new l9.g1$e     // Catch: l9.g1.a -> L29
            r2 = 0
            r7.<init>(r5, r6, r2)     // Catch: l9.g1.a -> L29
            r0.f46639c = r3     // Catch: l9.g1.a -> L29
            java.lang.Object r5 = f70.p0.f(r7, r0)     // Catch: l9.g1.a -> L29
            if (r5 != r1) goto L4b
            return r1
        L45:
            l9.g1 r6 = r5.getRunner()
            if (r6 != r4) goto L4e
        L4b:
            l30.j0 r5 = l30.j0.f45804a
            return r5
        L4e:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: l9.g1.b(int, z30.l, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public /* synthetic */ g1(boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? true : z11);
    }
}
