package androidx.view;

import android.os.Bundle;
import androidx.savedstate.SavedStateRegistry;
import ba.b;
import ba.i;
import com.adyen.threeds2.R;
import j7.c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.jvm.internal.s;
import l30.m;
import l30.n;
import l30.z;
import z30.a;

/* JADX INFO: compiled from: SavedStateHandleSupport.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\u00060\bj\u0002`\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0019\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d¨\u0006\u001f"}, d2 = {"Landroidx/lifecycle/x0;", "Landroidx/savedstate/SavedStateRegistry$b;", "Landroidx/savedstate/SavedStateRegistry;", "savedStateRegistry", "Landroidx/lifecycle/g1;", "viewModelStoreOwner", "<init>", "(Landroidx/savedstate/SavedStateRegistry;Landroidx/lifecycle/g1;)V", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "a", "()Landroid/os/Bundle;", "Ll30/j0;", "e", "()V", "", "key", "c", "(Ljava/lang/String;)Landroid/os/Bundle;", "Landroidx/savedstate/SavedStateRegistry;", "", "b", "Z", "restored", "Landroid/os/Bundle;", "restoredState", "Landroidx/lifecycle/y0;", "d", "Ll30/m;", "()Landroidx/lifecycle/y0;", "viewModel", "lifecycle-viewmodel-savedstate"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class x0 implements SavedStateRegistry.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final SavedStateRegistry savedStateRegistry;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean restored;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Bundle restoredState;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final m viewModel;

    public x0(SavedStateRegistry savedStateRegistry, final g1 viewModelStoreOwner) {
        s.i(savedStateRegistry, "savedStateRegistry");
        s.i(viewModelStoreOwner, "viewModelStoreOwner");
        this.savedStateRegistry = savedStateRegistry;
        this.viewModel = n.b(new a() { // from class: androidx.lifecycle.w0
            @Override // z30.a
            public final Object invoke() {
                return x0.f(viewModelStoreOwner);
            }
        });
    }

    private final y0 d() {
        return (y0) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y0 f(g1 g1Var) {
        return v0.e(g1Var);
    }

    @Override // androidx.savedstate.SavedStateRegistry.b
    public Bundle a() {
        l30.s[] sVarArr;
        Map mapI = r0.i();
        if (mapI.isEmpty()) {
            sVarArr = new l30.s[0];
        } else {
            ArrayList arrayList = new ArrayList(mapI.size());
            for (Map.Entry entry : mapI.entrySet()) {
                arrayList.add(z.a((String) entry.getKey(), entry.getValue()));
            }
            sVarArr = (l30.s[]) arrayList.toArray(new l30.s[0]);
        }
        Bundle bundleB = c.b((l30.s[]) Arrays.copyOf(sVarArr, sVarArr.length));
        Bundle bundleA = i.a(bundleB);
        Bundle bundle = this.restoredState;
        if (bundle != null) {
            i.b(bundleA, bundle);
        }
        for (Map.Entry<String, s0> entry2 : d().t().entrySet()) {
            String key = entry2.getKey();
            Bundle bundleA2 = entry2.getValue().b().a();
            if (!b.x(b.a(bundleA2))) {
                i.p(bundleA, key, bundleA2);
            }
        }
        this.restored = false;
        return bundleB;
    }

    public final Bundle c(String key) {
        l30.s[] sVarArr;
        s.i(key, "key");
        e();
        Bundle bundle = this.restoredState;
        if (bundle == null || !b.b(b.a(bundle), key)) {
            return null;
        }
        Bundle bundleS = b.s(b.a(bundle), key);
        if (bundleS == null) {
            Map mapI = r0.i();
            if (mapI.isEmpty()) {
                sVarArr = new l30.s[0];
            } else {
                ArrayList arrayList = new ArrayList(mapI.size());
                for (Map.Entry entry : mapI.entrySet()) {
                    arrayList.add(z.a((String) entry.getKey(), entry.getValue()));
                }
                sVarArr = (l30.s[]) arrayList.toArray(new l30.s[0]);
            }
            bundleS = c.b((l30.s[]) Arrays.copyOf(sVarArr, sVarArr.length));
            i.a(bundleS);
        }
        i.u(i.a(bundle), key);
        if (b.x(b.a(bundle))) {
            this.restoredState = null;
        }
        return bundleS;
    }

    public final void e() {
        l30.s[] sVarArr;
        if (this.restored) {
            return;
        }
        Bundle bundleA = this.savedStateRegistry.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Map mapI = r0.i();
        if (mapI.isEmpty()) {
            sVarArr = new l30.s[0];
        } else {
            ArrayList arrayList = new ArrayList(mapI.size());
            for (Map.Entry entry : mapI.entrySet()) {
                arrayList.add(z.a((String) entry.getKey(), entry.getValue()));
            }
            sVarArr = (l30.s[]) arrayList.toArray(new l30.s[0]);
        }
        Bundle bundleB = c.b((l30.s[]) Arrays.copyOf(sVarArr, sVarArr.length));
        Bundle bundleA2 = i.a(bundleB);
        Bundle bundle = this.restoredState;
        if (bundle != null) {
            i.b(bundleA2, bundle);
        }
        if (bundleA != null) {
            i.b(bundleA2, bundleA);
        }
        this.restoredState = bundleB;
        this.restored = true;
        d();
    }
}
