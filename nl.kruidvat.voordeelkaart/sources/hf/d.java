package hf;

import com.adyen.threeds2.R;
import ff.a;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import o70.g;

/* JADX INFO: compiled from: LogAnalyticsLocalDataStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\u000f\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u000bH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0016¨\u0006\u0018"}, d2 = {"Lhf/d;", "Lhf/a;", "Lff/a$c;", "<init>", "()V", "event", "Ll30/j0;", "d", "(Lff/a$c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "size", "", "c", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "events", "b", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/LinkedList;", "a", "Ljava/util/LinkedList;", "list", "Lo70/a;", "Lo70/a;", "mutex", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d implements hf.a<a.Log> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LinkedList<a.Log> list = new LinkedList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final o70.a mutex = g.b(false, 1, null);

    /* JADX INFO: compiled from: LogAnalyticsLocalDataStore.kt */
    @f(c = "com.adyen.checkout.components.core.internal.analytics.data.local.LogAnalyticsLocalDataStore", f = "LogAnalyticsLocalDataStore.kt", l = {44}, m = "fetchEvents")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f35178a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f35179b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f35180c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f35181d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f35183f;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f35181d = obj;
            this.f35183f |= Integer.MIN_VALUE;
            return d.this.c(0, this);
        }
    }

    /* JADX INFO: compiled from: LogAnalyticsLocalDataStore.kt */
    @f(c = "com.adyen.checkout.components.core.internal.analytics.data.local.LogAnalyticsLocalDataStore", f = "LogAnalyticsLocalDataStore.kt", l = {44}, m = "removeEvents")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f35184a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f35185b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f35186c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f35187d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f35189f;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f35187d = obj;
            this.f35189f |= Integer.MIN_VALUE;
            return d.this.b(null, this);
        }
    }

    /* JADX INFO: compiled from: LogAnalyticsLocalDataStore.kt */
    @f(c = "com.adyen.checkout.components.core.internal.analytics.data.local.LogAnalyticsLocalDataStore", f = "LogAnalyticsLocalDataStore.kt", l = {44}, m = "storeEvent")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f35190a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f35191b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f35192c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f35193d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f35195f;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f35193d = obj;
            this.f35195f |= Integer.MIN_VALUE;
            return d.this.a(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // hf.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object b(java.util.List<? extends ff.a.Log> r6, kotlin.coroutines.Continuation<? super l30.j0> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof hf.d.b
            if (r0 == 0) goto L13
            r0 = r7
            hf.d$b r0 = (hf.d.b) r0
            int r1 = r0.f35189f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f35189f = r1
            goto L18
        L13:
            hf.d$b r0 = new hf.d$b
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f35187d
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f35189f
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L40
            if (r2 != r3) goto L38
            java.lang.Object r6 = r0.f35186c
            o70.a r6 = (o70.a) r6
            java.lang.Object r1 = r0.f35185b
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r0 = r0.f35184a
            hf.d r0 = (hf.d) r0
            l30.v.b(r7)
            r7 = r6
            r6 = r1
            goto L55
        L38:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L40:
            l30.v.b(r7)
            o70.a r7 = r5.mutex
            r0.f35184a = r5
            r0.f35185b = r6
            r0.f35186c = r7
            r0.f35189f = r3
            java.lang.Object r0 = r7.g(r4, r0)
            if (r0 != r1) goto L54
            return r1
        L54:
            r0 = r5
        L55:
            java.util.LinkedList<ff.a$c> r0 = r0.list     // Catch: java.lang.Throwable -> L66
            java.util.Set r6 = kotlin.collections.u.p1(r6)     // Catch: java.lang.Throwable -> L66
            java.util.Collection r6 = (java.util.Collection) r6     // Catch: java.lang.Throwable -> L66
            r0.removeAll(r6)     // Catch: java.lang.Throwable -> L66
            r7.k(r4)
            l30.j0 r6 = l30.j0.f45804a
            return r6
        L66:
            r6 = move-exception
            r7.k(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: hf.d.b(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // hf.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object c(int r6, kotlin.coroutines.Continuation<? super java.util.List<? extends ff.a.Log>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof hf.d.a
            if (r0 == 0) goto L13
            r0 = r7
            hf.d$a r0 = (hf.d.a) r0
            int r1 = r0.f35183f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f35183f = r1
            goto L18
        L13:
            hf.d$a r0 = new hf.d$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f35181d
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f35183f
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            int r6 = r0.f35180c
            java.lang.Object r1 = r0.f35179b
            o70.a r1 = (o70.a) r1
            java.lang.Object r0 = r0.f35178a
            hf.d r0 = (hf.d) r0
            l30.v.b(r7)
            goto L52
        L34:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3c:
            l30.v.b(r7)
            o70.a r7 = r5.mutex
            r0.f35178a = r5
            r0.f35179b = r7
            r0.f35180c = r6
            r0.f35183f = r3
            java.lang.Object r0 = r7.g(r4, r0)
            if (r0 != r1) goto L50
            return r1
        L50:
            r0 = r5
            r1 = r7
        L52:
            java.util.LinkedList<ff.a$c> r7 = r0.list     // Catch: java.lang.Throwable -> L5c
            java.util.List r6 = kotlin.collections.u.c1(r7, r6)     // Catch: java.lang.Throwable -> L5c
            r1.k(r4)
            return r6
        L5c:
            r6 = move-exception
            r1.k(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: hf.d.c(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // hf.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(ff.a.Log r6, kotlin.coroutines.Continuation<? super l30.j0> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof hf.d.c
            if (r0 == 0) goto L13
            r0 = r7
            hf.d$c r0 = (hf.d.c) r0
            int r1 = r0.f35195f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f35195f = r1
            goto L18
        L13:
            hf.d$c r0 = new hf.d$c
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f35193d
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f35195f
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L40
            if (r2 != r3) goto L38
            java.lang.Object r6 = r0.f35192c
            o70.a r6 = (o70.a) r6
            java.lang.Object r1 = r0.f35191b
            ff.a$c r1 = (ff.a.Log) r1
            java.lang.Object r0 = r0.f35190a
            hf.d r0 = (hf.d) r0
            l30.v.b(r7)
            r7 = r6
            r6 = r1
            goto L55
        L38:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L40:
            l30.v.b(r7)
            o70.a r7 = r5.mutex
            r0.f35190a = r5
            r0.f35191b = r6
            r0.f35192c = r7
            r0.f35195f = r3
            java.lang.Object r0 = r7.g(r4, r0)
            if (r0 != r1) goto L54
            return r1
        L54:
            r0 = r5
        L55:
            java.util.LinkedList<ff.a$c> r0 = r0.list     // Catch: java.lang.Throwable -> L60
            r0.add(r6)     // Catch: java.lang.Throwable -> L60
            r7.k(r4)
            l30.j0 r6 = l30.j0.f45804a
            return r6
        L60:
            r6 = move-exception
            r7.k(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: hf.d.a(ff.a$c, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
