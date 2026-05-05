package o8;

import android.content.Context;
import com.adyen.threeds2.R;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import ra.d;
import ra.p0;
import ra.z;

/* JADX INFO: compiled from: SessionManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000E\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0006*\u0001\u0019\b\u0000\u0018\u0000 \u001d2\u00020\u0001:\u0001\u0012B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ:\u0010\u0012\u001a\u00028\u0000\"\u0004\b\u0000\u0010\f2\"\u0010\u0011\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\rH\u0096@¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lo8/i;", "Lo8/h;", "Ljava/lang/Class;", "Landroidx/work/c;", "workerClass", "<init>", "(Ljava/lang/Class;)V", "Landroid/content/Context;", "context", "Ll30/j0;", "e", "(Landroid/content/Context;)V", "T", "Lkotlin/Function2;", "Lo8/k;", "Lkotlin/coroutines/Continuation;", "", "block", "a", "(Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/lang/Class;", "Lo70/a;", "b", "Lo70/a;", "mutex", "o8/i$c", "c", "Lo8/i$c;", "scope", "d", "glance_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i implements h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final a f56894d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f56895e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Class<? extends androidx.work.c> workerClass;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final o70.a mutex = o70.g.b(false, 1, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final c scope = new c();

    /* JADX INFO: compiled from: SessionManager.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lo8/i$a;", "", "<init>", "()V", "", "DEBUG", "Z", "", "TAG", "Ljava/lang/String;", "glance_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: SessionManager.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.glance.session.SessionManagerImpl", f = "SessionManager.kt", l = {174, 148}, m = "runWithLock")
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b<T> extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f56899a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f56900b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f56901c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f56902d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f56904f;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f56902d = obj;
            this.f56904f |= Integer.MIN_VALUE;
            return i.this.a(null, this);
        }
    }

    /* JADX INFO: compiled from: SessionManager.kt */
    @Metadata(d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0097@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0010\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013¨\u0006\u0015"}, d2 = {"o8/i$c", "Lo8/k;", "Landroid/content/Context;", "context", "Lo8/g;", "session", "Ll30/j0;", "a", "(Landroid/content/Context;Lo8/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "key", "c", "(Ljava/lang/String;)Lo8/g;", "", "d", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Ljava/util/Map;", "sessions", "glance_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements k {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Map<String, g> sessions = new LinkedHashMap();

        /* JADX INFO: compiled from: SessionManager.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.glance.session.SessionManagerImpl$scope$1", f = "SessionManager.kt", l = {132}, m = "isSessionRunning")
        @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a extends kotlin.coroutines.jvm.internal.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f56907a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f56908b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ Object f56909c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            int f56911e;

            a(Continuation<? super a> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f56909c = obj;
                this.f56911e |= Integer.MIN_VALUE;
                return c.this.d(null, null, this);
            }
        }

        /* JADX INFO: compiled from: SessionManager.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.glance.session.SessionManagerImpl$scope$1", f = "SessionManager.kt", l = {R.styleable.AppCompatTheme_windowActionModeOverlay}, m = "startSession")
        @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class b extends kotlin.coroutines.jvm.internal.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f56912a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f56913b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ Object f56914c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            int f56916e;

            b(Continuation<? super b> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f56914c = obj;
                this.f56916e |= Integer.MIN_VALUE;
                return c.this.a(null, null, this);
            }
        }

        c() {
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // o8.k
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object a(android.content.Context r7, o8.g r8, kotlin.coroutines.Continuation<? super l30.j0> r9) {
            /*
                r6 = this;
                boolean r0 = r9 instanceof o8.i.c.b
                if (r0 == 0) goto L13
                r0 = r9
                o8.i$c$b r0 = (o8.i.c.b) r0
                int r1 = r0.f56916e
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f56916e = r1
                goto L18
            L13:
                o8.i$c$b r0 = new o8.i$c$b
                r0.<init>(r9)
            L18:
                java.lang.Object r9 = r0.f56914c
                java.lang.Object r1 = q30.b.f()
                int r2 = r0.f56916e
                r3 = 1
                if (r2 == 0) goto L3a
                if (r2 != r3) goto L32
                java.lang.Object r7 = r0.f56913b
                android.content.Context r7 = (android.content.Context) r7
                java.lang.Object r8 = r0.f56912a
                o8.i$c r8 = (o8.i.c) r8
                l30.v.b(r9)
                goto Lb5
            L32:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L3a:
                l30.v.b(r9)
                java.util.Map<java.lang.String, o8.g> r9 = r6.sessions
                java.lang.String r2 = r8.getKey()
                java.lang.Object r9 = r9.put(r2, r8)
                o8.g r9 = (o8.g) r9
                if (r9 == 0) goto L4e
                r9.a()
            L4e:
                ra.z$a r9 = new ra.z$a
                o8.i r2 = o8.i.this
                java.lang.Class r2 = o8.i.d(r2)
                r9.<init>(r2)
                o8.i r2 = o8.i.this
                java.lang.String r2 = r2.b()
                java.lang.String r4 = r8.getKey()
                l30.s r2 = l30.z.a(r2, r4)
                l30.s[] r2 = new l30.s[]{r2}
                androidx.work.b$a r4 = new androidx.work.b$a
                r4.<init>()
                r5 = 0
                r2 = r2[r5]
                java.lang.Object r5 = r2.c()
                java.lang.String r5 = (java.lang.String) r5
                java.lang.Object r2 = r2.d()
                r4.b(r5, r2)
                androidx.work.b r2 = r4.a()
                java.lang.String r4 = "dataBuilder.build()"
                kotlin.jvm.internal.s.h(r2, r4)
                ra.q0$a r9 = r9.m(r2)
                ra.z$a r9 = (ra.z.a) r9
                ra.q0 r9 = r9.b()
                ra.z r9 = (ra.z) r9
                ra.p0 r2 = ra.p0.g(r7)
                java.lang.String r8 = r8.getKey()
                ra.j r4 = ra.j.REPLACE
                ra.a0 r8 = r2.f(r8, r4, r9)
                com.google.common.util.concurrent.f r8 = r8.a()
                r0.f56912a = r6
                r0.f56913b = r7
                r0.f56916e = r3
                java.lang.Object r8 = androidx.concurrent.futures.e.b(r8, r0)
                if (r8 != r1) goto Lb4
                return r1
            Lb4:
                r8 = r6
            Lb5:
                o8.i r8 = o8.i.this
                o8.i.c(r8, r7)
                l30.j0 r7 = l30.j0.f45804a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: o8.i.c.a(android.content.Context, o8.g, kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Override // o8.k
        public Object b(String str, Continuation<? super j0> continuation) {
            g gVarRemove = this.sessions.remove(str);
            if (gVarRemove != null) {
                gVarRemove.a();
            }
            return j0.f45804a;
        }

        @Override // o8.k
        public g c(String key) {
            return this.sessions.get(key);
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // o8.k
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object d(android.content.Context r6, java.lang.String r7, kotlin.coroutines.Continuation<? super java.lang.Boolean> r8) throws java.lang.Throwable {
            /*
                r5 = this;
                boolean r0 = r8 instanceof o8.i.c.a
                if (r0 == 0) goto L13
                r0 = r8
                o8.i$c$a r0 = (o8.i.c.a) r0
                int r1 = r0.f56911e
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f56911e = r1
                goto L18
            L13:
                o8.i$c$a r0 = new o8.i$c$a
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.f56909c
                java.lang.Object r1 = q30.b.f()
                int r2 = r0.f56911e
                r3 = 1
                if (r2 == 0) goto L3a
                if (r2 != r3) goto L32
                java.lang.Object r6 = r0.f56908b
                r7 = r6
                java.lang.String r7 = (java.lang.String) r7
                java.lang.Object r6 = r0.f56907a
                o8.i$c r6 = (o8.i.c) r6
                l30.v.b(r8)
                goto L53
            L32:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L3a:
                l30.v.b(r8)
                ra.p0 r6 = ra.p0.g(r6)
                com.google.common.util.concurrent.f r6 = r6.h(r7)
                r0.f56907a = r5
                r0.f56908b = r7
                r0.f56911e = r3
                java.lang.Object r8 = androidx.concurrent.futures.e.b(r6, r0)
                if (r8 != r1) goto L52
                return r1
            L52:
                r6 = r5
            L53:
                java.lang.Iterable r8 = (java.lang.Iterable) r8
                boolean r0 = r8 instanceof java.util.Collection
                r1 = 0
                if (r0 == 0) goto L65
                r0 = r8
                java.util.Collection r0 = (java.util.Collection) r0
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L65
            L63:
                r8 = r1
                goto L8c
            L65:
                java.util.Iterator r8 = r8.iterator()
            L69:
                boolean r0 = r8.hasNext()
                if (r0 == 0) goto L63
                java.lang.Object r0 = r8.next()
                ra.o0 r0 = (ra.o0) r0
                ra.o0$c r2 = ra.o0.c.RUNNING
                ra.o0$c r4 = ra.o0.c.ENQUEUED
                ra.o0$c[] r2 = new ra.o0.c[]{r2, r4}
                java.util.List r2 = kotlin.collections.u.q(r2)
                ra.o0$c r0 = r0.getState()
                boolean r0 = r2.contains(r0)
                if (r0 == 0) goto L69
                r8 = r3
            L8c:
                java.util.Map<java.lang.String, o8.g> r6 = r6.sessions
                java.lang.Object r6 = r6.get(r7)
                o8.g r6 = (o8.g) r6
                if (r6 == 0) goto L9b
                boolean r6 = r6.d()
                goto L9c
            L9b:
                r6 = r1
            L9c:
                if (r6 == 0) goto La1
                if (r8 == 0) goto La1
                goto La2
            La1:
                r3 = r1
            La2:
                java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.b.a(r3)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: o8.i.c.d(android.content.Context, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public i(Class<? extends androidx.work.c> cls) {
        this.workerClass = cls;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(Context context) {
        p0.g(context).f("sessionWorkerKeepEnabled", ra.j.KEEP, new z.a(this.workerClass).l(3650L, TimeUnit.DAYS).j(new d.a().c(true).a()).b());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // o8.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T> java.lang.Object a(z30.p<? super o8.k, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r8, kotlin.coroutines.Continuation<? super T> r9) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r9 instanceof o8.i.b
            if (r0 == 0) goto L13
            r0 = r9
            o8.i$b r0 = (o8.i.b) r0
            int r1 = r0.f56904f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f56904f = r1
            goto L18
        L13:
            o8.i$b r0 = new o8.i$b
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f56902d
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f56904f
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L4d
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r8 = r0.f56899a
            o70.a r8 = (o70.a) r8
            l30.v.b(r9)     // Catch: java.lang.Throwable -> L31
            goto L76
        L31:
            r9 = move-exception
            goto L7e
        L33:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3b:
            java.lang.Object r8 = r0.f56901c
            o70.a r8 = (o70.a) r8
            java.lang.Object r2 = r0.f56900b
            z30.p r2 = (z30.p) r2
            java.lang.Object r4 = r0.f56899a
            o8.i r4 = (o8.i) r4
            l30.v.b(r9)
            r9 = r8
            r8 = r2
            goto L62
        L4d:
            l30.v.b(r9)
            o70.a r9 = r7.mutex
            r0.f56899a = r7
            r0.f56900b = r8
            r0.f56901c = r9
            r0.f56904f = r4
            java.lang.Object r2 = r9.g(r5, r0)
            if (r2 != r1) goto L61
            goto L72
        L61:
            r4 = r7
        L62:
            o8.i$c r2 = r4.scope     // Catch: java.lang.Throwable -> L7a
            r0.f56899a = r9     // Catch: java.lang.Throwable -> L7a
            r0.f56900b = r5     // Catch: java.lang.Throwable -> L7a
            r0.f56901c = r5     // Catch: java.lang.Throwable -> L7a
            r0.f56904f = r3     // Catch: java.lang.Throwable -> L7a
            java.lang.Object r8 = r8.invoke(r2, r0)     // Catch: java.lang.Throwable -> L7a
            if (r8 != r1) goto L73
        L72:
            return r1
        L73:
            r6 = r9
            r9 = r8
            r8 = r6
        L76:
            r8.k(r5)
            return r9
        L7a:
            r8 = move-exception
            r6 = r9
            r9 = r8
            r8 = r6
        L7e:
            r8.k(r5)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: o8.i.a(z30.p, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
