package j40;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: util.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0010\u0018\u00002\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\t\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lj40/k;", "Ls40/o;", "Lj40/c0;", "Ll30/j0;", "Lj40/g1;", "container", "<init>", "(Lj40/g1;)V", "Lp40/y0;", "descriptor", "data", "visitPropertyDescriptor", "(Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;Ll30/j0;)Lj40/c0;", "Lp40/z;", "visitFunctionDescriptor", "(Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;Ll30/j0;)Lj40/c0;", "a", "Lj40/g1;", "kotlin-reflection"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class k extends s40.o<c0<?>, l30.j0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final g1 container;

    public k(g1 container) {
        kotlin.jvm.internal.s.i(container, "container");
        this.container = container;
    }

    @Override // s40.o, p40.o
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public c0<?> l(p40.z descriptor, l30.j0 data) {
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        kotlin.jvm.internal.s.i(data, "data");
        return new l1(this.container, descriptor);
    }

    @Override // p40.o
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public c0<?> i(p40.y0 descriptor, l30.j0 data) {
        int i11;
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        kotlin.jvm.internal.s.i(data, "data");
        List<p40.b1> listU0 = descriptor.u0();
        kotlin.jvm.internal.s.h(listU0, "getContextReceiverParameters(...)");
        if (listU0.isEmpty()) {
            i11 = (descriptor.I() != null ? 1 : 0) + (descriptor.M() != null ? 1 : 0);
        } else {
            i11 = -1;
        }
        if (descriptor.K()) {
            if (i11 == -1) {
                return new t1(this.container, descriptor);
            }
            if (i11 == 0) {
                return new n1(this.container, descriptor);
            }
            if (i11 == 1) {
                return new p1(this.container, descriptor);
            }
            if (i11 == 2) {
                return new r1(this.container, descriptor);
            }
        } else {
            if (i11 == -1) {
                return new x2(this.container, descriptor);
            }
            if (i11 == 0) {
                return new h2(this.container, descriptor);
            }
            if (i11 == 1) {
                return new k2(this.container, descriptor);
            }
            if (i11 == 2) {
                return new n2(this.container, descriptor);
            }
        }
        throw new i3("Unsupported property: " + descriptor);
    }
}
