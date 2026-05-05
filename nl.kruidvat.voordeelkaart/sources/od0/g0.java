package od0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.ImageResource;
import com.ovolab.asw.consumer2.network.model.modiface.ModiFaceProduct;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.List;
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
import o4.m;
import tc0.ModifaceUiState;

/* JADX INFO: compiled from: ModifaceScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aK\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\tH\u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Ltc0/c;", "modifaceUseCase", "Ltc0/a;", "uiState", "", "modelImageUrl", "Lkotlin/Function1;", "Ll30/j0;", "onSelectProduct", "Lkotlin/Function0;", "onDismiss", "d", "(Ltc0/c;Ltc0/a;Ljava/lang/String;Lz30/l;Lz30/a;Lz3/q;I)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g0 {
    public static final void d(final tc0.c modifaceUseCase, final ModifaceUiState uiState, final String str, final z30.l<? super String, l30.j0> onSelectProduct, final z30.a<l30.j0> onDismiss, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        ImageResource thumbnailImage;
        kotlin.jvm.internal.s.i(modifaceUseCase, "modifaceUseCase");
        kotlin.jvm.internal.s.i(uiState, "uiState");
        kotlin.jvm.internal.s.i(onSelectProduct, "onSelectProduct");
        kotlin.jvm.internal.s.i(onDismiss, "onDismiss");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1201187901);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(modifaceUseCase) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(uiState) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.X(str) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= interfaceC3901qJ.G(onSelectProduct) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i12 |= interfaceC3901qJ.G(onDismiss) ? 16384 : 8192;
        }
        int i13 = i12;
        if (interfaceC3901qJ.q((i13 & 9363) != 9362, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1201187901, i13, -1, "nl.kruidvat.customer.app.ui.productdetail.ModifaceScreen (ModifaceScreen.kt:15)");
            }
            m.Companion companion = o4.m.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901qJ, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, companion);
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
            z.h(t2.i0.e(t2.j0.f70646a, companion, 1.0f, false, 2, null), modifaceUseCase, str, uiState.getCurrentModifaceProduct(), interfaceC3901qJ, (i13 & 896) | ((i13 << 3) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle), 0);
            List<ModiFaceProduct> listF = uiState.f();
            String currentProductCode = uiState.getCurrentProductCode();
            boolean zG = interfaceC3901qJ.G(modifaceUseCase);
            Object objE = interfaceC3901qJ.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: od0.d0
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return g0.e(modifaceUseCase, (ModiFaceProduct) obj);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            o.d(listF, currentProductCode, (z30.l) objE, interfaceC3901qJ, 0);
            ModiFaceProduct currentModifaceProduct = uiState.getCurrentModifaceProduct();
            String url = null;
            String name = currentModifaceProduct != null ? currentModifaceProduct.getName() : null;
            if (name == null) {
                name = "";
            }
            ModiFaceProduct currentModifaceProduct2 = uiState.getCurrentModifaceProduct();
            if (currentModifaceProduct2 != null && (thumbnailImage = currentModifaceProduct2.getThumbnailImage()) != null) {
                url = thumbnailImage.getUrl();
            }
            String str2 = url != null ? url : "";
            boolean zG2 = interfaceC3901qJ.G(uiState) | ((i13 & 7168) == 2048) | ((57344 & i13) == 16384);
            Object objE2 = interfaceC3901qJ.E();
            if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.a() { // from class: od0.e0
                    @Override // z30.a
                    public final Object invoke() {
                        return g0.f(uiState, onSelectProduct, onDismiss);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            c0.c(name, str2, (z30.a) objE2, interfaceC3901qJ, 0);
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: od0.f0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return g0.g(modifaceUseCase, uiState, str, onSelectProduct, onDismiss, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e(tc0.c cVar, ModiFaceProduct it) {
        kotlin.jvm.internal.s.i(it, "it");
        cVar.b(it);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 f(ModifaceUiState modifaceUiState, z30.l lVar, z30.a aVar) {
        String currentProductCode = modifaceUiState.getCurrentProductCode();
        if (currentProductCode != null) {
            lVar.invoke(currentProductCode);
        }
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g(tc0.c cVar, ModifaceUiState modifaceUiState, String str, z30.l lVar, z30.a aVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        d(cVar, modifaceUiState, str, lVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }
}
