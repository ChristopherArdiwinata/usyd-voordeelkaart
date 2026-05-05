package i70;

import com.adyen.threeds2.R;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: SharingStarted.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Li70/n0;", "Li70/l0;", "<init>", "()V", "Li70/p0;", "", "subscriptionCount", "Li70/g;", "Li70/j0;", "a", "(Li70/p0;)Li70/g;", "", "toString", "()Ljava/lang/String;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class n0 implements l0 {

    /* JADX INFO: compiled from: SharingStarted.kt */
    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.StartedLazily$command$1", f = "SharingStarted.kt", l = {151}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Li70/h;", "Li70/j0;", "Ll30/j0;", "<anonymous>", "(Li70/h;)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<h<? super j0>, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f36908a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f36909b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p0<Integer> f36910c;

        /* JADX INFO: renamed from: i70.n0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SharingStarted.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C0514a<T> implements h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ kotlin.jvm.internal.j0 f36911a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h<j0> f36912b;

            /* JADX INFO: renamed from: i70.n0$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SharingStarted.kt */
            @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.StartedLazily$command$1$1", f = "SharingStarted.kt", l = {154}, m = "emit")
            @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class C0515a extends kotlin.coroutines.jvm.internal.d {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f36913a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ C0514a<T> f36914b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                int f36915c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0515a(C0514a<? super T> c0514a, Continuation<? super C0515a> continuation) {
                    super(continuation);
                    this.f36914b = c0514a;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f36913a = obj;
                    this.f36915c |= Integer.MIN_VALUE;
                    return this.f36914b.c(0, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            C0514a(kotlin.jvm.internal.j0 j0Var, h<? super j0> hVar) {
                this.f36911a = j0Var;
                this.f36912b = hVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object c(int r5, kotlin.coroutines.Continuation<? super l30.j0> r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof i70.n0.a.C0514a.C0515a
                    if (r0 == 0) goto L13
                    r0 = r6
                    i70.n0$a$a$a r0 = (i70.n0.a.C0514a.C0515a) r0
                    int r1 = r0.f36915c
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f36915c = r1
                    goto L18
                L13:
                    i70.n0$a$a$a r0 = new i70.n0$a$a$a
                    r0.<init>(r4, r6)
                L18:
                    java.lang.Object r6 = r0.f36913a
                    java.lang.Object r1 = q30.b.f()
                    int r2 = r0.f36915c
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    l30.v.b(r6)
                    goto L4b
                L29:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L31:
                    l30.v.b(r6)
                    if (r5 <= 0) goto L4e
                    kotlin.jvm.internal.j0 r5 = r4.f36911a
                    boolean r6 = r5.f45117a
                    if (r6 != 0) goto L4e
                    r5.f45117a = r3
                    i70.h<i70.j0> r5 = r4.f36912b
                    i70.j0 r6 = i70.j0.START
                    r0.f36915c = r3
                    java.lang.Object r5 = r5.emit(r6, r0)
                    if (r5 != r1) goto L4b
                    return r1
                L4b:
                    l30.j0 r5 = l30.j0.f45804a
                    return r5
                L4e:
                    l30.j0 r5 = l30.j0.f45804a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: i70.n0.a.C0514a.c(int, kotlin.coroutines.Continuation):java.lang.Object");
            }

            @Override // i70.h
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return c(((Number) obj).intValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(p0<Integer> p0Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f36910c = p0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f36910c, continuation);
            aVar.f36909b = obj;
            return aVar;
        }

        @Override // z30.p
        public final Object invoke(h<? super j0> hVar, Continuation<? super l30.j0> continuation) {
            return ((a) create(hVar, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f36908a;
            if (i11 == 0) {
                l30.v.b(obj);
                h hVar = (h) this.f36909b;
                kotlin.jvm.internal.j0 j0Var = new kotlin.jvm.internal.j0();
                p0<Integer> p0Var = this.f36910c;
                C0514a c0514a = new C0514a(j0Var, hVar);
                this.f36908a = 1;
                if (p0Var.collect(c0514a, this) == objF) {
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

    @Override // i70.l0
    public g<j0> a(p0<Integer> subscriptionCount) {
        return i.F(new a(subscriptionCount, null));
    }

    public String toString() {
        return "SharingStarted.Lazily";
    }
}
