package b6;

import com.adyen.threeds2.R;
import f2.g1;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: FontListFontFamilyTypefaceAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001:\u0002\u0016\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010JJ\u0010\u0014\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u001e\u0010\u0013\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0011H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R \u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000e0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR \u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000e0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010$\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010#¨\u0006%"}, d2 = {"Lb6/i;", "", "<init>", "()V", "Lb6/l;", "font", "Lb6/l0;", "platformFontLoader", "result", "", "forever", "Ll30/j0;", "e", "(Lb6/l;Lb6/l0;Ljava/lang/Object;Z)V", "Lb6/i$a;", "d", "(Lb6/l;Lb6/l0;)Lb6/i$a;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "block", "g", "(Lb6/l;Lb6/l0;ZLz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Ljava/lang/Object;", "PermanentFailure", "Lf2/c0;", "Lb6/i$b;", "b", "Lf2/c0;", "resultCache", "Lf2/t0;", "c", "Lf2/t0;", "permanentCache", "Lf6/u;", "Lf6/u;", "cacheLock", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Object PermanentFailure = a.b(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final f2.c0<Key, a> resultCache = new f2.c0<>(16);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final f2.t0<Key, a> permanentCache = g1.c();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final f6.u cacheLock = new f6.u();

    /* JADX INFO: renamed from: b6.i$b, reason: from toString */
    /* JADX INFO: compiled from: FontListFontFamilyTypefaceAdapter.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0081\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lb6/i$b;", "", "Lb6/l;", "font", "loaderKey", "<init>", "(Lb6/l;Ljava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lb6/l;", "getFont", "()Lb6/l;", "b", "Ljava/lang/Object;", "getLoaderKey", "()Ljava/lang/Object;", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class Key {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final l font;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final Object loaderKey;

        public Key(l lVar, Object obj) {
            this.font = lVar;
            this.loaderKey = obj;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Key)) {
                return false;
            }
            Key key = (Key) other;
            return kotlin.jvm.internal.s.e(this.font, key.font) && kotlin.jvm.internal.s.e(this.loaderKey, key.loaderKey);
        }

        public int hashCode() {
            int iHashCode = this.font.hashCode() * 31;
            Object obj = this.loaderKey;
            return iHashCode + (obj == null ? 0 : obj.hashCode());
        }

        public String toString() {
            return "Key(font=" + this.font + ", loaderKey=" + this.loaderKey + ')';
        }
    }

    /* JADX INFO: compiled from: FontListFontFamilyTypefaceAdapter.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.ui.text.font.AsyncTypefaceCache", f = "FontListFontFamilyTypefaceAdapter.kt", l = {412}, m = "runCached", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f9750a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f9751b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f9752c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f9754e;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f9752c = obj;
            this.f9754e |= Integer.MIN_VALUE;
            return i.this.g(null, null, false, null, this);
        }
    }

    public static /* synthetic */ void f(i iVar, l lVar, l0 l0Var, Object obj, boolean z11, int i11, Object obj2) {
        if ((i11 & 8) != 0) {
            z11 = false;
        }
        iVar.e(lVar, l0Var, obj, z11);
    }

    public final a d(l font, l0 platformFontLoader) {
        a aVarD;
        Key key = new Key(font, platformFontLoader.b());
        synchronized (this.cacheLock) {
            aVarD = this.resultCache.d(key);
            if (aVarD == null) {
                aVarD = this.permanentCache.e(key);
            }
        }
        return aVarD;
    }

    public final void e(l font, l0 platformFontLoader, Object result, boolean forever) {
        Key key = new Key(font, platformFontLoader.b());
        synchronized (this.cacheLock) {
            try {
                if (result == null) {
                    this.permanentCache.x(key, a.a(this.PermanentFailure));
                    l30.j0 j0Var = l30.j0.f45804a;
                } else if (forever) {
                    this.permanentCache.x(key, a.a(a.b(result)));
                    l30.j0 j0Var2 = l30.j0.f45804a;
                } else {
                    this.resultCache.e(key, a.a(a.b(result)));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(b6.l r6, b6.l0 r7, boolean r8, z30.l<? super kotlin.coroutines.Continuation<java.lang.Object>, ? extends java.lang.Object> r9, kotlin.coroutines.Continuation<java.lang.Object> r10) {
        /*
            r5 = this;
            boolean r0 = r10 instanceof b6.i.c
            if (r0 == 0) goto L13
            r0 = r10
            b6.i$c r0 = (b6.i.c) r0
            int r1 = r0.f9754e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9754e = r1
            goto L18
        L13:
            b6.i$c r0 = new b6.i$c
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f9752c
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f9754e
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            boolean r8 = r0.f9750a
            java.lang.Object r6 = r0.f9751b
            b6.i$b r6 = (b6.i.Key) r6
            l30.v.b(r10)
            goto L76
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            l30.v.b(r10)
            b6.i$b r10 = new b6.i$b
            java.lang.Object r7 = r7.b()
            r10.<init>(r6, r7)
            f6.u r6 = r5.cacheLock
            monitor-enter(r6)
            f2.c0<b6.i$b, b6.i$a> r7 = r5.resultCache     // Catch: java.lang.Throwable -> L59
            java.lang.Object r7 = r7.d(r10)     // Catch: java.lang.Throwable -> L59
            b6.i$a r7 = (b6.i.a) r7     // Catch: java.lang.Throwable -> L59
            if (r7 != 0) goto L5b
            f2.t0<b6.i$b, b6.i$a> r7 = r5.permanentCache     // Catch: java.lang.Throwable -> L59
            java.lang.Object r7 = r7.e(r10)     // Catch: java.lang.Throwable -> L59
            b6.i$a r7 = (b6.i.a) r7     // Catch: java.lang.Throwable -> L59
            goto L5b
        L59:
            r7 = move-exception
            goto Lac
        L5b:
            if (r7 == 0) goto L63
            java.lang.Object r7 = r7.getResult()     // Catch: java.lang.Throwable -> L59
            monitor-exit(r6)
            return r7
        L63:
            l30.j0 r7 = l30.j0.f45804a     // Catch: java.lang.Throwable -> L59
            monitor-exit(r6)
            r0.f9751b = r10
            r0.f9750a = r8
            r0.f9754e = r3
            java.lang.Object r6 = r9.invoke(r0)
            if (r6 != r1) goto L73
            return r1
        L73:
            r4 = r10
            r10 = r6
            r6 = r4
        L76:
            f6.u r7 = r5.cacheLock
            monitor-enter(r7)
            if (r10 != 0) goto L89
            f2.t0<b6.i$b, b6.i$a> r8 = r5.permanentCache     // Catch: java.lang.Throwable -> L87
            java.lang.Object r9 = r5.PermanentFailure     // Catch: java.lang.Throwable -> L87
            b6.i$a r9 = b6.i.a.a(r9)     // Catch: java.lang.Throwable -> L87
            r8.x(r6, r9)     // Catch: java.lang.Throwable -> L87
            goto La6
        L87:
            r6 = move-exception
            goto Laa
        L89:
            if (r8 == 0) goto L99
            f2.t0<b6.i$b, b6.i$a> r8 = r5.permanentCache     // Catch: java.lang.Throwable -> L87
            java.lang.Object r9 = b6.i.a.b(r10)     // Catch: java.lang.Throwable -> L87
            b6.i$a r9 = b6.i.a.a(r9)     // Catch: java.lang.Throwable -> L87
            r8.x(r6, r9)     // Catch: java.lang.Throwable -> L87
            goto La6
        L99:
            f2.c0<b6.i$b, b6.i$a> r8 = r5.resultCache     // Catch: java.lang.Throwable -> L87
            java.lang.Object r9 = b6.i.a.b(r10)     // Catch: java.lang.Throwable -> L87
            b6.i$a r9 = b6.i.a.a(r9)     // Catch: java.lang.Throwable -> L87
            r8.e(r6, r9)     // Catch: java.lang.Throwable -> L87
        La6:
            l30.j0 r6 = l30.j0.f45804a     // Catch: java.lang.Throwable -> L87
            monitor-exit(r7)
            return r10
        Laa:
            monitor-exit(r7)
            throw r6
        Lac:
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: b6.i.g(b6.l, b6.l0, boolean, z30.l, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: compiled from: FontListFontFamilyTypefaceAdapter.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081@\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0014\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000e\u0088\u0001\u0002\u0092\u0001\u0004\u0018\u00010\u0001¨\u0006\u0015"}, d2 = {"Lb6/i$a;", "", "result", "b", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Object;", "getResult", "()Ljava/lang/Object;", "e", "isPermanentFailure", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    @y30.b
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Object result;

        private /* synthetic */ a(Object obj) {
            this.result = obj;
        }

        public static final /* synthetic */ a a(Object obj) {
            return new a(obj);
        }

        public static boolean c(Object obj, Object obj2) {
            return (obj2 instanceof a) && kotlin.jvm.internal.s.e(obj, ((a) obj2).getResult());
        }

        public static int d(Object obj) {
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        public static final boolean e(Object obj) {
            return obj == null;
        }

        public static String f(Object obj) {
            return "AsyncTypefaceResult(result=" + obj + ')';
        }

        public boolean equals(Object other) {
            return c(this.result, other);
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final /* synthetic */ Object getResult() {
            return this.result;
        }

        public int hashCode() {
            return d(this.result);
        }

        public String toString() {
            return f(this.result);
        }

        public static Object b(Object obj) {
            return obj;
        }
    }
}
