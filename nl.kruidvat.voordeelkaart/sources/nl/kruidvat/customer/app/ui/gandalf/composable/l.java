package nl.kruidvat.customer.app.ui.gandalf.composable;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.aswgandalf.model.GandalfArticle;
import com.ovolab.aswgandalf.model.GandalfContentHubTileComponent;
import com.ovolab.aswgandalf.model.GandalfThumbnail;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.Iterator;
import java.util.List;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: compiled from: BlogInspirationComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aC\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a5\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lo4/m;", "modifier", "", OTUXParamsKeys.OT_UX_TITLE, "", "Lcom/ovolab/aswgandalf/model/GandalfContentHubTileComponent;", "tiles", "Lkotlin/Function1;", "Ll30/j0;", "onClick", "h", "(Lo4/m;Ljava/lang/String;Ljava/util/List;Lz30/l;Lz3/q;II)V", "Lcom/ovolab/aswgandalf/model/GandalfArticle;", "article", "e", "(Lo4/m;Lcom/ovolab/aswgandalf/model/GandalfArticle;Lz30/l;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l {
    public static final void e(o4.m mVar, final GandalfArticle article, final z30.l<? super String, l30.j0> onClick, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        final o4.m mVar2;
        kotlin.jvm.internal.s.i(article, "article");
        kotlin.jvm.internal.s.i(onClick, "onClick");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-659024294);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.X(mVar) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(article) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(onClick) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            if (i14 != 0) {
                mVar = o4.m.INSTANCE;
            }
            o4.m mVar3 = mVar;
            if (C3804c0.m()) {
                C3804c0.q(-659024294, i13, -1, "nl.kruidvat.customer.app.ui.gandalf.composable.ArticleTileComposable (BlogInspirationComposable.kt:40)");
            }
            GandalfThumbnail imageUrls = article.getImageUrls();
            String thumbnail = imageUrls != null ? imageUrls.getThumbnail() : null;
            String text = article.getText();
            String strW1 = text != null ? yi0.a.c(text).w1() : null;
            String excerpt = article.getExcerpt();
            String strW12 = excerpt != null ? yi0.a.c(excerpt).w1() : null;
            boolean zG = interfaceC3901qJ.G(article) | ((i13 & 896) == 256);
            Object objE = interfaceC3901qJ.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.j
                    @Override // z30.a
                    public final Object invoke() {
                        return l.f(article, onClick);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            d2.g(mVar3, thumbnail, strW1, strW12, (z30.a) objE, interfaceC3901qJ, i13 & 14, 0);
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
            interfaceC3878m4M.a(new z30.p() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.k
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return l.g(mVar2, article, onClick, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 f(GandalfArticle gandalfArticle, z30.l lVar) {
        String url = gandalfArticle.getUrl();
        if (url != null) {
            lVar.invoke(url);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g(o4.m mVar, GandalfArticle gandalfArticle, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        e(mVar, gandalfArticle, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    public static final void h(o4.m mVar, final String title, final List<GandalfContentHubTileComponent> tiles, final z30.l<? super String, l30.j0> onClick, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        final o4.m mVar2;
        kotlin.jvm.internal.s.i(title, "title");
        kotlin.jvm.internal.s.i(tiles, "tiles");
        kotlin.jvm.internal.s.i(onClick, "onClick");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(840507556);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.X(mVar) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.X(title) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(tiles) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(onClick) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((i13 & 1171) != 1170, i13 & 1)) {
            o4.m mVar3 = i14 != 0 ? o4.m.INSTANCE : mVar;
            if (C3804c0.m()) {
                C3804c0.q(840507556, i13, -1, "nl.kruidvat.customer.app.ui.gandalf.composable.BlogInspirationComposable (BlogInspirationComposable.kt:16)");
            }
            o4.m mVar4 = mVar3;
            xc0.w.c(mVar4, title, null, false, h4.m.e(-2063407651, true, new z30.q() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.h
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return l.i(tiles, onClick, (t2.i0) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901qJ, (i13 & 14) | 27648 | (i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle), 4);
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar2 = mVar4;
        } else {
            interfaceC3901qJ.N();
            mVar2 = mVar;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.i
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return l.j(mVar2, title, tiles, onClick, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 i(List list, z30.l lVar, t2.i0 KVTitleWithContent, InterfaceC3901q interfaceC3901q, int i11) {
        z30.l lVar2;
        InterfaceC3901q interfaceC3901q2;
        kotlin.jvm.internal.s.i(KVTitleWithContent, "$this$KVTitleWithContent");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-2063407651, i11, -1, "nl.kruidvat.customer.app.ui.gandalf.composable.BlogInspirationComposable.<anonymous> (BlogInspirationComposable.kt:22)");
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                GandalfArticle article = ((GandalfContentHubTileComponent) it.next()).getArticle();
                if (article == null) {
                    interfaceC3901q.Y(-1056931762);
                    interfaceC3901q.R();
                    lVar2 = lVar;
                    interfaceC3901q2 = interfaceC3901q;
                } else {
                    interfaceC3901q.Y(-1056931761);
                    lVar2 = lVar;
                    interfaceC3901q2 = interfaceC3901q;
                    e(t2.x3.h(o4.m.INSTANCE, 0.0f, 1, null), article, lVar2, interfaceC3901q2, 6, 0);
                    interfaceC3901q2.R();
                }
                lVar = lVar2;
                interfaceC3901q = interfaceC3901q2;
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
    public static final l30.j0 j(o4.m mVar, String str, List list, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        h(mVar, str, list, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
