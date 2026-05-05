package l9;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l9.f0;

/* JADX INFO: compiled from: CachedPageEventFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J$\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u0005H\u0086@¢\u0006\u0004\b\t\u0010\nJ\"\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u00050\u000bH\u0086@¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0018¨\u0006\u001a"}, d2 = {"Ll9/l;", "", "T", "<init>", "()V", "Lkotlin/collections/l0;", "Ll9/f0;", "event", "Ll30/j0;", "c", "(Lkotlin/collections/l0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ll9/f0$b;", "a", "()Ll9/f0$b;", "Ll9/m;", "Ll9/m;", "list", "Lo70/a;", "Lo70/a;", "lock", "", "I", "maxEventIndex", "paging-common"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final m<T> list = new m<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final o70.a lock = o70.g.b(false, 1, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int maxEventIndex = -1;

    /* JADX INFO: compiled from: CachedPageEventFlow.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.FlattenedPageController", f = "CachedPageEventFlow.kt", l = {274}, m = "getStateAsEvents", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f46825a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f46826b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l<T> f46827c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f46828d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(l<T> lVar, Continuation<? super a> continuation) {
            super(continuation);
            this.f46827c = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f46826b = obj;
            this.f46828d |= Integer.MIN_VALUE;
            return this.f46827c.b(this);
        }
    }

    /* JADX INFO: compiled from: CachedPageEventFlow.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.FlattenedPageController", f = "CachedPageEventFlow.kt", l = {274}, m = "record", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f46829a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f46830b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f46831c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ l<T> f46832d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f46833e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(l<T> lVar, Continuation<? super b> continuation) {
            super(continuation);
            this.f46832d = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f46831c = obj;
            this.f46833e |= Integer.MIN_VALUE;
            return this.f46832d.c(null, this);
        }
    }

    public final f0.b<T> a() {
        f0 f0Var = (f0) kotlin.collections.u.u0(this.list.b());
        if (f0Var != null && (f0Var instanceof f0.b)) {
            f0.b<T> bVar = (f0.b) f0Var;
            if (bVar.getLoadType() == y.REFRESH) {
                return bVar;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(kotlin.coroutines.Continuation<? super java.util.List<? extends kotlin.collections.IndexedValue<? extends l9.f0<T>>>> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof l9.l.a
            if (r0 == 0) goto L13
            r0 = r9
            l9.l$a r0 = (l9.l.a) r0
            int r1 = r0.f46828d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f46828d = r1
            goto L18
        L13:
            l9.l$a r0 = new l9.l$a
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.f46826b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f46828d
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r0 = r0.f46825a
            o70.a r0 = (o70.a) r0
            l30.v.b(r9)
            goto L47
        L2e:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L36:
            l30.v.b(r9)
            o70.a r9 = r8.lock
            r0.f46825a = r9
            r0.f46828d = r3
            java.lang.Object r0 = r9.g(r4, r0)
            if (r0 != r1) goto L46
            return r1
        L46:
            r0 = r9
        L47:
            l9.m<T> r9 = r8.list     // Catch: java.lang.Throwable -> L77
            java.util.List r9 = r9.b()     // Catch: java.lang.Throwable -> L77
            int r1 = r8.maxEventIndex     // Catch: java.lang.Throwable -> L77
            int r2 = r9.size()     // Catch: java.lang.Throwable -> L77
            int r1 = r1 - r2
            int r1 = r1 + r3
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L77
            r3 = 10
            int r3 = kotlin.collections.u.y(r9, r3)     // Catch: java.lang.Throwable -> L77
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L77
            java.util.Iterator r9 = r9.iterator()     // Catch: java.lang.Throwable -> L77
            r3 = 0
        L65:
            boolean r5 = r9.hasNext()     // Catch: java.lang.Throwable -> L77
            if (r5 == 0) goto L86
            java.lang.Object r5 = r9.next()     // Catch: java.lang.Throwable -> L77
            int r6 = r3 + 1
            if (r3 >= 0) goto L79
            kotlin.collections.u.x()     // Catch: java.lang.Throwable -> L77
            goto L79
        L77:
            r9 = move-exception
            goto L8a
        L79:
            l9.f0 r5 = (l9.f0) r5     // Catch: java.lang.Throwable -> L77
            kotlin.collections.l0 r7 = new kotlin.collections.l0     // Catch: java.lang.Throwable -> L77
            int r3 = r3 + r1
            r7.<init>(r3, r5)     // Catch: java.lang.Throwable -> L77
            r2.add(r7)     // Catch: java.lang.Throwable -> L77
            r3 = r6
            goto L65
        L86:
            r0.k(r4)
            return r2
        L8a:
            r0.k(r4)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: l9.l.b(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(kotlin.collections.IndexedValue<? extends l9.f0<T>> r6, kotlin.coroutines.Continuation<? super l30.j0> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof l9.l.b
            if (r0 == 0) goto L13
            r0 = r7
            l9.l$b r0 = (l9.l.b) r0
            int r1 = r0.f46833e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f46833e = r1
            goto L18
        L13:
            l9.l$b r0 = new l9.l$b
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f46831c
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f46833e
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r6 = r0.f46830b
            o70.a r6 = (o70.a) r6
            java.lang.Object r0 = r0.f46829a
            kotlin.collections.l0 r0 = (kotlin.collections.IndexedValue) r0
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
            o70.a r7 = r5.lock
            r0.f46829a = r6
            r0.f46830b = r7
            r0.f46833e = r3
            java.lang.Object r0 = r7.g(r4, r0)
            if (r0 != r1) goto L4e
            return r1
        L4e:
            int r0 = r6.c()     // Catch: java.lang.Throwable -> L67
            r5.maxEventIndex = r0     // Catch: java.lang.Throwable -> L67
            l9.m<T> r0 = r5.list     // Catch: java.lang.Throwable -> L67
            java.lang.Object r6 = r6.d()     // Catch: java.lang.Throwable -> L67
            l9.f0 r6 = (l9.f0) r6     // Catch: java.lang.Throwable -> L67
            r0.a(r6)     // Catch: java.lang.Throwable -> L67
            l30.j0 r6 = l30.j0.f45804a     // Catch: java.lang.Throwable -> L67
            r7.k(r4)
            l30.j0 r6 = l30.j0.f45804a
            return r6
        L67:
            r6 = move-exception
            r7.k(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: l9.l.c(kotlin.collections.l0, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
