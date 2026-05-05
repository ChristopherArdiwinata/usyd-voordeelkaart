package xc0;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfButtonComponent;
import com.ovolab.aswgandalf.model.GandalfImage;
import com.ovolab.aswgandalf.model.GandalfImageTextBannerComponent;
import ha0.AccountBannerCarouselComponent;
import java.util.List;
import kotlin.C3181w1;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import t2.e3;

/* JADX INFO: compiled from: BannerListComponent.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a?\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lo4/m;", "modifier", "Lha0/a;", "personalOffersComponent", "", "showHeart", "Lkotlin/Function1;", "", "Ll30/j0;", "onButtonClick", "d", "(Lo4/m;Lha0/a;ZLz30/l;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g {
    /* JADX WARN: Removed duplicated region for block: B:33:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void d(o4.m r14, final ha0.AccountBannerCarouselComponent r15, boolean r16, final z30.l<? super java.lang.String, l30.j0> r17, kotlin.InterfaceC3901q r18, final int r19, final int r20) {
        /*
            Method dump skipped, instruction units count: 215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xc0.g.d(o4.m, ha0.a, boolean, z30.l, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e(AccountBannerCarouselComponent accountBannerCarouselComponent, final z30.l lVar, t2.i0 KVTitleWithContent, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        int i13;
        int i14;
        final GandalfImageTextBannerComponent gandalfImageTextBannerComponent;
        InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
        kotlin.jvm.internal.s.i(KVTitleWithContent, "$this$KVTitleWithContent");
        int i15 = 0;
        if (interfaceC3901q2.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1234092390, i11, -1, "nl.kruidvat.customer.app.ui.mykruidvat.components.BannerListComponent.<anonymous> (BannerListComponent.kt:23)");
            }
            List<GandalfImageTextBannerComponent> gandalfBanners = accountBannerCarouselComponent.getGandalfBanners();
            int size = gandalfBanners != null ? gandalfBanners.size() : 0;
            int i16 = 0;
            while (i16 < size) {
                List<GandalfImageTextBannerComponent> gandalfBanners2 = accountBannerCarouselComponent.getGandalfBanners();
                if (gandalfBanners2 == null || (gandalfImageTextBannerComponent = gandalfBanners2.get(i16)) == null) {
                    i12 = size;
                    i13 = i16;
                    i14 = i15;
                } else {
                    float f11 = 8;
                    o4.m mVarR = e3.r(o4.m.INSTANCE, l6.i.j(f11), l6.i.j(f11), l6.i.j(f11), 0.0f, 8, null);
                    int i17 = size;
                    String headline = gandalfImageTextBannerComponent.getHeadline();
                    int i18 = i16;
                    String content = gandalfImageTextBannerComponent.getContent();
                    GandalfButtonComponent button = gandalfImageTextBannerComponent.getButton();
                    String buttonText = button != null ? button.getButtonText() : null;
                    GandalfImage backgroundImage = gandalfImageTextBannerComponent.getBackgroundImage();
                    String url = backgroundImage != null ? backgroundImage.getUrl() : null;
                    if (url == null) {
                        url = "";
                    }
                    String str = buttonText;
                    String url2 = null;
                    long jY = ce0.a.Y();
                    GandalfImage media = gandalfImageTextBannerComponent.getMedia();
                    if (media != null) {
                        url2 = media.getUrl();
                    }
                    String strC = x1.c(url2, interfaceC3901q2, i15);
                    boolean zX = interfaceC3901q2.X(lVar) | interfaceC3901q2.G(gandalfImageTextBannerComponent);
                    Object objE = interfaceC3901q2.E();
                    if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                        objE = new z30.a() { // from class: xc0.f
                            @Override // z30.a
                            public final Object invoke() {
                                return g.f(lVar, gandalfImageTextBannerComponent);
                            }
                        };
                        interfaceC3901q2.w(objE);
                    }
                    i12 = i17;
                    i13 = i18;
                    i14 = 0;
                    C3181w1.d(mVarR, headline, content, str, 2, 2, url, false, strC, jY, null, null, null, 0.0f, (z30.a) objE, interfaceC3901q, 805527552, 0, 15488);
                }
                i16 = i13 + 1;
                interfaceC3901q2 = interfaceC3901q;
                size = i12;
                i15 = i14;
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 f(z30.l lVar, GandalfImageTextBannerComponent gandalfImageTextBannerComponent) {
        String urlLink = gandalfImageTextBannerComponent.getUrlLink();
        if (urlLink == null) {
            urlLink = "";
        }
        lVar.invoke(urlLink);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g(o4.m mVar, AccountBannerCarouselComponent accountBannerCarouselComponent, boolean z11, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        d(mVar, accountBannerCarouselComponent, z11, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
