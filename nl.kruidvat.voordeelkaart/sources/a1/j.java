package a1;

import androidx.camera.core.impl.k;
import b1.c0;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Camera2CaptureRequestConfigurator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\"\"\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0002\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lb1/c0;", "La1/i;", "a", "(Lb1/c0;)La1/i;", "Landroidx/camera/core/impl/k$a;", "Landroidx/camera/core/impl/k$a;", "getOPTION_CAPTURE_REQUEST_CONFIGURATOR", "()Landroidx/camera/core/impl/k$a;", "OPTION_CAPTURE_REQUEST_CONFIGURATOR", "camera-camera2_release"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final k.a<i> f488a;

    static {
        k.a<i> aVarA = k.a.a("camerax.core.appConfig.captureRequestConfigurator", i.class);
        s.h(aVarA, "create(...)");
        f488a = aVarA;
    }

    public static final i a(c0 c0Var) {
        s.i(c0Var, "<this>");
        return (i) c0Var.m().g(f488a, null);
    }
}
