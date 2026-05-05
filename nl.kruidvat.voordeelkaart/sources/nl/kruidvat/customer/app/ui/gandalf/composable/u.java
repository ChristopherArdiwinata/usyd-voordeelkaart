package nl.kruidvat.customer.app.ui.gandalf.composable;

import b6.FontWeight;
import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfCategoryCarouselComponent;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.C3126q1;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2414l;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import n5.g;
import nl.kruidvat.customer.app.ui.gandalf.composable.CategoryCarouselUiModel;
import o4.e;
import t2.j;
import x5.TextStyle;

/* JADX INFO: compiled from: CategoryCarouselComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a=\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a=\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0011²\u0006\f\u0010\u0010\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, d2 = {"Lo4/m;", "modifier", "Lcom/ovolab/aswgandalf/model/GandalfCategoryCarouselComponent;", "component", "", "isAutoPlayed", "Lkotlin/Function1;", "", "Ll30/j0;", "onClick", "e", "(Lo4/m;Lcom/ovolab/aswgandalf/model/GandalfCategoryCarouselComponent;ZLz30/l;Lz3/q;II)V", "Lnl/kruidvat/customer/app/ui/gandalf/composable/v;", "uiState", "f", "(Lo4/m;Lnl/kruidvat/customer/app/ui/gandalf/composable/v;ZLz30/l;Lz3/q;II)V", "isTalkbackActive", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class u {
    public static final void e(o4.m mVar, final GandalfCategoryCarouselComponent component, final boolean z11, final z30.l<? super String, l30.j0> onClick, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        final o4.m mVar2;
        kotlin.jvm.internal.s.i(component, "component");
        kotlin.jvm.internal.s.i(onClick, "onClick");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(397604697);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.X(mVar) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(component) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.b(z11) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(onClick) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((i13 & 1171) != 1170, i13 & 1)) {
            o4.m mVar3 = i14 != 0 ? o4.m.INSTANCE : mVar;
            if (C3804c0.m()) {
                C3804c0.q(397604697, i13, -1, "nl.kruidvat.customer.app.ui.gandalf.composable.CategoryCarouselComposable (CategoryCarouselComposable.kt:67)");
            }
            boolean zX = interfaceC3901qJ.X(component);
            Object objE = interfaceC3901qJ.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new CategoryCarouselUiModel(component);
                interfaceC3901qJ.w(objE);
            }
            f(mVar3, (CategoryCarouselUiModel) objE, z11, onClick, interfaceC3901qJ, i13 & 8078, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar2 = mVar3;
        } else {
            interfaceC3901qJ.N();
            mVar2 = mVar;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.q
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return u.g(mVar2, component, z11, onClick, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void f(o4.m mVar, final CategoryCarouselUiModel uiState, final boolean z11, final z30.l<? super String, l30.j0> onClick, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        final o4.m mVar3;
        kotlin.jvm.internal.s.i(uiState, "uiState");
        kotlin.jvm.internal.s.i(onClick, "onClick");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1568192510);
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
            i13 |= interfaceC3901qJ.G(uiState) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.b(z11) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(onClick) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((i13 & 1171) != 1170, i13 & 1)) {
            mVar3 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-1568192510, i13, -1, "nl.kruidvat.customer.app.ui.gandalf.composable.CategoryCarouselComposable (CategoryCarouselComposable.kt:85)");
            }
            InterfaceC3848i2<Boolean> interfaceC3848i2E = c80.d.e(null, interfaceC3901qJ, 0, 1);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901qJ, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVar3);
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
            t2.j0 j0Var = t2.j0.f70646a;
            c7.f(t2.e3.p(o4.m.INSTANCE, l6.i.j(16), 0.0f, 2, null), uiState.getTitle(), null, uiState.getTitleColor(), null, null, interfaceC3901qJ, 6, 52);
            w1.f(uiState.a(), null, null, z11 && !h(interfaceC3848i2E), k00.a.g(R.styleable.AppCompatTheme_windowFixedHeightMajor, interfaceC3901qJ, 6), 0L, h4.m.e(-378777505, true, new z30.s() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.r
                @Override // z30.s
                public final Object y(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                    return u.i(onClick, (o4.m) obj, ((Integer) obj2).intValue(), (CategoryCarouselUiModel.Item) obj3, (InterfaceC3901q) obj4, ((Integer) obj5).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901qJ, 1572864, 38);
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
            interfaceC3878m4M.a(new z30.p() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.s
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return u.k(mVar3, uiState, z11, onClick, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g(o4.m mVar, GandalfCategoryCarouselComponent gandalfCategoryCarouselComponent, boolean z11, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        e(mVar, gandalfCategoryCarouselComponent, z11, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    private static final boolean h(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 i(final z30.l lVar, o4.m modifier, int i11, final CategoryCarouselUiModel.Item item, InterfaceC3901q interfaceC3901q, int i12) {
        int i13;
        kotlin.jvm.internal.s.i(modifier, "modifier");
        kotlin.jvm.internal.s.i(item, "item");
        if ((i12 & 6) == 0) {
            i13 = (interfaceC3901q.X(modifier) ? 4 : 2) | i12;
        } else {
            i13 = i12;
        }
        if ((i12 & 384) == 0) {
            i13 |= interfaceC3901q.X(item) ? 256 : 128;
        }
        if (interfaceC3901q.q((i13 & 1155) != 1154, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-378777505, i13, -1, "nl.kruidvat.customer.app.ui.gandalf.composable.CategoryCarouselComposable.<anonymous>.<anonymous> (CategoryCarouselComposable.kt:102)");
            }
            e.b bVarG = o4.e.INSTANCE.g();
            j.f fVarR = t2.j.f70622a.r(l6.i.j(16));
            boolean zX = interfaceC3901q.X(lVar) | ((i13 & 896) == 256);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.t
                    @Override // z30.a
                    public final Object invoke() {
                        return u.j(item, lVar);
                    }
                };
                interfaceC3901q.w(objE);
            }
            o4.m mVarL = ee0.l0.l(modifier, (z30.a) objE);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(fVarR, bVarG, interfaceC3901q, 54);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarL);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.j0 j0Var = t2.j0.f70646a;
            C3126q1.b(item.getImageUrl(), t2.x3.r(o4.m.INSTANCE, k00.a.g(64, interfaceC3901q, 6)), null, null, InterfaceC2414l.INSTANCE.a(), null, null, interfaceC3901q, 24576, 108);
            String title = item.getTitle();
            if (title == null) {
                title = "";
            }
            C3423nc.o(title, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, i6.v.INSTANCE.b(), false, c80.d.c(2, null, interfaceC3901q, 6, 2), 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(700), null, null, ce0.c.b(), null, l6.x.e(0.32d), null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16645976, null), interfaceC3901q, 0, 384, 110590);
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
    public static final l30.j0 j(CategoryCarouselUiModel.Item item, z30.l lVar) {
        String categoryUrl = item.getCategoryUrl();
        if (categoryUrl != null) {
            lVar.invoke(categoryUrl);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 k(o4.m mVar, CategoryCarouselUiModel categoryCarouselUiModel, boolean z11, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        f(mVar, categoryCarouselUiModel, z11, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
