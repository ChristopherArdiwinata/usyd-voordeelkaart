package gz;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfComponent;
import com.ovolab.aswgandalf.model.GandalfResponse;
import com.ovolab.aswgandalf.repository.CachePolicy;
import com.ovolab.aswgandalf.repository.e;
import iz.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfUIRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n*\u0004\u0018\u00010\u00062\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\f\u0010\rJ:\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012J$\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u0013\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b\u0015\u0010\u0016J(\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\n2\u0006\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u0013\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b\u0018\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0019¨\u0006\u001a"}, d2 = {"Lgz/a;", "", "Lcom/ovolab/aswgandalf/repository/e;", "repository", "<init>", "(Lcom/ovolab/aswgandalf/repository/e;)V", "Lcom/ovolab/aswgandalf/model/GandalfResponse;", "", "", "segments", "La70/c;", "Lpz/a;", "e", "(Lcom/ovolab/aswgandalf/model/GandalfResponse;Ljava/util/List;)La70/c;", "url", "Lcom/ovolab/aswgandalf/repository/b;", "cachePolicy", "a", "(Ljava/lang/String;Ljava/util/List;Lcom/ovolab/aswgandalf/repository/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "policy", "Lvz/c;", "d", "(Ljava/lang/String;Lcom/ovolab/aswgandalf/repository/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbz/b;", "b", "Lcom/ovolab/aswgandalf/repository/e;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f33052b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final e repository;

    /* JADX INFO: renamed from: gz.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GandalfUIRepository.kt */
    @f(c = "com.ovolab.aswgandalf.ui.core.data.GandalfUIRepository", f = "GandalfUIRepository.kt", l = {24}, m = "getConsumerUIComponents", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class C0464a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f33054a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f33055b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f33056c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f33057d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f33059f;

        C0464a(Continuation<? super C0464a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f33057d = obj;
            this.f33059f |= Integer.MIN_VALUE;
            return a.this.a(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: GandalfUIRepository.kt */
    @f(c = "com.ovolab.aswgandalf.ui.core.data.GandalfUIRepository", f = "GandalfUIRepository.kt", l = {40}, m = "getGandalfCMessages", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f33060a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f33061b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f33062c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f33064e;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f33062c = obj;
            this.f33064e |= Integer.MIN_VALUE;
            return a.this.b(null, null, this);
        }
    }

    /* JADX INFO: compiled from: GandalfUIRepository.kt */
    @f(c = "com.ovolab.aswgandalf.ui.core.data.GandalfUIRepository", f = "GandalfUIRepository.kt", l = {32}, m = "getGandalfMultipleHomepages", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f33065a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f33066b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f33067c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f33069e;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f33067c = obj;
            this.f33069e |= Integer.MIN_VALUE;
            return a.this.d(null, null, this);
        }
    }

    public a(e repository) {
        s.i(repository, "repository");
        this.repository = repository;
    }

    public static /* synthetic */ Object c(a aVar, String str, CachePolicy cachePolicy, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            cachePolicy = new CachePolicy(CachePolicy.a.CACHED, 0L, 2, null);
        }
        return aVar.b(str, cachePolicy, continuation);
    }

    private final a70.c<pz.a> e(GandalfResponse gandalfResponse, List<String> list) {
        List listN;
        List<GandalfComponent> components;
        List listP0;
        if (gandalfResponse == null || (components = gandalfResponse.getComponents(list)) == null || (listP0 = u.p0(components)) == null) {
            listN = null;
        } else {
            listN = new ArrayList();
            Iterator it = listP0.iterator();
            while (it.hasNext()) {
                pz.a aVarB = k.b((GandalfComponent) it.next());
                if (aVarB != null) {
                    listN.add(aVarB);
                }
            }
        }
        if (listN == null) {
            listN = u.n();
        }
        return a70.a.d(listN);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r5, java.util.List<java.lang.String> r6, com.ovolab.aswgandalf.repository.CachePolicy r7, kotlin.coroutines.Continuation<? super a70.c<? extends pz.a>> r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof gz.a.C0464a
            if (r0 == 0) goto L13
            r0 = r8
            gz.a$a r0 = (gz.a.C0464a) r0
            int r1 = r0.f33059f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f33059f = r1
            goto L18
        L13:
            gz.a$a r0 = new gz.a$a
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f33057d
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f33059f
            r3 = 1
            if (r2 == 0) goto L3e
            if (r2 != r3) goto L36
            java.lang.Object r5 = r0.f33056c
            com.ovolab.aswgandalf.repository.b r5 = (com.ovolab.aswgandalf.repository.CachePolicy) r5
            java.lang.Object r5 = r0.f33055b
            r6 = r5
            java.util.List r6 = (java.util.List) r6
            java.lang.Object r5 = r0.f33054a
            java.lang.String r5 = (java.lang.String) r5
            l30.v.b(r8)
            goto L5a
        L36:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3e:
            l30.v.b(r8)
            com.ovolab.aswgandalf.repository.e r8 = r4.repository
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r5)
            r0.f33054a = r2
            r0.f33055b = r6
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r7)
            r0.f33056c = r2
            r0.f33059f = r3
            java.lang.Object r8 = r8.f(r5, r7, r0)
            if (r8 != r1) goto L5a
            return r1
        L5a:
            com.ovolab.aswgandalf.repository.model.ResponseWithCache r8 = (com.ovolab.aswgandalf.repository.model.ResponseWithCache) r8
            com.ovolab.asw.consumer2.network.network.ResponseApi r5 = r8.getResponse()
            java.lang.Object r5 = r5.getBody()
            com.ovolab.aswgandalf.model.GandalfResponse r5 = (com.ovolab.aswgandalf.model.GandalfResponse) r5
            a70.c r5 = r4.e(r5, r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: gz.a.a(java.lang.String, java.util.List, com.ovolab.aswgandalf.repository.b, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(java.lang.String r5, com.ovolab.aswgandalf.repository.CachePolicy r6, kotlin.coroutines.Continuation<? super a70.c<bz.GandalfUICMessage>> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof gz.a.b
            if (r0 == 0) goto L13
            r0 = r7
            gz.a$b r0 = (gz.a.b) r0
            int r1 = r0.f33064e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f33064e = r1
            goto L18
        L13:
            gz.a$b r0 = new gz.a$b
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f33062c
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f33064e
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r5 = r0.f33061b
            com.ovolab.aswgandalf.repository.b r5 = (com.ovolab.aswgandalf.repository.CachePolicy) r5
            java.lang.Object r5 = r0.f33060a
            java.lang.String r5 = (java.lang.String) r5
            l30.v.b(r7)
            goto L53
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            l30.v.b(r7)
            com.ovolab.aswgandalf.repository.e r7 = r4.repository
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r5)
            r0.f33060a = r2
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r6)
            r0.f33061b = r2
            r0.f33064e = r3
            java.lang.Object r7 = r7.d(r5, r6, r0)
            if (r7 != r1) goto L53
            return r1
        L53:
            com.ovolab.aswgandalf.repository.model.ResponseWithCache r7 = (com.ovolab.aswgandalf.repository.model.ResponseWithCache) r7
            com.ovolab.asw.consumer2.network.network.ResponseApi r5 = r7.getResponse()
            java.lang.Object r5 = r5.getBody()
            wy.b r5 = (wy.GandalfCMessagesResponse) r5
            if (r5 == 0) goto L6c
            java.util.List r5 = r5.a()
            if (r5 == 0) goto L6c
            a70.c r5 = bz.c.a(r5)
            goto L6d
        L6c:
            r5 = 0
        L6d:
            if (r5 != 0) goto L73
            java.util.List r5 = kotlin.collections.u.n()
        L73:
            a70.c r5 = a70.a.d(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: gz.a.b(java.lang.String, com.ovolab.aswgandalf.repository.b, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(java.lang.String r5, com.ovolab.aswgandalf.repository.CachePolicy r6, kotlin.coroutines.Continuation<? super vz.GandalfUIMultipleHP> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof gz.a.c
            if (r0 == 0) goto L13
            r0 = r7
            gz.a$c r0 = (gz.a.c) r0
            int r1 = r0.f33069e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f33069e = r1
            goto L18
        L13:
            gz.a$c r0 = new gz.a$c
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f33067c
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f33069e
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r5 = r0.f33066b
            com.ovolab.aswgandalf.repository.b r5 = (com.ovolab.aswgandalf.repository.CachePolicy) r5
            java.lang.Object r5 = r0.f33065a
            java.lang.String r5 = (java.lang.String) r5
            l30.v.b(r7)
            goto L53
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            l30.v.b(r7)
            com.ovolab.aswgandalf.repository.e r7 = r4.repository
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r5)
            r0.f33065a = r2
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r6)
            r0.f33066b = r2
            r0.f33069e = r3
            java.lang.Object r7 = r7.e(r5, r6, r0)
            if (r7 != r1) goto L53
            return r1
        L53:
            com.ovolab.aswgandalf.repository.model.ResponseWithCache r7 = (com.ovolab.aswgandalf.repository.model.ResponseWithCache) r7
            com.ovolab.asw.consumer2.network.network.ResponseApi r5 = r7.getResponse()
            java.lang.Object r5 = r5.getBody()
            xy.b r5 = (xy.GandalfMultipleHPResponse) r5
            if (r5 == 0) goto L66
            vz.c r5 = vz.d.a(r5)
            return r5
        L66:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: gz.a.d(java.lang.String, com.ovolab.aswgandalf.repository.b, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
