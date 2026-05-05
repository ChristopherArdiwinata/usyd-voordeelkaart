package rd0;

import com.adyen.threeds2.R;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import nl.kruidvat.customer.app.model.gses.GSESScoreEnum;
import t2.e3;
import v4.r1;

/* JADX INFO: compiled from: ProductGsesBanner.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u000f\u0010\u0005\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lnl/kruidvat/customer/app/model/gses/GSESScoreEnum;", "ratingScore", "Ll30/j0;", "c", "(Lnl/kruidvat/customer/app/model/gses/GSESScoreEnum;Lz3/q;I)V", "e", "(Lz3/q;I)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k {

    /* JADX INFO: compiled from: ProductGsesBanner.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f65679a;

        static {
            int[] iArr = new int[GSESScoreEnum.values().length];
            try {
                iArr[GSESScoreEnum.A.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GSESScoreEnum.B.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GSESScoreEnum.C.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[GSESScoreEnum.D.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[GSESScoreEnum.E.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[GSESScoreEnum.F.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f65679a = iArr;
        }
    }

    public static final void c(final GSESScoreEnum ratingScore, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        String strB;
        kotlin.jvm.internal.s.i(ratingScore, "ratingScore");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1361566370);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.d(ratingScore.ordinal()) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if (interfaceC3901qJ.q((i12 & 3) != 2, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1361566370, i12, -1, "nl.kruidvat.customer.app.ui.productdetail.gses.ProductGSESBanner (ProductGsesBanner.kt:20)");
            }
            switch (a.f65679a[ratingScore.ordinal()]) {
                case 1:
                    interfaceC3901qJ.Y(-1499739277);
                    strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.product_details_gses_banner_content_description_rating_a, interfaceC3901qJ, 6);
                    interfaceC3901qJ.R();
                    break;
                case 2:
                    interfaceC3901qJ.Y(-1499735789);
                    strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.product_details_gses_banner_content_description_rating_b, interfaceC3901qJ, 6);
                    interfaceC3901qJ.R();
                    break;
                case 3:
                    interfaceC3901qJ.Y(-1499732301);
                    strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.product_details_gses_banner_content_description_rating_c, interfaceC3901qJ, 6);
                    interfaceC3901qJ.R();
                    break;
                case 4:
                    interfaceC3901qJ.Y(-1499728813);
                    strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.product_details_gses_banner_content_description_rating_d, interfaceC3901qJ, 6);
                    interfaceC3901qJ.R();
                    break;
                case 5:
                    interfaceC3901qJ.Y(-1499725325);
                    strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.product_details_gses_banner_content_description_rating_e, interfaceC3901qJ, 6);
                    interfaceC3901qJ.R();
                    break;
                case 6:
                    interfaceC3901qJ.Y(-1499721837);
                    strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.product_details_gses_banner_content_description_rating_f, interfaceC3901qJ, 6);
                    interfaceC3901qJ.R();
                    break;
                default:
                    interfaceC3901qJ.Y(-1499740214);
                    interfaceC3901qJ.R();
                    throw new NoWhenBranchMatchedException();
            }
            C3559x2.e(s5.d.c(ratingScore.getRes(), interfaceC3901qJ, 0), strB, o4.m.INSTANCE, r1.INSTANCE.h(), interfaceC3901qJ, z4.c.f91912g | 3456, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: rd0.i
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return k.d(ratingScore, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 d(GSESScoreEnum gSESScoreEnum, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        c(gSESScoreEnum, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    public static final void e(InterfaceC3901q interfaceC3901q, final int i11) {
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-143897260);
        if (interfaceC3901qJ.q(i11 != 0, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-143897260, i11, -1, "nl.kruidvat.customer.app.ui.productdetail.gses.ProductGSESEmptyBanner (ProductGsesBanner.kt:40)");
            }
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_nature_impact_score_selection_none, interfaceC3901qJ, 6), s5.f.b(nl.kruidvat.voordeelkaart.R.string.product_details_gses_empty_banner_subtext, interfaceC3901qJ, 6), e3.r(o4.m.INSTANCE, 0.0f, l6.i.j(3), 0.0f, 0.0f, 13, null), r1.INSTANCE.h(), interfaceC3901qJ, z4.c.f91912g | 3456, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: rd0.j
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return k.f(i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 f(int i11, InterfaceC3901q interfaceC3901q, int i12) {
        e(interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }
}
