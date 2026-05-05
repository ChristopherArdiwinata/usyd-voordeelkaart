package kotlin;

import androidx.compose.ui.platform.c1;
import b6.FontWeight;
import c80.AccessibleIconParams;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.ImageResource;
import com.ovolab.asw.consumer2.network.model.promotion.PromotionTile;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import ee0.a1;
import ee0.l0;
import i6.v;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.AbstractC2444s1;
import kotlin.C2403i0;
import kotlin.C2416l1;
import kotlin.C2473b;
import kotlin.C2488d0;
import kotlin.C2489e;
import kotlin.C2491f;
import kotlin.C2492f0;
import kotlin.C2498l;
import kotlin.C2502p;
import kotlin.C2512z;
import kotlin.C3423nc;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3837g5;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2414l;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.InterfaceC2490e0;
import kotlin.InterfaceC2506t;
import kotlin.InterfaceC2509w;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import l00.a;
import l30.j0;
import l6.s;
import l6.x;
import n5.g;
import o4.e;
import o4.m;
import t2.c0;
import t2.d0;
import t2.e3;
import t2.f0;
import t2.x3;
import t2.y;
import u5.g0;
import u5.i0;
import u5.w;
import v2.f;
import v2.r0;
import v4.r1;
import x5.TextStyle;
import x5.u3;
import x5.v3;
import z30.p;
import z30.q;
import z30.r;
import z30.t;

/* JADX INFO: compiled from: KVPromotionsCarousel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aó\u0001\u0010\u0018\u001a\u00020\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\u00052\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\r2\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000e0\u00102\u001c\b\u0002\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000e0\r26\u0010\u0017\u001a2\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000e0\u0014H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a/\u0010\u001c\u001a\u00020\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001aH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001aO\u0010\u001f\u001a\u00020\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u00032\u0018\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000e0\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000e0\rH\u0003¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lo4/m;", "modifier", "", "Lcom/ovolab/asw/consumer2/network/model/promotion/PromotionTile;", "tiles", "", "showSeeAllTile", "", "categoryTitle", "categoryUid", "Ll6/s;", "carouselHeight", "calculateSize", "Lkotlin/Function1;", "Ll30/j0;", "onTileSize", "Lkotlin/Function2;", "onTileClick", "onCategoryButtonClick", "onInactiveTileClick", "Lkotlin/Function6;", "", "Ld80/b;", "onTrackPromo", "l", "(Lo4/m;Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;Ll6/s;ZLz30/l;Lz30/p;Lz30/p;Lz30/l;Lz30/t;Lz3/q;III)V", "Lkotlin/Function0;", "onClick", "w", "(Lo4/m;Ljava/lang/String;Lz30/a;Lz3/q;II)V", "tile", "q", "(Lo4/m;Lcom/ovolab/asw/consumer2/network/model/promotion/PromotionTile;Lz30/p;Lz30/l;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class kc {

    /* JADX INFO: compiled from: KVPromotionsCarousel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements z30.l<Boolean, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t<String, String, Integer, String, String, d80.b, j0> f72218a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PromotionTile f72219b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f72220c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f72221d;

        /* JADX WARN: Multi-variable type inference failed */
        a(t<? super String, ? super String, ? super Integer, ? super String, ? super String, ? super d80.b, j0> tVar, PromotionTile promotionTile, int i11, String str) {
            this.f72218a = tVar;
            this.f72219b = promotionTile;
            this.f72220c = i11;
            this.f72221d = str;
        }

        public final void a(boolean z11) {
            if (z11) {
                t<String, String, Integer, String, String, d80.b, j0> tVar = this.f72218a;
                d80.a aVar = d80.a.f23479a;
                String strC = aVar.c(this.f72219b.getLocalizedUrlLink());
                String title = this.f72219b.getTitle();
                if (title == null) {
                    title = "";
                }
                Integer numValueOf = Integer.valueOf(this.f72220c);
                String str = this.f72221d;
                String str2 = "plp_" + (str != null ? str : "") + "_banner";
                ImageResource image = this.f72219b.getImage();
                tVar.j(strC, title, numValueOf, str2, aVar.b(image != null ? image.getUrl() : null), d80.b.VIEW);
            }
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(Boolean bool) {
            a(bool.booleanValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: KVPromotionsCarousel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements z30.l<s, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.l<s, j0> f72222a;

        /* JADX WARN: Multi-variable type inference failed */
        b(z30.l<? super s, j0> lVar) {
            this.f72222a = lVar;
        }

        public final void a(long j11) {
            this.f72222a.invoke(s.b(j11));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(s sVar) {
            a(sVar.getPackedValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: KVPromotionsCarousel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c implements p<Boolean, String, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t<String, String, Integer, String, String, d80.b, j0> f72223a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PromotionTile f72224b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f72225c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f72226d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ p<Boolean, String, j0> f72227e;

        /* JADX WARN: Multi-variable type inference failed */
        c(t<? super String, ? super String, ? super Integer, ? super String, ? super String, ? super d80.b, j0> tVar, PromotionTile promotionTile, int i11, String str, p<? super Boolean, ? super String, j0> pVar) {
            this.f72223a = tVar;
            this.f72224b = promotionTile;
            this.f72225c = i11;
            this.f72226d = str;
            this.f72227e = pVar;
        }

        public final void a(boolean z11, String url) {
            kotlin.jvm.internal.s.i(url, "url");
            t<String, String, Integer, String, String, d80.b, j0> tVar = this.f72223a;
            d80.a aVar = d80.a.f23479a;
            String strC = aVar.c(this.f72224b.getLocalizedUrlLink());
            String title = this.f72224b.getTitle();
            if (title == null) {
                title = "";
            }
            Integer numValueOf = Integer.valueOf(this.f72225c);
            String str = this.f72226d;
            String str2 = "plp_" + (str != null ? str : "") + "_banner";
            ImageResource image = this.f72224b.getImage();
            tVar.j(strC, title, numValueOf, str2, aVar.b(image != null ? image.getUrl() : null), d80.b.SELECT);
            this.f72227e.invoke(Boolean.valueOf(z11), url);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(Boolean bool, String str) {
            a(bool.booleanValue(), str);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d implements z30.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f72228a;

        public d(List list) {
            this.f72228a = list;
        }

        public final Object a(int i11) {
            this.f72228a.get(i11);
            return null;
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e implements r<v2.f, Integer, InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f72229a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t f72230b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f72231c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ p f72232d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.l f72233e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f72234f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ z30.l f72235g;

        public e(List list, t tVar, String str, p pVar, z30.l lVar, boolean z11, z30.l lVar2) {
            this.f72229a = list;
            this.f72230b = tVar;
            this.f72231c = str;
            this.f72232d = pVar;
            this.f72233e = lVar;
            this.f72234f = z11;
            this.f72235g = lVar2;
        }

        public final void a(v2.f fVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
            int i13;
            PromotionTile promotionTile;
            if ((i12 & 6) == 0) {
                i13 = (interfaceC3901q.X(fVar) ? 4 : 2) | i12;
            } else {
                i13 = i12;
            }
            if ((i12 & 48) == 0) {
                i13 |= interfaceC3901q.d(i11) ? 32 : 16;
            }
            if (!interfaceC3901q.q((i13 & 147) != 146, i13 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(2039820996, i13, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
            }
            PromotionTile promotionTile2 = (PromotionTile) this.f72229a.get(i11);
            interfaceC3901q.Y(901233920);
            interfaceC3901q.Y(1276018616);
            m.Companion companion = o4.m.INSTANCE;
            a1 a1Var = a1.WIDTH;
            boolean zX = interfaceC3901q.X(this.f72230b) | interfaceC3901q.G(promotionTile2);
            int i14 = (i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) ^ 48;
            boolean zX2 = zX | ((i14 > 32 && interfaceC3901q.d(i11)) || (i13 & 48) == 32) | interfaceC3901q.X(this.f72231c);
            Object objE = interfaceC3901q.E();
            if (zX2 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new a(this.f72230b, promotionTile2, i11, this.f72231c);
                interfaceC3901q.w(objE);
            }
            o4.m mVarU = l0.u(companion, 99, a1Var, (z30.l) objE);
            if (this.f72234f) {
                interfaceC3901q.Y(-494856267);
                boolean zX3 = interfaceC3901q.X(this.f72235g);
                Object objE2 = interfaceC3901q.E();
                if (zX3 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new b(this.f72235g);
                    interfaceC3901q.w(objE2);
                }
                mVarU = C2416l1.a(mVarU, (z30.l) objE2);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(-494853467);
                interfaceC3901q.R();
            }
            interfaceC3901q.R();
            boolean zX4 = interfaceC3901q.X(this.f72230b) | interfaceC3901q.G(promotionTile2) | ((i14 > 32 && interfaceC3901q.d(i11)) || (i13 & 48) == 32) | interfaceC3901q.X(this.f72231c) | interfaceC3901q.X(this.f72232d);
            Object objE3 = interfaceC3901q.E();
            if (zX4 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                promotionTile = promotionTile2;
                Object cVar = new c(this.f72230b, promotionTile, i11, this.f72231c, this.f72232d);
                interfaceC3901q.w(cVar);
                objE3 = cVar;
            } else {
                promotionTile = promotionTile2;
            }
            kc.q(mVarU, promotionTile, (p) objE3, this.f72233e, interfaceC3901q, 0, 0);
            interfaceC3901q.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.r
        public /* bridge */ /* synthetic */ j0 f(v2.f fVar, Integer num, InterfaceC3901q interfaceC3901q, Integer num2) {
            a(fVar, num.intValue(), interfaceC3901q, num2.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: KVPromotionsCarousel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class f implements z30.l<C2489e, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f72236a = new f();

        f() {
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2490e0.a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC2509w.b(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC2506t.Companion companion = InterfaceC2506t.INSTANCE;
            constrainAs.r(companion.a());
            constrainAs.o(companion.g(l6.i.j(144)));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(C2489e c2489e) {
            a(c2489e);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: KVPromotionsCarousel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class g implements z30.l<C2489e, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2491f f72237a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PromotionTile f72238b;

        g(C2491f c2491f, PromotionTile promotionTile) {
            this.f72237a = c2491f;
            this.f72238b = promotionTile;
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2509w.b(constrainAs.getTop(), this.f72237a.getBottom(), l6.i.j(8), 0.0f, 4, null);
            InterfaceC2490e0.a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            String availabilityText = this.f72238b.getAvailabilityText();
            constrainAs.q((availabilityText == null || availabilityText.length() == 0) ? C2492f0.INSTANCE.b() : C2492f0.INSTANCE.c());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(C2489e c2489e) {
            a(c2489e);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: KVPromotionsCarousel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class h implements z30.l<C2489e, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2491f f72239a;

        h(C2491f c2491f) {
            this.f72239a = c2491f;
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2509w.b(constrainAs.getTop(), this.f72239a.getBottom(), l6.i.j(8), 0.0f, 4, null);
            InterfaceC2490e0.a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            constrainAs.r(InterfaceC2506t.INSTANCE.a());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(C2489e c2489e) {
            a(c2489e);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: KVPromotionsCarousel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class i implements z30.l<C2489e, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2491f f72240a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PromotionTile f72241b;

        i(C2491f c2491f, PromotionTile promotionTile) {
            this.f72240a = c2491f;
            this.f72241b = promotionTile;
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2509w.b(constrainAs.getTop(), this.f72240a.getBottom(), l6.i.j(4), 0.0f, 4, null);
            InterfaceC2490e0.a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            String subTitle = this.f72241b.getSubTitle();
            constrainAs.q((subTitle == null || subTitle.length() == 0) ? C2492f0.INSTANCE.b() : C2492f0.INSTANCE.c());
            constrainAs.r(InterfaceC2506t.INSTANCE.a());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(C2489e c2489e) {
            a(c2489e);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: KVPromotionsCarousel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class j implements z30.l<C2489e, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2491f f72242a;

        j(C2491f c2491f) {
            this.f72242a = c2491f;
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2509w.b(constrainAs.getTop(), this.f72242a.getBottom(), l6.i.j(16), 0.0f, 4, null);
            InterfaceC2490e0.a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(C2489e c2489e) {
            a(c2489e);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: KVPromotionsCarousel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class k implements z30.a<j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ PromotionTile f72243a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<String, j0> f72244b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p<Boolean, String, j0> f72245c;

        /* JADX WARN: Multi-variable type inference failed */
        k(PromotionTile promotionTile, z30.l<? super String, j0> lVar, p<? super Boolean, ? super String, j0> pVar) {
            this.f72243a = promotionTile;
            this.f72244b = lVar;
            this.f72245c = pVar;
        }

        public final void a() {
            String localizedUrlLink;
            String availabilityText = this.f72243a.getAvailabilityText();
            if (availabilityText != null && availabilityText.length() != 0 && kotlin.jvm.internal.s.e(this.f72243a.getAvailable(), Boolean.FALSE)) {
                z30.l<String, j0> lVar = this.f72244b;
                String availabilityPopupText = this.f72243a.getAvailabilityPopupText();
                lVar.invoke(availabilityPopupText != null ? availabilityPopupText : "");
                return;
            }
            Boolean storeOnly = this.f72243a.getStoreOnly();
            Boolean bool = Boolean.TRUE;
            if (kotlin.jvm.internal.s.e(storeOnly, bool)) {
                this.f72245c.invoke(bool, "");
                return;
            }
            String localizedUrlLink2 = this.f72243a.getLocalizedUrlLink();
            if (localizedUrlLink2 == null || localizedUrlLink2.length() == 0 || (localizedUrlLink = this.f72243a.getLocalizedUrlLink()) == null) {
                return;
            }
            this.f72245c.invoke(Boolean.FALSE, localizedUrlLink);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Ll5/x0;", "", "Ll5/u0;", "measurables", "Ll6/c;", "constraints", "Ll5/w0;", "f", "(Ll5/x0;Ljava/util/List;J)Ll5/w0;"}, k = 3, mv = {2, 2, 0})
    public static final class l implements InterfaceC2455v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f72246a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2512z f72247b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2502p f72248c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f72249d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f72250e;

        /* JADX INFO: compiled from: ConstraintLayout.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/s1$a;", "Ll30/j0;", "a", "(Ll5/s1$a;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends u implements z30.l<AbstractC2444s1.a, j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C2512z f72251b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ List f72252c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Map f72253d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2512z c2512z, List list, Map map) {
                super(1);
                this.f72251b = c2512z;
                this.f72252c = list;
                this.f72253d = map;
            }

            public final void a(AbstractC2444s1.a aVar) {
                this.f72251b.h(aVar, this.f72252c, this.f72253d);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ j0 invoke(AbstractC2444s1.a aVar) {
                a(aVar);
                return j0.f45804a;
            }
        }

        public l(InterfaceC3848i2 interfaceC3848i2, C2512z c2512z, C2502p c2502p, int i11, InterfaceC3848i2 interfaceC3848i22) {
            this.f72246a = interfaceC3848i2;
            this.f72247b = c2512z;
            this.f72248c = c2502p;
            this.f72249d = i11;
            this.f72250e = interfaceC3848i22;
        }

        @Override // kotlin.InterfaceC2455v0
        public final InterfaceC2458w0 f(InterfaceC2461x0 interfaceC2461x0, List<? extends InterfaceC2451u0> list, long j11) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            this.f72246a.getValue();
            long jI = this.f72247b.i(j11, interfaceC2461x0.getLayoutDirection(), this.f72248c, list, linkedHashMap, this.f72249d);
            this.f72250e.getValue();
            return InterfaceC2461x0.U1(interfaceC2461x0, s.g(jI), s.f(jI), null, new a(this.f72247b, list, linkedHashMap), 4, null);
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 2, 0})
    static final class m extends u implements z30.a<j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f72254b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2502p f72255c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(InterfaceC3848i2 interfaceC3848i2, C2502p c2502p) {
            super(0);
            this.f72254b = interfaceC3848i2;
            this.f72255c = c2502p;
        }

        public final void a() {
            this.f72254b.setValue(Boolean.valueOf(!((Boolean) r0.getValue()).booleanValue()));
            this.f72255c.j(true);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lu5/i0;", "Ll30/j0;", "a", "(Lu5/i0;)V"}, k = 3, mv = {2, 2, 0})
    static final class n extends u implements z30.l<i0, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2512z f72256b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(C2512z c2512z) {
            super(1);
            this.f72256b = c2512z;
        }

        public final void a(i0 i0Var) {
            C2488d0.a(i0Var, this.f72256b);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(i0 i0Var) {
            a(i0Var);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "(Lz3/q;I)V"}, k = 3, mv = {2, 2, 0})
    public static final class o extends u implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f72257b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2498l f72258c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f72259d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ PromotionTile f72260e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ float f72261f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ u3 f72262g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ z30.l f72263h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ p f72264i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(InterfaceC3848i2 interfaceC3848i2, C2498l c2498l, z30.a aVar, PromotionTile promotionTile, float f11, u3 u3Var, z30.l lVar, p pVar) {
            super(2);
            this.f72257b = interfaceC3848i2;
            this.f72258c = c2498l;
            this.f72259d = aVar;
            this.f72260e = promotionTile;
            this.f72261f = f11;
            this.f72262g = u3Var;
            this.f72263h = lVar;
            this.f72264i = pVar;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if ((i11 & 3) == 2 && interfaceC3901q.k()) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(1200550679, i11, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
            }
            this.f72257b.setValue(j0.f45804a);
            int helpersHashCode = this.f72258c.getHelpersHashCode();
            this.f72258c.d();
            C2498l c2498l = this.f72258c;
            interfaceC3901q.Y(119528348);
            C2498l.b bVarG = c2498l.g();
            C2491f c2491fA = bVarG.a();
            C2491f c2491fB = bVarG.b();
            C2491f c2491fC = bVarG.c();
            C2491f c2491fD = bVarG.d();
            C2491f c2491fE = bVarG.e();
            m.Companion companion = o4.m.INSTANCE;
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion2 = InterfaceC3901q.INSTANCE;
            if (objE == companion2.a()) {
                objE = f.f72236a;
                interfaceC3901q.w(objE);
            }
            o4.m mVarE = c2498l.e(companion, c2491fA, (z30.l) objE);
            InterfaceC2414l interfaceC2414lE = InterfaceC2414l.INSTANCE.e();
            ImageResource image = this.f72260e.getImage();
            String url = image != null ? image.getUrl() : null;
            ImageResource image2 = this.f72260e.getImage();
            C3126q1.b(url, mVarE, null, null, interfaceC2414lE, image2 != null ? image2.getAltText() : null, null, interfaceC3901q, 24576, 76);
            boolean zX = interfaceC3901q.X(c2491fA) | interfaceC3901q.G(this.f72260e);
            Object objE2 = interfaceC3901q.E();
            if (zX || objE2 == companion2.a()) {
                objE2 = new g(c2491fA, this.f72260e);
                interfaceC3901q.w(objE2);
            }
            o4.m mVarC = n2.j.c(c2498l.e(companion, c2491fB, (z30.l) objE2), ce0.a.D0(), b3.g.c(l6.i.j(4)));
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(o4.e.INSTANCE.e(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901q, mVarC);
            g.Companion companion3 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion3.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion3.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
            C3970z5.g(interfaceC3901qC, companion3.a());
            C3970z5.i(interfaceC3901qC, mVarE2, companion3.e());
            y yVar = y.f70889a;
            o4.m mVarN = e3.n(companion, l6.i.j(6));
            String availabilityText = this.f72260e.getAvailabilityText();
            if (availabilityText == null) {
                availabilityText = "";
            }
            int iC = c80.d.c(1, null, interfaceC3901q, 6, 2);
            v.Companion companion4 = v.INSTANCE;
            String str = availabilityText;
            C3423nc.o(str, mVarN, 0L, null, 0L, null, null, null, 0L, null, null, 0L, companion4.b(), false, iC, 0, null, new TextStyle(ce0.a.L0(), x.g(13), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(16), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 48, 384, 110588);
            interfaceC3901q.y();
            String title = this.f72260e.getTitle();
            if (title == null) {
                title = "";
            }
            TextStyle textStyle = new TextStyle(ce0.a.u0(), x.g(16), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null);
            int iC2 = c80.d.c(3, 8, interfaceC3901q, 54, 0);
            boolean zX2 = interfaceC3901q.X(c2491fB);
            Object objE3 = interfaceC3901q.E();
            if (zX2 || objE3 == companion2.a()) {
                objE3 = new h(c2491fB);
                interfaceC3901q.w(objE3);
            }
            C3423nc.o(title, c2498l.e(companion, c2491fC, (z30.l) objE3), 0L, null, 0L, null, null, null, 0L, null, null, 0L, companion4.b(), false, iC2, 1, null, textStyle, interfaceC3901q, 0, 196992, 77820);
            String title2 = this.f72260e.getTitle();
            int iN = u3.b(this.f72262g, title2 == null ? "" : title2, textStyle, companion4.b(), false, iC2, l6.d.b(0, (int) this.f72261f, 0, 0, 13, null), null, null, null, false, 968, null).n();
            boolean zX3 = interfaceC3901q.X(c2491fC) | interfaceC3901q.G(this.f72260e);
            Object objE4 = interfaceC3901q.E();
            if (zX3 || objE4 == companion2.a()) {
                objE4 = new i(c2491fC, this.f72260e);
                interfaceC3901q.w(objE4);
            }
            o4.m mVarE3 = c2498l.e(companion, c2491fD, (z30.l) objE4);
            String subTitle = this.f72260e.getSubTitle();
            String str2 = subTitle != null ? subTitle : "";
            int iF = f40.k.f((iC2 - iN) + 1, 1);
            String str3 = str2;
            C3423nc.o(str3, mVarE3, 0L, null, 0L, null, null, null, 0L, null, null, 0L, companion4.b(), false, iC2, iF, null, new TextStyle(ce0.a.u0(), x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 384, 77820);
            boolean zX4 = interfaceC3901q.X(c2491fD);
            Object objE5 = interfaceC3901q.E();
            if (zX4 || objE5 == companion2.a()) {
                objE5 = new j(c2491fD);
                interfaceC3901q.w(objE5);
            }
            o4.m mVarH = x3.h(c2498l.e(companion, c2491fE, (z30.l) objE5), 0.0f, 1, null);
            float fG = k00.a.g(36, interfaceC3901q, 6);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.categories_offer_action, interfaceC3901q, 6);
            AccessibleIconParams accessibleIconParams = new AccessibleIconParams(nl.kruidvat.voordeelkaart.R.drawable.icon_chevron_brand, null, null, null, 14, null);
            TextStyle textStyle2 = new TextStyle(r1.INSTANCE.i(), x.g(16), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null);
            boolean zG = interfaceC3901q.G(this.f72260e) | interfaceC3901q.X(this.f72263h) | interfaceC3901q.X(this.f72264i);
            Object objE6 = interfaceC3901q.E();
            if (zG || objE6 == companion2.a()) {
                objE6 = new k(this.f72260e, this.f72263h, this.f72264i);
                interfaceC3901q.w(objE6);
            }
            C3007e2.h(strB, textStyle2, mVarH, 0L, 0L, 0L, 0.0f, null, false, accessibleIconParams, null, null, false, fG, 0.0f, 0.0f, null, 0, null, false, false, null, null, (z30.a) objE6, interfaceC3901q, 0, 0, 0, 8379896);
            interfaceC3901q.R();
            if (this.f72258c.getHelpersHashCode() != helpersHashCode) {
                C3833g1.h(this.f72259d, interfaceC3901q, 6);
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:190:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void l(o4.m r35, final java.util.List<com.ovolab.asw.consumer2.network.model.promotion.PromotionTile> r36, final boolean r37, final java.lang.String r38, java.lang.String r39, l6.s r40, boolean r41, final z30.l<? super l6.s, l30.j0> r42, final z30.p<? super java.lang.Boolean, ? super java.lang.String, l30.j0> r43, z30.p<? super java.lang.String, ? super java.lang.String, l30.j0> r44, final z30.l<? super java.lang.String, l30.j0> r45, final z30.t<? super java.lang.String, ? super java.lang.String, ? super java.lang.Integer, ? super java.lang.String, ? super java.lang.String, ? super d80.b, l30.j0> r46, kotlin.InterfaceC3901q r47, final int r48, final int r49, final int r50) {
        /*
            Method dump skipped, instruction units count: 717
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.kc.l(o4.m, java.util.List, boolean, java.lang.String, java.lang.String, l6.s, boolean, z30.l, z30.p, z30.p, z30.l, z30.t, z3.q, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m(List list, boolean z11, final String str, final String str2, t tVar, p pVar, z30.l lVar, boolean z12, z30.l lVar2, final p pVar2, final s sVar, r0 LazyRow) {
        kotlin.jvm.internal.s.i(LazyRow, "$this$LazyRow");
        LazyRow.c(list.size(), null, new d(list), h4.m.c(2039820996, true, new e(list, tVar, str, pVar, lVar, z12, lVar2)));
        if (z11 && str != null && str2 != null) {
            r0.g(LazyRow, null, null, h4.m.c(1123500486, true, new q() { // from class: tb0.cc
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return kc.n(str, pVar2, str2, sVar, (f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }), 3, null);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n(final String str, final p pVar, final String str2, s sVar, v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        o4.m mVarI;
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1123500486, i11, -1, "nl.kruidvat.customer.app.ui.common.KVPromotionsCarousel.<anonymous>.<anonymous>.<anonymous>.<anonymous> (KVPromotionsCarousel.kt:127)");
            }
            interfaceC3901q.Y(1647179884);
            m.Companion companion = o4.m.INSTANCE;
            l6.i iVarD = null;
            Integer numValueOf = sVar != null ? Integer.valueOf((int) (sVar.getPackedValue() & 4294967295L)) : null;
            if (numValueOf == null) {
                interfaceC3901q.Y(-692671749);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(-22344250);
                float fD = C2473b.d(numValueOf.intValue(), interfaceC3901q, 0);
                interfaceC3901q.R();
                iVarD = l6.i.d(fD);
            }
            o4.m mVar = (iVarD == null || (mVarI = x3.i(companion, iVarD.getValue())) == null) ? companion : mVarI;
            interfaceC3901q.R();
            boolean zX = interfaceC3901q.X(pVar) | interfaceC3901q.X(str) | interfaceC3901q.X(str2);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: tb0.dc
                    @Override // z30.a
                    public final Object invoke() {
                        return kc.o(pVar, str, str2);
                    }
                };
                interfaceC3901q.w(objE);
            }
            w(mVar, str, (z30.a) objE, interfaceC3901q, 0, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o(p pVar, String str, String str2) {
        if (pVar != null) {
            pVar.invoke(str, str2);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p(o4.m mVar, List list, boolean z11, String str, String str2, s sVar, boolean z12, z30.l lVar, p pVar, p pVar2, z30.l lVar2, t tVar, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        l(mVar, list, z11, str, str2, sVar, z12, lVar, pVar, pVar2, lVar2, tVar, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(o4.m mVar, final PromotionTile promotionTile, p<? super Boolean, ? super String, j0> pVar, final z30.l<? super String, j0> lVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        final o4.m mVar3;
        String altText;
        final PromotionTile promotionTile2 = promotionTile;
        final p<? super Boolean, ? super String, j0> pVar2 = pVar;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(39735138);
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
            i13 |= interfaceC3901qJ.G(promotionTile2) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(pVar2) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(lVar) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((i13 & 1171) != 1170, i13 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(39735138, i13, -1, "nl.kruidvat.customer.app.ui.common.PromotionTileComposable (KVPromotionsCarousel.kt:209)");
            }
            interfaceC3901qJ.Y(-469230930);
            StringBuilder sb2 = new StringBuilder();
            ImageResource image = promotionTile2.getImage();
            if (image != null && (altText = image.getAltText()) != null) {
                sb2.append(altText + ". ");
            }
            String availabilityText = promotionTile2.getAvailabilityText();
            if (availabilityText != null && availabilityText.length() != 0) {
                sb2.append(promotionTile2.getAvailabilityText() + ". ");
            }
            String title = promotionTile2.getTitle();
            if (title == null) {
                title = "";
            }
            sb2.append(title + ". ");
            String subTitle = promotionTile2.getSubTitle();
            if (subTitle != null && subTitle.length() != 0) {
                sb2.append(promotionTile2.getSubTitle() + ". ");
            }
            sb2.append(s5.f.b(nl.kruidvat.voordeelkaart.R.string.categories_offer_action, interfaceC3901qJ, 6));
            final String string = sb2.toString();
            interfaceC3901qJ.R();
            final u3 u3VarA = v3.a(0, interfaceC3901qJ, 0, 1);
            final String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.categories_offer_action, interfaceC3901qJ, 6);
            float f11 = 8;
            o4.m mVarH = n2.p.h(s4.f.a(mVar4, b3.g.c(l6.i.j(f11))), l6.i.j(1), ce0.a.j(), b3.g.c(l6.i.j(f11)));
            int i15 = i13 & 7168;
            int i16 = i13 & 896;
            boolean zX = interfaceC3901qJ.X(string) | interfaceC3901qJ.X(strB) | interfaceC3901qJ.G(promotionTile2) | (i15 == 2048) | (i16 == 256);
            Object objE = interfaceC3901qJ.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                z30.l lVar2 = new z30.l() { // from class: tb0.ec
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return kc.r(string, strB, promotionTile, lVar, pVar2, (i0) obj);
                    }
                };
                promotionTile2 = promotionTile;
                pVar2 = pVar2;
                interfaceC3901qJ.w(lVar2);
                objE = lVar2;
            }
            o4.m mVarA = w.a(mVarH, (z30.l) objE);
            boolean zG = interfaceC3901qJ.G(promotionTile2) | (i15 == 2048) | (i16 == 256);
            Object objE2 = interfaceC3901qJ.E();
            if (zG || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.a() { // from class: tb0.fc
                    @Override // z30.a
                    public final Object invoke() {
                        return kc.t(promotionTile2, lVar, pVar2);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            mVar3 = mVar4;
            o4.m mVarW = x3.w(l0.l(mVarA, (z30.a) objE2), k00.a.d(256, 0.0f, new a.ScreenWidth(0.85f), interfaceC3901qJ, 6, 1));
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(o4.e.INSTANCE.e(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarW);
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
            y yVar = y.f70889a;
            c0.d(x3.h(e3.n(o4.m.INSTANCE, l6.i.j(16)), 0.0f, 1, null), null, false, h4.m.e(-1505150914, true, new q() { // from class: tb0.gc
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return kc.u(promotionTile2, u3VarA, lVar, pVar2, (d0) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901qJ, 3078, 6);
            interfaceC3901qJ = interfaceC3901qJ;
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
            interfaceC3878m4M.a(new p() { // from class: tb0.hc
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return kc.v(mVar3, promotionTile2, pVar2, lVar, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r(String str, String str2, final PromotionTile promotionTile, final z30.l lVar, final p pVar, i0 clearAndSetSemantics) {
        kotlin.jvm.internal.s.i(clearAndSetSemantics, "$this$clearAndSetSemantics");
        g0.b0(clearAndSetSemantics, str);
        g0.p0(clearAndSetSemantics, u5.l.INSTANCE.a());
        g0.w(clearAndSetSemantics, str2, new z30.a() { // from class: tb0.ac
            @Override // z30.a
            public final Object invoke() {
                return Boolean.valueOf(kc.s(promotionTile, lVar, pVar));
            }
        });
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean s(PromotionTile promotionTile, z30.l lVar, p pVar) {
        String localizedUrlLink;
        String availabilityText = promotionTile.getAvailabilityText();
        if (availabilityText != null && availabilityText.length() != 0 && kotlin.jvm.internal.s.e(promotionTile.getAvailable(), Boolean.FALSE)) {
            String availabilityPopupText = promotionTile.getAvailabilityPopupText();
            lVar.invoke(availabilityPopupText != null ? availabilityPopupText : "");
            return true;
        }
        Boolean storeOnly = promotionTile.getStoreOnly();
        Boolean bool = Boolean.TRUE;
        if (kotlin.jvm.internal.s.e(storeOnly, bool)) {
            pVar.invoke(bool, "");
            return true;
        }
        String localizedUrlLink2 = promotionTile.getLocalizedUrlLink();
        if (localizedUrlLink2 == null || localizedUrlLink2.length() == 0 || (localizedUrlLink = promotionTile.getLocalizedUrlLink()) == null) {
            return true;
        }
        pVar.invoke(Boolean.FALSE, localizedUrlLink);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 t(PromotionTile promotionTile, z30.l lVar, p pVar) {
        String localizedUrlLink;
        String availabilityText = promotionTile.getAvailabilityText();
        if (availabilityText == null || availabilityText.length() == 0 || !kotlin.jvm.internal.s.e(promotionTile.getAvailable(), Boolean.FALSE)) {
            Boolean storeOnly = promotionTile.getStoreOnly();
            Boolean bool = Boolean.TRUE;
            if (kotlin.jvm.internal.s.e(storeOnly, bool)) {
                pVar.invoke(bool, "");
            } else {
                String localizedUrlLink2 = promotionTile.getLocalizedUrlLink();
                if (localizedUrlLink2 != null && localizedUrlLink2.length() != 0 && (localizedUrlLink = promotionTile.getLocalizedUrlLink()) != null) {
                    pVar.invoke(Boolean.FALSE, localizedUrlLink);
                }
            }
        } else {
            String availabilityPopupText = promotionTile.getAvailabilityPopupText();
            lVar.invoke(availabilityPopupText != null ? availabilityPopupText : "");
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u(PromotionTile promotionTile, u3 u3Var, z30.l lVar, p pVar, d0 BoxWithConstraints, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        C2502p c2502p;
        InterfaceC3848i2 interfaceC3848i2;
        kotlin.jvm.internal.s.i(BoxWithConstraints, "$this$BoxWithConstraints");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(BoxWithConstraints) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1505150914, i12, -1, "nl.kruidvat.customer.app.ui.common.PromotionTileComposable.<anonymous>.<anonymous> (KVPromotionsCarousel.kt:275)");
            }
            float fI1 = ((l6.e) interfaceC3901q.Q(c1.h())).I1(l6.c.l(BoxWithConstraints.getConstraints()));
            float fO1 = ((l6.e) interfaceC3901q.Q(c1.h())).O1(fI1);
            o4.m mVarW = x3.w(o4.m.INSTANCE, fI1);
            interfaceC3901q.Y(-1003410150);
            interfaceC3901q.Y(212064437);
            interfaceC3901q.R();
            l6.e eVar = (l6.e) interfaceC3901q.Q(c1.h());
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = new C2512z(eVar);
                interfaceC3901q.w(objE);
            }
            C2512z c2512z = (C2512z) objE;
            Object objE2 = interfaceC3901q.E();
            if (objE2 == companion.a()) {
                objE2 = new C2498l();
                interfaceC3901q.w(objE2);
            }
            C2498l c2498l = (C2498l) objE2;
            Object objE3 = interfaceC3901q.E();
            if (objE3 == companion.a()) {
                objE3 = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901q.w(objE3);
            }
            InterfaceC3848i2 interfaceC3848i22 = (InterfaceC3848i2) objE3;
            Object objE4 = interfaceC3901q.E();
            if (objE4 == companion.a()) {
                objE4 = new C2502p(c2498l);
                interfaceC3901q.w(objE4);
            }
            C2502p c2502p2 = (C2502p) objE4;
            Object objE5 = interfaceC3901q.E();
            if (objE5 == companion.a()) {
                objE5 = C3837g5.i(j0.f45804a, C3837g5.k());
                interfaceC3901q.w(objE5);
            }
            InterfaceC3848i2 interfaceC3848i23 = (InterfaceC3848i2) objE5;
            boolean zG = interfaceC3901q.G(c2512z) | interfaceC3901q.d(257);
            Object objE6 = interfaceC3901q.E();
            if (zG || objE6 == companion.a()) {
                Object lVar2 = new l(interfaceC3848i23, c2512z, c2502p2, 257, interfaceC3848i22);
                c2502p = c2502p2;
                interfaceC3848i2 = interfaceC3848i22;
                interfaceC3901q.w(lVar2);
                objE6 = lVar2;
            } else {
                c2502p = c2502p2;
                interfaceC3848i2 = interfaceC3848i22;
            }
            InterfaceC2455v0 interfaceC2455v0 = (InterfaceC2455v0) objE6;
            Object objE7 = interfaceC3901q.E();
            if (objE7 == companion.a()) {
                objE7 = new m(interfaceC3848i2, c2502p);
                interfaceC3901q.w(objE7);
            }
            z30.a aVar = (z30.a) objE7;
            boolean zG2 = interfaceC3901q.G(c2512z);
            Object objE8 = interfaceC3901q.E();
            if (zG2 || objE8 == companion.a()) {
                objE8 = new n(c2512z);
                interfaceC3901q.w(objE8);
            }
            C2403i0.a(w.d(mVarW, false, (z30.l) objE8, 1, null), h4.m.e(1200550679, true, new o(interfaceC3848i23, c2498l, aVar, promotionTile, fO1, u3Var, lVar, pVar), interfaceC3901q, 54), interfaceC2455v0, interfaceC3901q, 48, 0);
            interfaceC3901q.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 v(o4.m mVar, PromotionTile promotionTile, p pVar, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        q(mVar, promotionTile, pVar, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    private static final void w(o4.m mVar, final String str, final z30.a<j0> aVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        final o4.m mVar3;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(655015662);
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
            i13 |= interfaceC3901qJ.X(str) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(aVar) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(655015662, i13, -1, "nl.kruidvat.customer.app.ui.common.SeeAllPromotionsComposable (KVPromotionsCarousel.kt:150)");
            }
            float f11 = 8;
            o4.m mVarH = n2.p.h(s4.f.a(mVar4, b3.g.c(l6.i.j(f11))), l6.i.j(1), ce0.a.j(), b3.g.c(l6.i.j(f11)));
            boolean z11 = (i13 & 896) == 256;
            Object objE = interfaceC3901qJ.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: tb0.ic
                    @Override // z30.a
                    public final Object invoke() {
                        return kc.x(aVar);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            o4.m mVarW = x3.w(l0.l(mVarH, (z30.a) objE), k00.a.d(256, 0.0f, new a.ScreenWidth(0.85f), interfaceC3901qJ, 6, 1));
            e.Companion companion = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion.e(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarW);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            y yVar = y.f70889a;
            m.Companion companion3 = o4.m.INSTANCE;
            float f12 = 16;
            o4.m mVarJ = yVar.j(x3.h(e3.q(companion3, l6.i.j(f12), l6.i.j(24), l6.i.j(f12), l6.i.j(f12)), 0.0f, 1, null), companion.e());
            InterfaceC2455v0 interfaceC2455v0A = f0.a(t2.j.f70622a.k(), companion.k(), interfaceC3901qJ, 0);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901qJ, mVarJ);
            z30.a<n5.g> aVarB2 = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB2);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0A, companion2.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion2.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion2.c());
            C3970z5.g(interfaceC3901qC2, companion2.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion2.e());
            t2.j0 j0Var = t2.j0.f70646a;
            o4.m mVarH2 = x3.h(companion3, 0.0f, 1, null);
            int iA = i6.j.INSTANCE.a();
            String lowerCase = str.toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.s.h(lowerCase, "toLowerCase(...)");
            o4.m mVar5 = mVar4;
            C3423nc.o(s5.f.c(nl.kruidvat.voordeelkaart.R.string.go_to_category_button, new Object[]{lowerCase}, interfaceC3901qJ, 6), mVarH2, 0L, null, 0L, null, null, null, 0L, null, i6.j.h(iA), 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(16), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 48, 0, 130044);
            interfaceC3901qJ = interfaceC3901qJ;
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_kv_outlined, interfaceC3901qJ, 6), "", x3.w(j0Var.c(e3.r(companion3, 0.0f, l6.i.j(f12), 0.0f, 0.0f, 13, null), companion.g()), l6.i.j(144)), ce0.a.B(), interfaceC3901qJ, z4.c.f91912g | 3120, 0);
            interfaceC3901qJ.y();
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar5;
        } else {
            interfaceC3901qJ.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: tb0.jc
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return kc.y(mVar3, str, aVar, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 x(z30.a aVar) {
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 y(o4.m mVar, String str, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        w(mVar, str, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
