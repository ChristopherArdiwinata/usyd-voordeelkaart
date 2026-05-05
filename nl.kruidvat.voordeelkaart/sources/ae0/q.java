package ae0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.ImageResource;
import com.ovolab.asw.consumer2.network.model.promotion.PromotionTile;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.List;
import kotlin.C3042h7;
import kotlin.C3353j2;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3837g5;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import n5.g;
import o4.m;
import t2.a4;
import t2.e2;
import t2.e3;
import t2.g2;
import t2.h3;
import t2.q3;
import t2.t3;
import t2.u3;
import t2.x3;
import v4.r1;
import xc0.v1;
import xc0.x1;

/* JADX INFO: compiled from: CategoryPromotionsDetailScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u008f\u0001\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\n26\u0010\u000f\u001a2\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b0\fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0083\u0001\u0010\u0014\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u000626\u0010\u000f\u001a2\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b0\fH\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0017²\u0006\f\u0010\u0016\u001a\u00020\r8\nX\u008a\u0084\u0002"}, d2 = {"Lo4/m;", "modifier", "", "category", "Lae0/f;", "uiState", "Lkotlin/Function2;", "", "Ll30/j0;", "onTileClick", "Lkotlin/Function1;", "isPageScrolled", "Lkotlin/Function6;", "", "Ld80/b;", "onTrackPromo", "h", "(Lo4/m;Ljava/lang/String;Lae0/f;Lz30/p;Lz30/l;Lz30/t;Lz3/q;II)V", "Lv2/z0;", "lazyGridState", "e", "(Lo4/m;Ljava/lang/String;Lae0/f;Lv2/z0;Lz30/p;Lz30/t;Lz3/q;II)V", "scrollOffset", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q {

    /* JADX INFO: compiled from: CategoryPromotionsDetailScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements z30.l<Boolean, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.t<String, String, Integer, String, String, d80.b, l30.j0> f1939a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PromotionTile f1940b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f1941c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ List<List<PromotionTile>> f1942d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ List<PromotionTile> f1943e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f1944f;

        /* JADX WARN: Multi-variable type inference failed */
        a(z30.t<? super String, ? super String, ? super Integer, ? super String, ? super String, ? super d80.b, l30.j0> tVar, PromotionTile promotionTile, int i11, List<? extends List<PromotionTile>> list, List<PromotionTile> list2, String str) {
            this.f1939a = tVar;
            this.f1940b = promotionTile;
            this.f1941c = i11;
            this.f1942d = list;
            this.f1943e = list2;
            this.f1944f = str;
        }

        public final void a(boolean z11) {
            if (z11) {
                z30.t<String, String, Integer, String, String, d80.b, l30.j0> tVar = this.f1939a;
                d80.a aVar = d80.a.f23479a;
                String strC = aVar.c(this.f1940b.getLocalizedUrlLink());
                String title = this.f1940b.getTitle();
                if (title == null) {
                    title = "";
                }
                Integer numValueOf = Integer.valueOf(this.f1941c + this.f1942d.indexOf(this.f1943e));
                String str = "plp_" + this.f1944f + "_banner";
                ImageResource image = this.f1940b.getImage();
                tVar.j(strC, title, numValueOf, str, aVar.b(image != null ? image.getUrl() : null), d80.b.VIEW);
            }
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(Boolean bool) {
            a(bool.booleanValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CategoryPromotionsDetailScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements z30.l<String, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.t<String, String, Integer, String, String, d80.b, l30.j0> f1945a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PromotionTile f1946b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f1947c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ List<List<PromotionTile>> f1948d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ List<PromotionTile> f1949e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f1950f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ z30.p<Boolean, String, l30.j0> f1951g;

        /* JADX WARN: Multi-variable type inference failed */
        b(z30.t<? super String, ? super String, ? super Integer, ? super String, ? super String, ? super d80.b, l30.j0> tVar, PromotionTile promotionTile, int i11, List<? extends List<PromotionTile>> list, List<PromotionTile> list2, String str, z30.p<? super Boolean, ? super String, l30.j0> pVar) {
            this.f1945a = tVar;
            this.f1946b = promotionTile;
            this.f1947c = i11;
            this.f1948d = list;
            this.f1949e = list2;
            this.f1950f = str;
            this.f1951g = pVar;
        }

        public final void a(String it) {
            kotlin.jvm.internal.s.i(it, "it");
            z30.t<String, String, Integer, String, String, d80.b, l30.j0> tVar = this.f1945a;
            d80.a aVar = d80.a.f23479a;
            String strC = aVar.c(this.f1946b.getLocalizedUrlLink());
            String title = this.f1946b.getTitle();
            if (title == null) {
                title = "";
            }
            Integer numValueOf = Integer.valueOf(this.f1947c + this.f1948d.indexOf(this.f1949e));
            String str = "plp_" + this.f1950f + "_banner";
            ImageResource image = this.f1946b.getImage();
            tVar.j(strC, title, numValueOf, str, aVar.b(image != null ? image.getUrl() : null), d80.b.SELECT);
            z30.p<Boolean, String, l30.j0> pVar = this.f1951g;
            Boolean storeOnly = this.f1946b.getStoreOnly();
            pVar.invoke(Boolean.valueOf(storeOnly != null ? storeOnly.booleanValue() : false), it);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(String str) {
            a(str);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements z30.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f1952a = new c();

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(List<? extends PromotionTile> list) {
            return null;
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d implements z30.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.l f1953a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f1954b;

        public d(z30.l lVar, List list) {
            this.f1953a = lVar;
            this.f1954b = list;
        }

        public final Object a(int i11) {
            return this.f1953a.invoke(this.f1954b.get(i11));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e implements z30.r<v2.f, Integer, InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f1955a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.t f1956b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f1957c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f1958d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.p f1959e;

        public e(List list, z30.t tVar, List list2, String str, z30.p pVar) {
            this.f1955a = list;
            this.f1956b = tVar;
            this.f1957c = list2;
            this.f1958d = str;
            this.f1959e = pVar;
        }

        public final void a(v2.f fVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
            o4.m mVar;
            ee0.a1 a1Var;
            boolean z11;
            int i13;
            List list;
            int i14;
            e eVar = this;
            InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
            int i15 = (i12 & 6) == 0 ? i12 | (interfaceC3901q2.X(fVar) ? 4 : 2) : i12;
            if ((i12 & 48) == 0) {
                i15 |= interfaceC3901q2.d(i11) ? 32 : 16;
            }
            int i16 = 1;
            int i17 = 0;
            if (!interfaceC3901q2.q((i15 & 147) != 146, i15 & 1)) {
                interfaceC3901q2.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(802480018, i15, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
            }
            List list2 = (List) eVar.f1955a.get(i11);
            interfaceC3901q2.Y(652689761);
            String str = null;
            o4.m mVarA = e2.a(x3.h(o4.m.INSTANCE, 0.0f, 1, null), g2.Min);
            InterfaceC2455v0 interfaceC2455v0B = q3.b(t2.j.f70622a.j(), o4.e.INSTANCE.l(), interfaceC3901q2, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q2.t();
            o4.m mVarE = o4.k.e(interfaceC3901q2, mVarA);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
            if (interfaceC3901q2.l() == null) {
                C3873m.d();
            }
            interfaceC3901q2.J();
            if (interfaceC3901q2.getInserting()) {
                interfaceC3901q2.M(aVarB);
            } else {
                interfaceC3901q2.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q2);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0B, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            u3 u3Var = u3.f70811a;
            interfaceC3901q2.Y(1798393915);
            int i18 = 0;
            for (Object obj : list2) {
                int i19 = i18 + 1;
                if (i18 < 0) {
                    kotlin.collections.u.x();
                }
                PromotionTile promotionTile = (PromotionTile) obj;
                m.Companion companion2 = o4.m.INSTANCE;
                o4.m mVarE2 = t3.e(u3Var, companion2, 1.0f, false, 2, null);
                u3 u3Var2 = u3Var;
                InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901q2, i17);
                int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901q2, i17));
                InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q2.t();
                o4.m mVarE3 = o4.k.e(interfaceC3901q2, mVarE2);
                g.Companion companion3 = n5.g.INSTANCE;
                z30.a<n5.g> aVarB2 = companion3.b();
                if (interfaceC3901q2.l() == null) {
                    C3873m.d();
                }
                interfaceC3901q2.J();
                if (interfaceC3901q2.getInserting()) {
                    interfaceC3901q2.M(aVarB2);
                } else {
                    interfaceC3901q2.u();
                }
                InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901q2);
                C3970z5.i(interfaceC3901qC2, interfaceC2455v0A, companion3.d());
                C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion3.f());
                C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion3.c());
                C3970z5.g(interfaceC3901qC2, companion3.a());
                C3970z5.i(interfaceC3901qC2, mVarE3, companion3.e());
                t2.j0 j0Var = t2.j0.f70646a;
                String title = promotionTile.getTitle();
                String subTitle = promotionTile.getSubTitle();
                String localizedUrlLink = promotionTile.getLocalizedUrlLink();
                String availabilityText = promotionTile.getAvailabilityText();
                String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.categories_offer_action, interfaceC3901q2, 6);
                ImageResource image = promotionTile.getImage();
                String strC = x1.c(image != null ? image.getUrl() : str, interfaceC3901q2, i17);
                o4.m mVarD = x3.d(companion2, 0.0f, i16, str);
                ee0.a1 a1Var2 = ee0.a1.HEIGHT;
                boolean zX = interfaceC3901q2.X(eVar.f1956b) | interfaceC3901q2.G(promotionTile) | interfaceC3901q2.d(i18) | interfaceC3901q2.G(eVar.f1957c) | interfaceC3901q2.G(list2) | interfaceC3901q2.X(eVar.f1958d);
                Object objE = interfaceC3901q2.E();
                if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                    mVar = mVarD;
                    a1Var = a1Var2;
                    a aVar = new a(eVar.f1956b, promotionTile, i18, eVar.f1957c, list2, eVar.f1958d);
                    interfaceC3901q2.w(aVar);
                    objE = aVar;
                } else {
                    mVar = mVarD;
                    a1Var = a1Var2;
                }
                o4.m mVarU = ee0.l0.u(mVar, 99, a1Var, (z30.l) objE);
                boolean zX2 = interfaceC3901q2.X(eVar.f1956b) | interfaceC3901q2.G(promotionTile) | interfaceC3901q2.d(i18) | interfaceC3901q2.G(eVar.f1957c) | interfaceC3901q2.G(list2) | interfaceC3901q2.X(eVar.f1958d) | interfaceC3901q2.X(eVar.f1959e);
                Object objE2 = interfaceC3901q2.E();
                if (zX2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                    z11 = false;
                    objE2 = new b(eVar.f1956b, promotionTile, i18, eVar.f1957c, list2, eVar.f1958d, eVar.f1959e);
                    i13 = i18;
                    list = list2;
                    interfaceC3901q2.w(objE2);
                } else {
                    i13 = i18;
                    list = list2;
                    z11 = false;
                }
                v1.n(mVarU, null, title, null, subTitle, strC, null, strB, localizedUrlLink, null, null, false, false, true, false, true, availabilityText, true, false, false, (z30.l) objE2, null, interfaceC3901q, 0, 12782592, 0, 2907722);
                interfaceC3901q2 = interfaceC3901q;
                C3353j2.h(null, 0.0f, ce0.a.j(), interfaceC3901q2, 384, 3);
                interfaceC3901q2.y();
                if (i13 == 0) {
                    interfaceC3901q2.Y(1551511046);
                    C3353j2.k(null, 0.0f, ce0.a.j(), interfaceC3901q2, 384, 3);
                } else {
                    interfaceC3901q2.Y(1544825617);
                }
                interfaceC3901q2.R();
                if (list.size() == 1) {
                    interfaceC3901q2.Y(1551670603);
                    u3Var = u3Var2;
                    i14 = 0;
                    a4.a(t3.e(u3Var, companion2, 1.0f, false, 2, null), interfaceC3901q2, 0);
                } else {
                    u3Var = u3Var2;
                    i14 = 0;
                    interfaceC3901q2.Y(1544825617);
                }
                interfaceC3901q2.R();
                i16 = 1;
                i17 = i14;
                i18 = i19;
                list2 = list;
                str = null;
                eVar = this;
            }
            interfaceC3901q2.R();
            interfaceC3901q2.y();
            interfaceC3901q2.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.r
        public /* bridge */ /* synthetic */ l30.j0 f(v2.f fVar, Integer num, InterfaceC3901q interfaceC3901q, Integer num2) {
            a(fVar, num.intValue(), interfaceC3901q, num2.intValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CategoryPromotionsDetailScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.taxonomy.CategoryPromotionsDetailScreenKt$CategoryPromotionsDetailScreen$1$1", f = "CategoryPromotionsDetailScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class f extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1960a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<Boolean, l30.j0> f1961b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<Integer> f1962c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        f(z30.l<? super Boolean, l30.j0> lVar, InterfaceC3928t5<Integer> interfaceC3928t5, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f1961b = lVar;
            this.f1962c = interfaceC3928t5;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new f(this.f1961b, this.f1962c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((f) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f1960a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            this.f1961b.invoke(kotlin.coroutines.jvm.internal.b.a(q.j(this.f1962c) > 0));
            return l30.j0.f45804a;
        }
    }

    private static final void e(o4.m mVar, final String str, final CategoryDetailState categoryDetailState, final v2.z0 z0Var, final z30.p<? super Boolean, ? super String, l30.j0> pVar, final z30.t<? super String, ? super String, ? super Integer, ? super String, ? super String, ? super d80.b, l30.j0> tVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        CategoryDetailState categoryDetailState2;
        final o4.m mVar3;
        int i14;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(858586907);
        int i15 = i12 & 1;
        if (i15 != 0) {
            i13 = i11 | 6;
            mVar2 = mVar;
        } else if ((i11 & 6) == 0) {
            mVar2 = mVar;
            i13 = (interfaceC3901qJ.X(mVar2) ? 4 : 2) | i11;
        } else {
            mVar2 = mVar;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.X(str) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            categoryDetailState2 = categoryDetailState;
            i13 |= interfaceC3901qJ.G(categoryDetailState2) ? 256 : 128;
        } else {
            categoryDetailState2 = categoryDetailState;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.X(z0Var) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i13 |= interfaceC3901qJ.G(pVar) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(tVar) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((74899 & i13) != 74898, i13 & 1)) {
            mVar3 = i15 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(858586907, i13, -1, "nl.kruidvat.customer.app.ui.taxonomy.CategoryPromotionsDetailContentComposable (CategoryPromotionsDetailScreen.kt:76)");
            }
            o4.m mVarF = x3.f(mVar3, 0.0f, 1, null);
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(o4.e.INSTANCE.o(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarF);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.y yVar = t2.y.f70889a;
            final List<PromotionTile> listC = categoryDetailState2.c();
            if (listC == null) {
                interfaceC3901qJ.Y(-566900810);
                interfaceC3901qJ.R();
                i14 = 1;
            } else {
                interfaceC3901qJ.Y(-566900809);
                o4.m mVarF2 = x3.f(o4.m.INSTANCE, 0.0f, 1, null);
                float f11 = 16;
                h3 h3VarI = e3.i(0.0f, l6.i.j(f11), 0.0f, l6.i.j(f11), 5, null);
                boolean zG = ((458752 & i13) == 131072) | interfaceC3901qJ.G(listC) | ((i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32) | ((57344 & i13) == 16384);
                Object objE = interfaceC3901qJ.E();
                if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.l() { // from class: ae0.m
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return q.f(listC, tVar, str, pVar, (v2.r0) obj);
                        }
                    };
                    interfaceC3901qJ.w(objE);
                }
                int i16 = ((i13 >> 6) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | 390;
                i14 = 1;
                v2.e.d(mVarF2, z0Var, h3VarI, false, null, null, null, false, null, (z30.l) objE, interfaceC3901qJ, i16, 504);
                interfaceC3901qJ = interfaceC3901qJ;
                interfaceC3901qJ.R();
            }
            if (categoryDetailState.getIsLoading()) {
                interfaceC3901qJ.Y(-563303600);
                C3042h7.b(n2.j.d(x3.f(o4.m.INSTANCE, 0.0f, i14, null), r1.n(r1.INSTANCE.i(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), 0L, l6.i.j(40), 0.0f, interfaceC3901qJ, 390, 10);
            } else {
                interfaceC3901qJ.Y(-570375475);
            }
            interfaceC3901qJ.R();
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: ae0.n
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return q.g(mVar3, str, categoryDetailState, z0Var, pVar, tVar, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 f(List list, z30.t tVar, String str, z30.p pVar, v2.r0 LazyColumn) {
        kotlin.jvm.internal.s.i(LazyColumn, "$this$LazyColumn");
        List listG0 = kotlin.collections.u.g0(list, 2);
        LazyColumn.c(listG0.size(), null, new d(c.f1952a, listG0), h4.m.c(802480018, true, new e(listG0, tVar, listG0, str, pVar)));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g(o4.m mVar, String str, CategoryDetailState categoryDetailState, v2.z0 z0Var, z30.p pVar, z30.t tVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        e(mVar, str, categoryDetailState, z0Var, pVar, tVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    public static final void h(o4.m mVar, final String category, final CategoryDetailState uiState, final z30.p<? super Boolean, ? super String, l30.j0> onTileClick, final z30.l<? super Boolean, l30.j0> isPageScrolled, final z30.t<? super String, ? super String, ? super Integer, ? super String, ? super String, ? super d80.b, l30.j0> onTrackPromo, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        final o4.m mVar3;
        kotlin.jvm.internal.s.i(category, "category");
        kotlin.jvm.internal.s.i(uiState, "uiState");
        kotlin.jvm.internal.s.i(onTileClick, "onTileClick");
        kotlin.jvm.internal.s.i(isPageScrolled, "isPageScrolled");
        kotlin.jvm.internal.s.i(onTrackPromo, "onTrackPromo");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1254649471);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
            mVar2 = mVar;
        } else if ((i11 & 6) == 0) {
            mVar2 = mVar;
            i13 = (interfaceC3901qJ.X(mVar2) ? 4 : 2) | i11;
        } else {
            mVar2 = mVar;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.X(category) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(uiState) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(onTileClick) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i13 |= interfaceC3901qJ.G(isPageScrolled) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(onTrackPromo) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((74899 & i13) != 74898, i13 & 1)) {
            if (i14 != 0) {
                mVar2 = o4.m.INSTANCE;
            }
            if (C3804c0.m()) {
                C3804c0.q(-1254649471, i13, -1, "nl.kruidvat.customer.app.ui.taxonomy.CategoryPromotionsDetailScreen (CategoryPromotionsDetailScreen.kt:49)");
            }
            final v2.z0 z0VarC = v2.c1.c(0, 0, interfaceC3901qJ, 0, 3);
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = C3837g5.e(new z30.a() { // from class: ae0.o
                    @Override // z30.a
                    public final Object invoke() {
                        return Integer.valueOf(q.i(z0VarC));
                    }
                });
                interfaceC3901qJ.w(objE);
            }
            InterfaceC3928t5 interfaceC3928t5 = (InterfaceC3928t5) objE;
            Integer numValueOf = Integer.valueOf(j(interfaceC3928t5));
            boolean z11 = (i13 & 57344) == 16384;
            Object objE2 = interfaceC3901qJ.E();
            if (z11 || objE2 == companion.a()) {
                objE2 = new f(isPageScrolled, interfaceC3928t5, null);
                interfaceC3901qJ.w(objE2);
            }
            C3833g1.f(numValueOf, (z30.p) objE2, interfaceC3901qJ, 0);
            o4.m mVar4 = mVar2;
            e(mVar4, category, uiState, z0VarC, onTileClick, onTrackPromo, interfaceC3901qJ, (i13 & 1022) | ((i13 << 3) & 57344) | (i13 & 458752), 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar4;
        } else {
            interfaceC3901qJ.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: ae0.p
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return q.k(mVar3, category, uiState, onTileClick, isPageScrolled, onTrackPromo, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int i(v2.z0 z0Var) {
        return z0Var.y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int j(InterfaceC3928t5<Integer> interfaceC3928t5) {
        return interfaceC3928t5.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 k(o4.m mVar, String str, CategoryDetailState categoryDetailState, z30.p pVar, z30.l lVar, z30.t tVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        h(mVar, str, categoryDetailState, pVar, lVar, tVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
