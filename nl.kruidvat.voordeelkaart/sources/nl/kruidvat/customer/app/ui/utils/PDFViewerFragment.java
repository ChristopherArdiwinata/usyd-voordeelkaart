package nl.kruidvat.customer.app.ui.utils;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import com.adyen.threeds2.R;
import ee0.PDFViewerFragmentArgs;
import kotlin.C1424e;
import kotlin.C1890x;
import kotlin.C3238b7;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.aa;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.s;
import l30.j0;
import nl.kruidvat.customer.app.ui.utils.PDFViewerFragment;
import o4.m;
import pa0.d;
import t2.e3;
import t2.h3;
import t2.x3;
import z30.l;
import z30.p;
import z30.q;

/* JADX INFO: compiled from: PDFViewerFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ+\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lnl/kruidvat/customer/app/ui/utils/PDFViewerFragment;", "Lpa0/d;", "<init>", "()V", "Landroid/content/Context;", "context", "", "exception", "Ll30/j0;", "y", "(Landroid/content/Context;Ljava/lang/Throwable;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lee0/p0;", "b", "Le9/x;", "x", "()Lee0/p0;", "args", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class PDFViewerFragment extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final C1890x args;

    /* JADX INFO: compiled from: FragmentNavArgsLazy.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements z30.a<Bundle> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f54731a;

        public a(Fragment fragment) {
            this.f54731a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Bundle invoke() {
            Bundle arguments = this.f54731a.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this.f54731a + " has null arguments");
        }
    }

    public PDFViewerFragment() {
        super(0, 1, null);
        this.args = new C1890x(o0.c(PDFViewerFragmentArgs.class), new a(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 A(String str, String str2, final PDFViewerFragment pDFViewerFragment, h3 it, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(it, "it");
        if ((i11 & 6) == 0) {
            i11 |= interfaceC3901q.X(it) ? 4 : 2;
        }
        if (interfaceC3901q.q((i11 & 19) != 18, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-134813258, i11, -1, "nl.kruidvat.customer.app.ui.utils.PDFViewerFragment.onCreateView.<anonymous>.<anonymous> (PDFViewerFragment.kt:43)");
            }
            m mVarL = e3.l(x3.f(m.INSTANCE, 0.0f, 1, null), it);
            boolean zG = interfaceC3901q.G(pDFViewerFragment);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new l() { // from class: ee0.o0
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return PDFViewerFragment.B(this.f26262a, (Throwable) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            aa.d(mVarL, str, null, null, str2, (l) objE, null, interfaceC3901q, 0, 76);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 B(PDFViewerFragment pDFViewerFragment, Throwable th2) {
        View view = pDFViewerFragment.getView();
        pDFViewerFragment.y(view != null ? view.getContext() : null, th2);
        return j0.f45804a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final PDFViewerFragmentArgs x() {
        return (PDFViewerFragmentArgs) this.args.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void y(android.content.Context r3, java.lang.Throwable r4) {
        /*
            r2 = this;
            if (r4 == 0) goto L1b
            java.lang.String r4 = r4.getMessage()
            if (r4 == 0) goto L1b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Error "
            r0.append(r1)
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            if (r4 != 0) goto L1d
        L1b:
            java.lang.String r4 = "Error"
        L1d:
            r0 = 0
            android.widget.Toast r3 = android.widget.Toast.makeText(r3, r4, r0)
            r3.show()
            e9.m0 r3 = androidx.navigation.fragment.a.a(r2)
            r3.V()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.ui.utils.PDFViewerFragment.y(android.content.Context, java.lang.Throwable):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 z(final String str, final String str2, final PDFViewerFragment pDFViewerFragment, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1663702759, i11, -1, "nl.kruidvat.customer.app.ui.utils.PDFViewerFragment.onCreateView.<anonymous> (PDFViewerFragment.kt:38)");
            }
            C3238b7.f(null, ee0.m.f26254a.b(), null, null, null, 0, 0L, 0L, null, h4.m.e(-134813258, true, new q() { // from class: ee0.n0
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return PDFViewerFragment.A(str, str2, pDFViewerFragment, (h3) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901q, 54), interfaceC3901q, 805306416, 509);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        final String cookie;
        s.i(inflater, "inflater");
        final String uri = x().getUri();
        String cookieUrl = x().getCookieUrl();
        if (cookieUrl != null) {
            CookieManager cookieManager = CookieManager.getInstance();
            s.h(cookieManager, "getInstance(...)");
            cookie = cookieManager.getCookie(cookieUrl);
        } else {
            cookie = null;
        }
        Context contextRequireContext = requireContext();
        s.h(contextRequireContext, "requireContext(...)");
        return C1424e.e(new ComposeView(contextRequireContext, null, 0, 6, null), h4.m.c(1663702759, true, new p() { // from class: ee0.m0
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return PDFViewerFragment.z(uri, cookie, this, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
            }
        }));
    }
}
