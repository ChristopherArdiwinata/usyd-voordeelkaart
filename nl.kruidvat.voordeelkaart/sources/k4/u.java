package k4;

import android.os.Bundle;
import androidx.savedstate.SavedStateRegistry;
import androidx.view.C1419z;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import k4.p;
import kotlin.Metadata;
import kotlin.collections.r0;

/* JADX INFO: compiled from: SaveableStateRegistryWrapper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u000e\u0010\u000b\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0004\b\u0012\u0010\u0013J(\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0014H\u0096\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0011H\u0096\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ$\u0010\u001f\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u001e0\u001dH\u0096\u0001¢\u0006\u0004\b\u001f\u0010 R\u0018\u0010\"\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010(\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0014\u0010*\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\bR\u0014\u0010.\u001a\u00020+8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lk4/u;", "Lk4/p;", "Lba/h;", "base", "<init>", "(Lk4/p;)V", "Landroidx/lifecycle/z;", "i", "()Landroidx/lifecycle/z;", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "savedState", "Lba/g;", "h", "(Landroid/os/Bundle;)Lba/g;", "", "key", "", "f", "(Ljava/lang/String;)Ljava/lang/Object;", "Lkotlin/Function0;", "valueProvider", "Lk4/p$a;", "b", "(Ljava/lang/String;Lz30/a;)Lk4/p$a;", "value", "", "a", "(Ljava/lang/Object;)Z", "", "", "e", "()Ljava/util/Map;", "Landroidx/lifecycle/z;", "_lifecycle", "c", "Lba/g;", "_controller", "g", "()Lba/g;", "controller", "getLifecycle", "lifecycle", "Landroidx/savedstate/SavedStateRegistry;", "getSavedStateRegistry", "()Landroidx/savedstate/SavedStateRegistry;", "savedStateRegistry", "runtime-saveable"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class u implements p, ba.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ p f43091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private C1419z _lifecycle;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private ba.g _controller;

    public u(p pVar) {
        this.f43091a = pVar;
        Object objF = f("androidx.savedstate.SavedStateRegistry");
        Bundle bundle = objF instanceof Bundle ? (Bundle) objF : null;
        if (bundle != null) {
            h(bundle);
        }
        b("androidx.savedstate.SavedStateRegistry", new z30.a() { // from class: k4.t
            @Override // z30.a
            public final Object invoke() {
                return u.d(this.f43090a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object d(u uVar) {
        l30.s[] sVarArr;
        ba.g gVar = uVar._controller;
        if (gVar == null) {
            return null;
        }
        Map mapI = r0.i();
        if (mapI.isEmpty()) {
            sVarArr = new l30.s[0];
        } else {
            ArrayList arrayList = new ArrayList(mapI.size());
            for (Map.Entry entry : mapI.entrySet()) {
                arrayList.add(l30.z.a((String) entry.getKey(), entry.getValue()));
            }
            sVarArr = (l30.s[]) arrayList.toArray(new l30.s[0]);
        }
        Bundle bundleB = j7.c.b((l30.s[]) Arrays.copyOf(sVarArr, sVarArr.length));
        ba.i.a(bundleB);
        gVar.e(bundleB);
        if (ba.b.x(ba.b.a(bundleB))) {
            return null;
        }
        return bundleB;
    }

    private final ba.g g() {
        return h(null);
    }

    private final ba.g h(Bundle savedState) {
        ba.g gVar = this._controller;
        if (gVar != null) {
            return gVar;
        }
        ba.g gVarB = ba.g.INSTANCE.b(this);
        this._controller = gVarB;
        gVarB.d(savedState);
        return gVarB;
    }

    private final C1419z i() {
        C1419z c1419z = this._lifecycle;
        if (c1419z != null) {
            return c1419z;
        }
        C1419z c1419zA = C1419z.INSTANCE.a(this);
        this._lifecycle = c1419zA;
        return c1419zA;
    }

    @Override // k4.p
    public boolean a(Object value) {
        return this.f43091a.a(value);
    }

    @Override // k4.p
    public p.a b(String key, z30.a<? extends Object> valueProvider) {
        return this.f43091a.b(key, valueProvider);
    }

    @Override // k4.p
    public Map<String, List<Object>> e() {
        return this.f43091a.e();
    }

    @Override // k4.p
    public Object f(String key) {
        return this.f43091a.f(key);
    }

    @Override // ba.h
    public SavedStateRegistry getSavedStateRegistry() {
        return g().getSavedStateRegistry();
    }

    @Override // androidx.view.LifecycleOwner
    public C1419z getLifecycle() {
        return i();
    }
}
