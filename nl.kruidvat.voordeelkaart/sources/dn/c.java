package dn;

import android.net.Uri;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import en.c;
import f70.e1;
import f70.k;
import f70.o0;
import f70.p0;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import z30.p;
import zm.CatalogItem;
import zm.PixelObject;
import zm.d;
import zm.h;

/* JADX INFO: compiled from: PixelProcessor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0005\u0010\u0003J;\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t0\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ;\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t0\bH\u0002¢\u0006\u0004\b\r\u0010\fJ;\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t0\bH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001a¨\u0006\u001c"}, d2 = {"Ldn/c;", "", "<init>", "()V", "Ll30/j0;", "c", "Lzm/f;", "pixelObject", "", "", "queryMap", "f", "(Lzm/f;Ljava/util/Map;)Ljava/util/Map;", "e", "d", "g", "(Lzm/f;)V", "Lcn/a;", "a", "Lcn/a;", "restClient", "Lfn/a;", "b", "Lfn/a;", "pixelValidator", "Ldn/b;", "Ldn/b;", "pageViewPixelFormatter", "discovery-android-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final cn.a restClient = new cn.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final fn.a pixelValidator = new fn.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final dn.b pageViewPixelFormatter = new dn.b();

    /* JADX INFO: compiled from: PixelProcessor.kt */
    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\u0001J%\u0010\u0006\u001a\u00020\u00052\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0017¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\b\u001a\u00020\u00052\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002H\u0017¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"dn/c$a", "Len/c$a;", "", "", "element", "Ll30/j0;", "c", "(Ljava/util/Map;)V", "d", "discovery-android-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements c.a<Map<String, String>> {
        a() {
        }

        @Override // en.c.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(Map<String, String> element) {
            s.i(element, "element");
            c.this.c();
        }

        @Override // en.c.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(Map<String, String> element) {
            c.this.c();
        }
    }

    /* JADX INFO: compiled from: PixelProcessor.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f24387a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f24388b;

        static {
            int[] iArr = new int[h.values().length];
            try {
                iArr[h.PAGE_VIEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[h.EVENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f24387a = iArr;
            int[] iArr2 = new int[d.values().length];
            try {
                iArr2[d.HOME_PAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[d.PRODUCT_PAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[d.CONTENT_PAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[d.SEARCH_PAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[d.CATEGORY_PAGE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[d.CONVERSION.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            f24388b = iArr2;
        }
    }

    /* JADX INFO: renamed from: dn.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PixelProcessor.kt */
    @f(c = "com.bloomreach.discovery.pixel.processpixel.PixelProcessor$performApi$1", f = "PixelProcessor.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 8, 0})
    static final class C0342c extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24389a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Uri.Builder f24391c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0342c(Uri.Builder builder, Continuation<? super C0342c> continuation) {
            super(2, continuation);
            this.f24391c = builder;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return c.this.new C0342c(this.f24391c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((C0342c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws Exception {
            q30.b.f();
            if (this.f24389a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            c.this.restClient.a(this.f24391c);
            en.d.f26643a.d();
            return j0.f45804a;
        }
    }

    public c() {
        en.d.f26643a.c().g(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        Map<String, String> mapB = en.d.f26643a.b();
        if (mapB != null) {
            k.d(p0.a(e1.b()), null, null, new C0342c(dn.a.f24382a.f(mapB), null), 3, null);
        }
    }

    private final Map<String, String> d(PixelObject pixelObject, Map<String, String> queryMap) {
        ym.a aVar = ym.a.f90898a;
        queryMap.put("acct_id", aVar.e().getAccountId());
        dn.a aVar2 = dn.a.f24382a;
        queryMap.put("cookie2", aVar2.c(aVar.e().getUuid(), aVar.e().getVisitorType()));
        queryMap.put("rand", aVar2.e());
        queryMap.put("type", pixelObject.getType().getType());
        queryMap.put("ptype", pixelObject.getPType().getPType());
        if (aVar.e().getTestData()) {
            queryMap.put("test_data", String.valueOf(aVar.e().getTestData()));
        }
        queryMap.put(OTUXParamsKeys.OT_UX_TITLE, pixelObject.getTitle());
        queryMap.put("url", aVar2.d(aVar.e().getBaseUrl(), pixelObject.getPType().getPType(), pixelObject.getTitle(), pixelObject.getBrPSuggQ()));
        queryMap.put("ref", pixelObject.getRef());
        String userId = aVar.e().getUserId();
        if (userId != null && userId.length() != 0) {
            queryMap.put("user_id", aVar.e().getUserId());
        }
        String customerTier = aVar.e().getCustomerTier();
        if (customerTier != null && customerTier.length() != 0) {
            queryMap.put("customer_tier", aVar.e().getCustomerTier());
        }
        String customerCountry = aVar.e().getCustomerCountry();
        if (customerCountry != null && customerCountry.length() != 0) {
            queryMap.put("customer_country", aVar.e().getCustomerCountry());
        }
        String customerGeo = aVar.e().getCustomerGeo();
        if (customerGeo != null && customerGeo.length() != 0) {
            queryMap.put("customer_geo", aVar.e().getCustomerGeo());
        }
        String customerProfile = aVar.e().getCustomerProfile();
        if (customerProfile != null && customerProfile.length() != 0) {
            queryMap.put("customer_profile", aVar.e().getCustomerProfile());
        }
        String viewId = aVar.e().getViewId();
        if (viewId != null && viewId.length() != 0) {
            queryMap.put("view_id", aVar.e().getViewId());
        }
        String currency = aVar.e().getCurrency();
        if (currency != null && currency.length() != 0) {
            queryMap.put("currency", aVar.e().getCurrency());
        }
        String domainKey = aVar.e().getDomainKey();
        if (domainKey != null && domainKey.length() != 0) {
            queryMap.put("domain_key", aVar.e().getDomainKey());
        }
        if (aVar.e().getDebugMode()) {
            queryMap.put("debug", String.valueOf(aVar.e().getDebugMode()));
        }
        String abTest = aVar.e().getAbTest();
        if (abTest != null && abTest.length() != 0) {
            queryMap.put("abtest", aVar.e().getAbTest());
        }
        return queryMap;
    }

    private final Map<String, String> e(PixelObject pixelObject, Map<String, String> queryMap) {
        zm.c group = pixelObject.getGroup();
        queryMap.put("group", group != null ? group.getGroup() : null);
        queryMap.put("etype", pixelObject.getEType());
        String prodId = pixelObject.getProdId();
        if (prodId != null && prodId.length() != 0) {
            queryMap.put("prod_id", pixelObject.getProdId());
        }
        String prodName = pixelObject.getProdName();
        if (prodName != null && prodName.length() != 0) {
            queryMap.put("prod_name", pixelObject.getProdName());
        }
        String prodSku = pixelObject.getProdSku();
        if (prodSku != null && prodSku.length() != 0) {
            queryMap.put("sku", pixelObject.getProdSku());
        }
        String prodCollectionId = pixelObject.getProdCollectionId();
        if (prodCollectionId != null && prodCollectionId.length() != 0) {
            queryMap.put("prod_collection_id", pixelObject.getProdCollectionId());
        }
        String searchTerm = pixelObject.getSearchTerm();
        if (searchTerm != null && searchTerm.length() != 0) {
            queryMap.put("q", pixelObject.getSearchTerm());
        }
        String typedTerm = pixelObject.getTypedTerm();
        if (typedTerm != null && typedTerm.length() != 0) {
            queryMap.put("aq", pixelObject.getTypedTerm());
        }
        List<CatalogItem> listF = pixelObject.f();
        if (listF != null && !listF.isEmpty()) {
            queryMap.put("catalogs", dn.a.f24382a.b(pixelObject.f()));
        }
        return queryMap;
    }

    private final Map<String, String> f(PixelObject pixelObject, Map<String, String> queryMap) {
        int i11 = b.f24388b[pixelObject.getPType().ordinal()];
        if (i11 == 2) {
            return this.pageViewPixelFormatter.e(pixelObject, queryMap);
        }
        if (i11 == 3) {
            return this.pageViewPixelFormatter.b(pixelObject, queryMap);
        }
        if (i11 != 4) {
            return i11 != 5 ? i11 != 6 ? queryMap : this.pageViewPixelFormatter.d(pixelObject, queryMap) : this.pageViewPixelFormatter.a(pixelObject, queryMap);
        }
        List<CatalogItem> listF = pixelObject.f();
        return (listF == null || listF.isEmpty()) ? this.pageViewPixelFormatter.f(pixelObject, queryMap) : this.pageViewPixelFormatter.c(pixelObject, queryMap);
    }

    public final void g(PixelObject pixelObject) {
        s.i(pixelObject, "pixelObject");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        d(pixelObject, linkedHashMap);
        int i11 = b.f24387a[pixelObject.getType().ordinal()];
        if (i11 == 1) {
            f(pixelObject, linkedHashMap);
        } else if (i11 == 2) {
            e(pixelObject, linkedHashMap);
        }
        if (ym.a.f90898a.e().getDebugMode()) {
            this.pixelValidator.e(linkedHashMap);
        }
        en.d.f26643a.a(linkedHashMap);
    }
}
