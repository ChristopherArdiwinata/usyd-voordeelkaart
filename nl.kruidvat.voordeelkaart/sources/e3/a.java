package e3;

import com.adyen.threeds2.R;
import f2.q0;
import f3.TextContextMenuData;
import f3.f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import z30.l;

/* JADX INFO: compiled from: TextContextMenuBuilderScope.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\f\u001a\u00020\u000b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0000¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0003R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013R&\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00070\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0013¨\u0006\u0016"}, d2 = {"Le3/a;", "", "<init>", "()V", "Lf3/c;", "c", "()Lf3/c;", "Lkotlin/Function1;", "Lf3/b;", "", "filter", "Ll30/j0;", "b", "(Lz30/l;)V", "component", "a", "(Lf3/b;)V", "d", "Lf2/q0;", "Lf2/q0;", "components", "filters", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final q0<f3.b> components;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final q0<l<f3.b, Boolean>> filters;

    public a() {
        int i11 = 0;
        int i12 = 1;
        DefaultConstructorMarker defaultConstructorMarker = null;
        this.components = new q0<>(i11, i12, defaultConstructorMarker);
        this.filters = new q0<>(i11, i12, defaultConstructorMarker);
    }

    public final void a(f3.b component) {
        this.components.n(component);
    }

    public final void b(l<? super f3.b, Boolean> filter) {
        this.filters.n(filter);
    }

    public final TextContextMenuData c() {
        q0 q0Var = new q0(0, 1, false ? 1 : 0);
        q0<f3.b> q0Var2 = this.components;
        Object[] objArr = q0Var2.content;
        int i11 = q0Var2._size;
        int i12 = 0;
        boolean z11 = true;
        f3.b bVar = null;
        while (i12 < i11) {
            f3.b bVar2 = (f3.b) objArr[i12];
            if (!z11 || bVar2 != f.f27123b) {
                if (b.a(bVar2) && b.a(bVar)) {
                    z11 = false;
                    break;
                    break;
                }
                if (!b.a(bVar2)) {
                    q0<l<f3.b, Boolean>> q0Var3 = this.filters;
                    Object[] objArr2 = q0Var3.content;
                    int i13 = q0Var3._size;
                    for (int i14 = 0; i14 < i13; i14++) {
                        if (!((Boolean) ((l) objArr2[i14]).invoke(bVar2)).booleanValue()) {
                            z11 = false;
                            break;
                        }
                    }
                }
                q0Var.n(bVar2);
                z11 = false;
                bVar = bVar2;
            }
            i12++;
            z11 = z11;
        }
        if (b.a((f3.b) (q0Var.g() ? null : q0Var.content[q0Var._size - 1]))) {
            q0Var.B(q0Var._size - 1);
        }
        return new TextContextMenuData(q0Var.s());
    }

    public final void d() {
        this.components.n(f.f27123b);
    }
}
