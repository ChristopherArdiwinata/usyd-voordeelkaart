package com.ovolab.criteo;

import android.content.Context;
import android.util.Log;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.GsonBuilder;
import com.ovolab.criteo.ASWCriteo;
import com.ovolab.criteo.api.CriteoService;
import com.ovolab.criteo.configuration.CriteoConfiguration;
import com.ovolab.criteo.repository.CriteoRepository;
import gk0.z;
import if0.a;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import l30.j0;
import s00.b;
import ve0.d0;
import ve0.w;
import ve0.z;

/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ \u0010\u000b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tH\u0082@¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\r¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00122\b\u0010\u0018\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u001c\u0010\u001aJ\u0015\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\r¢\u0006\u0004\b\u001e\u0010\u0017J\"\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0086@¢\u0006\u0004\b\"\u0010#JV\u0010+\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010$\u001a\u00020\n2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\n0%2\u0006\u0010(\u001a\u00020'2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010)\u001a\u00020'2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\nH\u0086@¢\u0006\u0004\b+\u0010,JV\u0010.\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010-\u001a\u00020\n2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\n0%2\u0006\u0010(\u001a\u00020'2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010)\u001a\u00020'2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\nH\u0086@¢\u0006\u0004\b.\u0010,J^\u00103\u001a\b\u0012\u0004\u0012\u00020!0 2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\n0%2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010/\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010%2\f\u00101\u001a\b\u0012\u0004\u0012\u0002000%2\f\u00102\u001a\b\u0012\u0004\u0012\u00020'0%H\u0086@¢\u0006\u0004\b3\u00104JT\u00106\u001a\b\u0012\u0004\u0012\u00020!0 2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\n0%2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\n2\f\u00101\u001a\b\u0012\u0004\u0012\u0002000%2\f\u00102\u001a\b\u0012\u0004\u0012\u00020'0%2\u0006\u00105\u001a\u00020\nH\u0086@¢\u0006\u0004\b6\u00107JX\u0010:\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u00108\u001a\u00020'2\u0006\u0010&\u001a\u00020\n2\b\u0010/\u001a\u0004\u0018\u00010\n2\u0006\u00109\u001a\u0002002\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\n2\u0006\u00101\u001a\u0002002\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\nH\u0086@¢\u0006\u0004\b:\u0010;J\u0018\u0010=\u001a\u00020\u00122\u0006\u0010<\u001a\u00020\nH\u0086@¢\u0006\u0004\b=\u0010#R\u0016\u0010\u0005\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0005\u0010?R\u0016\u0010A\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010C\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010F\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010I\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010J¨\u0006K"}, d2 = {"Lcom/ovolab/criteo/ASWCriteo;", "", "<init>", "()V", "Lcom/ovolab/criteo/configuration/CriteoConfiguration;", "configuration", "Lcom/ovolab/criteo/api/CriteoService;", "buildCriteoApi", "(Lcom/ovolab/criteo/configuration/CriteoConfiguration;)Lcom/ovolab/criteo/api/CriteoService;", "Ll30/s;", "", "resolveDeviceIdentifiers", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "isInitialized", "()Z", "Landroid/content/Context;", "context", "Ll30/j0;", "init", "(Landroid/content/Context;Lcom/ovolab/criteo/configuration/CriteoConfiguration;)V", "value", "setOneTrustPermission", "(Z)V", "id", "setCustomerId", "(Ljava/lang/String;)V", "cookies", "setCustomCookies", "enabled", "setNoLog", "pageId", "Lgk0/y;", "Lcom/ovolab/criteo/model/CriteoDeliveryResponse;", "fetchHomepagePlacements", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "category", "", "item", "", "listSize", "pageNumber", "filters", "fetchCategoryPlacements", "(Ljava/lang/String;[Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "keywords", "fetchSearchResultPlacements", "parentItem", "", "price", "quantity", "fetchBasketPlacements", "([Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/Double;[Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "transactionId", "fetchTrackTransactionPlacements", "([Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Double;[Ljava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "availability", "listPrice", "fetchProductDetailPlacements", "(ILjava/lang/String;Ljava/lang/String;DLjava/lang/String;DLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "url", "logBeacon", "Lr00/a;", "Lr00/a;", "Lcom/ovolab/criteo/repository/CriteoRepository;", "criteoRepository", "Lcom/ovolab/criteo/repository/CriteoRepository;", "criteoService", "Lcom/ovolab/criteo/api/CriteoService;", "Lt00/a;", "criteoLocalStorage", "Lt00/a;", "Ls00/b;", "deviceIdProvider", "Ls00/b;", "criteo_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class ASWCriteo {
    private r00.a configuration;
    private t00.a criteoLocalStorage;
    private CriteoRepository criteoRepository;
    private CriteoService criteoService;
    private b deviceIdProvider;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lve0/w$a;", "chain", "Lve0/d0;", "intercept", "(Lve0/w$a;)Lve0/d0;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class a implements w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ CriteoConfiguration f21519a;

        public a(CriteoConfiguration criteoConfiguration) {
            this.f21519a = criteoConfiguration;
        }

        @Override // ve0.w
        public final d0 intercept(w.a chain) {
            s.i(chain, "chain");
            return chain.a(chain.f().h().d("User-Agent", this.f21519a.getUserAgent()).b());
        }
    }

    private final CriteoService buildCriteoApi(CriteoConfiguration configuration) {
        z.a aVar = new z.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        z.a aVarO = aVar.e(30L, timeUnit).M(45L, timeUnit).O(30L, timeUnit);
        aVarO.a(new a(configuration));
        aVarO.a(new if0.a(new a.b() { // from class: q00.a
            @Override // if0.a.b
            public final void a(String str) {
                ASWCriteo.buildCriteoApi$lambda$1(str);
            }
        }).d(a.EnumC0547a.BODY));
        Object objB = new z.b().b(configuration.getBaseUrl()).a(hk0.a.f(new GsonBuilder().serializeSpecialFloatingPointValues().create())).f(aVarO.c()).d().b(CriteoService.class);
        s.h(objB, "create(...)");
        return (CriteoService) objB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildCriteoApi$lambda$1(String message) {
        s.i(message, "message");
        Log.d("CRITEO", message);
    }

    public static /* synthetic */ Object fetchBasketPlacements$default(ASWCriteo aSWCriteo, String[] strArr, String str, String[] strArr2, Double[] dArr, Integer[] numArr, Continuation continuation, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchBasketPlacements");
        }
        if ((i11 & 2) != 0) {
            str = null;
        }
        if ((i11 & 4) != 0) {
            strArr2 = null;
        }
        return aSWCriteo.fetchBasketPlacements(strArr, str, strArr2, dArr, numArr, continuation);
    }

    public static /* synthetic */ Object fetchCategoryPlacements$default(ASWCriteo aSWCriteo, String str, String[] strArr, int i11, String str2, int i12, String str3, Continuation continuation, int i13, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchCategoryPlacements");
        }
        if ((i13 & 8) != 0) {
            str2 = null;
        }
        if ((i13 & 16) != 0) {
            i12 = 1;
        }
        if ((i13 & 32) != 0) {
            str3 = null;
        }
        return aSWCriteo.fetchCategoryPlacements(str, strArr, i11, str2, i12, str3, continuation);
    }

    public static /* synthetic */ Object fetchHomepagePlacements$default(ASWCriteo aSWCriteo, String str, Continuation continuation, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchHomepagePlacements");
        }
        if ((i11 & 1) != 0) {
            str = null;
        }
        return aSWCriteo.fetchHomepagePlacements(str, continuation);
    }

    public static /* synthetic */ Object fetchProductDetailPlacements$default(ASWCriteo aSWCriteo, int i11, String str, String str2, double d11, String str3, double d12, String str4, Continuation continuation, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchProductDetailPlacements");
        }
        if ((i12 & 16) != 0) {
            str3 = null;
        }
        if ((i12 & 64) != 0) {
            str4 = null;
        }
        return aSWCriteo.fetchProductDetailPlacements(i11, str, str2, d11, str3, d12, str4, continuation);
    }

    public static /* synthetic */ Object fetchSearchResultPlacements$default(ASWCriteo aSWCriteo, String str, String[] strArr, int i11, String str2, int i12, String str3, Continuation continuation, int i13, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchSearchResultPlacements");
        }
        if ((i13 & 8) != 0) {
            str2 = null;
        }
        if ((i13 & 16) != 0) {
            i12 = 1;
        }
        if ((i13 & 32) != 0) {
            str3 = null;
        }
        return aSWCriteo.fetchSearchResultPlacements(str, strArr, i11, str2, i12, str3, continuation);
    }

    public static /* synthetic */ Object fetchTrackTransactionPlacements$default(ASWCriteo aSWCriteo, String[] strArr, String str, Double[] dArr, Integer[] numArr, String str2, Continuation continuation, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchTrackTransactionPlacements");
        }
        if ((i11 & 2) != 0) {
            str = null;
        }
        return aSWCriteo.fetchTrackTransactionPlacements(strArr, str, dArr, numArr, str2, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object resolveDeviceIdentifiers(kotlin.coroutines.Continuation<? super l30.s<java.lang.String, java.lang.String>> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof q00.n
            if (r0 == 0) goto L13
            r0 = r8
            q00.n r0 = (q00.n) r0
            int r1 = r0.f62302d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f62302d = r1
            goto L18
        L13:
            q00.n r0 = new q00.n
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f62300b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f62302d
            java.lang.String r3 = "deviceIdProvider"
            r4 = 1
            java.lang.String r5 = ""
            r6 = 0
            if (r2 == 0) goto L38
            if (r2 != r4) goto L30
            com.ovolab.criteo.ASWCriteo r0 = r0.f62299a
            l30.v.b(r8)
            goto L78
        L30:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L38:
            l30.v.b(r8)
            r00.a r8 = r7.configuration
            if (r8 != 0) goto L44
            l30.s r8 = l30.z.a(r6, r6)
            return r8
        L44:
            boolean r8 = r8.f()
            if (r8 != 0) goto L4f
            l30.s r8 = l30.z.a(r6, r6)
            return r8
        L4f:
            r00.a r8 = r7.configuration
            if (r8 != 0) goto L59
            java.lang.String r8 = "configuration"
            kotlin.jvm.internal.s.y(r8)
            r8 = r6
        L59:
            boolean r8 = r8.d()
            if (r8 != 0) goto L64
            l30.s r8 = l30.z.a(r5, r5)
            return r8
        L64:
            s00.b r8 = r7.deviceIdProvider
            if (r8 != 0) goto L6c
            kotlin.jvm.internal.s.y(r3)
            r8 = r6
        L6c:
            r0.f62299a = r7
            r0.f62302d = r4
            java.lang.Object r8 = r8.a(r0)
            if (r8 != r1) goto L77
            return r1
        L77:
            r0 = r7
        L78:
            java.lang.String r8 = (java.lang.String) r8
            if (r8 == 0) goto L99
            int r1 = r8.length()
            if (r1 != 0) goto L83
            goto L99
        L83:
            s00.b r0 = r0.deviceIdProvider
            if (r0 != 0) goto L8b
            kotlin.jvm.internal.s.y(r3)
            goto L8c
        L8b:
            r6 = r0
        L8c:
            java.lang.String r0 = r6.b()
            if (r0 != 0) goto L93
            goto L94
        L93:
            r5 = r0
        L94:
            l30.s r8 = l30.z.a(r8, r5)
            return r8
        L99:
            l30.s r8 = l30.z.a(r5, r5)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ovolab.criteo.ASWCriteo.resolveDeviceIdentifiers(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object fetchBasketPlacements(java.lang.String[] r16, java.lang.String r17, java.lang.String[] r18, java.lang.Double[] r19, java.lang.Integer[] r20, kotlin.coroutines.Continuation<? super gk0.y<com.ovolab.criteo.model.CriteoDeliveryResponse>> r21) {
        /*
            r15 = this;
            r0 = r21
            boolean r1 = r0 instanceof q00.b
            if (r1 == 0) goto L15
            r1 = r0
            q00.b r1 = (q00.b) r1
            int r2 = r1.f62179c
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f62179c = r2
            goto L1a
        L15:
            q00.b r1 = new q00.b
            r1.<init>(r15, r0)
        L1a:
            java.lang.Object r0 = r1.f62177a
            java.lang.Object r10 = q30.b.f()
            int r2 = r1.f62179c
            java.lang.String r11 = "success(...)"
            r12 = 3
            r13 = 1
            r14 = 0
            if (r2 == 0) goto L37
            if (r2 != r13) goto L2f
            l30.v.b(r0)
            goto L67
        L2f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L37:
            l30.v.b(r0)
            boolean r0 = r15.isInitialized()
            if (r0 != 0) goto L4d
            com.ovolab.criteo.model.CriteoDeliveryResponse r0 = new com.ovolab.criteo.model.CriteoDeliveryResponse
            r0.<init>(r14, r14, r12, r14)
        L45:
            gk0.y r0 = gk0.y.k(r0)
            kotlin.jvm.internal.s.h(r0, r11)
            return r0
        L4d:
            q00.c r2 = new q00.c
            r9 = 0
            r3 = r15
            r4 = r16
            r6 = r17
            r5 = r18
            r7 = r19
            r8 = r20
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            r1.f62179c = r13
            java.lang.Object r0 = v00.b.b(r2, r1)
            if (r0 != r10) goto L67
            return r10
        L67:
            gk0.y r0 = (gk0.y) r0
            if (r0 != 0) goto L71
            com.ovolab.criteo.model.CriteoDeliveryResponse r0 = new com.ovolab.criteo.model.CriteoDeliveryResponse
            r0.<init>(r14, r14, r12, r14)
            goto L45
        L71:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ovolab.criteo.ASWCriteo.fetchBasketPlacements(java.lang.String[], java.lang.String, java.lang.String[], java.lang.Double[], java.lang.Integer[], kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object fetchCategoryPlacements(java.lang.String r17, java.lang.String[] r18, int r19, java.lang.String r20, int r21, java.lang.String r22, kotlin.coroutines.Continuation<? super gk0.y<com.ovolab.criteo.model.CriteoDeliveryResponse>> r23) {
        /*
            r16 = this;
            r0 = r23
            boolean r1 = r0 instanceof q00.d
            if (r1 == 0) goto L17
            r1 = r0
            q00.d r1 = (q00.d) r1
            int r2 = r1.f62200c
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.f62200c = r2
            r3 = r16
            goto L1e
        L17:
            q00.d r1 = new q00.d
            r3 = r16
            r1.<init>(r3, r0)
        L1e:
            java.lang.Object r0 = r1.f62198a
            java.lang.Object r11 = q30.b.f()
            int r2 = r1.f62200c
            java.lang.String r12 = "success(...)"
            r13 = 3
            r14 = 1
            r15 = 0
            if (r2 == 0) goto L3b
            if (r2 != r14) goto L33
            l30.v.b(r0)
            goto L6c
        L33:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3b:
            l30.v.b(r0)
            boolean r0 = r3.isInitialized()
            if (r0 != 0) goto L51
            com.ovolab.criteo.model.CriteoDeliveryResponse r0 = new com.ovolab.criteo.model.CriteoDeliveryResponse
            r0.<init>(r15, r15, r13, r15)
        L49:
            gk0.y r0 = gk0.y.k(r0)
            kotlin.jvm.internal.s.h(r0, r12)
            return r0
        L51:
            q00.e r2 = new q00.e
            r10 = 0
            r4 = r17
            r5 = r18
            r6 = r19
            r7 = r20
            r8 = r21
            r9 = r22
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            r1.f62200c = r14
            java.lang.Object r0 = v00.b.b(r2, r1)
            if (r0 != r11) goto L6c
            return r11
        L6c:
            gk0.y r0 = (gk0.y) r0
            if (r0 != 0) goto L76
            com.ovolab.criteo.model.CriteoDeliveryResponse r0 = new com.ovolab.criteo.model.CriteoDeliveryResponse
            r0.<init>(r15, r15, r13, r15)
            goto L49
        L76:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ovolab.criteo.ASWCriteo.fetchCategoryPlacements(java.lang.String, java.lang.String[], int, java.lang.String, int, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object fetchHomepagePlacements(java.lang.String r8, kotlin.coroutines.Continuation<? super gk0.y<com.ovolab.criteo.model.CriteoDeliveryResponse>> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof q00.f
            if (r0 == 0) goto L13
            r0 = r9
            q00.f r0 = (q00.f) r0
            int r1 = r0.f62222c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f62222c = r1
            goto L18
        L13:
            q00.f r0 = new q00.f
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f62220a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f62222c
            java.lang.String r3 = "success(...)"
            r4 = 3
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L35
            if (r2 != r5) goto L2d
            l30.v.b(r9)
            goto L59
        L2d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L35:
            l30.v.b(r9)
            boolean r9 = r7.isInitialized()
            if (r9 != 0) goto L4b
            com.ovolab.criteo.model.CriteoDeliveryResponse r8 = new com.ovolab.criteo.model.CriteoDeliveryResponse
            r8.<init>(r6, r6, r4, r6)
        L43:
            gk0.y r8 = gk0.y.k(r8)
            kotlin.jvm.internal.s.h(r8, r3)
            return r8
        L4b:
            q00.g r9 = new q00.g
            r9.<init>(r7, r8, r6)
            r0.f62222c = r5
            java.lang.Object r9 = v00.b.b(r9, r0)
            if (r9 != r1) goto L59
            return r1
        L59:
            gk0.y r9 = (gk0.y) r9
            if (r9 != 0) goto L63
            com.ovolab.criteo.model.CriteoDeliveryResponse r8 = new com.ovolab.criteo.model.CriteoDeliveryResponse
            r8.<init>(r6, r6, r4, r6)
            goto L43
        L63:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ovolab.criteo.ASWCriteo.fetchHomepagePlacements(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.String, java.util.List, kotlin.jvm.internal.DefaultConstructorMarker] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object fetchProductDetailPlacements(int r18, java.lang.String r19, java.lang.String r20, double r21, java.lang.String r23, double r24, java.lang.String r26, kotlin.coroutines.Continuation<? super gk0.y<com.ovolab.criteo.model.CriteoDeliveryResponse>> r27) {
        /*
            r17 = this;
            r0 = r27
            boolean r1 = r0 instanceof q00.h
            if (r1 == 0) goto L17
            r1 = r0
            q00.h r1 = (q00.h) r1
            int r2 = r1.f62235c
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.f62235c = r2
            r3 = r17
            goto L1e
        L17:
            q00.h r1 = new q00.h
            r3 = r17
            r1.<init>(r3, r0)
        L1e:
            java.lang.Object r0 = r1.f62233a
            java.lang.Object r14 = q30.b.f()
            int r2 = r1.f62235c
            java.lang.String r15 = "success(...)"
            r4 = 3
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L3e
            if (r2 != r5) goto L36
            l30.v.b(r0)
            r16 = r15
            r15 = r6
            goto L75
        L36:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3e:
            l30.v.b(r0)
            boolean r0 = r3.isInitialized()
            if (r0 != 0) goto L54
            com.ovolab.criteo.model.CriteoDeliveryResponse r0 = new com.ovolab.criteo.model.CriteoDeliveryResponse
            r0.<init>(r6, r6, r4, r6)
            gk0.y r0 = gk0.y.k(r0)
            kotlin.jvm.internal.s.h(r0, r15)
            return r0
        L54:
            q00.i r2 = new q00.i
            r13 = 0
            r4 = r18
            r7 = r21
            r9 = r23
            r10 = r24
            r12 = r26
            r0 = r5
            r16 = r15
            r5 = r19
            r15 = r6
            r6 = r20
            r2.<init>(r3, r4, r5, r6, r7, r9, r10, r12, r13)
            r1.f62235c = r0
            java.lang.Object r0 = v00.b.b(r2, r1)
            if (r0 != r14) goto L75
            return r14
        L75:
            gk0.y r0 = (gk0.y) r0
            if (r0 != 0) goto L88
            com.ovolab.criteo.model.CriteoDeliveryResponse r0 = new com.ovolab.criteo.model.CriteoDeliveryResponse
            r1 = 3
            r0.<init>(r15, r15, r1, r15)
            gk0.y r0 = gk0.y.k(r0)
            r1 = r16
            kotlin.jvm.internal.s.h(r0, r1)
        L88:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ovolab.criteo.ASWCriteo.fetchProductDetailPlacements(int, java.lang.String, java.lang.String, double, java.lang.String, double, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object fetchSearchResultPlacements(java.lang.String r17, java.lang.String[] r18, int r19, java.lang.String r20, int r21, java.lang.String r22, kotlin.coroutines.Continuation<? super gk0.y<com.ovolab.criteo.model.CriteoDeliveryResponse>> r23) {
        /*
            r16 = this;
            r0 = r23
            boolean r1 = r0 instanceof q00.j
            if (r1 == 0) goto L17
            r1 = r0
            q00.j r1 = (q00.j) r1
            int r2 = r1.f62258c
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.f62258c = r2
            r3 = r16
            goto L1e
        L17:
            q00.j r1 = new q00.j
            r3 = r16
            r1.<init>(r3, r0)
        L1e:
            java.lang.Object r0 = r1.f62256a
            java.lang.Object r11 = q30.b.f()
            int r2 = r1.f62258c
            java.lang.String r12 = "success(...)"
            r13 = 3
            r14 = 1
            r15 = 0
            if (r2 == 0) goto L3b
            if (r2 != r14) goto L33
            l30.v.b(r0)
            goto L6c
        L33:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3b:
            l30.v.b(r0)
            boolean r0 = r3.isInitialized()
            if (r0 != 0) goto L51
            com.ovolab.criteo.model.CriteoDeliveryResponse r0 = new com.ovolab.criteo.model.CriteoDeliveryResponse
            r0.<init>(r15, r15, r13, r15)
        L49:
            gk0.y r0 = gk0.y.k(r0)
            kotlin.jvm.internal.s.h(r0, r12)
            return r0
        L51:
            q00.k r2 = new q00.k
            r10 = 0
            r4 = r17
            r5 = r18
            r6 = r19
            r7 = r20
            r8 = r21
            r9 = r22
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            r1.f62258c = r14
            java.lang.Object r0 = v00.b.b(r2, r1)
            if (r0 != r11) goto L6c
            return r11
        L6c:
            gk0.y r0 = (gk0.y) r0
            if (r0 != 0) goto L76
            com.ovolab.criteo.model.CriteoDeliveryResponse r0 = new com.ovolab.criteo.model.CriteoDeliveryResponse
            r0.<init>(r15, r15, r13, r15)
            goto L49
        L76:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ovolab.criteo.ASWCriteo.fetchSearchResultPlacements(java.lang.String, java.lang.String[], int, java.lang.String, int, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object fetchTrackTransactionPlacements(java.lang.String[] r16, java.lang.String r17, java.lang.Double[] r18, java.lang.Integer[] r19, java.lang.String r20, kotlin.coroutines.Continuation<? super gk0.y<com.ovolab.criteo.model.CriteoDeliveryResponse>> r21) {
        /*
            r15 = this;
            r0 = r21
            boolean r1 = r0 instanceof q00.l
            if (r1 == 0) goto L15
            r1 = r0
            q00.l r1 = (q00.l) r1
            int r2 = r1.f62280c
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f62280c = r2
            goto L1a
        L15:
            q00.l r1 = new q00.l
            r1.<init>(r15, r0)
        L1a:
            java.lang.Object r0 = r1.f62278a
            java.lang.Object r10 = q30.b.f()
            int r2 = r1.f62280c
            java.lang.String r11 = "success(...)"
            r12 = 3
            r13 = 1
            r14 = 0
            if (r2 == 0) goto L37
            if (r2 != r13) goto L2f
            l30.v.b(r0)
            goto L67
        L2f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L37:
            l30.v.b(r0)
            boolean r0 = r15.isInitialized()
            if (r0 != 0) goto L4d
            com.ovolab.criteo.model.CriteoDeliveryResponse r0 = new com.ovolab.criteo.model.CriteoDeliveryResponse
            r0.<init>(r14, r14, r12, r14)
        L45:
            gk0.y r0 = gk0.y.k(r0)
            kotlin.jvm.internal.s.h(r0, r11)
            return r0
        L4d:
            q00.m r2 = new q00.m
            r9 = 0
            r3 = r15
            r4 = r16
            r5 = r17
            r6 = r18
            r7 = r19
            r8 = r20
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            r1.f62280c = r13
            java.lang.Object r0 = v00.b.b(r2, r1)
            if (r0 != r10) goto L67
            return r10
        L67:
            gk0.y r0 = (gk0.y) r0
            if (r0 != 0) goto L71
            com.ovolab.criteo.model.CriteoDeliveryResponse r0 = new com.ovolab.criteo.model.CriteoDeliveryResponse
            r0.<init>(r14, r14, r12, r14)
            goto L45
        L71:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ovolab.criteo.ASWCriteo.fetchTrackTransactionPlacements(java.lang.String[], java.lang.String, java.lang.Double[], java.lang.Integer[], java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void init(Context context, CriteoConfiguration configuration) {
        s.i(context, "context");
        s.i(configuration, "configuration");
        this.configuration = new r00.a(configuration);
        this.deviceIdProvider = new s00.a(context);
        CriteoService criteoServiceBuildCriteoApi = buildCriteoApi(configuration);
        this.criteoService = criteoServiceBuildCriteoApi;
        if (criteoServiceBuildCriteoApi == null) {
            s.y("criteoService");
            criteoServiceBuildCriteoApi = null;
        }
        this.criteoRepository = new CriteoRepository(criteoServiceBuildCriteoApi, configuration.isProdEnv());
        this.criteoLocalStorage = new t00.a(t00.b.a(context));
    }

    public final boolean isInitialized() {
        return (this.configuration == null || this.criteoRepository == null || this.criteoService == null || this.criteoLocalStorage == null || this.deviceIdProvider == null) ? false : true;
    }

    public final Object logBeacon(String str, Continuation<? super j0> continuation) {
        CriteoRepository criteoRepository = this.criteoRepository;
        if (criteoRepository == null) {
            s.y("criteoRepository");
            criteoRepository = null;
        }
        Object objLogBeacon = criteoRepository.logBeacon(str, continuation);
        return objLogBeacon == q30.b.f() ? objLogBeacon : j0.f45804a;
    }

    public final void setCustomCookies(String cookies) {
        r00.a aVar = this.configuration;
        if (aVar == null) {
            s.y("configuration");
            aVar = null;
        }
        aVar.g(cookies);
    }

    public final void setCustomerId(String id2) {
        r00.a aVar = this.configuration;
        if (aVar == null) {
            s.y("configuration");
            aVar = null;
        }
        aVar.h(id2);
    }

    public final void setNoLog(boolean enabled) {
        r00.a aVar = this.configuration;
        if (aVar == null) {
            s.y("configuration");
            aVar = null;
        }
        aVar.i(enabled);
    }

    public final void setOneTrustPermission(boolean value) {
        r00.a aVar = this.configuration;
        if (aVar == null) {
            s.y("configuration");
            aVar = null;
        }
        aVar.j(value);
    }
}
