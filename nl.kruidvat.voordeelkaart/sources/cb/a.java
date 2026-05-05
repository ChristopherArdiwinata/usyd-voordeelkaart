package cb;

import com.adyen.threeds2.R;
import i70.g;
import i70.h;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import ra.w;
import z30.p;
import za.i0;

/* JADX INFO: compiled from: ConstraintTrackingWorker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0082@¢\u0006\u0004\b\u0004\u0010\u0005\"\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lva/m;", "Lza/i0;", "workSpec", "", "c", "(Lva/m;Lza/i0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a", "Ljava/lang/String;", "TAG", "work-runtime_release"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f12585a;

    /* JADX INFO: renamed from: cb.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class C0197a implements g<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f12586a;

        /* JADX INFO: renamed from: cb.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class C0198a<T> implements h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ h f12587a;

            /* JADX INFO: renamed from: cb.a$a$a$a, reason: collision with other inner class name */
            @f(c = "androidx.work.impl.workers.ConstraintTrackingWorkerKt$awaitConstraintsNotMet$$inlined$filterIsInstance$1$2", f = "ConstraintTrackingWorker.kt", l = {50}, m = "emit")
            @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class C0199a extends d {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f12588a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f12589b;

                public C0199a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f12588a = obj;
                    this.f12589b |= Integer.MIN_VALUE;
                    return C0198a.this.emit(null, this);
                }
            }

            public C0198a(h hVar) {
                this.f12587a = hVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // i70.h
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof cb.a.C0197a.C0198a.C0199a
                    if (r0 == 0) goto L13
                    r0 = r6
                    cb.a$a$a$a r0 = (cb.a.C0197a.C0198a.C0199a) r0
                    int r1 = r0.f12589b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f12589b = r1
                    goto L18
                L13:
                    cb.a$a$a$a r0 = new cb.a$a$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f12588a
                    java.lang.Object r1 = q30.b.f()
                    int r2 = r0.f12589b
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    l30.v.b(r6)
                    goto L43
                L29:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L31:
                    l30.v.b(r6)
                    i70.h r6 = r4.f12587a
                    boolean r2 = r5 instanceof va.b.ConstraintsNotMet
                    if (r2 == 0) goto L43
                    r0.f12589b = r3
                    java.lang.Object r5 = r6.emit(r5, r0)
                    if (r5 != r1) goto L43
                    return r1
                L43:
                    l30.j0 r5 = l30.j0.f45804a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: cb.a.C0197a.C0198a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public C0197a(g gVar) {
            this.f12586a = gVar;
        }

        @Override // i70.g
        public Object collect(h<? super Object> hVar, Continuation continuation) {
            Object objCollect = this.f12586a.collect(new C0198a(hVar), continuation);
            return objCollect == q30.b.f() ? objCollect : j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintTrackingWorker.kt */
    @f(c = "androidx.work.impl.workers.ConstraintTrackingWorkerKt", f = "ConstraintTrackingWorker.kt", l = {160}, m = "awaitConstraintsNotMet")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f12591a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f12592b;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f12591a = obj;
            this.f12592b |= Integer.MIN_VALUE;
            return a.c(null, null, this);
        }
    }

    /* JADX INFO: compiled from: ConstraintTrackingWorker.kt */
    @f(c = "androidx.work.impl.workers.ConstraintTrackingWorkerKt$awaitConstraintsNotMet$2", f = "ConstraintTrackingWorker.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lva/b;", "it", "Ll30/j0;", "<anonymous>", "(Lva/b;)V"}, k = 3, mv = {2, 1, 0})
    static final class c extends m implements p<va.b, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f12593a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i0 f12594b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(i0 i0Var, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f12594b = i0Var;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(va.b bVar, Continuation<? super j0> continuation) {
            return ((c) create(bVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new c(this.f12594b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f12593a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            String str = a.f12585a;
            i0 i0Var = this.f12594b;
            w.e().a(str, "Constraints changed for " + i0Var);
            return j0.f45804a;
        }
    }

    static {
        String strI = w.i("ConstraintTrkngWrkr");
        s.h(strI, "tagWithPrefix(...)");
        f12585a = strI;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(va.m r4, za.i0 r5, kotlin.coroutines.Continuation<? super java.lang.Integer> r6) {
        /*
            boolean r0 = r6 instanceof cb.a.b
            if (r0 == 0) goto L13
            r0 = r6
            cb.a$b r0 = (cb.a.b) r0
            int r1 = r0.f12592b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f12592b = r1
            goto L18
        L13:
            cb.a$b r0 = new cb.a$b
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f12591a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f12592b
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            l30.v.b(r6)
            goto L50
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            l30.v.b(r6)
            i70.g r4 = r4.d(r5)
            cb.a$c r6 = new cb.a$c
            r2 = 0
            r6.<init>(r5, r2)
            i70.g r4 = i70.i.P(r4, r6)
            cb.a$a r5 = new cb.a$a
            r5.<init>(r4)
            r0.f12592b = r3
            java.lang.Object r6 = i70.i.B(r5, r0)
            if (r6 != r1) goto L50
            return r1
        L50:
            va.b$b r6 = (va.b.ConstraintsNotMet) r6
            int r4 = r6.getReason()
            java.lang.Integer r4 = kotlin.coroutines.jvm.internal.b.d(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: cb.a.c(va.m, za.i0, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
