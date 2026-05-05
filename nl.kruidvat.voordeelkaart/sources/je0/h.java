package je0;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesKeys;
import com.adyen.threeds2.R;
import d8.j;
import d8.t;
import d8.w;
import d8.x;
import e8.i;
import je0.c;
import kotlin.C1944p;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.u;
import l30.v;
import m8.Alignment;
import m8.m;
import m8.o;
import nl.kruidvat.customer.app.ui.main.MainTabActivity;
import nl.kruidvat.customer.utils.m0;
import q8.TextStyle;
import x60.r;
import z30.p;
import z30.q;

/* JADX INFO: compiled from: KVLoyaltyCardWidget.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"Ll30/j0;", "d", "(Lz3/q;I)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(InterfaceC3901q interfaceC3901q, final int i11) {
        Object objB;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-96497535);
        if (interfaceC3901qJ.q(i11 != 0, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-96497535, i11, -1, "nl.kruidvat.customer.app.widget.MyContent (KVLoyaltyCardWidget.kt:63)");
            }
            final Context contextA = nl.kruidvat.customer.app.core.b.a();
            interfaceC3901qJ.D(-534706435);
            Object objQ = interfaceC3901qJ.Q(j.d());
            if (objQ == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.datastore.preferences.core.Preferences");
            }
            interfaceC3901qJ.W();
            String string = (String) ((Preferences) objQ).get(PreferencesKeys.stringKey("user_card_number"));
            boolean zX = interfaceC3901qJ.X(string);
            Object objE = interfaceC3901qJ.E();
            final x xVarC = null;
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                if (string == null || string.length() == 0) {
                    string = contextA.getSharedPreferences("favorite_key", 0).getString("global_card_number", null);
                }
                interfaceC3901qJ.w(string);
                objE = string;
            }
            final String str = (String) objE;
            if (str != null) {
                float f11 = contextA.getResources().getDisplayMetrics().density;
                int i12 = (int) (300 * f11);
                int i13 = (int) (100 * f11);
                try {
                    u.Companion companion = u.INSTANCE;
                    objB = u.b(m0.INSTANCE.b(str, com.google.zxing.a.CODE_128, i12, i13));
                } catch (Throwable th2) {
                    u.Companion companion2 = u.INSTANCE;
                    objB = u.b(v.a(th2));
                }
                if (u.g(objB)) {
                    objB = null;
                }
                Bitmap bitmap = (Bitmap) objB;
                if (bitmap != null) {
                    xVarC = w.c(bitmap);
                }
            }
            t tVarB = o.b(d8.c.b(t.INSTANCE, ce0.a.g0()));
            c.Companion aVar = c.INSTANCE;
            m8.b.a(m.b(e8.b.a(tVarB, i.a(MainTabActivity.class, e8.e.a(aVar.b().b(aVar.a())))), l6.i.j(8)), Alignment.c.INSTANCE.b(), Alignment.b.INSTANCE.a(), h4.m.e(1050077815, true, new q() { // from class: je0.e
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return h.e(xVarC, str, contextA, (m8.c) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901qJ, 3072, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: je0.f
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return h.g(i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e(final x xVar, final String str, final Context context, m8.c Column, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(Column, "$this$Column");
        if (C3804c0.m()) {
            C3804c0.q(1050077815, i11, -1, "nl.kruidvat.customer.app.widget.MyContent.<anonymous> (KVLoyaltyCardWidget.kt:105)");
        }
        x xVarB = w.b(nl.kruidvat.voordeelkaart.R.drawable.ic_kruidvat_outlined_logo);
        t.Companion companion = t.INSTANCE;
        w.a(xVarB, "App logo", o.d(companion, l6.i.j(48)), m8.e.INSTANCE.c(), null, interfaceC3901q, 48, 16);
        m8.p.a(o.d(companion, l6.i.j(8)), interfaceC3901q, 0, 0);
        m8.b.a(o.b(C1944p.a(d8.c.b(companion, ce0.a.c()), l6.i.j(16))), Alignment.c.INSTANCE.b(), Alignment.b.INSTANCE.a(), h4.m.e(-209037971, true, new q() { // from class: je0.g
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return h.f(xVar, str, context, (m8.c) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
            }
        }, interfaceC3901q, 54), interfaceC3901q, 3072, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f(x xVar, String str, Context context, m8.c Column, InterfaceC3901q interfaceC3901q, int i11) {
        String string;
        s.i(Column, "$this$Column");
        if (C3804c0.m()) {
            C3804c0.q(-209037971, i11, -1, "nl.kruidvat.customer.app.widget.MyContent.<anonymous>.<anonymous> (KVLoyaltyCardWidget.kt:122)");
        }
        if (xVar == null || r.q0(str)) {
            interfaceC3901q.Y(252936755);
            String string2 = context.getString(nl.kruidvat.voordeelkaart.R.string.widget_loyalty_login);
            s.h(string2, "getString(...)");
            q8.h.a(string2, null, new TextStyle(null, l6.w.b(l6.x.g(16)), q8.d.c(q8.d.INSTANCE.a()), null, null, null, null, R.styleable.AppCompatTheme_windowFixedHeightMinor, null), 0, interfaceC3901q, 0, 10);
            interfaceC3901q.R();
        } else {
            interfaceC3901q.Y(252476870);
            try {
                string = context.getString(nl.kruidvat.voordeelkaart.R.string.accessibility_barcode);
            } catch (Throwable unused) {
                string = "Barcode";
            }
            w.a(xVar, string, o.c(m.b(t.INSTANCE, l6.i.j(4))), 0, null, interfaceC3901q, 0, 24);
            interfaceC3901q.R();
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g(int i11, InterfaceC3901q interfaceC3901q, int i12) {
        d(interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }
}
