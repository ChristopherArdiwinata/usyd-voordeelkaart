package hg;

import com.adyen.checkout.components.core.PaymentMethod;
import com.adyen.checkout.components.core.StoredPaymentMethod;
import com.adyen.checkout.dropin.internal.ui.e;
import com.adyen.checkout.dropin.internal.ui.f;
import com.adyen.checkout.dropin.internal.ui.h;
import com.adyen.checkout.dropin.internal.ui.j;
import com.adyen.checkout.dropin.internal.ui.l;
import com.adyen.threeds2.R;
import gh.g;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import sf.b;

/* JADX INFO: compiled from: FragmentProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/adyen/checkout/components/core/StoredPaymentMethod;", "storedPaymentMethod", "", "fromPreselected", "Lcom/adyen/checkout/dropin/internal/ui/f;", "b", "(Lcom/adyen/checkout/components/core/StoredPaymentMethod;Z)Lcom/adyen/checkout/dropin/internal/ui/f;", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "a", "(Lcom/adyen/checkout/components/core/PaymentMethod;)Lcom/adyen/checkout/dropin/internal/ui/f;", "drop-in_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {
    public static final f a(PaymentMethod paymentMethod) {
        sf.a aVar;
        sf.b bVarA;
        StringBuilder sb2;
        Boolean boolValueOf;
        sf.a aVar2;
        sf.b bVarA2;
        StringBuilder sb3;
        Boolean boolValueOf2;
        sf.a aVar3;
        sf.b bVarA3;
        StringBuilder sb4;
        Boolean boolValueOf3;
        sf.a aVar4;
        sf.b bVarA4;
        StringBuilder sb5;
        s.i(paymentMethod, "paymentMethod");
        Boolean boolValueOf4 = null;
        try {
            boolValueOf = Boolean.valueOf(ne.c.f52486h.n(paymentMethod));
        } catch (ClassNotFoundException e11) {
            e = e11;
            aVar = sf.a.WARN;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                bVarA = companion.a();
                sb2 = new StringBuilder();
                sb2.append("CO.");
                sb2.append("runCompileOnly");
                bVarA.a(aVar, sb2.toString(), "Class not found. Are you missing a dependency?", e);
            }
            boolValueOf = null;
        } catch (NoClassDefFoundError e12) {
            e = e12;
            aVar = sf.a.WARN;
            b.Companion companion2 = sf.b.INSTANCE;
            if (companion2.a().b(aVar)) {
                bVarA = companion2.a();
                sb2 = new StringBuilder();
                sb2.append("CO.");
                sb2.append("runCompileOnly");
                bVarA.a(aVar, sb2.toString(), "Class not found. Are you missing a dependency?", e);
            }
            boolValueOf = null;
        }
        if (boolValueOf != null ? boolValueOf.booleanValue() : false) {
            return e.INSTANCE.a(paymentMethod);
        }
        try {
            boolValueOf2 = Boolean.valueOf(rd.a.f65605h.i(paymentMethod));
        } catch (ClassNotFoundException e13) {
            e = e13;
            aVar2 = sf.a.WARN;
            b.Companion companion3 = sf.b.INSTANCE;
            if (companion3.a().b(aVar2)) {
                bVarA2 = companion3.a();
                sb3 = new StringBuilder();
                sb3.append("CO.");
                sb3.append("runCompileOnly");
                bVarA2.a(aVar2, sb3.toString(), "Class not found. Are you missing a dependency?", e);
            }
            boolValueOf2 = null;
        } catch (NoClassDefFoundError e14) {
            e = e14;
            aVar2 = sf.a.WARN;
            b.Companion companion4 = sf.b.INSTANCE;
            if (companion4.a().b(aVar2)) {
                bVarA2 = companion4.a();
                sb3 = new StringBuilder();
                sb3.append("CO.");
                sb3.append("runCompileOnly");
                bVarA2.a(aVar2, sb3.toString(), "Class not found. Are you missing a dependency?", e);
            }
            boolValueOf2 = null;
        }
        if (boolValueOf2 != null ? boolValueOf2.booleanValue() : false) {
            return com.adyen.checkout.dropin.internal.ui.b.INSTANCE.a(paymentMethod);
        }
        try {
            boolValueOf3 = Boolean.valueOf(xg.b.f87384h.i(paymentMethod) || gi.a.f32480l.i(paymentMethod));
        } catch (ClassNotFoundException e15) {
            e = e15;
            aVar3 = sf.a.WARN;
            b.Companion companion5 = sf.b.INSTANCE;
            if (companion5.a().b(aVar3)) {
                bVarA3 = companion5.a();
                sb4 = new StringBuilder();
                sb4.append("CO.");
                sb4.append("runCompileOnly");
                bVarA3.a(aVar3, sb4.toString(), "Class not found. Are you missing a dependency?", e);
            }
            boolValueOf3 = null;
        } catch (NoClassDefFoundError e16) {
            e = e16;
            aVar3 = sf.a.WARN;
            b.Companion companion6 = sf.b.INSTANCE;
            if (companion6.a().b(aVar3)) {
                bVarA3 = companion6.a();
                sb4 = new StringBuilder();
                sb4.append("CO.");
                sb4.append("runCompileOnly");
                bVarA3.a(aVar3, sb4.toString(), "Class not found. Are you missing a dependency?", e);
            }
            boolValueOf3 = null;
        }
        if (boolValueOf3 != null ? boolValueOf3.booleanValue() : false) {
            return j.INSTANCE.a(paymentMethod);
        }
        try {
            boolValueOf4 = Boolean.valueOf(g.f32395h.j(paymentMethod));
        } catch (ClassNotFoundException e17) {
            e = e17;
            aVar4 = sf.a.WARN;
            b.Companion companion7 = sf.b.INSTANCE;
            if (companion7.a().b(aVar4)) {
                bVarA4 = companion7.a();
                sb5 = new StringBuilder();
                sb5.append("CO.");
                sb5.append("runCompileOnly");
                bVarA4.a(aVar4, sb5.toString(), "Class not found. Are you missing a dependency?", e);
            }
        } catch (NoClassDefFoundError e18) {
            e = e18;
            aVar4 = sf.a.WARN;
            b.Companion companion8 = sf.b.INSTANCE;
            if (companion8.a().b(aVar4)) {
                bVarA4 = companion8.a();
                sb5 = new StringBuilder();
                sb5.append("CO.");
                sb5.append("runCompileOnly");
                bVarA4.a(aVar4, sb5.toString(), "Class not found. Are you missing a dependency?", e);
            }
        }
        return boolValueOf4 != null ? boolValueOf4.booleanValue() : false ? l.INSTANCE.a(paymentMethod) : h.INSTANCE.a(paymentMethod);
    }

    public static final f b(StoredPaymentMethod storedPaymentMethod, boolean z11) {
        sf.a aVar;
        sf.b bVarA;
        StringBuilder sb2;
        Boolean boolValueOf;
        s.i(storedPaymentMethod, "storedPaymentMethod");
        try {
            boolValueOf = Boolean.valueOf(ne.c.f52486h.o(storedPaymentMethod));
        } catch (ClassNotFoundException e11) {
            e = e11;
            aVar = sf.a.WARN;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                bVarA = companion.a();
                sb2 = new StringBuilder();
                sb2.append("CO.");
                sb2.append("runCompileOnly");
                bVarA.a(aVar, sb2.toString(), "Class not found. Are you missing a dependency?", e);
            }
            boolValueOf = null;
        } catch (NoClassDefFoundError e12) {
            e = e12;
            aVar = sf.a.WARN;
            b.Companion companion2 = sf.b.INSTANCE;
            if (companion2.a().b(aVar)) {
                bVarA = companion2.a();
                sb2 = new StringBuilder();
                sb2.append("CO.");
                sb2.append("runCompileOnly");
                bVarA.a(aVar, sb2.toString(), "Class not found. Are you missing a dependency?", e);
            }
            boolValueOf = null;
        }
        return boolValueOf != null ? boolValueOf.booleanValue() : false ? e.INSTANCE.b(storedPaymentMethod, z11) : h.INSTANCE.b(storedPaymentMethod, z11);
    }
}
