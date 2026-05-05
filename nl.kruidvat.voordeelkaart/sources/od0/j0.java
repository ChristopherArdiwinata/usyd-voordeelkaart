package od0;

import b6.FontWeight;
import c80.AccessibleIconParams;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import java.util.List;
import kotlin.C3007e2;
import kotlin.C3126q1;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import n5.g;
import nl.kruidvat.customer.app.model.modiface.ModiFaceMedia;
import nl.kruidvat.customer.app.model.modiface.ModiFaceMediaComponent;
import nl.kruidvat.customer.app.model.modiface.ModiFaceMediaImage;
import o4.m;
import w2.b;
import x5.TextStyle;

/* JADX INFO: compiled from: ModifaceSetupScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a?\u0010\t\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"", "Lnl/kruidvat/customer/app/model/modiface/ModiFaceMediaComponent;", "models", "Lkotlin/Function1;", "", "Ll30/j0;", "onVirtualTryOnWithModel", "Lkotlin/Function0;", "onVirtualTryOnWithCamera", "c", "(Ljava/util/List;Lz30/l;Lz30/a;Lz3/q;I)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j0 {

    /* JADX INFO: compiled from: ModifaceSetupScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ModiFaceMediaComponent f57468a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<String, l30.j0> f57469b;

        /* JADX WARN: Multi-variable type inference failed */
        a(ModiFaceMediaComponent modiFaceMediaComponent, z30.l<? super String, l30.j0> lVar) {
            this.f57468a = modiFaceMediaComponent;
            this.f57469b = lVar;
        }

        public final void a() {
            String downloadUrl;
            ModiFaceMedia modelMedia = this.f57468a.getModelMedia();
            String url = null;
            ModiFaceMediaImage beforeAfter = modelMedia != null ? modelMedia.getBeforeAfter() : null;
            if (beforeAfter != null && (downloadUrl = beforeAfter.getDownloadUrl()) != null) {
                url = downloadUrl;
            } else if (beforeAfter != null) {
                url = beforeAfter.getUrl();
            }
            if (url != null) {
                this.f57469b.invoke(url);
            }
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements z30.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f57470a = new b();

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(ModiFaceMediaComponent modiFaceMediaComponent) {
            return null;
        }
    }

    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements z30.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.l f57471a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f57472b;

        public c(z30.l lVar, List list) {
            this.f57471a = lVar;
            this.f57472b = list;
        }

        public final Object a(int i11) {
            return this.f57471a.invoke(this.f57472b.get(i11));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d implements z30.r<w2.z, Integer, InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f57473a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l f57474b;

        public d(List list, z30.l lVar) {
            this.f57473a = list;
            this.f57474b = lVar;
        }

        public final void a(w2.z zVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
            int i13;
            ModiFaceMediaImage grid;
            if ((i12 & 6) == 0) {
                i13 = (interfaceC3901q.X(zVar) ? 4 : 2) | i12;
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
                C3804c0.q(-1117249557, i13, -1, "androidx.compose.foundation.lazy.grid.items.<anonymous> (LazyGridDsl.kt:539)");
            }
            ModiFaceMediaComponent modiFaceMediaComponent = (ModiFaceMediaComponent) this.f57473a.get(i11);
            interfaceC3901q.Y(-1851398491);
            ModiFaceMedia modelMedia = modiFaceMediaComponent.getModelMedia();
            String url = (modelMedia == null || (grid = modelMedia.getGrid()) == null) ? null : grid.getUrl();
            m.Companion companion = o4.m.INSTANCE;
            boolean zG = interfaceC3901q.G(modiFaceMediaComponent) | interfaceC3901q.X(this.f57474b);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new a(modiFaceMediaComponent, this.f57474b);
                interfaceC3901q.w(objE);
            }
            C3126q1.b(url, t2.e3.n(ee0.l0.l(companion, (z30.a) objE), l6.i.j(4)), null, null, null, null, null, interfaceC3901q, 0, R.styleable.AppCompatTheme_windowMinWidthMajor);
            interfaceC3901q.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.r
        public /* bridge */ /* synthetic */ l30.j0 f(w2.z zVar, Integer num, InterfaceC3901q interfaceC3901q, Integer num2) {
            a(zVar, num.intValue(), interfaceC3901q, num2.intValue());
            return l30.j0.f45804a;
        }
    }

    public static final void c(final List<ModiFaceMediaComponent> models, final z30.l<? super String, l30.j0> onVirtualTryOnWithModel, z30.a<l30.j0> aVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        final z30.a<l30.j0> onVirtualTryOnWithCamera = aVar;
        kotlin.jvm.internal.s.i(models, "models");
        kotlin.jvm.internal.s.i(onVirtualTryOnWithModel, "onVirtualTryOnWithModel");
        kotlin.jvm.internal.s.i(onVirtualTryOnWithCamera, "onVirtualTryOnWithCamera");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-981247986);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(models) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(onVirtualTryOnWithModel) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(onVirtualTryOnWithCamera) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-981247986, i12, -1, "nl.kruidvat.customer.app.ui.productdetail.ModifaceSetupScreen (ModifaceSetupScreen.kt:37)");
            }
            m.Companion companion = o4.m.INSTANCE;
            float f11 = 16;
            o4.m mVarN = t2.e3.n(n2.j.d(companion, ce0.a.c(), null, 2, null), l6.i.j(f11));
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901qJ, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarN);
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.j0 j0Var = t2.j0.f70646a;
            int i13 = i12;
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.sheet_virtual_tryon_model_title, interfaceC3901qJ, 6), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(24), new FontWeight(700), null, null, ce0.c.b(), null, l6.x.e(0.24d), null, null, null, 0L, null, null, null, 0, 0, l6.x.g(32), null, null, null, 0, 0, null, 16645976, null), interfaceC3901qJ, 0, 0, 131070);
            float f12 = 8;
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.sheet_virtual_tryon_model_subtitle, interfaceC3901qJ, 6), t2.e3.r(companion, 0.0f, l6.i.j(f12), 0.0f, 0.0f, 13, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, l6.x.e(0.32d), null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16645976, null), interfaceC3901qJ, 48, 0, 131068);
            b.a aVar2 = new b.a(3);
            o4.m mVarP = t2.e3.p(companion, 0.0f, l6.i.j(f11), 1, null);
            boolean zG = interfaceC3901qJ.G(models) | ((i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32);
            Object objE = interfaceC3901qJ.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: od0.h0
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return j0.d(models, onVirtualTryOnWithModel, (w2.x0) obj);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            w2.i.c(aVar2, mVarP, null, null, false, null, null, null, false, null, (z30.l) objE, interfaceC3901qJ, 48, 0, 1020);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.sheet_virtual_tryon_yourself_title, interfaceC3901qJ, 6), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(24), new FontWeight(700), null, null, ce0.c.b(), null, l6.x.e(0.24d), null, null, null, 0L, null, null, null, 0, 0, l6.x.g(32), null, null, null, 0, 0, null, 16645976, null), interfaceC3901qJ, 0, 0, 131070);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.sheet_virtual_tryon_yourself_subtitle, interfaceC3901qJ, 6), t2.e3.r(companion, 0.0f, l6.i.j(f12), 0.0f, 0.0f, 13, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, l6.x.e(0.32d), null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16645976, null), interfaceC3901qJ, 48, 0, 131068);
            C3007e2.h(s5.f.b(nl.kruidvat.voordeelkaart.R.string.sheet_virtual_tryon_yourself_action, interfaceC3901qJ, 6), new TextStyle(ce0.a.s(), l6.x.g(20), new FontWeight(700), null, null, ce0.c.b(), null, l6.x.e(0.2d), null, null, null, 0L, null, null, null, 0, 0, l6.x.g(26), null, null, null, 0, 0, null, 16645976, null), t2.e3.r(t2.x3.h(companion, 0.0f, 1, null), 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null), ce0.a.Y(), 0L, ce0.a.i(), 0.0f, null, false, new AccessibleIconParams(nl.kruidvat.voordeelkaart.R.drawable.icon_camera_24, null, l6.i.d(l6.i.j(24)), null, 10, null), null, null, false, 0.0f, 0.0f, 0.0f, null, 0, null, false, false, null, null, aVar, interfaceC3901qJ, 200064, 0, (i13 << 3) & 7168, 8388048);
            onVirtualTryOnWithCamera = aVar;
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: od0.i0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return j0.e(models, onVirtualTryOnWithModel, onVirtualTryOnWithCamera, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 d(List list, z30.l lVar, w2.x0 LazyVerticalGrid) {
        kotlin.jvm.internal.s.i(LazyVerticalGrid, "$this$LazyVerticalGrid");
        LazyVerticalGrid.f(list.size(), null, null, new c(b.f57470a, list), h4.m.c(-1117249557, true, new d(list, lVar)));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e(List list, z30.l lVar, z30.a aVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        c(list, lVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }
}
