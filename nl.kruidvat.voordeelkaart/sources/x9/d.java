package x9;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.s;
import u9.c0;
import u9.d0;
import w9.m;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: SupportSQLiteConnectionPool.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0017B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006JH\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00072\u0006\u0010\t\u001a\u00020\b2(\u0010\u000e\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\nH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J2\u0010\u0015\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00028\u00000\u0013H\u0096@¢\u0006\u0004\b\u0015\u0010\u0016JH\u0010\u0017\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00072\u0006\u0010\t\u001a\u00020\b2(\u0010\u000e\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\nH\u0096@¢\u0006\u0004\b\u0017\u0010\u0010J\u0010\u0010\u0019\u001a\u00020\u0018H\u0096@¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001eR\u0014\u0010#\u001a\u00020 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lx9/d;", "Lu9/d0;", "Lw9/m;", "Lx9/a;", "delegate", "<init>", "(Lx9/a;)V", "R", "Lu9/d0$a;", "type", "Lkotlin/Function2;", "Lu9/c0;", "Lkotlin/coroutines/Continuation;", "", "block", "f", "(Lu9/d0$a;Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "sql", "Lkotlin/Function1;", "Lfa/d;", "b", "(Ljava/lang/String;Lz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "", "c", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lx9/a;", "getDelegate", "()Lx9/a;", "Lu9/d0$a;", "currentTransactionType", "Lfa/b;", "d", "()Lfa/b;", "rawConnection", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class d implements d0, m {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final x9.a delegate;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private d0.a currentTransactionType;

    /* JADX INFO: compiled from: SupportSQLiteConnectionPool.android.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J2\u0010\f\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00062\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00010\tH\u0096@¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lx9/d$a;", "T", "Lu9/c0;", "Lw9/m;", "<init>", "(Lx9/d;)V", "R", "", "sql", "Lkotlin/Function1;", "Lfa/d;", "block", "b", "(Ljava/lang/String;Lz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lfa/b;", "d", "()Lfa/b;", "rawConnection", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private final class a<T> implements c0<T>, m {
        public a() {
        }

        @Override // u9.m
        public <R> Object b(String str, l<? super fa.d, ? extends R> lVar, Continuation<? super R> continuation) {
            return d.this.b(str, lVar, continuation);
        }

        @Override // w9.m
        public fa.b d() {
            return d.this.d();
        }
    }

    /* JADX INFO: compiled from: SupportSQLiteConnectionPool.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f86278a;

        static {
            int[] iArr = new int[d0.a.values().length];
            try {
                iArr[d0.a.DEFERRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d0.a.IMMEDIATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d0.a.EXCLUSIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f86278a = iArr;
        }
    }

    /* JADX INFO: compiled from: SupportSQLiteConnectionPool.android.kt */
    @f(c = "androidx.room.driver.SupportSQLitePooledConnection", f = "SupportSQLiteConnectionPool.android.kt", l = {R.styleable.AppCompatTheme_listPreferredItemPaddingLeft}, m = "transaction")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c<R> extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f86279a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f86280b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f86281c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f86283e;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f86281c = obj;
            this.f86283e |= Integer.MIN_VALUE;
            return d.this.f(null, null, this);
        }
    }

    public d(x9.a delegate) {
        s.i(delegate, "delegate");
        this.delegate = delegate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <R> java.lang.Object f(u9.d0.a r6, z30.p<? super u9.c0<R>, ? super kotlin.coroutines.Continuation<? super R>, ? extends java.lang.Object> r7, kotlin.coroutines.Continuation<? super R> r8) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r8 instanceof x9.d.c
            if (r0 == 0) goto L13
            r0 = r8
            x9.d$c r0 = (x9.d.c) r0
            int r1 = r0.f86283e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f86283e = r1
            goto L18
        L13:
            x9.d$c r0 = new x9.d$c
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f86281c
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f86283e
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3d
            if (r2 != r4) goto L35
            java.lang.Object r6 = r0.f86280b
            ga.c r6 = (ga.c) r6
            java.lang.Object r7 = r0.f86279a
            x9.d r7 = (x9.d) r7
            l30.v.b(r8)     // Catch: java.lang.Throwable -> L32
            goto L85
        L32:
            r8 = move-exception
            goto L99
        L35:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3d:
            l30.v.b(r8)
            x9.a r8 = r5.delegate
            ga.c r8 = r8.getDb()
            boolean r2 = r8.y1()
            if (r2 != 0) goto L4e
            r5.currentTransactionType = r6
        L4e:
            int[] r2 = x9.d.b.f86278a
            int r6 = r6.ordinal()
            r6 = r2[r6]
            if (r6 == r4) goto L6c
            r2 = 2
            if (r6 == r2) goto L68
            r2 = 3
            if (r6 != r2) goto L62
            r8.B()
            goto L6f
        L62:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        L68:
            r8.Y()
            goto L6f
        L6c:
            r8.Z0()
        L6f:
            x9.d$a r6 = new x9.d$a     // Catch: java.lang.Throwable -> L94
            r6.<init>()     // Catch: java.lang.Throwable -> L94
            r0.f86279a = r5     // Catch: java.lang.Throwable -> L94
            r0.f86280b = r8     // Catch: java.lang.Throwable -> L94
            r0.f86283e = r4     // Catch: java.lang.Throwable -> L94
            java.lang.Object r6 = r7.invoke(r6, r0)     // Catch: java.lang.Throwable -> L94
            if (r6 != r1) goto L81
            return r1
        L81:
            r7 = r8
            r8 = r6
            r6 = r7
            r7 = r5
        L85:
            r6.V()     // Catch: java.lang.Throwable -> L32
            r6.j0()
            boolean r6 = r6.y1()
            if (r6 != 0) goto L93
            r7.currentTransactionType = r3
        L93:
            return r8
        L94:
            r6 = move-exception
            r7 = r8
            r8 = r6
            r6 = r7
            r7 = r5
        L99:
            r6.j0()
            boolean r6 = r6.y1()
            if (r6 != 0) goto La4
            r7.currentTransactionType = r3
        La4:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: x9.d.f(u9.d0$a, z30.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // u9.d0
    public <R> Object a(d0.a aVar, p<? super c0<R>, ? super Continuation<? super R>, ? extends Object> pVar, Continuation<? super R> continuation) {
        return f(aVar, pVar, continuation);
    }

    @Override // u9.m
    public <R> Object b(String str, l<? super fa.d, ? extends R> lVar, Continuation<? super R> continuation) throws Exception {
        e eVarP1 = this.delegate.P1(str);
        try {
            R rInvoke = lVar.invoke(eVarP1);
            x30.a.a(eVarP1, null);
            return rInvoke;
        } finally {
        }
    }

    @Override // u9.d0
    public Object c(Continuation<? super Boolean> continuation) {
        return kotlin.coroutines.jvm.internal.b.a(this.delegate.getDb().y1());
    }

    @Override // w9.m
    public fa.b d() {
        return this.delegate;
    }
}
