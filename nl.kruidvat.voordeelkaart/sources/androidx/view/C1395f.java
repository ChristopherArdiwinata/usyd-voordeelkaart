package androidx.view;

import androidx.view.Lifecycle;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: androidx.lifecycle.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CompositeGeneratedAdaptersObserver.jvm.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/lifecycle/f;", "Landroidx/lifecycle/v;", "", "Landroidx/lifecycle/p;", "generatedAdapters", "<init>", "([Landroidx/lifecycle/p;)V", "Landroidx/lifecycle/LifecycleOwner;", "source", "Landroidx/lifecycle/Lifecycle$a;", "event", "Ll30/j0;", "g", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$a;)V", "a", "[Landroidx/lifecycle/p;", "lifecycle-common"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1395f implements InterfaceC1415v {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC1409p[] generatedAdapters;

    public C1395f(InterfaceC1409p[] generatedAdapters) {
        s.i(generatedAdapters, "generatedAdapters");
        this.generatedAdapters = generatedAdapters;
    }

    @Override // androidx.view.InterfaceC1415v
    public void g(LifecycleOwner source, Lifecycle.a event) {
        s.i(source, "source");
        s.i(event, "event");
        j0 j0Var = new j0();
        for (InterfaceC1409p interfaceC1409p : this.generatedAdapters) {
            interfaceC1409p.a(source, event, false, j0Var);
        }
        for (InterfaceC1409p interfaceC1409p2 : this.generatedAdapters) {
            interfaceC1409p2.a(source, event, true, j0Var);
        }
    }
}
