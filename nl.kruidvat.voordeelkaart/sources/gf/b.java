package gf;

import com.adyen.checkout.components.core.paymentmethod.PaymentMethodDetails;
import com.adyen.threeds2.R;
import ff.a;
import java.util.List;
import jf.c;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.s;
import l30.j0;

/* JADX INFO: compiled from: DefaultAnalyticsRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001BI\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0016\u001a\u00020\u00152\u001e\u0010\u0014\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0011\"\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0096@¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u0013H\u0096@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010 \u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u0018H\u0096@¢\u0006\u0004\b \u0010!R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\"R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\"R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\"R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010#R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006("}, d2 = {"Lgf/b;", "Lgf/a;", "Lhf/a;", "Lff/a$b;", "localInfoDataStore", "Lff/a$c;", "localLogDataStore", "Lff/a$a;", "localErrorDataStore", "Ljf/a;", "remoteDataStore", "Ljf/b;", "analyticsSetupProvider", "Ljf/c;", "analyticsTrackRequestProvider", "<init>", "(Lhf/a;Lhf/a;Lhf/a;Ljf/a;Ljf/b;Ljf/c;)V", "", "", "Lff/a;", "eventLists", "", "d", "([Ljava/util/List;)Z", "", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "event", "Ll30/j0;", "a", "(Lff/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PaymentMethodDetails.CHECKOUT_ATTEMPT_ID, "c", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lhf/a;", "Ljf/a;", "e", "Ljf/b;", "f", "Ljf/c;", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b implements gf.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final hf.a<a.Info> localInfoDataStore;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final hf.a<a.Log> localLogDataStore;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final hf.a<a.Error> localErrorDataStore;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final jf.a remoteDataStore;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final jf.b analyticsSetupProvider;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final c analyticsTrackRequestProvider;

    /* JADX INFO: compiled from: DefaultAnalyticsRepository.kt */
    @f(c = "com.adyen.checkout.components.core.internal.analytics.data.DefaultAnalyticsRepository", f = "DefaultAnalyticsRepository.kt", l = {30}, m = "fetchCheckoutAttemptId")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f32368a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f32370c;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f32368a = obj;
            this.f32370c |= Integer.MIN_VALUE;
            return b.this.b(this);
        }
    }

    /* JADX INFO: renamed from: gf.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultAnalyticsRepository.kt */
    @f(c = "com.adyen.checkout.components.core.internal.analytics.data.DefaultAnalyticsRepository", f = "DefaultAnalyticsRepository.kt", l = {44, 45, 46, R.styleable.AppCompatTheme_colorControlNormal, R.styleable.AppCompatTheme_colorPrimary, R.styleable.AppCompatTheme_colorPrimaryDark, R.styleable.AppCompatTheme_colorSwitchThumbNormal}, m = "sendEvents")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class C0451b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f32371a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f32372b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f32373c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f32374d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f32375e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f32377g;

        C0451b(Continuation<? super C0451b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f32375e = obj;
            this.f32377g |= Integer.MIN_VALUE;
            return b.this.c(null, this);
        }
    }

    public b(hf.a<a.Info> localInfoDataStore, hf.a<a.Log> localLogDataStore, hf.a<a.Error> localErrorDataStore, jf.a remoteDataStore, jf.b analyticsSetupProvider, c analyticsTrackRequestProvider) {
        s.i(localInfoDataStore, "localInfoDataStore");
        s.i(localLogDataStore, "localLogDataStore");
        s.i(localErrorDataStore, "localErrorDataStore");
        s.i(remoteDataStore, "remoteDataStore");
        s.i(analyticsSetupProvider, "analyticsSetupProvider");
        s.i(analyticsTrackRequestProvider, "analyticsTrackRequestProvider");
        this.localInfoDataStore = localInfoDataStore;
        this.localLogDataStore = localLogDataStore;
        this.localErrorDataStore = localErrorDataStore;
        this.remoteDataStore = remoteDataStore;
        this.analyticsSetupProvider = analyticsSetupProvider;
        this.analyticsTrackRequestProvider = analyticsTrackRequestProvider;
    }

    private final boolean d(List<? extends ff.a>... eventLists) {
        for (List<? extends ff.a> list : eventLists) {
            if (!list.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    @Override // gf.a
    public Object a(ff.a aVar, Continuation<? super j0> continuation) {
        if (aVar instanceof a.Info) {
            Object objA = this.localInfoDataStore.a(aVar, continuation);
            return objA == q30.b.f() ? objA : j0.f45804a;
        }
        if (aVar instanceof a.Log) {
            Object objA2 = this.localLogDataStore.a(aVar, continuation);
            return objA2 == q30.b.f() ? objA2 : j0.f45804a;
        }
        if (!(aVar instanceof a.Error)) {
            return j0.f45804a;
        }
        Object objA3 = this.localErrorDataStore.a(aVar, continuation);
        return objA3 == q30.b.f() ? objA3 : j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // gf.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object b(kotlin.coroutines.Continuation<? super java.lang.String> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof gf.b.a
            if (r0 == 0) goto L13
            r0 = r5
            gf.b$a r0 = (gf.b.a) r0
            int r1 = r0.f32370c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f32370c = r1
            goto L18
        L13:
            gf.b$a r0 = new gf.b$a
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f32368a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f32370c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            l30.v.b(r5)
            goto L45
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            l30.v.b(r5)
            jf.b r5 = r4.analyticsSetupProvider
            com.adyen.checkout.components.core.internal.data.model.AnalyticsSetupRequest r5 = r5.a()
            jf.a r2 = r4.remoteDataStore
            r0.f32370c = r3
            java.lang.Object r5 = r2.e(r5, r0)
            if (r5 != r1) goto L45
            return r1
        L45:
            com.adyen.checkout.components.core.internal.data.model.AnalyticsSetupResponse r5 = (com.adyen.checkout.components.core.internal.data.model.AnalyticsSetupResponse) r5
            java.lang.String r5 = r5.getCheckoutAttemptId()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: gf.b.b(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0163, code lost:
    
        if (r2.b(r13, r0) != r1) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0142 A[PHI: r2 r3 r12
      0x0142: PHI (r2v19 java.util.List<ff.a$c>) = (r2v16 java.util.List<ff.a$c>), (r2v21 java.util.List<ff.a$c>) binds: [B:40:0x013f, B:14:0x0047] A[DONT_GENERATE, DONT_INLINE]
      0x0142: PHI (r3v12 gf.b) = (r3v8 gf.b), (r3v14 gf.b) binds: [B:40:0x013f, B:14:0x0047] A[DONT_GENERATE, DONT_INLINE]
      0x0142: PHI (r12v17 java.util.List<ff.a$a>) = (r12v14 java.util.List<ff.a$a>), (r12v20 java.util.List<ff.a$a>) binds: [B:40:0x013f, B:14:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // gf.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object c(java.lang.String r12, kotlin.coroutines.Continuation<? super l30.j0> r13) {
        /*
            Method dump skipped, instruction units count: 458
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gf.b.c(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
