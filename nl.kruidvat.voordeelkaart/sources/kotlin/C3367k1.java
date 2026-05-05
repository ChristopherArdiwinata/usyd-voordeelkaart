package kotlin;

import com.adyen.threeds2.R;
import h4.m;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;
import z30.q;

/* JADX INFO: renamed from: v3.k1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SnackbarHost.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3367k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3367k1 f78417a = new C3367k1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static q<InterfaceC3509t8, InterfaceC3901q, Integer, j0> f78418b = m.c(-1548712596, false, a.f78419a);

    /* JADX INFO: renamed from: v3.k1$a */
    /* JADX INFO: compiled from: SnackbarHost.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements q<InterfaceC3509t8, InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f78419a = new a();

        a() {
        }

        public final void a(InterfaceC3509t8 interfaceC3509t8, InterfaceC3901q interfaceC3901q, int i11) {
            InterfaceC3509t8 interfaceC3509t82;
            int i12;
            if ((i11 & 6) == 0) {
                interfaceC3509t82 = interfaceC3509t8;
                i12 = i11 | (interfaceC3901q.X(interfaceC3509t82) ? 4 : 2);
            } else {
                interfaceC3509t82 = interfaceC3509t8;
                i12 = i11;
            }
            if (!interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(-1548712596, i12, -1, "androidx.compose.material3.ComposableSingletons$SnackbarHostKt.lambda$-1548712596.<anonymous> (SnackbarHost.kt:219)");
            }
            C3375k9.j(interfaceC3509t82, null, false, null, 0L, 0L, 0L, 0L, 0L, interfaceC3901q, i12 & 14, 510);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3509t8 interfaceC3509t8, InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3509t8, interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    public final q<InterfaceC3509t8, InterfaceC3901q, Integer, j0> a() {
        return f78418b;
    }
}
