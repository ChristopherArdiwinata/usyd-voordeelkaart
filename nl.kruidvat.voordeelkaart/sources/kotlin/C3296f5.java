package kotlin;

import com.adyen.threeds2.R;
import i2.h0;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import y3.u;

/* JADX INFO: renamed from: v3.f5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MotionScheme.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a'\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u0002H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"T", "Lv3/e5;", "Ly3/u;", "value", "Li2/h0;", "a", "(Lv3/e5;Ly3/u;)Li2/h0;", "b", "(Ly3/u;Lz3/q;I)Li2/h0;", "material3"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3296f5 {

    /* JADX INFO: renamed from: v3.f5$a */
    /* JADX INFO: compiled from: MotionScheme.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f77860a;

        static {
            int[] iArr = new int[u.values().length];
            try {
                iArr[u.DefaultSpatial.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[u.FastSpatial.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[u.SlowSpatial.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[u.DefaultEffects.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[u.FastEffects.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[u.SlowEffects.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f77860a = iArr;
        }
    }

    public static final <T> h0<T> a(InterfaceC3281e5 interfaceC3281e5, u uVar) {
        switch (a.f77860a[uVar.ordinal()]) {
            case 1:
                return interfaceC3281e5.f();
            case 2:
                return interfaceC3281e5.a();
            case 3:
                return interfaceC3281e5.c();
            case 4:
                return interfaceC3281e5.b();
            case 5:
                return interfaceC3281e5.e();
            case 6:
                return interfaceC3281e5.d();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final <T> h0<T> b(u uVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-19828261, i11, -1, "androidx.compose.material3.value (MotionScheme.kt:288)");
        }
        h0<T> h0VarA = a(C3294f3.f77854a.c(interfaceC3901q, 6), uVar);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return h0VarA;
    }
}
