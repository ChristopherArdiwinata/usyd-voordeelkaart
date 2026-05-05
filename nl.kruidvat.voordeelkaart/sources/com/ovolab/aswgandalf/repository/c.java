package com.ovolab.aswgandalf.repository;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.repository.CachePolicy;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: CachePolicyRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJF\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\b\b\u0000\u0010\t*\u00020\u00012\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0082@¢\u0006\u0004\b\u0012\u0010\u0013JN\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\b\b\u0000\u0010\t*\u00020\u00012\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/ovolab/aswgandalf/repository/c;", "", "Lcom/ovolab/aswgandalf/repository/f;", "", "localDataSource", "Lcom/ovolab/aswgandalf/repository/g;", "remoteDataSource", "<init>", "(Lcom/ovolab/aswgandalf/repository/f;Lcom/ovolab/aswgandalf/repository/g;)V", "T", "Landroid/content/Context;", "context", "url", "Lcom/google/gson/Gson;", "gson", "Ljava/lang/Class;", "objectClass", "Lcom/ovolab/aswgandalf/repository/model/ResponseWithCache;", "c", "(Landroid/content/Context;Ljava/lang/String;Lcom/google/gson/Gson;Ljava/lang/Class;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/aswgandalf/repository/b;", "cachePolicy", "b", "(Landroid/content/Context;Ljava/lang/String;Lcom/ovolab/aswgandalf/repository/b;Ljava/lang/Class;Lcom/google/gson/Gson;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lcom/ovolab/aswgandalf/repository/f;", "Lcom/ovolab/aswgandalf/repository/g;", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final f<String> localDataSource;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final g remoteDataSource;

    /* JADX INFO: compiled from: CachePolicyRepository.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f21488a;

        static {
            int[] iArr = new int[CachePolicy.a.values().length];
            try {
                iArr[CachePolicy.a.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CachePolicy.a.CACHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f21488a = iArr;
        }
    }

    /* JADX INFO: compiled from: CachePolicyRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.ovolab.aswgandalf.repository.CachePolicyRepository", f = "CachePolicyRepository.kt", l = {28, 36, 40, R.styleable.AppCompatTheme_buttonBarNegativeButtonStyle}, m = "fetch", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b<T> extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f21489a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f21490b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f21491c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f21492d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f21493e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f21494f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f21495g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f21496h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        /* synthetic */ Object f21497i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f21499k;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f21497i = obj;
            this.f21499k |= Integer.MIN_VALUE;
            return c.this.b(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.aswgandalf.repository.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CachePolicyRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.ovolab.aswgandalf.repository.CachePolicyRepository", f = "CachePolicyRepository.kt", l = {R.styleable.AppCompatTheme_colorButtonNormal}, m = "fetchAndCache", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class C0294c<T> extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f21500a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f21501b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f21502c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f21503d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f21504e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f21506g;

        C0294c(Continuation<? super C0294c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f21504e = obj;
            this.f21506g |= Integer.MIN_VALUE;
            return c.this.c(null, null, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(f<? super String> localDataSource, g remoteDataSource) {
        s.i(localDataSource, "localDataSource");
        s.i(remoteDataSource, "remoteDataSource");
        this.localDataSource = localDataSource;
        this.remoteDataSource = remoteDataSource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> java.lang.Object c(android.content.Context r8, java.lang.String r9, com.google.gson.Gson r10, java.lang.Class<T> r11, kotlin.coroutines.Continuation<? super com.ovolab.aswgandalf.repository.model.ResponseWithCache<T>> r12) {
        /*
            r7 = this;
            boolean r0 = r12 instanceof com.ovolab.aswgandalf.repository.c.C0294c
            if (r0 == 0) goto L13
            r0 = r12
            com.ovolab.aswgandalf.repository.c$c r0 = (com.ovolab.aswgandalf.repository.c.C0294c) r0
            int r1 = r0.f21506g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f21506g = r1
            goto L18
        L13:
            com.ovolab.aswgandalf.repository.c$c r0 = new com.ovolab.aswgandalf.repository.c$c
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.f21504e
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f21506g
            r3 = 1
            if (r2 == 0) goto L45
            if (r2 != r3) goto L3d
            java.lang.Object r8 = r0.f21503d
            r11 = r8
            java.lang.Class r11 = (java.lang.Class) r11
            java.lang.Object r8 = r0.f21502c
            r10 = r8
            com.google.gson.Gson r10 = (com.google.gson.Gson) r10
            java.lang.Object r8 = r0.f21501b
            r9 = r8
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r8 = r0.f21500a
            android.content.Context r8 = (android.content.Context) r8
            l30.v.b(r12)
        L3b:
            r1 = r9
            goto L5b
        L3d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L45:
            l30.v.b(r12)
            com.ovolab.aswgandalf.repository.g r12 = r7.remoteDataSource
            r0.f21500a = r8
            r0.f21501b = r9
            r0.f21502c = r10
            r0.f21503d = r11
            r0.f21506g = r3
            java.lang.Object r12 = r12.a(r9, r11, r10, r0)
            if (r12 != r1) goto L3b
            return r1
        L5b:
            com.ovolab.asw.consumer2.network.network.ResponseApi r12 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r12
            boolean r9 = r12.isSuccessful()
            if (r9 == 0) goto L88
            java.lang.Object r9 = r12.getBody()
            if (r9 == 0) goto L80
            com.ovolab.aswgandalf.repository.f<java.lang.String> r11 = r7.localDataSource
            com.ovolab.aswgandalf.repository.a r0 = new com.ovolab.aswgandalf.repository.a
            java.lang.String r2 = r10.toJson(r9)
            java.lang.String r9 = "toJson(...)"
            kotlin.jvm.internal.s.h(r2, r9)
            r5 = 4
            r6 = 0
            r3 = 0
            r0.<init>(r1, r2, r3, r5, r6)
            r11.b(r8, r1, r0, r10)
        L80:
            com.ovolab.aswgandalf.repository.model.ResponseWithCache r8 = new com.ovolab.aswgandalf.repository.model.ResponseWithCache
            com.ovolab.aswgandalf.repository.model.ResponseStatus r9 = com.ovolab.aswgandalf.repository.model.ResponseStatus.REMOTE_RESPONSE
            r8.<init>(r12, r9)
            return r8
        L88:
            com.ovolab.aswgandalf.repository.f<java.lang.String> r9 = r7.localDataSource
            com.ovolab.aswgandalf.repository.a r8 = r9.a(r8, r1, r10)
            if (r8 == 0) goto L9c
            com.ovolab.aswgandalf.repository.model.ResponseWithCache r9 = new com.ovolab.aswgandalf.repository.model.ResponseWithCache
            com.ovolab.asw.consumer2.network.network.ResponseApi r8 = r8.b(r10, r11)
            com.ovolab.aswgandalf.repository.model.ResponseStatus r10 = com.ovolab.aswgandalf.repository.model.ResponseStatus.FAILED_REMOTE_WITH_CACHE
            r9.<init>(r8, r10)
            return r9
        L9c:
            com.ovolab.aswgandalf.repository.model.ResponseWithCache r8 = new com.ovolab.aswgandalf.repository.model.ResponseWithCache
            com.ovolab.aswgandalf.repository.model.ResponseStatus r9 = com.ovolab.aswgandalf.repository.model.ResponseStatus.FAILED_REMOTE_NO_CACHE
            r8.<init>(r12, r9)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ovolab.aswgandalf.repository.c.c(android.content.Context, java.lang.String, com.google.gson.Gson, java.lang.Class, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0185 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> java.lang.Object b(android.content.Context r17, java.lang.String r18, com.ovolab.aswgandalf.repository.CachePolicy r19, java.lang.Class<T> r20, com.google.gson.Gson r21, kotlin.coroutines.Continuation<? super com.ovolab.aswgandalf.repository.model.ResponseWithCache<T>> r22) {
        /*
            Method dump skipped, instruction units count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ovolab.aswgandalf.repository.c.b(android.content.Context, java.lang.String, com.ovolab.aswgandalf.repository.b, java.lang.Class, com.google.gson.Gson, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
