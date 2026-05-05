package p8;

import androidx.datastore.core.DataStore;
import com.adyen.threeds2.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import o70.g;

/* JADX INFO: compiled from: GlanceStateDefinition.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\n\u001a\u00020\tH\u0082@¢\u0006\u0004\b\f\u0010\rJ4\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\u000e\u0010\rJX\u0010\u0013\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\n\u001a\u00020\t2\"\u0010\u0012\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000fH\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J,\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00052\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\u0016\u0010\rR\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R$\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001c¨\u0006\u001e"}, d2 = {"Lp8/b;", "Lp8/a;", "<init>", "()V", "T", "Landroid/content/Context;", "context", "Lp8/c;", "definition", "", "fileKey", "Landroidx/datastore/core/DataStore;", "d", "(Landroid/content/Context;Lp8/c;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "updateBlock", "e", "(Landroid/content/Context;Lp8/c;Ljava/lang/String;Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ll30/j0;", "c", "Lo70/a;", "b", "Lo70/a;", "mutex", "", "Ljava/util/Map;", "dataStores", "glance_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b implements p8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f61098a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final o70.a mutex = g.b(false, 1, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final Map<String, DataStore<?>> dataStores = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f61101d = 8;

    /* JADX INFO: compiled from: GlanceStateDefinition.kt */
    @f(c = "androidx.glance.state.GlanceState", f = "GlanceStateDefinition.kt", l = {181}, m = "deleteStore")
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f61102a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f61103b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f61104c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f61105d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f61106e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f61108g;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f61106e = obj;
            this.f61108g |= Integer.MIN_VALUE;
            return b.this.c(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: p8.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GlanceStateDefinition.kt */
    @f(c = "androidx.glance.state.GlanceState", f = "GlanceStateDefinition.kt", l = {181, 142}, m = "getDataStore")
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class C0937b<T> extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f61109a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f61110b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f61111c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f61112d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f61113e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f61115g;

        C0937b(Continuation<? super C0937b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f61113e = obj;
            this.f61115g |= Integer.MIN_VALUE;
            return b.this.d(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: GlanceStateDefinition.kt */
    @f(c = "androidx.glance.state.GlanceState", f = "GlanceStateDefinition.kt", l = {R.styleable.AppCompatTheme_toolbarStyle, R.styleable.AppCompatTheme_toolbarStyle}, m = "getValue")
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c<T> extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f61116a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f61118c;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f61116a = obj;
            this.f61118c |= Integer.MIN_VALUE;
            return b.this.a(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: GlanceStateDefinition.kt */
    @f(c = "androidx.glance.state.GlanceState", f = "GlanceStateDefinition.kt", l = {R.styleable.AppCompatTheme_windowFixedHeightMajor, R.styleable.AppCompatTheme_windowFixedHeightMajor}, m = "updateValue")
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d<T> extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f61119a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f61120b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f61122d;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f61120b = obj;
            this.f61122d |= Integer.MIN_VALUE;
            return b.this.e(null, null, null, null, this);
        }
    }

    private b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> java.lang.Object d(android.content.Context r7, p8.c<T> r8, java.lang.String r9, kotlin.coroutines.Continuation<? super androidx.datastore.core.DataStore<T>> r10) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r10 instanceof p8.b.C0937b
            if (r0 == 0) goto L13
            r0 = r10
            p8.b$b r0 = (p8.b.C0937b) r0
            int r1 = r0.f61115g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f61115g = r1
            goto L18
        L13:
            p8.b$b r0 = new p8.b$b
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f61113e
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f61115g
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L5b
            if (r2 == r4) goto L44
            if (r2 != r3) goto L3c
            java.lang.Object r7 = r0.f61111c
            java.util.Map r7 = (java.util.Map) r7
            java.lang.Object r8 = r0.f61110b
            o70.a r8 = (o70.a) r8
            java.lang.Object r9 = r0.f61109a
            java.lang.String r9 = (java.lang.String) r9
            l30.v.b(r10)     // Catch: java.lang.Throwable -> L39
            goto L8d
        L39:
            r7 = move-exception
            goto La3
        L3c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L44:
            java.lang.Object r7 = r0.f61112d
            o70.a r7 = (o70.a) r7
            java.lang.Object r8 = r0.f61111c
            r9 = r8
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r8 = r0.f61110b
            p8.c r8 = (p8.c) r8
            java.lang.Object r2 = r0.f61109a
            android.content.Context r2 = (android.content.Context) r2
            l30.v.b(r10)
            r10 = r7
            r7 = r2
            goto L71
        L5b:
            l30.v.b(r10)
            o70.a r10 = p8.b.mutex
            r0.f61109a = r7
            r0.f61110b = r8
            r0.f61111c = r9
            r0.f61112d = r10
            r0.f61115g = r4
            java.lang.Object r2 = r10.g(r5, r0)
            if (r2 != r1) goto L71
            goto L89
        L71:
            java.util.Map<java.lang.String, androidx.datastore.core.DataStore<?>> r2 = p8.b.dataStores     // Catch: java.lang.Throwable -> L94
            java.lang.Object r4 = r2.get(r9)     // Catch: java.lang.Throwable -> L94
            if (r4 != 0) goto L97
            r0.f61109a = r9     // Catch: java.lang.Throwable -> L94
            r0.f61110b = r10     // Catch: java.lang.Throwable -> L94
            r0.f61111c = r2     // Catch: java.lang.Throwable -> L94
            r0.f61112d = r5     // Catch: java.lang.Throwable -> L94
            r0.f61115g = r3     // Catch: java.lang.Throwable -> L94
            java.lang.Object r7 = r8.a(r7, r9, r0)     // Catch: java.lang.Throwable -> L94
            if (r7 != r1) goto L8a
        L89:
            return r1
        L8a:
            r8 = r10
            r10 = r7
            r7 = r2
        L8d:
            r4 = r10
            androidx.datastore.core.DataStore r4 = (androidx.datastore.core.DataStore) r4     // Catch: java.lang.Throwable -> L39
            r7.put(r9, r4)     // Catch: java.lang.Throwable -> L39
            goto L98
        L94:
            r7 = move-exception
            r8 = r10
            goto La3
        L97:
            r8 = r10
        L98:
            java.lang.String r7 = "null cannot be cast to non-null type androidx.datastore.core.DataStore<T of androidx.glance.state.GlanceState.getDataStore$lambda$2>"
            kotlin.jvm.internal.s.g(r4, r7)     // Catch: java.lang.Throwable -> L39
            androidx.datastore.core.DataStore r4 = (androidx.datastore.core.DataStore) r4     // Catch: java.lang.Throwable -> L39
            r8.k(r5)
            return r4
        La3:
            r8.k(r5)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p8.b.d(android.content.Context, p8.c, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // p8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T> java.lang.Object a(android.content.Context r6, p8.c<T> r7, java.lang.String r8, kotlin.coroutines.Continuation<? super T> r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof p8.b.c
            if (r0 == 0) goto L13
            r0 = r9
            p8.b$c r0 = (p8.b.c) r0
            int r1 = r0.f61118c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f61118c = r1
            goto L18
        L13:
            p8.b$c r0 = new p8.b$c
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f61116a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f61118c
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            l30.v.b(r9)
            return r9
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            l30.v.b(r9)
            goto L44
        L38:
            l30.v.b(r9)
            r0.f61118c = r4
            java.lang.Object r9 = r5.d(r6, r7, r8, r0)
            if (r9 != r1) goto L44
            goto L52
        L44:
            androidx.datastore.core.DataStore r9 = (androidx.datastore.core.DataStore) r9
            i70.g r6 = r9.getData()
            r0.f61118c = r3
            java.lang.Object r6 = i70.i.B(r6, r0)
            if (r6 != r1) goto L53
        L52:
            return r1
        L53:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p8.b.a(android.content.Context, p8.c, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object c(android.content.Context r6, p8.c<?> r7, java.lang.String r8, kotlin.coroutines.Continuation<? super l30.j0> r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof p8.b.a
            if (r0 == 0) goto L13
            r0 = r9
            p8.b$a r0 = (p8.b.a) r0
            int r1 = r0.f61108g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f61108g = r1
            goto L18
        L13:
            p8.b$a r0 = new p8.b$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f61106e
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f61108g
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L45
            if (r2 != r3) goto L3d
            java.lang.Object r6 = r0.f61105d
            o70.a r6 = (o70.a) r6
            java.lang.Object r7 = r0.f61104c
            r8 = r7
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r7 = r0.f61103b
            p8.c r7 = (p8.c) r7
            java.lang.Object r0 = r0.f61102a
            android.content.Context r0 = (android.content.Context) r0
            l30.v.b(r9)
            r9 = r6
            r6 = r0
            goto L5b
        L3d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L45:
            l30.v.b(r9)
            o70.a r9 = p8.b.mutex
            r0.f61102a = r6
            r0.f61103b = r7
            r0.f61104c = r8
            r0.f61105d = r9
            r0.f61108g = r3
            java.lang.Object r0 = r9.g(r4, r0)
            if (r0 != r1) goto L5b
            return r1
        L5b:
            java.util.Map<java.lang.String, androidx.datastore.core.DataStore<?>> r0 = p8.b.dataStores     // Catch: java.lang.Throwable -> L6d
            r0.remove(r8)     // Catch: java.lang.Throwable -> L6d
            java.io.File r6 = r7.b(r6, r8)     // Catch: java.lang.Throwable -> L6d
            r6.delete()     // Catch: java.lang.Throwable -> L6d
            r9.k(r4)
            l30.j0 r6 = l30.j0.f45804a
            return r6
        L6d:
            r6 = move-exception
            r9.k(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p8.b.c(android.content.Context, p8.c, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T> java.lang.Object e(android.content.Context r6, p8.c<T> r7, java.lang.String r8, z30.p<? super T, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r9, kotlin.coroutines.Continuation<? super T> r10) {
        /*
            r5 = this;
            boolean r0 = r10 instanceof p8.b.d
            if (r0 == 0) goto L13
            r0 = r10
            p8.b$d r0 = (p8.b.d) r0
            int r1 = r0.f61122d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f61122d = r1
            goto L18
        L13:
            p8.b$d r0 = new p8.b$d
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f61120b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f61122d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3d
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            l30.v.b(r10)
            return r10
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            java.lang.Object r6 = r0.f61119a
            r9 = r6
            z30.p r9 = (z30.p) r9
            l30.v.b(r10)
            goto L4b
        L3d:
            l30.v.b(r10)
            r0.f61119a = r9
            r0.f61122d = r4
            java.lang.Object r10 = r5.d(r6, r7, r8, r0)
            if (r10 != r1) goto L4b
            goto L58
        L4b:
            androidx.datastore.core.DataStore r10 = (androidx.datastore.core.DataStore) r10
            r6 = 0
            r0.f61119a = r6
            r0.f61122d = r3
            java.lang.Object r6 = r10.updateData(r9, r0)
            if (r6 != r1) goto L59
        L58:
            return r1
        L59:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p8.b.e(android.content.Context, p8.c, java.lang.String, z30.p, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
