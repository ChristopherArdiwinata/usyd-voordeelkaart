package we;

import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.adyen.checkout.card.scanning.AdyenCardScanner;
import com.adyen.checkout.card.scanning.AdyenCardScannerResult;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import sf.b;

/* JADX INFO: compiled from: CardScannerWrapper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0003R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0019¨\u0006\u001b"}, d2 = {"Lwe/f;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/adyen/checkout/core/Environment;", "environment", "", "b", "(Landroid/content/Context;Lcom/adyen/checkout/core/Environment;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/fragment/app/Fragment;", "fragment", "", "requestCode", "c", "(Landroidx/fragment/app/Fragment;I)Z", "Landroid/content/Intent;", "data", "Lcom/adyen/checkout/card/scanning/AdyenCardScannerResult;", "a", "(Landroid/content/Intent;)Lcom/adyen/checkout/card/scanning/AdyenCardScannerResult;", "Ll30/j0;", "d", "Lcom/adyen/checkout/card/scanning/AdyenCardScanner;", "Lcom/adyen/checkout/card/scanning/AdyenCardScanner;", "cardScanner", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final AdyenCardScanner cardScanner;

    /* JADX INFO: compiled from: CardScannerWrapper.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.card.internal.util.CardScannerWrapper", f = "CardScannerWrapper.kt", l = {24}, m = "initialize")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f84095a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f84097c;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f84095a = obj;
            this.f84097c |= Integer.MIN_VALUE;
            return f.this.b(null, null, this);
        }
    }

    public f() {
        sf.a aVar;
        sf.b bVarA;
        StringBuilder sb2;
        AdyenCardScanner adyenCardScanner;
        try {
            adyenCardScanner = new AdyenCardScanner();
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
            adyenCardScanner = null;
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
            adyenCardScanner = null;
        }
        this.cardScanner = adyenCardScanner;
    }

    public final AdyenCardScannerResult a(Intent data) {
        AdyenCardScanner adyenCardScanner = this.cardScanner;
        if (adyenCardScanner != null) {
            return adyenCardScanner.getResult(data);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(android.content.Context r6, com.adyen.checkout.core.Environment r7, kotlin.coroutines.Continuation<? super java.lang.Boolean> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof we.f.a
            if (r0 == 0) goto L13
            r0 = r8
            we.f$a r0 = (we.f.a) r0
            int r1 = r0.f84097c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f84097c = r1
            goto L18
        L13:
            we.f$a r0 = new we.f$a
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f84095a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f84097c
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L32
            if (r2 != r4) goto L2a
            l30.v.b(r8)
            goto L42
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            l30.v.b(r8)
            com.adyen.checkout.card.scanning.AdyenCardScanner r8 = r5.cardScanner
            if (r8 == 0) goto L4b
            r0.f84097c = r4
            java.lang.Object r8 = r8.initialize(r6, r7, r0)
            if (r8 != r1) goto L42
            return r1
        L42:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r6 = r8.booleanValue()
            if (r6 == 0) goto L4b
            r3 = r4
        L4b:
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.b.a(r3)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: we.f.b(android.content.Context, com.adyen.checkout.core.Environment, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean c(Fragment fragment, int requestCode) {
        s.i(fragment, "fragment");
        AdyenCardScanner adyenCardScanner = this.cardScanner;
        if (adyenCardScanner != null) {
            return adyenCardScanner.startScanner(fragment, requestCode);
        }
        return false;
    }

    public final void d() {
        AdyenCardScanner adyenCardScanner = this.cardScanner;
        if (adyenCardScanner != null) {
            adyenCardScanner.terminate();
        }
    }
}
