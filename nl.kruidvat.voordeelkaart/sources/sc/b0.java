package sc;

import com.adyen.threeds2.R;
import java.util.List;
import java.util.ServiceLoader;
import kotlin.Metadata;

/* JADX INFO: compiled from: ServiceLoaderComponentRegistry.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R1\u0010\u000b\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0002\b\u0003 \u0006*\b\u0012\u0002\b\u0003\u0018\u00010\u00050\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR)\u0010\u000f\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\f0\f0\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000e\u0010\n¨\u0006\u0010"}, d2 = {"Lsc/b0;", "", "<init>", "()V", "", "Lsc/i;", "kotlin.jvm.PlatformType", "b", "Ll30/m;", "f", "()Ljava/util/List;", "fetchers", "Lsc/f;", "c", "e", "decoders", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b0 f68795a = new b0();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final l30.m fetchers = l30.n.b(new z30.a() { // from class: sc.z
        @Override // z30.a
        public final Object invoke() {
            return b0.d();
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final l30.m decoders = l30.n.b(new z30.a() { // from class: sc.a0
        @Override // z30.a
        public final Object invoke() {
            return b0.c();
        }
    });

    private b0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List c() {
        return c.c(w60.k.Z(w60.k.g(ServiceLoader.load(f.class, f.class.getClassLoader()).iterator())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List d() {
        return c.c(w60.k.Z(w60.k.g(ServiceLoader.load(i.class, i.class.getClassLoader()).iterator())));
    }

    public final List<f> e() {
        return (List) decoders.getValue();
    }

    public final List<i<?>> f() {
        return (List) fetchers.getValue();
    }
}
