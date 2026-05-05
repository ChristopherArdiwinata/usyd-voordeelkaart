package com.ovolab.criteo.repository;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.ovolab.criteo.api.CriteoService;
import com.ovolab.criteo.model.CriteoDeliveryResponse;
import com.ovolab.criteo.model.CriteoEventType;
import com.ovolab.criteo.model.CriteoPageId;
import com.ovolab.criteo.request.CriteoDeliveryTrackTransactionQuery;
import com.ovolab.criteo.request.CriteoDeliveryViewBasketQuery;
import com.ovolab.criteo.request.CriteoDeliveryViewCategoryRequest;
import com.ovolab.criteo.request.CriteoDeliveryViewHomeRequest;
import com.ovolab.criteo.request.CriteoDeliveryViewItemQuery;
import com.ovolab.criteo.request.CriteoDeliveryViewSearchResultQuery;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d;
import gk0.y;
import kotlin.Metadata;
import kotlin.collections.n;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import v00.b;

/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007Jx\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0086@¢\u0006\u0004\b\u0014\u0010\u0015J¬\u0001\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0016\u001a\u00020\b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u00172\u0006\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u001b\u001a\u00020\u00192\b\b\u0002\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0086@¢\u0006\u0004\b\u001d\u0010\u001eJ¬\u0001\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u001f\u001a\u00020\b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u00172\u0006\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u001b\u001a\u00020\u00192\b\b\u0002\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0086@¢\u0006\u0004\b \u0010\u001eJ²\u0001\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u00172\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00172\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u00172\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00190\u00172\b\b\u0002\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0086@¢\u0006\u0004\b%\u0010&Jª\u0001\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u00172\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u00172\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00190\u00172\u0006\u0010'\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0086@¢\u0006\u0004\b(\u0010)J®\u0001\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010*\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\b2\u0006\u0010+\u001a\u00020\"2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010#\u001a\u00020\"2\b\b\u0002\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0086@¢\u0006\u0004\b,\u0010-J\u0018\u00100\u001a\u00020/2\u0006\u0010.\u001a\u00020\bH\u0086@¢\u0006\u0004\b0\u00101R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00102R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00103¨\u00064"}, d2 = {"Lcom/ovolab/criteo/repository/CriteoRepository;", "", "Lcom/ovolab/criteo/api/CriteoService;", "criteoService", "", "isProdEnv", "<init>", "(Lcom/ovolab/criteo/api/CriteoService;Z)V", "", "pageId", "hasOneTrustPermission", "criteoPartnerId", "customerId", "retailerVisitorId", "noLog", "customCookies", "deviceId", "deviceIdType", "Lgk0/y;", "Lcom/ovolab/criteo/model/CriteoDeliveryResponse;", "fetchHomepagePlacements", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "category", "", "item", "", "listSize", "pageNumber", "filters", "fetchCategoryPlacements", "(Ljava/lang/String;[Ljava/lang/String;ILjava/lang/String;IZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "keywords", "fetchSearchResultPlacements", "parentItem", "", "price", "quantity", "fetchBasketPlacements", "([Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Double;[Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "transactionId", "fetchTrackTransactionPlacements", "([Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Double;[Ljava/lang/Integer;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "availability", "listPrice", "fetchProductDetailPlacements", "(ILjava/lang/String;Ljava/lang/String;DLjava/lang/String;DZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "url", "Ll30/j0;", "logBeacon", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/criteo/api/CriteoService;", "Z", "criteo_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class CriteoRepository {
    private final CriteoService criteoService;
    private final boolean isProdEnv;

    public CriteoRepository(CriteoService criteoService, boolean z11) {
        s.i(criteoService, "criteoService");
        this.criteoService = criteoService;
        this.isProdEnv = z11;
    }

    public static /* synthetic */ Object fetchHomepagePlacements$default(CriteoRepository criteoRepository, String str, boolean z11, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        if ((i11 & 2) != 0) {
            z11 = true;
        }
        if ((i11 & 8) != 0) {
            str3 = null;
        }
        if ((i11 & 32) != 0) {
            str5 = null;
        }
        if ((i11 & 64) != 0) {
            str6 = null;
        }
        if ((i11 & 128) != 0) {
            str7 = null;
        }
        if ((i11 & 256) != 0) {
            str8 = null;
        }
        return criteoRepository.fetchHomepagePlacements(str, z11, str2, str3, str4, str5, str6, str7, str8, continuation);
    }

    public final Object fetchBasketPlacements(String[] strArr, String[] strArr2, String str, Double[] dArr, Integer[] numArr, boolean z11, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Continuation<? super y<CriteoDeliveryResponse>> continuation) {
        return this.criteoService.fetchDeliveryAPI(str6, b.c(new CriteoDeliveryViewBasketQuery(z11 ? d.R2 : "1", str2, str3, CriteoEventType.VIEW_BASKET.getType(), n.J0(strArr, "|", null, null, 0, null, null, 62, null), strArr2 != null ? n.J0(strArr2, "|", null, null, 0, null, null, 62, null) : null, str == null ? CriteoPageId.b.f21521a.getValue() : str, n.J0(dArr, "|", null, null, 0, null, null, 62, null), n.J0(numArr, "|", null, null, 0, null, null, 62, null), str4, str5, str7, str8)), continuation);
    }

    public final Object fetchCategoryPlacements(String str, String[] strArr, int i11, String str2, int i12, boolean z11, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Continuation<? super y<CriteoDeliveryResponse>> continuation) {
        return this.criteoService.fetchDeliveryAPI(str8, b.c(new CriteoDeliveryViewCategoryRequest(z11 ? d.R2 : "1", str, str3, str4, CriteoEventType.VIEW_CATEGORY.getType(), str7, n.J0(strArr, "|", null, null, 0, null, null, 62, null), String.valueOf(i11), str2 == null ? CriteoPageId.c.f21522a.getValue() : str2, String.valueOf(i12), str5, str6, str9, str10)), continuation);
    }

    public final Object fetchHomepagePlacements(String str, boolean z11, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Continuation<? super y<CriteoDeliveryResponse>> continuation) {
        CriteoService criteoService = this.criteoService;
        String str9 = z11 ? d.R2 : "1";
        String type = CriteoEventType.VIEW_HOME.getType();
        if (str == null) {
            str = CriteoPageId.d.f21523a.getValue();
        }
        return criteoService.fetchDeliveryAPI(str6, b.c(new CriteoDeliveryViewHomeRequest(str9, str2, str3, type, str, str4, str5, str7, str8)), continuation);
    }

    public final Object fetchProductDetailPlacements(int i11, String str, String str2, double d11, String str3, double d12, boolean z11, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, Continuation<? super y<CriteoDeliveryResponse>> continuation) {
        return this.criteoService.fetchDeliveryAPI(str8, b.c(new CriteoDeliveryViewItemQuery(String.valueOf(i11), z11 ? d.R2 : "1", str4, str5, CriteoEventType.VIEW_ITEM.getType(), str, str2, d11, str3 == null ? CriteoPageId.e.f21524a.getValue() : str3, d12, str6, str7, str9, str10, str11)), continuation);
    }

    public final Object fetchSearchResultPlacements(String str, String[] strArr, int i11, String str2, int i12, boolean z11, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Continuation<? super y<CriteoDeliveryResponse>> continuation) {
        return this.criteoService.fetchDeliveryAPI(str8, b.c(new CriteoDeliveryViewSearchResultQuery(z11 ? d.R2 : "1", str3, str4, CriteoEventType.VIEW_SEARCH_RESULT.getType(), str7, str, n.J0(strArr, "|", null, null, 0, null, null, 62, null), String.valueOf(i11), str2 == null ? CriteoPageId.f.f21525a.getValue() : str2, String.valueOf(i12), str5, str6, str9, str10)), continuation);
    }

    public final Object fetchTrackTransactionPlacements(String[] strArr, String str, Double[] dArr, Integer[] numArr, String str2, boolean z11, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Continuation<? super y<CriteoDeliveryResponse>> continuation) {
        return this.criteoService.fetchDeliveryAPI(str7, b.c(new CriteoDeliveryTrackTransactionQuery(z11 ? d.R2 : "1", str3, null, str4, CriteoEventType.TRACK_TRANSACTION.getType(), n.J0(strArr, "|", null, null, 0, null, null, 62, null), str == null ? CriteoPageId.a.f21520a.getValue() : str, n.J0(dArr, "|", null, null, 0, null, null, 62, null), n.J0(numArr, "|", null, null, 0, null, null, 62, null), str5, str2, str6, str8, str9, 4, null)), continuation);
    }

    public final Object logBeacon(String str, Continuation<? super j0> continuation) {
        Object objGenericGet = this.criteoService.genericGet(str, continuation);
        return objGenericGet == q30.b.f() ? objGenericGet : j0.f45804a;
    }

    public /* synthetic */ CriteoRepository(CriteoService criteoService, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(criteoService, (i11 & 2) != 0 ? false : z11);
    }
}
