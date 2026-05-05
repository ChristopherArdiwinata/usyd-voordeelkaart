package ae0;

import b6.FontWeight;
import be0.CategoryPromotionsUiModel;
import com.adyen.threeds2.R;
import java.util.List;
import kotlin.C3126q1;
import kotlin.C3423nc;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2414l;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import n5.g;
import o4.e;
import o4.m;
import t2.e3;
import t2.h3;
import t2.j;
import t2.x3;
import v4.r1;
import x5.TextStyle;
import xc0.x1;

/* JADX INFO: compiled from: CategoriesListComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a;\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0007¢\u0006\u0004\b\t\u0010\n\u001a/\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\fH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lo4/m;", "modifier", "", "Lbe0/d;", "availableCategories", "Lkotlin/Function1;", "", "Ll30/j0;", "onItemClick", "e", "(Lo4/m;Ljava/util/List;Lz30/l;Lz3/q;II)V", "category", "Lkotlin/Function0;", "h", "(Lo4/m;Lbe0/d;Lz30/a;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {

    /* JADX INFO: compiled from: CategoriesListComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements z30.l<u5.i0, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f1717a = new a();

        a() {
        }

        public final void a(u5.i0 semantics) {
            kotlin.jvm.internal.s.i(semantics, "$this$semantics");
            u5.g0.p0(semantics, u5.l.INSTANCE.a());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(u5.i0 i0Var) {
            a(i0Var);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CategoriesListComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.l<String, l30.j0> f1718a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CategoryPromotionsUiModel f1719b;

        /* JADX WARN: Multi-variable type inference failed */
        b(z30.l<? super String, l30.j0> lVar, CategoryPromotionsUiModel categoryPromotionsUiModel) {
            this.f1718a = lVar;
            this.f1719b = categoryPromotionsUiModel;
        }

        public final void a() {
            z30.l<String, l30.j0> lVar = this.f1718a;
            String title = this.f1719b.getCategory().getTitle();
            if (title == null) {
                title = "";
            }
            lVar.invoke(title);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements z30.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f1720a = new c();

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(CategoryPromotionsUiModel categoryPromotionsUiModel) {
            return null;
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d implements z30.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.l f1721a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f1722b;

        public d(z30.l lVar, List list) {
            this.f1721a = lVar;
            this.f1722b = list;
        }

        public final Object a(int i11) {
            return this.f1721a.invoke(this.f1722b.get(i11));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: ae0.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class C0017e implements z30.r<v2.f, Integer, InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f1723a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l f1724b;

        public C0017e(List list, z30.l lVar) {
            this.f1723a = list;
            this.f1724b = lVar;
        }

        public final void a(v2.f fVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
            int i13;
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
                C3804c0.q(802480018, i13, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
            }
            CategoryPromotionsUiModel categoryPromotionsUiModel = (CategoryPromotionsUiModel) this.f1723a.get(i11);
            interfaceC3901q.Y(-2139608454);
            m.Companion companion = o4.m.INSTANCE;
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion2 = InterfaceC3901q.INSTANCE;
            if (objE == companion2.a()) {
                objE = a.f1717a;
                interfaceC3901q.w(objE);
            }
            o4.m mVarD = u5.w.d(companion, false, (z30.l) objE, 1, null);
            boolean zX = interfaceC3901q.X(this.f1724b) | interfaceC3901q.G(categoryPromotionsUiModel);
            Object objE2 = interfaceC3901q.E();
            if (zX || objE2 == companion2.a()) {
                objE2 = new b(this.f1724b, categoryPromotionsUiModel);
                interfaceC3901q.w(objE2);
            }
            e.h(mVarD, categoryPromotionsUiModel, (z30.a) objE2, interfaceC3901q, 0, 0);
            interfaceC3901q.R();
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

    /* JADX INFO: compiled from: CategoriesListComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1725a;

        static {
            int[] iArr = new int[be0.a.values().length];
            try {
                iArr[be0.a.FREESHIPPING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[be0.a.DAYANDWEEKENDPROMOTIONS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[be0.a.ONLYINSTORE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f1725a = iArr;
        }
    }

    public static final void e(o4.m mVar, final List<CategoryPromotionsUiModel> availableCategories, final z30.l<? super String, l30.j0> onItemClick, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        final o4.m mVar3;
        kotlin.jvm.internal.s.i(availableCategories, "availableCategories");
        kotlin.jvm.internal.s.i(onItemClick, "onItemClick");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-390062702);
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
            i13 |= interfaceC3901qJ.G(availableCategories) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(onItemClick) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-390062702, i13, -1, "nl.kruidvat.customer.app.ui.taxonomy.CategoriesListComposable (CategoriesListComposable.kt:40)");
            }
            e.c cVarI = o4.e.INSTANCE.i();
            float f11 = 16;
            j.f fVarR = t2.j.f70622a.r(l6.i.j(f11));
            h3 h3VarG = e3.g(l6.i.j(f11), 0.0f, 2, null);
            boolean zG = interfaceC3901qJ.G(availableCategories) | ((i13 & 896) == 256);
            Object objE = interfaceC3901qJ.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: ae0.a
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return e.f(availableCategories, onItemClick, (v2.r0) obj);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            o4.m mVar5 = mVar4;
            v2.e.h(mVar5, null, h3VarG, false, fVarR, cVarI, null, false, null, (z30.l) objE, interfaceC3901qJ, (i13 & 14) | 221568, 458);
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
            interfaceC3878m4M.a(new z30.p() { // from class: ae0.b
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return e.g(mVar3, availableCategories, onItemClick, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 f(List list, z30.l lVar, v2.r0 LazyRow) {
        kotlin.jvm.internal.s.i(LazyRow, "$this$LazyRow");
        LazyRow.c(list.size(), null, new d(c.f1720a, list), h4.m.c(802480018, true, new C0017e(list, lVar)));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g(o4.m mVar, List list, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        e(mVar, list, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    public static final void h(o4.m mVar, final CategoryPromotionsUiModel category, final z30.a<l30.j0> onItemClick, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        final o4.m mVar3;
        int i14;
        l30.j0 j0Var;
        kotlin.jvm.internal.s.i(category, "category");
        kotlin.jvm.internal.s.i(onItemClick, "onItemClick");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1298637819);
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
            i13 |= interfaceC3901qJ.G(category) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(onItemClick) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            mVar3 = i15 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-1298637819, i13, -1, "nl.kruidvat.customer.app.ui.taxonomy.CategoryItemComposable (CategoriesListComposable.kt:62)");
            }
            boolean z11 = (i13 & 896) == 256;
            Object objE = interfaceC3901qJ.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: ae0.c
                    @Override // z30.a
                    public final Object invoke() {
                        return e.i(onItemClick);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            o4.m mVarL = ee0.l0.l(mVar3, (z30.a) objE);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.g(), interfaceC3901qJ, 48);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarL);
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.j0 j0Var2 = t2.j0.f70646a;
            be0.a imageLocalAsset = category.getImageLocalAsset();
            if (imageLocalAsset == null) {
                interfaceC3901qJ.Y(-56349494);
                interfaceC3901qJ.R();
                j0Var = null;
            } else {
                interfaceC3901qJ.Y(-56349493);
                o4.m mVarR = x3.r(o4.m.INSTANCE, l6.i.j(50));
                int i16 = f.f1725a[imageLocalAsset.ordinal()];
                if (i16 == 1) {
                    i14 = nl.kruidvat.voordeelkaart.R.drawable.ptlp_free_shipping;
                } else if (i16 == 2) {
                    i14 = nl.kruidvat.voordeelkaart.R.drawable.ptlp_one_day_offer;
                } else {
                    if (i16 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i14 = nl.kruidvat.voordeelkaart.R.drawable.ptlp_only_in_store;
                }
                C3559x2.e(s5.d.c(i14, interfaceC3901qJ, 0), "", mVarR, r1.INSTANCE.h(), interfaceC3901qJ, z4.c.f91912g | 3504, 0);
                interfaceC3901qJ.R();
                j0Var = l30.j0.f45804a;
            }
            if (j0Var == null) {
                interfaceC3901qJ.Y(-55591667);
                C3126q1.b(x1.c(category.getImageUrl(), interfaceC3901qJ, 0), x3.i(o4.m.INSTANCE, l6.i.j(50)), null, null, InterfaceC2414l.INSTANCE.e(), "", null, interfaceC3901qJ, 221232, 76);
                interfaceC3901qJ = interfaceC3901qJ;
                interfaceC3901qJ.R();
            } else {
                interfaceC3901qJ.Y(690918395);
                interfaceC3901qJ.R();
            }
            String title = category.getCategory().getTitle();
            if (title == null) {
                interfaceC3901qJ.Y(-55291371);
            } else {
                interfaceC3901qJ.Y(-55291370);
                InterfaceC3901q interfaceC3901q2 = interfaceC3901qJ;
                C3423nc.o(title, e3.r(o4.m.INSTANCE, 0.0f, l6.i.j(16), 0.0f, 0.0f, 13, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), FontWeight.INSTANCE.k(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, i6.j.INSTANCE.a(), 0, l6.x.g(20), null, null, null, 0, 0, null, 16613336, null), interfaceC3901q2, 48, 0, 131068);
                interfaceC3901qJ = interfaceC3901q2;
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
            interfaceC3878m4M.a(new z30.p() { // from class: ae0.d
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return e.j(mVar3, category, onItemClick, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 i(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j(o4.m mVar, CategoryPromotionsUiModel categoryPromotionsUiModel, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        h(mVar, categoryPromotionsUiModel, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
