package androidx.compose.ui.platform;

import com.adyen.threeds2.R;
import java.util.List;
import java.util.Map;
import k4.p;
import kotlin.Metadata;

/* JADX INFO: compiled from: DisposableSaveableStateRegistry.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b\r\u0010\u000eJ(\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0003H\u0096\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\fH\u0096\u0001¢\u0006\u0004\b\u0015\u0010\u0016J$\u0010\u0019\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00180\u0017H\u0096\u0001¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001b¨\u0006\u001c"}, d2 = {"Landroidx/compose/ui/platform/g1;", "Lk4/p;", "saveableStateRegistry", "Lkotlin/Function0;", "Ll30/j0;", "onDispose", "<init>", "(Lk4/p;Lz30/a;)V", "c", "()V", "", "key", "", "f", "(Ljava/lang/String;)Ljava/lang/Object;", "valueProvider", "Lk4/p$a;", "b", "(Ljava/lang/String;Lz30/a;)Lk4/p$a;", "value", "", "a", "(Ljava/lang/Object;)Z", "", "", "e", "()Ljava/util/Map;", "Lz30/a;", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g1 implements k4.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ k4.p f4580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final z30.a<l30.j0> onDispose;

    public g1(k4.p pVar, z30.a<l30.j0> aVar) {
        this.f4580a = pVar;
        this.onDispose = aVar;
    }

    @Override // k4.p
    public boolean a(Object value) {
        return this.f4580a.a(value);
    }

    @Override // k4.p
    public p.a b(String key, z30.a<? extends Object> valueProvider) {
        return this.f4580a.b(key, valueProvider);
    }

    public final void c() {
        this.onDispose.invoke();
    }

    @Override // k4.p
    public Map<String, List<Object>> e() {
        return this.f4580a.e();
    }

    @Override // k4.p
    public Object f(String key) {
        return this.f4580a.f(key);
    }
}
