package ae0;

import ae0.i0;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import b6.FontWeight;
import be0.CategoryPromotionsTabUiModel;
import be0.CategoryPromotionsUiModel;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.ImageResource;
import com.ovolab.asw.consumer2.network.model.promotion.CategoryPromotions;
import com.ovolab.asw.consumer2.network.model.promotion.PromotionTile;
import java.util.Iterator;
import java.util.List;
import kotlin.C2220l;
import kotlin.C3042h7;
import kotlin.C3158t6;
import kotlin.C3353j2;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3837g5;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2223m;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.Tooltip;
import kotlin.coroutines.Continuation;
import kotlin.lf;
import n5.g;
import nl.kruidvat.customer.app.core.KVApp;
import o4.e;
import o4.m;
import t2.a4;
import t2.e3;
import t2.h3;
import t2.q3;
import t2.t3;
import t2.u3;
import t2.x3;
import v4.r1;
import v4.t1;
import x5.TextStyle;
import xc0.v1;
import xc0.x1;

/* JADX INFO: compiled from: PromotionsTaxonomyOverviewScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\t\u001aí\u0001\u0010\u0017\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\b2\u001e\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u000b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u000f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\r2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\u000f26\u0010\u0016\u001a2\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\t0\u0013H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0019\u0010\u001a\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001e²\u0006\u000e\u0010\u001c\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001d\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "Lae0/v;", "uiState", "", "currentTab", "", "scrollToTop", "Lkotlin/Function2;", "Ll30/j0;", "onTileClick", "Lkotlin/Function3;", "onCategoryButtonClick", "Lkotlin/Function1;", "onRequestCategoryScroll", "Lkotlin/Function0;", "consumeScrollEvent", "isPageScrolled", "onTopScroll", "Lkotlin/Function6;", "", "Ld80/b;", "onTrackPromo", "n", "(Lo4/m;Lae0/v;Ljava/lang/String;ZLz30/p;Lz30/q;Lz30/l;Lz30/a;Lz30/l;Lz30/a;Lz30/t;Lz3/q;III)V", "text", "l", "(Ljava/lang/String;Lz3/q;I)V", "selectedCategoryForScroll", "showCategoriesNavigation", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i0 {

    /* JADX INFO: compiled from: PromotionsTaxonomyOverviewScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.taxonomy.PromotionsTaxonomyOverviewScreenKt$PromotionsTaxonomyOverviewScreen$1$1$1$1", f = "PromotionsTaxonomyOverviewScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1790a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ nl.kruidvat.customer.utils.r f1791b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f1792c;

        /* JADX INFO: renamed from: ae0.i0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PromotionsTaxonomyOverviewScreen.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final /* synthetic */ class C0018a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f1793a;

            static {
                int[] iArr = new int[nl.kruidvat.customer.utils.j0.values().length];
                try {
                    iArr[nl.kruidvat.customer.utils.j0.Up.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[nl.kruidvat.customer.utils.j0.Down.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f1793a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(nl.kruidvat.customer.utils.r rVar, InterfaceC3848i2<Boolean> interfaceC3848i2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f1791b = rVar;
            this.f1792c = interfaceC3848i2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f1791b, this.f1792c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f1790a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            int i11 = C0018a.f1793a[this.f1791b.b().ordinal()];
            if (i11 == 1) {
                i0.A(this.f1792c, true);
            } else if (i11 == 2) {
                i0.A(this.f1792c, false);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PromotionsTaxonomyOverviewScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.taxonomy.PromotionsTaxonomyOverviewScreenKt$PromotionsTaxonomyOverviewScreen$1$1$2$1", f = "PromotionsTaxonomyOverviewScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1794a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<String, l30.j0> f1795b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<String> f1796c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(z30.l<? super String, l30.j0> lVar, InterfaceC3848i2<String> interfaceC3848i2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f1795b = lVar;
            this.f1796c = interfaceC3848i2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f1795b, this.f1796c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f1794a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (i0.p(this.f1796c).length() == 0) {
                return l30.j0.f45804a;
            }
            this.f1795b.invoke(i0.p(this.f1796c));
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PromotionsTaxonomyOverviewScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.taxonomy.PromotionsTaxonomyOverviewScreenKt$PromotionsTaxonomyOverviewScreen$1$1$3$1", f = "PromotionsTaxonomyOverviewScreen.kt", l = {105}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f1797a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f1798b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f1799c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f1800d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f1801e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ ProductListerTaxonomyUiState f1802f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ v2.z0 f1803g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ z30.l<Boolean, l30.j0> f1804h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ z30.a<l30.j0> f1805i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(ProductListerTaxonomyUiState productListerTaxonomyUiState, v2.z0 z0Var, z30.l<? super Boolean, l30.j0> lVar, z30.a<l30.j0> aVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f1802f = productListerTaxonomyUiState;
            this.f1803g = z0Var;
            this.f1804h = lVar;
            this.f1805i = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new c(this.f1802f, this.f1803g, this.f1804h, this.f1805i, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            z30.l<Boolean, l30.j0> lVar;
            int i11;
            z30.a<l30.j0> aVar;
            Object objF = q30.b.f();
            int i12 = this.f1801e;
            if (i12 == 0) {
                l30.v.b(obj);
                Integer scrollIndex = this.f1802f.getScrollIndex();
                if (scrollIndex != null) {
                    v2.z0 z0Var = this.f1803g;
                    z30.l<Boolean, l30.j0> lVar2 = this.f1804h;
                    z30.a<l30.j0> aVar2 = this.f1805i;
                    int iIntValue = scrollIndex.intValue();
                    this.f1797a = lVar2;
                    this.f1798b = aVar2;
                    this.f1799c = iIntValue;
                    this.f1800d = 0;
                    this.f1801e = 1;
                    if (v2.z0.Q(z0Var, iIntValue, 0, this, 2, null) == objF) {
                        return objF;
                    }
                    lVar = lVar2;
                    i11 = iIntValue;
                    aVar = aVar2;
                }
                return l30.j0.f45804a;
            }
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i11 = this.f1799c;
            aVar = (z30.a) this.f1798b;
            lVar = (z30.l) this.f1797a;
            l30.v.b(obj);
            lVar.invoke(kotlin.coroutines.jvm.internal.b.a(i11 > 0));
            aVar.invoke();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PromotionsTaxonomyOverviewScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.taxonomy.PromotionsTaxonomyOverviewScreenKt$PromotionsTaxonomyOverviewScreen$1$1$4$1", f = "PromotionsTaxonomyOverviewScreen.kt", l = {R.styleable.AppCompatTheme_toolbarNavigationButtonStyle}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1806a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ v2.z0 f1807b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.l<Boolean, l30.j0> f1808c;

        /* JADX INFO: compiled from: PromotionsTaxonomyOverviewScreen.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ z30.l<Boolean, l30.j0> f1809a;

            /* JADX WARN: Multi-variable type inference failed */
            a(z30.l<? super Boolean, l30.j0> lVar) {
                this.f1809a = lVar;
            }

            public final Object c(int i11, Continuation<? super l30.j0> continuation) {
                this.f1809a.invoke(kotlin.coroutines.jvm.internal.b.a(i11 > 0));
                return l30.j0.f45804a;
            }

            @Override // i70.h
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return c(((Number) obj).intValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(v2.z0 z0Var, z30.l<? super Boolean, l30.j0> lVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f1807b = z0Var;
            this.f1808c = lVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int l(v2.z0 z0Var) {
            return z0Var.y();
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new d(this.f1807b, this.f1808c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f1806a;
            if (i11 == 0) {
                l30.v.b(obj);
                final v2.z0 z0Var = this.f1807b;
                i70.g gVarQ = C3837g5.q(new z30.a() { // from class: ae0.j0
                    @Override // z30.a
                    public final Object invoke() {
                        return Integer.valueOf(i0.d.l(z0Var));
                    }
                });
                a aVar = new a(this.f1808c);
                this.f1806a = 1;
                if (gVarQ.collect(aVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PromotionsTaxonomyOverviewScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.taxonomy.PromotionsTaxonomyOverviewScreenKt$PromotionsTaxonomyOverviewScreen$1$1$5$1", f = "PromotionsTaxonomyOverviewScreen.kt", l = {R.styleable.AppCompatTheme_windowActionBarOverlay}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1810a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ v2.z0 f1811b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.l<Boolean, l30.j0> f1812c;

        /* JADX INFO: compiled from: PromotionsTaxonomyOverviewScreen.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ z30.l<Boolean, l30.j0> f1813a;

            /* JADX WARN: Multi-variable type inference failed */
            a(z30.l<? super Boolean, l30.j0> lVar) {
                this.f1813a = lVar;
            }

            public final Object c(int i11, Continuation<? super l30.j0> continuation) {
                this.f1813a.invoke(kotlin.coroutines.jvm.internal.b.a(i11 > 0));
                return l30.j0.f45804a;
            }

            @Override // i70.h
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return c(((Number) obj).intValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(v2.z0 z0Var, z30.l<? super Boolean, l30.j0> lVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f1811b = z0Var;
            this.f1812c = lVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int l(v2.z0 z0Var) {
            return z0Var.y();
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new e(this.f1811b, this.f1812c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f1810a;
            if (i11 == 0) {
                l30.v.b(obj);
                final v2.z0 z0Var = this.f1811b;
                i70.g gVarQ = C3837g5.q(new z30.a() { // from class: ae0.k0
                    @Override // z30.a
                    public final Object invoke() {
                        return Integer.valueOf(i0.e.l(z0Var));
                    }
                });
                a aVar = new a(this.f1812c);
                this.f1810a = 1;
                if (gVarQ.collect(aVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PromotionsTaxonomyOverviewScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.taxonomy.PromotionsTaxonomyOverviewScreenKt$PromotionsTaxonomyOverviewScreen$1$1$6$1", f = "PromotionsTaxonomyOverviewScreen.kt", l = {R.styleable.AppCompatTheme_windowMinWidthMinor, R.styleable.AppCompatTheme_windowNoTitle}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class f extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1814a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f1815b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ v2.z0 f1816c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ v2.z0 f1817d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a<l30.j0> f1818e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(boolean z11, v2.z0 z0Var, v2.z0 z0Var2, z30.a<l30.j0> aVar, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f1815b = z11;
            this.f1816c = z0Var;
            this.f1817d = z0Var2;
            this.f1818e = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new f(this.f1815b, this.f1816c, this.f1817d, this.f1818e, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((f) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0044, code lost:
        
            if (v2.z0.Q(r3, 0, 0, r6, 2, null) == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r10.f1814a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L20
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                l30.v.b(r11)
                r6 = r10
                goto L47
            L13:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L1b:
                l30.v.b(r11)
                r6 = r10
                goto L38
            L20:
                l30.v.b(r11)
                boolean r11 = r10.f1815b
                if (r11 == 0) goto L4d
                v2.z0 r4 = r10.f1816c
                r10.f1814a = r3
                r5 = 0
                r6 = 0
                r8 = 2
                r9 = 0
                r7 = r10
                java.lang.Object r11 = v2.z0.Q(r4, r5, r6, r7, r8, r9)
                r6 = r7
                if (r11 != r0) goto L38
                goto L46
            L38:
                v2.z0 r3 = r6.f1817d
                r6.f1814a = r2
                r4 = 0
                r5 = 0
                r7 = 2
                r8 = 0
                java.lang.Object r11 = v2.z0.Q(r3, r4, r5, r6, r7, r8)
                if (r11 != r0) goto L47
            L46:
                return r0
            L47:
                z30.a<l30.j0> r11 = r6.f1818e
                r11.invoke()
                goto L4e
            L4d:
                r6 = r10
            L4e:
                l30.j0 r11 = l30.j0.f45804a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: ae0.i0.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: PromotionsTaxonomyOverviewScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class g implements z30.p<String, String, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.q<String, String, String, l30.j0> f1819a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ProductListerTaxonomyUiState f1820b;

        /* JADX WARN: Multi-variable type inference failed */
        g(z30.q<? super String, ? super String, ? super String, l30.j0> qVar, ProductListerTaxonomyUiState productListerTaxonomyUiState) {
            this.f1819a = qVar;
            this.f1820b = productListerTaxonomyUiState;
        }

        public final void a(String title, String uid) {
            kotlin.jvm.internal.s.i(title, "title");
            kotlin.jvm.internal.s.i(uid, "uid");
            this.f1819a.invoke(this.f1820b.getCategories().getUrlLink(), title, uid);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(String str, String str2) {
            a(str, str2);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PromotionsTaxonomyOverviewScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class h implements z30.l<String, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.l<Tooltip, l30.j0> f1821a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f1822b;

        /* JADX WARN: Multi-variable type inference failed */
        h(z30.l<? super Tooltip, l30.j0> lVar, Context context) {
            this.f1821a = lVar;
            this.f1822b = context;
        }

        public final void a(String text) {
            kotlin.jvm.internal.s.i(text, "text");
            this.f1821a.invoke(new Tooltip(this.f1822b.getString(nl.kruidvat.voordeelkaart.R.string.inactive_tooltip_title), text, null, Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_inactive_offer), l6.i.d(l6.i.j(56)), this.f1822b.getString(nl.kruidvat.voordeelkaart.R.string.button_ok), o4.e.INSTANCE.k(), 4, null));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(String str) {
            a(str);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PromotionsTaxonomyOverviewScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class i implements z30.l<Boolean, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.t<String, String, Integer, String, String, d80.b, l30.j0> f1823a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PromotionTile f1824b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f1825c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ List<List<PromotionTile>> f1826d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ List<PromotionTile> f1827e;

        /* JADX WARN: Multi-variable type inference failed */
        i(z30.t<? super String, ? super String, ? super Integer, ? super String, ? super String, ? super d80.b, l30.j0> tVar, PromotionTile promotionTile, int i11, List<? extends List<PromotionTile>> list, List<PromotionTile> list2) {
            this.f1823a = tVar;
            this.f1824b = promotionTile;
            this.f1825c = i11;
            this.f1826d = list;
            this.f1827e = list2;
        }

        public final void a(boolean z11) {
            z30.t<String, String, Integer, String, String, d80.b, l30.j0> tVar = this.f1823a;
            d80.a aVar = d80.a.f23479a;
            String strC = aVar.c(this.f1824b.getLocalizedUrlLink());
            String title = this.f1824b.getTitle();
            if (title == null) {
                title = "";
            }
            Integer numValueOf = Integer.valueOf(this.f1825c + this.f1826d.indexOf(this.f1827e));
            String title2 = this.f1824b.getTitle();
            String str = "plp_" + (title2 != null ? title2 : "") + "_banner";
            ImageResource image = this.f1824b.getImage();
            tVar.j(strC, title, numValueOf, str, aVar.b(image != null ? image.getUrl() : null), d80.b.VIEW);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(Boolean bool) {
            a(bool.booleanValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PromotionsTaxonomyOverviewScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class j implements z30.l<String, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.t<String, String, Integer, String, String, d80.b, l30.j0> f1828a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PromotionTile f1829b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f1830c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ List<List<PromotionTile>> f1831d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ List<PromotionTile> f1832e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ z30.p<Boolean, String, l30.j0> f1833f;

        /* JADX WARN: Multi-variable type inference failed */
        j(z30.t<? super String, ? super String, ? super Integer, ? super String, ? super String, ? super d80.b, l30.j0> tVar, PromotionTile promotionTile, int i11, List<? extends List<PromotionTile>> list, List<PromotionTile> list2, z30.p<? super Boolean, ? super String, l30.j0> pVar) {
            this.f1828a = tVar;
            this.f1829b = promotionTile;
            this.f1830c = i11;
            this.f1831d = list;
            this.f1832e = list2;
            this.f1833f = pVar;
        }

        public final void a(String it) {
            kotlin.jvm.internal.s.i(it, "it");
            z30.t<String, String, Integer, String, String, d80.b, l30.j0> tVar = this.f1828a;
            d80.a aVar = d80.a.f23479a;
            String strC = aVar.c(this.f1829b.getLocalizedUrlLink());
            String title = this.f1829b.getTitle();
            if (title == null) {
                title = "";
            }
            Integer numValueOf = Integer.valueOf(this.f1830c + this.f1831d.indexOf(this.f1832e));
            String title2 = this.f1829b.getTitle();
            String str = "plp_" + (title2 != null ? title2 : "") + "_banner";
            ImageResource image = this.f1829b.getImage();
            tVar.j(strC, title, numValueOf, str, aVar.b(image != null ? image.getUrl() : null), d80.b.SELECT);
            z30.p<Boolean, String, l30.j0> pVar = this.f1833f;
            Boolean storeOnly = this.f1829b.getStoreOnly();
            pVar.invoke(Boolean.valueOf(storeOnly != null ? storeOnly.booleanValue() : false), it);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(String str) {
            a(str);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PromotionsTaxonomyOverviewScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class k implements z30.l<String, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.l<Tooltip, l30.j0> f1834a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f1835b;

        /* JADX WARN: Multi-variable type inference failed */
        k(z30.l<? super Tooltip, l30.j0> lVar, Context context) {
            this.f1834a = lVar;
            this.f1835b = context;
        }

        public final void a(String text) {
            kotlin.jvm.internal.s.i(text, "text");
            this.f1834a.invoke(new Tooltip(this.f1835b.getString(nl.kruidvat.voordeelkaart.R.string.inactive_tooltip_title), text, null, Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_inactive_offer), l6.i.d(l6.i.j(56)), this.f1835b.getString(nl.kruidvat.voordeelkaart.R.string.button_ok), o4.e.INSTANCE.k(), 4, null));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(String str) {
            a(str);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class l implements z30.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final l f1836a = new l();

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(CategoryPromotionsUiModel categoryPromotionsUiModel) {
            return null;
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class m implements z30.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.l f1837a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f1838b;

        public m(z30.l lVar, List list) {
            this.f1837a = lVar;
            this.f1838b = list;
        }

        public final Object a(int i11) {
            return this.f1837a.invoke(this.f1838b.get(i11));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class n implements z30.r<v2.f, Integer, InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f1839a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.p f1840b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.q f1841c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ProductListerTaxonomyUiState f1842d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.l f1843e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Context f1844f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ z30.t f1845g;

        public n(List list, z30.p pVar, z30.q qVar, ProductListerTaxonomyUiState productListerTaxonomyUiState, z30.l lVar, Context context, z30.t tVar) {
            this.f1839a = list;
            this.f1840b = pVar;
            this.f1841c = qVar;
            this.f1842d = productListerTaxonomyUiState;
            this.f1843e = lVar;
            this.f1844f = context;
            this.f1845g = tVar;
        }

        public final void a(v2.f fVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
            int i13;
            if ((i12 & 6) == 0) {
                i13 = i12 | (interfaceC3901q.X(fVar) ? 4 : 2);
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
            CategoryPromotionsUiModel categoryPromotionsUiModel = (CategoryPromotionsUiModel) this.f1839a.get(i11);
            interfaceC3901q.Y(1974369762);
            o4.m mVarH = x3.h(e3.r(o4.m.INSTANCE, 0.0f, l6.i.j(16), 0.0f, 0.0f, 13, null), 0.0f, 1, null);
            CategoryPromotions category = categoryPromotionsUiModel.getCategory();
            z30.p pVar = this.f1840b;
            boolean zX = interfaceC3901q.X(this.f1841c) | interfaceC3901q.G(this.f1842d);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new g(this.f1841c, this.f1842d);
                interfaceC3901q.w(objE);
            }
            z30.p pVar2 = (z30.p) objE;
            boolean zX2 = interfaceC3901q.X(this.f1843e) | interfaceC3901q.G(this.f1844f);
            Object objE2 = interfaceC3901q.E();
            if (zX2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new h(this.f1843e, this.f1844f);
                interfaceC3901q.w(objE2);
            }
            ae0.l.e(mVarH, category, pVar, pVar2, (z30.l) objE2, this.f1845g, interfaceC3901q, 6, 0);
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

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class o implements z30.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final o f1846a = new o();

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(List<? extends PromotionTile> list) {
            return null;
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class p implements z30.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.l f1847a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f1848b;

        public p(z30.l lVar, List list) {
            this.f1847a = lVar;
            this.f1848b = list;
        }

        public final Object a(int i11) {
            return this.f1847a.invoke(this.f1848b.get(i11));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class q implements z30.r<v2.f, Integer, InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f1849a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.t f1850b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f1851c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.p f1852d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.l f1853e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Context f1854f;

        public q(List list, z30.t tVar, List list2, z30.p pVar, z30.l lVar, Context context) {
            this.f1849a = list;
            this.f1850b = tVar;
            this.f1851c = list2;
            this.f1852d = pVar;
            this.f1853e = lVar;
            this.f1854f = context;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void a(v2.f fVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
            boolean z11;
            boolean z12;
            List list;
            q qVar = this;
            InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
            int i13 = (i12 & 6) == 0 ? i12 | (interfaceC3901q2.X(fVar) ? 4 : 2) : i12;
            int i14 = 48;
            if ((i12 & 48) == 0) {
                i13 |= interfaceC3901q2.d(i11) ? 32 : 16;
            }
            int i15 = 1;
            int i16 = 0;
            if (!interfaceC3901q2.q((i13 & 147) != 146, i13 & 1)) {
                interfaceC3901q2.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(802480018, i13, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
            }
            List list2 = (List) qVar.f1849a.get(i11);
            interfaceC3901q2.Y(-721539355);
            float f11 = 0.0f;
            o4.m mVarH = x3.h(o4.m.INSTANCE, 0.0f, 1, null);
            InterfaceC2455v0 interfaceC2455v0B = q3.b(t2.j.f70622a.j(), o4.e.INSTANCE.l(), interfaceC3901q2, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q2.t();
            o4.m mVarE = o4.k.e(interfaceC3901q2, mVarH);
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
            interfaceC3901q2.Y(654762549);
            int i17 = 0;
            for (Object obj : list2) {
                int i18 = i17 + 1;
                if (i17 < 0) {
                    kotlin.collections.u.x();
                }
                PromotionTile promotionTile = (PromotionTile) obj;
                m.Companion companion2 = o4.m.INSTANCE;
                u3 u3Var2 = u3Var;
                float f12 = i15;
                o4.m mVarG = C3158t6.G(C3158t6.J(t3.e(u3Var, companion2, 1.0f, false, 2, null), l6.i.j(f12), t1.d(4292598747L)), l6.i.j(f12), t1.d(4292598747L), 0.0f, 4, null);
                e.Companion companion3 = o4.e.INSTANCE;
                e.b bVarG = companion3.g();
                t2.j jVar = t2.j.f70622a;
                InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(jVar.k(), bVarG, interfaceC3901q2, i14);
                int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901q2, i16));
                InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q2.t();
                o4.m mVarE2 = o4.k.e(interfaceC3901q2, mVarG);
                g.Companion companion4 = n5.g.INSTANCE;
                z30.a<n5.g> aVarB2 = companion4.b();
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
                C3970z5.i(interfaceC3901qC2, interfaceC2455v0A, companion4.d());
                C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion4.f());
                C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion4.c());
                C3970z5.g(interfaceC3901qC2, companion4.a());
                C3970z5.i(interfaceC3901qC2, mVarE2, companion4.e());
                t2.j0 j0Var = t2.j0.f70646a;
                o4.m mVarH2 = x3.h(companion2, f11, i15, null);
                InterfaceC2455v0 interfaceC2455v0B2 = q3.b(jVar.j(), companion3.l(), interfaceC3901q2, 0);
                int iHashCode3 = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
                InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901q2.t();
                o4.m mVarE3 = o4.k.e(interfaceC3901q2, mVarH2);
                z30.a<n5.g> aVarB3 = companion4.b();
                if (interfaceC3901q2.l() == null) {
                    C3873m.d();
                }
                interfaceC3901q2.J();
                if (interfaceC3901q2.getInserting()) {
                    interfaceC3901q2.M(aVarB3);
                } else {
                    interfaceC3901q2.u();
                }
                InterfaceC3901q interfaceC3901qC3 = C3970z5.c(interfaceC3901q2);
                C3970z5.i(interfaceC3901qC3, interfaceC2455v0B2, companion4.d());
                C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion4.f());
                C3970z5.d(interfaceC3901qC3, Integer.valueOf(iHashCode3), companion4.c());
                C3970z5.g(interfaceC3901qC3, companion4.a());
                C3970z5.i(interfaceC3901qC3, mVarE3, companion4.e());
                u3 u3Var3 = u3.f70811a;
                float f13 = f11;
                String title = promotionTile.getTitle();
                String localizedUrlLink = promotionTile.getLocalizedUrlLink();
                String availabilityText = promotionTile.getAvailabilityText();
                if (list2 == null || !list2.isEmpty()) {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        String availabilityText2 = ((PromotionTile) it.next()).getAvailabilityText();
                        if (((availabilityText2 == null || availabilityText2.length() == 0) ? i15 : 0) == 0) {
                            z11 = i15;
                            break;
                        }
                    }
                    z11 = 0;
                } else {
                    z11 = 0;
                }
                String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.categories_offer_action, interfaceC3901q2, 6);
                ImageResource image = promotionTile.getImage();
                String strC = x1.c(image != null ? image.getUrl() : null, interfaceC3901q2, 0);
                int i19 = i15;
                String title2 = promotionTile.getTitle();
                m.Companion companion5 = o4.m.INSTANCE;
                boolean zX = interfaceC3901q2.X(qVar.f1850b) | interfaceC3901q2.G(promotionTile) | interfaceC3901q2.d(i17) | interfaceC3901q2.G(qVar.f1851c) | interfaceC3901q2.G(list2);
                Object objE = interfaceC3901q2.E();
                if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                    i iVar = new i(qVar.f1850b, promotionTile, i17, qVar.f1851c, list2);
                    interfaceC3901q2.w(iVar);
                    objE = iVar;
                }
                o4.m mVarV = ee0.l0.v(companion5, 99, null, (z30.l) objE, 2, null);
                boolean zX2 = interfaceC3901q2.X(qVar.f1850b) | interfaceC3901q2.G(promotionTile) | interfaceC3901q2.d(i17) | interfaceC3901q2.G(qVar.f1851c) | interfaceC3901q2.G(list2) | interfaceC3901q2.X(qVar.f1852d);
                Object objE2 = interfaceC3901q2.E();
                if (zX2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                    z12 = false;
                    j jVar2 = new j(qVar.f1850b, promotionTile, i17, qVar.f1851c, list2, qVar.f1852d);
                    list = list2;
                    interfaceC3901q2.w(jVar2);
                    objE2 = jVar2;
                } else {
                    list = list2;
                    z12 = false;
                }
                z30.l lVar = (z30.l) objE2;
                boolean zX3 = interfaceC3901q2.X(qVar.f1853e) | interfaceC3901q2.G(qVar.f1854f);
                Object objE3 = interfaceC3901q2.E();
                if (zX3 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                    objE3 = new k(qVar.f1853e, qVar.f1854f);
                    interfaceC3901q2.w(objE3);
                }
                int i21 = i17;
                v1.n(mVarV, promotionTile, title, null, null, strC, title2, strB, localizedUrlLink, null, null, false, false, true, false, true, availabilityText, z11, false, false, lVar, (z30.l) objE3, interfaceC3901q, 0, 199680, 0, 810520);
                interfaceC3901q2 = interfaceC3901q;
                interfaceC3901q2.y();
                interfaceC3901q2.y();
                if (i21 == list.size() - 1 && i21 % 2 == 0) {
                    interfaceC3901q2.Y(1312279540);
                    u3Var = u3Var2;
                    i16 = 0;
                    a4.a(t3.e(u3Var, companion5, 1.0f, false, 2, null), interfaceC3901q2, 0);
                } else {
                    u3Var = u3Var2;
                    i16 = 0;
                    interfaceC3901q2.Y(1296498866);
                }
                interfaceC3901q2.R();
                qVar = this;
                i17 = i18;
                list2 = list;
                f11 = f13;
                i14 = 48;
                i15 = i19;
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 B(o4.m mVar, ProductListerTaxonomyUiState productListerTaxonomyUiState, String str, boolean z11, z30.p pVar, z30.q qVar, z30.l lVar, z30.a aVar, z30.l lVar2, z30.a aVar2, z30.t tVar, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        n(mVar, productListerTaxonomyUiState, str, z11, pVar, qVar, lVar, aVar, lVar2, aVar2, tVar, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return l30.j0.f45804a;
    }

    public static final void l(final String str, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-166926085);
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901qJ.X(str) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901qJ.q((i12 & 3) != 2, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-166926085, i12, -1, "nl.kruidvat.customer.app.ui.taxonomy.FreeShippingBanner (PromotionsTaxonomyOverviewScreen.kt:351)");
            }
            if (str == null) {
                interfaceC3901qJ.Y(677194642);
                interfaceC3901qJ.R();
                interfaceC3901q2 = interfaceC3901qJ;
            } else {
                interfaceC3901qJ.Y(677194643);
                float f11 = 16;
                interfaceC3901q2 = interfaceC3901qJ;
                C3423nc.o(str, e3.q(o4.m.INSTANCE, l6.i.j(f11), l6.i.j(f11), l6.i.j(f11), l6.i.j(f11)), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), FontWeight.INSTANCE.h(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q2, 48, 0, 131068);
                interfaceC3901q2.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: ae0.g0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return i0.m(str, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m(String str, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        l(str, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0137  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void n(o4.m r20, final ae0.ProductListerTaxonomyUiState r21, java.lang.String r22, boolean r23, final z30.p<? super java.lang.Boolean, ? super java.lang.String, l30.j0> r24, final z30.q<? super java.lang.String, ? super java.lang.String, ? super java.lang.String, l30.j0> r25, final z30.l<? super java.lang.String, l30.j0> r26, final z30.a<l30.j0> r27, final z30.l<? super java.lang.Boolean, l30.j0> r28, final z30.a<l30.j0> r29, final z30.t<? super java.lang.String, ? super java.lang.String, ? super java.lang.Integer, ? super java.lang.String, ? super java.lang.String, ? super d80.b, l30.j0> r30, kotlin.InterfaceC3901q r31, final int r32, final int r33, final int r34) {
        /*
            Method dump skipped, instruction units count: 445
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ae0.i0.n(o4.m, ae0.v, java.lang.String, boolean, z30.p, z30.q, z30.l, z30.a, z30.l, z30.a, z30.t, z3.q, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o(z30.l lVar, final ProductListerTaxonomyUiState productListerTaxonomyUiState, z30.l lVar2, z30.a aVar, boolean z11, z30.a aVar2, final String str, final z30.p pVar, final z30.q qVar, final z30.t tVar, t2.x KVTooltipScreen, final z30.l onTooltip, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        Continuation continuation;
        Context context;
        InterfaceC3848i2 interfaceC3848i2;
        Continuation continuation2;
        m.Companion companion;
        v2.z0 z0Var;
        v2.z0 z0Var2;
        m.Companion companion2;
        Continuation continuation3;
        float f11;
        Object obj;
        final ProductListerTaxonomyUiState productListerTaxonomyUiState2 = productListerTaxonomyUiState;
        z30.l lVar3 = lVar2;
        kotlin.jvm.internal.s.i(KVTooltipScreen, "$this$KVTooltipScreen");
        kotlin.jvm.internal.s.i(onTooltip, "onTooltip");
        if ((i11 & 48) == 0) {
            i12 = i11 | (interfaceC3901q.G(onTooltip) ? 32 : 16);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 145) != 144, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-256047160, i12, -1, "nl.kruidvat.customer.app.ui.taxonomy.PromotionsTaxonomyOverviewScreen.<anonymous> (PromotionsTaxonomyOverviewScreen.kt:71)");
            }
            m.Companion companion3 = o4.m.INSTANCE;
            o4.m mVarF = x3.f(companion3, 0.0f, 1, null);
            e.Companion companion4 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion4.o(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarF);
            g.Companion companion5 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion5.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion5.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion5.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion5.c());
            C3970z5.g(interfaceC3901qC, companion5.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion5.e());
            t2.y yVar = t2.y.f70889a;
            v2.z0 z0VarC = v2.c1.c(0, 0, interfaceC3901q, 0, 3);
            v2.z0 z0VarC2 = v2.c1.c(0, 0, interfaceC3901q, 0, 3);
            nl.kruidvat.customer.utils.r rVarA = nl.kruidvat.customer.utils.l.a(z0VarC, interfaceC3901q, 0);
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion6 = InterfaceC3901q.INSTANCE;
            int i13 = i12;
            if (objE == companion6.a()) {
                objE = C3886n5.e("", null, 2, null);
                interfaceC3901q.w(objE);
            }
            final InterfaceC3848i2 interfaceC3848i22 = (InterfaceC3848i2) objE;
            Context context2 = (Context) interfaceC3901q.Q(AndroidCompositionLocals_androidKt.d());
            Object objE2 = interfaceC3901q.E();
            if (objE2 == companion6.a()) {
                objE2 = C3886n5.e(Boolean.TRUE, null, 2, null);
                interfaceC3901q.w(objE2);
            }
            InterfaceC3848i2 interfaceC3848i23 = (InterfaceC3848i2) objE2;
            nl.kruidvat.customer.utils.j0 j0VarB = rVarA.b();
            boolean zG = interfaceC3901q.G(rVarA);
            Object objE3 = interfaceC3901q.E();
            if (zG || objE3 == companion6.a()) {
                objE3 = new a(rVarA, interfaceC3848i23, null);
                interfaceC3901q.w(objE3);
            }
            C3833g1.f(j0VarB, (z30.p) objE3, interfaceC3901q, 0);
            String strP = p(interfaceC3848i22);
            boolean zX = interfaceC3901q.X(lVar);
            Object objE4 = interfaceC3901q.E();
            if (zX || objE4 == companion6.a()) {
                continuation = null;
                objE4 = new b(lVar, interfaceC3848i22, null);
                interfaceC3901q.w(objE4);
            } else {
                continuation = null;
            }
            C3833g1.f(strP, (z30.p) objE4, interfaceC3901q, 0);
            Integer scrollIndex = productListerTaxonomyUiState2.getScrollIndex();
            boolean zG2 = interfaceC3901q.G(productListerTaxonomyUiState2) | interfaceC3901q.X(z0VarC) | interfaceC3901q.X(lVar3) | interfaceC3901q.X(aVar);
            Object objE5 = interfaceC3901q.E();
            if (zG2 || objE5 == companion6.a()) {
                context = context2;
                interfaceC3848i2 = interfaceC3848i23;
                continuation2 = continuation;
                companion = companion3;
                Object cVar = new c(productListerTaxonomyUiState2, z0VarC, lVar3, aVar, null);
                productListerTaxonomyUiState2 = productListerTaxonomyUiState2;
                lVar3 = lVar3;
                interfaceC3901q.w(cVar);
                objE5 = cVar;
            } else {
                context = context2;
                interfaceC3848i2 = interfaceC3848i23;
                continuation2 = continuation;
                companion = companion3;
            }
            C3833g1.f(scrollIndex, (z30.p) objE5, interfaceC3901q, 0);
            l30.j0 j0Var = l30.j0.f45804a;
            boolean zX2 = interfaceC3901q.X(z0VarC) | interfaceC3901q.X(lVar3);
            Object objE6 = interfaceC3901q.E();
            if (zX2 || objE6 == companion6.a()) {
                objE6 = new d(z0VarC, lVar3, continuation2);
                interfaceC3901q.w(objE6);
            }
            C3833g1.f(j0Var, (z30.p) objE6, interfaceC3901q, 6);
            boolean zX3 = interfaceC3901q.X(z0VarC2) | interfaceC3901q.X(lVar3);
            Object objE7 = interfaceC3901q.E();
            if (zX3 || objE7 == companion6.a()) {
                objE7 = new e(z0VarC2, lVar3, continuation2);
                interfaceC3901q.w(objE7);
            }
            C3833g1.f(j0Var, (z30.p) objE7, interfaceC3901q, 6);
            CategoryPromotionsTabUiModel categories = productListerTaxonomyUiState2.getCategories();
            List<PromotionTile> listF = productListerTaxonomyUiState2.f();
            boolean zB = interfaceC3901q.b(z11) | interfaceC3901q.X(z0VarC) | interfaceC3901q.X(z0VarC2) | interfaceC3901q.X(aVar2);
            Object objE8 = interfaceC3901q.E();
            if (zB || objE8 == companion6.a()) {
                z0Var = z0VarC;
                z0Var2 = z0VarC2;
                objE8 = new f(z11, z0Var, z0Var2, aVar2, null);
                interfaceC3901q.w(objE8);
            } else {
                z0Var = z0VarC;
                z0Var2 = z0VarC2;
            }
            C3833g1.e(categories, listF, (z30.p) objE8, interfaceC3901q, 0);
            o4.m mVarF2 = x3.f(companion, 0.0f, 1, continuation2);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), companion4.k(), interfaceC3901q, 0);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901q, mVarF2);
            z30.a<n5.g> aVarB2 = companion5.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB2);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0A, companion5.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion5.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion5.c());
            C3970z5.g(interfaceC3901qC2, companion5.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion5.e());
            t2.j0 j0Var2 = t2.j0.f70646a;
            List<CategoryPromotionsUiModel> listC = productListerTaxonomyUiState2.c();
            boolean z12 = (listC == null || listC.isEmpty() || !z(interfaceC3848i2)) ? false : true;
            m.Companion companion7 = companion;
            Continuation continuation4 = continuation2;
            boolean z13 = false;
            final Context context3 = context;
            C2220l.d(j0Var2, z12, null, null, null, null, h4.m.e(-834034020, true, new z30.q() { // from class: ae0.x
                @Override // z30.q
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return i0.q(productListerTaxonomyUiState2, interfaceC3848i22, (InterfaceC2223m) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901q, 54), interfaceC3901q, 1572870, 30);
            Object objE9 = interfaceC3901q.E();
            if (objE9 == companion6.a()) {
                Object obj2 = (String) KVApp.INSTANCE.a(context3, aa0.a.TaxonomyFreeShippingBanner);
                if (obj2 == null) {
                    obj2 = "";
                }
                interfaceC3901q.w(obj2);
                objE9 = obj2;
            }
            final String str2 = (String) objE9;
            if (productListerTaxonomyUiState2.getCategories() != null) {
                interfaceC3901q.Y(1476839957);
                o4.m mVarF3 = x3.f(companion7, 0.0f, 1, continuation4);
                boolean zX4 = interfaceC3901q.X(str) | interfaceC3901q.G(productListerTaxonomyUiState2) | interfaceC3901q.X(pVar) | interfaceC3901q.X(qVar) | ((i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32) | interfaceC3901q.G(context3) | interfaceC3901q.X(tVar);
                Object objE10 = interfaceC3901q.E();
                if (zX4 || objE10 == companion6.a()) {
                    continuation3 = continuation4;
                    f11 = 0.0f;
                    companion2 = companion7;
                    obj = new z30.l() { // from class: ae0.z
                        @Override // z30.l
                        public final Object invoke(Object obj3) {
                            return i0.s(str2, str, productListerTaxonomyUiState2, pVar, qVar, onTooltip, context3, tVar, (v2.r0) obj3);
                        }
                    };
                    interfaceC3901q.w(obj);
                } else {
                    companion2 = companion7;
                    continuation3 = continuation4;
                    obj = objE10;
                    f11 = 0.0f;
                }
                v2.e.d(mVarF3, z0Var, null, false, null, null, null, false, null, (z30.l) obj, interfaceC3901q, 6, 508);
                interfaceC3901q.R();
            } else {
                companion2 = companion7;
                continuation3 = continuation4;
                f11 = 0.0f;
                List<PromotionTile> listF2 = productListerTaxonomyUiState.f();
                if (listF2 == null || listF2.isEmpty()) {
                    interfaceC3901q.Y(1469930398);
                } else {
                    interfaceC3901q.Y(1480270572);
                    o4.m mVarF4 = x3.f(companion2, 0.0f, 1, continuation3);
                    float f12 = 16;
                    h3 h3VarI = e3.i(0.0f, l6.i.j(f12), 0.0f, l6.i.j(f12), 5, null);
                    boolean zX5 = interfaceC3901q.X(str) | interfaceC3901q.G(productListerTaxonomyUiState) | interfaceC3901q.X(tVar) | interfaceC3901q.X(pVar);
                    if ((i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32) {
                        z13 = true;
                    }
                    boolean zG3 = zX5 | z13 | interfaceC3901q.G(context3);
                    Object objE11 = interfaceC3901q.E();
                    if (zG3 || objE11 == companion6.a()) {
                        Object obj3 = new z30.l() { // from class: ae0.a0
                            @Override // z30.l
                            public final Object invoke(Object obj4) {
                                return i0.v(str2, str, productListerTaxonomyUiState, tVar, pVar, onTooltip, context3, (v2.r0) obj4);
                            }
                        };
                        interfaceC3901q.w(obj3);
                        objE11 = obj3;
                    }
                    v2.e.d(mVarF4, z0Var2, h3VarI, false, null, null, null, false, null, (z30.l) objE11, interfaceC3901q, 390, 504);
                }
                interfaceC3901q.R();
            }
            interfaceC3901q.y();
            if (productListerTaxonomyUiState.getIsLoading()) {
                interfaceC3901q.Y(1116633050);
                C3042h7.b(n2.j.d(x3.f(companion2, f11, 1, continuation3), r1.n(r1.INSTANCE.i(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), 0L, l6.i.j(40), 0.0f, interfaceC3901q, 390, 10);
            } else {
                interfaceC3901q.Y(1099373428);
            }
            interfaceC3901q.R();
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String p(InterfaceC3848i2<String> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q(ProductListerTaxonomyUiState productListerTaxonomyUiState, final InterfaceC3848i2 interfaceC3848i2, InterfaceC2223m AnimatedVisibility, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(AnimatedVisibility, "$this$AnimatedVisibility");
        if (C3804c0.m()) {
            C3804c0.q(-834034020, i11, -1, "nl.kruidvat.customer.app.ui.taxonomy.PromotionsTaxonomyOverviewScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PromotionsTaxonomyOverviewScreen.kt:133)");
        }
        m.Companion companion = o4.m.INSTANCE;
        o4.m mVarH = x3.h(companion, 0.0f, 1, null);
        InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901q, 0);
        int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
        InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
        o4.m mVarE = o4.k.e(interfaceC3901q, mVarH);
        g.Companion companion2 = n5.g.INSTANCE;
        z30.a<n5.g> aVarB = companion2.b();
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
        C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion2.d());
        C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
        C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
        C3970z5.g(interfaceC3901qC, companion2.a());
        C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
        t2.j0 j0Var = t2.j0.f70646a;
        float f11 = 16;
        o4.m mVarR = e3.r(companion, 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null);
        List<CategoryPromotionsUiModel> listC = productListerTaxonomyUiState.c();
        if (listC == null) {
            listC = kotlin.collections.u.n();
        }
        List<CategoryPromotionsUiModel> list = listC;
        Object objE = interfaceC3901q.E();
        if (objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new z30.l() { // from class: ae0.f0
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return i0.r(interfaceC3848i2, (String) obj);
                }
            };
            interfaceC3901q.w(objE);
        }
        ae0.e.e(mVarR, list, (z30.l) objE, interfaceC3901q, 390, 0);
        C3353j2.h(x3.h(e3.r(companion, 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null), 0.0f, 1, null), l6.i.j(1), ce0.a.j(), interfaceC3901q, 438, 0);
        interfaceC3901q.y();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r(InterfaceC3848i2 interfaceC3848i2, String it) {
        kotlin.jvm.internal.s.i(it, "it");
        y(interfaceC3848i2, it);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s(String str, String str2, ProductListerTaxonomyUiState productListerTaxonomyUiState, z30.p pVar, z30.q qVar, z30.l lVar, Context context, z30.t tVar, v2.r0 LazyColumn) {
        final ProductListerTaxonomyUiState productListerTaxonomyUiState2;
        kotlin.jvm.internal.s.i(LazyColumn, "$this$LazyColumn");
        if (kotlin.jvm.internal.s.e(str, str2)) {
            productListerTaxonomyUiState2 = productListerTaxonomyUiState;
            v2.r0.g(LazyColumn, null, null, h4.m.c(-1927595412, true, new z30.q() { // from class: ae0.d0
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return i0.t(productListerTaxonomyUiState2, (v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }), 3, null);
        } else {
            productListerTaxonomyUiState2 = productListerTaxonomyUiState;
        }
        List<CategoryPromotionsUiModel> listA = productListerTaxonomyUiState2.getCategories().a();
        if (listA == null) {
            listA = kotlin.collections.u.n();
        }
        List<CategoryPromotionsUiModel> list = listA;
        LazyColumn.c(list.size(), null, new m(l.f1836a, list), h4.m.c(802480018, true, new n(list, pVar, qVar, productListerTaxonomyUiState2, lVar, context, tVar)));
        final String bottomText = productListerTaxonomyUiState.getBottomText();
        if (bottomText != null) {
            v2.r0.g(LazyColumn, null, null, h4.m.c(-919306575, true, new z30.q() { // from class: ae0.e0
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return i0.u(bottomText, (v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }), 3, null);
        }
        v2.r0.g(LazyColumn, null, null, s.f1963a.b(), 3, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t(ProductListerTaxonomyUiState productListerTaxonomyUiState, v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1927595412, i11, -1, "nl.kruidvat.customer.app.ui.taxonomy.PromotionsTaxonomyOverviewScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PromotionsTaxonomyOverviewScreen.kt:166)");
            }
            l(productListerTaxonomyUiState.getTopText(), interfaceC3901q, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u(String str, v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-919306575, i11, -1, "nl.kruidvat.customer.app.ui.taxonomy.PromotionsTaxonomyOverviewScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PromotionsTaxonomyOverviewScreen.kt:201)");
            }
            float f11 = 16;
            lf.h(str, e3.r(o4.m.INSTANCE, l6.i.j(f11), l6.i.j(32), l6.i.j(f11), 0.0f, 8, null), new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), false, interfaceC3901q, 48, 8);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 v(String str, String str2, final ProductListerTaxonomyUiState productListerTaxonomyUiState, z30.t tVar, z30.p pVar, z30.l lVar, Context context, v2.r0 LazyColumn) {
        kotlin.jvm.internal.s.i(LazyColumn, "$this$LazyColumn");
        if (kotlin.jvm.internal.s.e(str, str2)) {
            v2.r0.g(LazyColumn, null, null, h4.m.c(-1948988779, true, new z30.q() { // from class: ae0.b0
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return i0.w(productListerTaxonomyUiState, (v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }), 3, null);
        }
        List listG0 = kotlin.collections.u.g0(productListerTaxonomyUiState.f(), 2);
        LazyColumn.c(listG0.size(), null, new p(o.f1846a, listG0), h4.m.c(802480018, true, new q(listG0, tVar, listG0, pVar, lVar, context)));
        v2.r0.g(LazyColumn, null, null, h4.m.c(1348976314, true, new z30.q() { // from class: ae0.c0
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return i0.x(productListerTaxonomyUiState, (v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 w(ProductListerTaxonomyUiState productListerTaxonomyUiState, v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1948988779, i11, -1, "nl.kruidvat.customer.app.ui.taxonomy.PromotionsTaxonomyOverviewScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PromotionsTaxonomyOverviewScreen.kt:231)");
            }
            l(productListerTaxonomyUiState.getTopText(), interfaceC3901q, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 x(ProductListerTaxonomyUiState productListerTaxonomyUiState, v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1348976314, i11, -1, "nl.kruidvat.customer.app.ui.taxonomy.PromotionsTaxonomyOverviewScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PromotionsTaxonomyOverviewScreen.kt:312)");
            }
            String bottomText = productListerTaxonomyUiState.getBottomText();
            if (bottomText == null) {
                interfaceC3901q.Y(-655533016);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(-655533015);
                float f11 = 16;
                lf.h(bottomText, x3.h(e3.r(o4.m.INSTANCE, l6.i.j(f11), l6.i.j(f11), l6.i.j(f11), 0.0f, 8, null), 0.0f, 1, null), new TextStyle(ce0.a.u0(), l6.x.g(21), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16646104, null), false, interfaceC3901q, 48, 8);
                interfaceC3901q.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    private static final void y(InterfaceC3848i2<String> interfaceC3848i2, String str) {
        interfaceC3848i2.setValue(str);
    }

    private static final boolean z(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }
}
